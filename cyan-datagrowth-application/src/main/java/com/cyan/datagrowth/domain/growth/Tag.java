package com.cyan.datagrowth.domain.growth;

import com.cyan.arch.common.api.BusinessException;
import com.cyan.datagrowth.domain.growth.repository.TagRepository;
import com.cyan.datagrowth.enums.TagStatus;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 标签领域对象
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class Tag {

    /** 主键ID */
    private String id;
    /** 标签组ID */
    private String groupId;
    /** 标签编码 */
    private String tagCode;
    /** 标签名称 */
    private String tagName;
    /** 标签描述 */
    private String tagDesc;
    /** 实体类型 */
    private String entityType;
    /** 实体ID维度编码 */
    private String entityIdDimCode;
    /** 实体ID物理字段名 */
    private String entityIdColumn;
    /** 状态 */
    private String status;
    /** 最近任务ID */
    private String latestTaskId;
    /** 最近快照ID */
    private String latestSnapshotId;
    /** 最近命中人数 */
    private Long latestCount;
    /** 创建人 */
    private String createBy;
    /** 修改人 */
    private String updateBy;
    /** 创建时间 */
    private LocalDateTime createdAt;
    /** 更新时间 */
    private LocalDateTime updatedAt;

    /**
     * 保存标签
     *
     * @param repository 标签仓储
     * @return 标签
     */
    public Tag save(TagRepository repository) {
        if (tagCode == null || tagCode.isBlank()) {
            throw new BusinessException("标签编码不能为空");
        }
        if (groupId == null || groupId.isBlank()) {
            throw new BusinessException("标签组ID不能为空");
        }
        if (tagName == null || tagName.isBlank()) {
            throw new BusinessException("标签名称不能为空");
        }
        if (entityType == null || entityType.isBlank()) {
            throw new BusinessException("实体类型不能为空");
        }
        if (entityIdDimCode == null || entityIdDimCode.isBlank()) {
            throw new BusinessException("实体ID维度不能为空");
        }
        status = TagStatus.DRAFT.getCode();
        latestCount = latestCount == null ? 0L : latestCount;
        return repository.save(this);
    }

    /**
     * 标记任务已提交
     *
     * @param taskId 任务ID
     * @param repository 标签仓储
     */
    public void markTaskSubmitted(String taskId, TagRepository repository) {
        latestTaskId = taskId;
        update(repository);
    }

    /**
     * 标记计算成功
     *
     * @param taskId 任务ID
     * @param snapshotId 快照ID
     * @param count 命中人数
     * @param repository 标签仓储
     */
    public void markReady(String taskId, String snapshotId, Long count, TagRepository repository) {
        status = TagStatus.READY.getCode();
        latestTaskId = taskId;
        latestSnapshotId = snapshotId;
        latestCount = count == null ? 0L : count;
        update(repository);
    }

    /**
     * 标记计算失败
     *
     * @param taskId 任务ID
     * @param repository 标签仓储
     */
    public void markFailed(String taskId, TagRepository repository) {
        status = TagStatus.FAILED.getCode();
        latestTaskId = taskId;
        update(repository);
    }

    /**
     * 更新标签
     *
     * @param repository 标签仓储
     * @return 标签
     */
    public Tag update(TagRepository repository) {
        if (id == null || id.isBlank()) {
            throw new BusinessException("标签ID不能为空");
        }
        return repository.update(this);
    }
}
