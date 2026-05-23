package com.cyan.datagrowth.domain.growth;

import com.cyan.arch.common.api.BusinessException;
import com.cyan.datagrowth.domain.growth.repository.AudienceRepository;
import com.cyan.datagrowth.enums.AudienceStatus;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 人群包领域对象
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class Audience {

    /** 主键ID */
    private String id;
    /** 人群包名称 */
    private String audienceName;
    /** 人群包描述 */
    private String audienceDesc;
    /** 实体类型 */
    private String entityType;
    /** 状态 */
    private String status;
    /** 最近任务ID */
    private String latestTaskId;
    /** 最近快照ID */
    private String latestSnapshotId;
    /** 最近人数 */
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
     * 保存人群包
     *
     * @param repository 人群包仓储
     * @return 人群包
     */
    public Audience save(AudienceRepository repository) {
        if (audienceName == null || audienceName.isBlank()) {
            throw new BusinessException("人群包名称不能为空");
        }
        entityType = entityType == null || entityType.isBlank() ? "USER" : entityType;
        status = AudienceStatus.DRAFT.getCode();
        latestCount = latestCount == null ? 0L : latestCount;
        return repository.save(this);
    }

    /**
     * 标记任务已提交
     *
     * @param taskId 任务ID
     * @param repository 人群包仓储
     */
    public void markTaskSubmitted(String taskId, AudienceRepository repository) {
        latestTaskId = taskId;
        update(repository);
    }

    /**
     * 标记计算成功
     *
     * @param taskId 任务ID
     * @param snapshotId 快照ID
     * @param count 人数
     * @param repository 人群包仓储
     */
    public void markReady(String taskId, String snapshotId, Long count, AudienceRepository repository) {
        status = AudienceStatus.READY.getCode();
        latestTaskId = taskId;
        latestSnapshotId = snapshotId;
        latestCount = count == null ? 0L : count;
        update(repository);
    }

    /**
     * 标记计算失败
     *
     * @param taskId 任务ID
     * @param repository 人群包仓储
     */
    public void markFailed(String taskId, AudienceRepository repository) {
        status = AudienceStatus.FAILED.getCode();
        latestTaskId = taskId;
        update(repository);
    }

    /**
     * 更新人群包
     *
     * @param repository 人群包仓储
     * @return 人群包
     */
    public Audience update(AudienceRepository repository) {
        if (id == null || id.isBlank()) {
            throw new BusinessException("人群包ID不能为空");
        }
        return repository.update(this);
    }
}
