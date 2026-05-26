package com.cyan.datagrowth.application.growth.impl;

import com.alibaba.fastjson2.JSON;
import com.cyan.arch.common.api.BusinessException;
import com.cyan.datagrowth.application.growth.TagService;
import com.cyan.datagrowth.application.growth.bo.TagBO;
import com.cyan.datagrowth.application.growth.bo.TagTaskBO;
import com.cyan.datagrowth.application.growth.cmd.TagCreateCmd;
import com.cyan.datagrowth.application.growth.convert.GrowthAppConvert;
import com.cyan.datagrowth.domain.growth.Tag;
import com.cyan.datagrowth.domain.growth.TagGroup;
import com.cyan.datagrowth.domain.growth.TagRule;
import com.cyan.datagrowth.domain.growth.TagTask;
import com.cyan.datagrowth.domain.growth.TagValue;
import com.cyan.datagrowth.domain.growth.repository.TagGroupRepository;
import com.cyan.datagrowth.domain.growth.repository.TagRepository;
import com.cyan.datagrowth.domain.growth.repository.TagRuleRepository;
import com.cyan.datagrowth.domain.growth.repository.TagTaskRepository;
import com.cyan.datagrowth.domain.growth.repository.TagValueRepository;
import com.cyan.datametric.client.audience.request.MetricAudienceSelectionCmd;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.UUID;

