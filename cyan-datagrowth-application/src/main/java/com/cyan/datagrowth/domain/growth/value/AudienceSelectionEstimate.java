package com.cyan.datagrowth.domain.growth.value;

import lombok.Data;

/**
 * 圈选预估值对象
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class AudienceSelectionEstimate {

    /** 查询特征哈希 */
    private String queryHash;
    /** 预估人数 */
    private Long estimatedCount;
    /** 预估SQL */
    private String countSql;
}
