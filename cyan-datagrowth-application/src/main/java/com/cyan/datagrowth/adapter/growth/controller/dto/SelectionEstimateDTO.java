package com.cyan.datagrowth.adapter.growth.controller.dto;

import lombok.Data;

/**
 * 圈选预估DTO
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class SelectionEstimateDTO {
    /** 查询特征哈希 */
    private String queryHash;
    /** 预估人数 */
    private Long estimatedCount;
    /** 预估SQL */
    private String countSql;
}
