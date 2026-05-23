package com.cyan.datagrowth.domain.growth.repository;

import com.cyan.datagrowth.domain.growth.AudienceRule;

/**
 * 人群包规则仓储
 *
 * @author cy.Y
 * @since 1.0.0
 */
public interface AudienceRuleRepository {

    /** 保存规则 */
    AudienceRule save(AudienceRule rule);

    /** 更新规则 */
    AudienceRule update(AudienceRule rule);

    /** 根据ID查询规则 */
    AudienceRule findById(String id);

    /** 根据人群包ID查询规则 */
    AudienceRule findByAudienceId(String audienceId);
}
