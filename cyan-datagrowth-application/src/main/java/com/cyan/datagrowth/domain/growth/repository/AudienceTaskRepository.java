package com.cyan.datagrowth.domain.growth.repository;

import com.cyan.datagrowth.domain.growth.AudienceTask;

/**
 * 人群包任务仓储
 *
 * @author cy.Y
 * @since 1.0.0
 */
public interface AudienceTaskRepository {

    /** 保存任务 */
    AudienceTask save(AudienceTask task);

    /** 更新任务 */
    AudienceTask update(AudienceTask task);

    /** 根据ID查询任务 */
    AudienceTask findById(String id);

    /** 查询最近任务 */
    AudienceTask findLatestByAudienceId(String audienceId);
}
