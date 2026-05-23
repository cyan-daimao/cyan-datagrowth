package com.cyan.datagrowth.domain.growth.gateway;

import com.cyan.datagrowth.domain.growth.value.AudienceSelectionEstimate;
import com.cyan.datagrowth.domain.growth.value.AudienceSelectionSql;

/**
 * 指标圈选网关
 *
 * @author cy.Y
 * @since 1.0.0
 */
public interface AudienceSelectionGateway {

    /**
     * 编译圈选SQL
     *
     * @param ruleJson 圈选规则JSON
     * @param operator 操作人
     * @return 圈选SQL
     */
    AudienceSelectionSql compile(String ruleJson, String operator);

    /**
     * 预估圈选人数
     *
     * @param ruleJson 圈选规则JSON
     * @param operator 操作人
     * @return 预估结果
     */
    AudienceSelectionEstimate estimate(String ruleJson, String operator);
}
