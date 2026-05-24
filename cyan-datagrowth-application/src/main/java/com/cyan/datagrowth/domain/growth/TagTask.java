package com.cyan.datagrowth.domain.growth;

import com.cyan.arch.common.api.BusinessException;
import com.cyan.datagrowth.domain.growth.repository.TagTaskRepository;
import com.cyan.datagrowth.enums.GrowthTaskStatus;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 标签任务领域对象
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class TagTask {

    /** 主键ID */
    private String id;
    /** 标签ID */
    private String tagId;
    /** 标签值ID */
    private String tagValueId;
    /** 规则ID */
    private String ruleId;
    /** 快照ID */
    private String snapshotId;
    /** 查询特征哈希 */
    private String queryHash;
    /** 任务状态 */
    private String status;
    /** 预估SQL */
    private String countSql;
    /** 成员SQL */
    private String memberSql;
    /** 结果人数 */
    private Long resultCount;
    /** 失败原因 */
    private String errorMessage;
    /** 开始时间 */
    private LocalDateTime startedAt;
    /** 完成时间 */
    private LocalDateTime finishedAt;
    /** 创建人 */
    private String createBy;
    /** 修改人 */
    private String updateBy;
    /** 创建时间 */
    private LocalDateTime createdAt;
    /** 更新时间 */
    private LocalDateTime updatedAt;

    /**
     * 保存任务
     *
     * @param repository 任务仓储
     * @return 任务
     */
    public TagTask save(TagTaskRepository repository) {
        if (tagId == null || tagId.isBlank()) {
            throw new BusinessException("标签ID不能为空");
        }
        if (tagValueId == null || tagValueId.isBlank()) {
            throw new BusinessException("标签值ID不能为空");
        }
        if (ruleId == null || ruleId.isBlank()) {
            throw new BusinessException("规则ID不能为空");
        }
        status = GrowthTaskStatus.RUNNING.getCode();
        startedAt = LocalDateTime.now();
        resultCount = 0L;
        return repository.save(this);
    }

    /**
     * 标记成功
     *
     * @param count 结果人数
     * @param repository 任务仓储
     */
    public void succeed(Long count, TagTaskRepository repository) {
        status = GrowthTaskStatus.SUCCESS.getCode();
        resultCount = count == null ? 0L : count;
        finishedAt = LocalDateTime.now();
        repository.update(this);
    }

    /**
     * 标记失败
     *
     * @param errorMessage 失败原因
     * @param repository 任务仓储
     */
    public void fail(String errorMessage, TagTaskRepository repository) {
        status = GrowthTaskStatus.FAILED.getCode();
        this.errorMessage = errorMessage;
        finishedAt = LocalDateTime.now();
        repository.update(this);
    }
}