/**
 * 标签服务实现
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Service
@RequiredArgsConstructor
public class TagServiceImpl implements TagService {

    /** 标签仓储 */
    private final TagRepository tagRepository;
    /** 标签组仓储 */
    private final TagGroupRepository tagGroupRepository;
    /** 标签值仓储 */
    private final TagValueRepository tagValueRepository;
    /** 标签规则仓储 */
    private final TagRuleRepository tagRuleRepository;
    /** 标签任务仓储 */
    private final TagTaskRepository tagTaskRepository;
    /** 增长应用层转换器 */
    private final GrowthAppConvert growthAppConvert;
    /** 增长任务执行器 */
    private final GrowthTaskExecutor growthTaskExecutor;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public TagBO create(TagCreateCmd cmd, String operator) {
        if (tagRepository.findByTagCode(cmd.getTagCode()) != null) {
            throw new BusinessException("标签编码已存在");
        }
        TagGroup group = resolveGroup(cmd, operator);
        MetricAudienceSelectionCmd selection = normalizeTagSelection(cmd);
        Tag tag = growthAppConvert.toTag(cmd);
        tag.setGroupId(group.getId());
        tag.setCreateBy(operator);
        tag.setUpdateBy(operator);
        tag = tag.save(tagRepository);

        TagValue value = createValue(tag.getId(), cmd, operator);

        TagRule rule = new TagRule();
        rule.setTagId(tag.getId());
        rule.setTagValueId(value.getId());
        rule.setRuleJson(JSON.toJSONString(selection));
        rule.setCreateBy(operator);
        rule.setUpdateBy(operator);
        rule = rule.save(tagRuleRepository);

        TagTask task = createTask(tag.getId(), value.getId(), rule.getId(), operator);
        tag.markTaskSubmitted(task.getId(), tagRepository);
        growthTaskExecutor.runTagTask(task.getId(), operator);
        return getById(tag.getId());
    }

    @Override
    public List<TagBO> list(String keyword) {
        return tagRepository.list(keyword).stream()
                .map(this::assemble)
                .toList();
    }

    @Override
    public TagBO getById(String id) {
        Tag tag = tagRepository.findById(id);
        if (tag == null) {
            throw new BusinessException("标签不存在");
        }
        return assemble(tag);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public TagBO run(String id, String operator) {
        Tag tag = tagRepository.findById(id);
        if (tag == null) {
            throw new BusinessException("标签不存在");
        }
        TagRule rule = tagRuleRepository.findByTagId(id);
        if (rule == null) {
            throw new BusinessException("标签规则不存在");
        }
        TagTask task = createTask(tag.getId(), rule.getTagValueId(), rule.getId(), operator);
        tag.markTaskSubmitted(task.getId(), tagRepository);
        growthTaskExecutor.runTagTask(task.getId(), operator);
        return getById(id);
    }

    /** 解析或创建标签组 */
    private TagGroup resolveGroup(TagCreateCmd cmd, String operator) {
        if (cmd.getGroupId() != null && !cmd.getGroupId().isBlank()) {
            TagGroup group = tagGroupRepository.findById(cmd.getGroupId());
            if (group == null) {
                throw new BusinessException("标签组不存在");
            }
            return group;
        }
        if (cmd.getGroupCode() == null || cmd.getGroupCode().isBlank()) {
            throw new BusinessException("标签组编码不能为空");
        }
        TagGroup group = tagGroupRepository.findByGroupCode(cmd.getGroupCode());
        if (group != null) {
            return group;
        }
        group = new TagGroup();
        group.setGroupCode(cmd.getGroupCode());
        group.setGroupName(cmd.getGroupName());
        group.setGroupDesc(cmd.getGroupDesc());
        group.setCreateBy(operator);
        group.setUpdateBy(operator);
        return group.save(tagGroupRepository);
    }

    /** 创建标签值 */
    private TagValue createValue(String tagId, TagCreateCmd cmd, String operator) {
        TagValue value = new TagValue();
        value.setTagId(tagId);
        value.setValueCode(cmd.getValueCode() == null || cmd.getValueCode().isBlank() ? "hit" : cmd.getValueCode());
        value.setValueName(cmd.getValueName() == null || cmd.getValueName().isBlank() ? "命中" : cmd.getValueName());
        value.setValueDesc(cmd.getValueDesc());
        value.setDefaultValue(true);
        value.setCreateBy(operator);
        value.setUpdateBy(operator);
        return value.save(tagValueRepository);
    }

    /** 规范化标签圈选规则 */
    private MetricAudienceSelectionCmd normalizeTagSelection(TagCreateCmd cmd) {
        if (cmd.getSelection() == null) {
            throw new BusinessException("标签圈选规则不能为空");
        }
        if (!StringUtils.hasText(cmd.getEntityType())) {
            throw new BusinessException("实体类型不能为空");
        }
        if (!StringUtils.hasText(cmd.getEntityIdDimCode())) {
            throw new BusinessException("实体ID维度不能为空");
        }
        MetricAudienceSelectionCmd selection = cmd.getSelection();
        selection.setEntityType(cmd.getEntityType());
        selection.setEntityIdDimCode(cmd.getEntityIdDimCode());
        selection.setEntityIdColumn(cmd.getEntityIdColumn());
        return selection;
    }

    /** 创建任务 */
    private TagTask createTask(String tagId, String tagValueId, String ruleId, String operator) {
        TagTask task = new TagTask();
        task.setTagId(tagId);
        task.setTagValueId(tagValueId);
        task.setRuleId(ruleId);
        task.setSnapshotId(UUID.randomUUID().toString().replace("-", ""));
        task.setCreateBy(operator);
        task.setUpdateBy(operator);
        return task.save(tagTaskRepository);
    }

    /** 组装标签BO */
    private TagBO assemble(Tag tag) {
        TagBO bo = growthAppConvert.toTagBO(tag);
        TagGroup group = tagGroupRepository.findById(tag.getGroupId());
        if (group != null) {
            bo.setGroupCode(group.getGroupCode());
            bo.setGroupName(group.getGroupName());
        }
        List<TagValue> values = tagValueRepository.listByTagId(tag.getId());
        bo.setValues(values.stream().map(growthAppConvert::toTagValueBO).toList());
        values.stream().filter(value -> Boolean.TRUE.equals(value.getDefaultValue())).findFirst().or(() -> values.stream().findFirst()).ifPresent(value -> {
            bo.setValueCode(value.getValueCode());
            bo.setValueName(value.getValueName());
        });
        TagRule rule = tagRuleRepository.findByTagId(tag.getId());
        if (rule != null) {
            bo.setRuleJson(rule.getRuleJson());
        }
        TagTask latestTask = tagTaskRepository.findLatestByTagId(tag.getId());
        TagTaskBO taskBO = growthAppConvert.toTagTaskBO(latestTask);
        bo.setLatestTask(taskBO);
        return bo;
    }
}
