package com.cyan.datagrowth.application.growth.impl;

import com.cyan.datagrowth.domain.growth.*;
import com.cyan.datagrowth.domain.growth.gateway.AudienceSelectionGateway;
import com.cyan.datagrowth.domain.growth.gateway.GrowthSqlExecutor;
import com.cyan.datagrowth.domain.growth.repository.*;
import com.cyan.datagrowth.domain.growth.value.AudienceSelectionSql;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

/**
 * 增长异步任务执行器
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class GrowthTaskExecutor {

    /** 人群包仓储 */
    private final AudienceRepository audienceRepository;
    /** 人群包规则仓储 */
    private final AudienceRuleRepository audienceRuleRepository;
    /** 人群包任务仓储 */
    private final AudienceTaskRepository audienceTaskRepository;
    /** 标签仓储 */
    private final TagRepository tagRepository;
    /** 标签规则仓储 */
    private final TagRuleRepository tagRuleRepository;
    /** 标签值仓储 */
    private final TagValueRepository tagValueRepository;
    /** 标签任务仓储 */
    private final TagTaskRepository tagTaskRepository;
    /** 指标圈选网关 */
    private final AudienceSelectionGateway audienceSelectionGateway;
    /** 增长SQL执行器 */
    private final GrowthSqlExecutor growthSqlExecutor;

    /** 结果表schema */
    @Value("${cyan.datagrowth.result-schema:}")
    private String resultSchema;

    /** 人群成员快照表 */
    @Value("${cyan.datagrowth.audience-member-table:growth_audience_member_snapshot}")
    private String audienceMemberTable;

    /** 实体标签快照表 */
    @Value("${cyan.datagrowth.entity-tag-table:${cyan.datagrowth.user-tag-table:growth_entity_tag_snapshot}}")
    private String entityTagTable;

    /** 执行人群包任务 */
    @Async
    public void runAudienceTask(String taskId, String operator) {
        AudienceTask task = audienceTaskRepository.findById(taskId);
        if (task == null) {
            return;
        }
        try {
            Audience audience = audienceRepository.findById(task.getAudienceId());
            AudienceRule rule = audienceRuleRepository.findById(task.getRuleId());
            AudienceSelectionSql selectionSql = audienceSelectionGateway.compile(rule.getRuleJson(), operator);
            task.setQueryHash(selectionSql.getQueryHash());
            task.setCountSql(selectionSql.getCountSql());
            task.setMemberSql(selectionSql.getMemberSql());
            audienceTaskRepository.update(task);
            rule.updateQueryHash(selectionSql.getQueryHash(), audienceRuleRepository);

            Long count = growthSqlExecutor.executeCountSql(selectionSql.getCountSql(), operator);
            String insertSql = "INSERT INTO " + tableRef(audienceMemberTable)
                    + " (snapshot_id, audience_id, user_id, created_at, updated_at, deleted_at) "
                    + "SELECT '" + task.getSnapshotId() + "', " + audience.getId() + ", `" + selectionSql.getEntityIdColumn()
                    + "`, current_timestamp, current_timestamp, null FROM (" + selectionSql.getMemberSql() + ") growth_members";
            growthSqlExecutor.executeMetricSql(insertSql, operator);
            task.succeed(count, audienceTaskRepository);
            audience.markReady(task.getId(), task.getSnapshotId(), count, audienceRepository);
        } catch (Exception e) {
            log.error("人群包任务执行失败, taskId={}", taskId, e);
            AudienceTask latestTask = audienceTaskRepository.findById(taskId);
            if (latestTask != null) {
                latestTask.fail(e.getMessage(), audienceTaskRepository);
                Audience audience = audienceRepository.findById(latestTask.getAudienceId());
                if (audience != null) {
                    audience.markFailed(latestTask.getId(), audienceRepository);
                }
            }
        }
    }

    /** 执行标签任务 */
    @Async
    public void runTagTask(String taskId, String operator) {
        TagTask task = tagTaskRepository.findById(taskId);
        if (task == null) {
            return;
        }
        try {
            Tag tag = tagRepository.findById(task.getTagId());
            TagValue tagValue = tagValueRepository.findById(task.getTagValueId());
            TagRule rule = tagRuleRepository.findById(task.getRuleId());
            AudienceSelectionSql selectionSql = audienceSelectionGateway.compile(rule.getRuleJson(), operator);
            task.setQueryHash(selectionSql.getQueryHash());
            task.setCountSql(selectionSql.getCountSql());
            task.setMemberSql(selectionSql.getMemberSql());
            tagTaskRepository.update(task);
            rule.updateQueryHash(selectionSql.getQueryHash(), tagRuleRepository);

            Long count = growthSqlExecutor.executeCountSql(selectionSql.getCountSql(), operator);
            String insertSql = "INSERT INTO " + tableRef(entityTagTable)
                    + " (snapshot_id, entity_type, entity_id, tag_id, tag_code, tag_value_id, tag_value, created_at, updated_at, deleted_at) "
                    + "SELECT '" + task.getSnapshotId() + "', '" + escape(tag.getEntityType()) + "', `" + selectionSql.getEntityIdColumn()
                    + "`, " + tag.getId() + ", '" + escape(tag.getTagCode()) + "', " + tagValue.getId()
                    + ", '" + escape(tagValue.getValueCode()) + "', current_timestamp, current_timestamp, null FROM (" + selectionSql.getMemberSql() + ") growth_members";
            growthSqlExecutor.executeMetricSql(insertSql, operator);
            task.succeed(count, tagTaskRepository);
            tag.markReady(task.getId(), task.getSnapshotId(), count, tagRepository);
        } catch (Exception e) {
            log.error("标签任务执行失败, taskId={}", taskId, e);
            TagTask latestTask = tagTaskRepository.findById(taskId);
            if (latestTask != null) {
                latestTask.fail(e.getMessage(), tagTaskRepository);
                Tag tag = tagRepository.findById(latestTask.getTagId());
                if (tag != null) {
                    tag.markFailed(latestTask.getId(), tagRepository);
                }
            }
        }
    }

    /** 构建结果表引用 */
    private String tableRef(String tableName) {
        if (!StringUtils.hasText(resultSchema) || tableName.contains(".")) {
            return tableName;
        }
        return resultSchema + "." + tableName;
    }

    /** 转义字符串值 */
    private String escape(String value) {
        return value == null ? "" : value.replace("'", "''");
    }
}
