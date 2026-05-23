package com.cyan.datagrowth.domain.growth.repository;

import com.cyan.datagrowth.domain.growth.TagRule;

/**
 * 标签规则仓储
 *
 * @author cy.Y
 * @since 1.0.0
 */
public interface TagRuleRepository {

    /** 保存规则 */
    TagRule save(TagRule rule);

    /** 更新规则 */
    TagRule update(TagRule rule);

    /** 根据ID查询规则 */
    TagRule findById(String id);

    /** 根据标签ID查询规则 */
    TagRule findByTagId(String tagId);
}
