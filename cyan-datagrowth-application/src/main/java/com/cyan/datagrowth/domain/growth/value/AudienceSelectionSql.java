package com.cyan.datagrowth.domain.growth.value;

import lombok.Data;

/**
 * 圈选SQL值对象
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class AudienceSelectionSql {

    /** 查询特征哈希 */
    private String queryHash;
    /** 预估SQL */
    private String countSql;
    /** 成员SQL */
    private String memberSql;
    /** 实体ID列名 */
    private String entityIdColumn;
}
