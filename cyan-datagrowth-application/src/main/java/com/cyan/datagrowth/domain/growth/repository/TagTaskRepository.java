package com.cyan.datagrowth.domain.growth.repository;

import com.cyan.datagrowth.domain.growth.TagTask;

/**
 * 标签任务仓储
 *
 * @author cy.Y
 * @since 1.0.0
 */
public interface TagTaskRepository {

    /** 保存任务 */
    TagTask save(TagTask task);

    /** 更新任务 */
    TagTask update(TagTask task);

    /** 根据ID查询任务 */
    TagTask findById(String id);

    /** 查询最近任务 */
    TagTask findLatestByTagId(String tagId);
}
