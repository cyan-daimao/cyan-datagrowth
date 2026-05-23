package com.cyan.datagrowth.application.growth.bo;

import lombok.Data;

/**
 * 圈选预估BO
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class SelectionEstimateBO {
    /** 查询特征哈希 */
    private String queryHash;
    /** 预估人数 */
    private Long estimatedCount;
    /** 预估SQL */
    private String countSql;
}
