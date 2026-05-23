package com.cyan.datagrowth.domain.growth.gateway;

/**
 * 增长SQL执行器
 *
 * @author cy.Y
 * @since 1.0.0
 */
public interface GrowthSqlExecutor {

    /**
     * 执行指标SQL
     *
     * @param sql SQL语句
     * @param passport 执行人
     */
    void executeMetricSql(String sql, String passport);

    /**
     * 执行计数SQL
     *
     * @param sql SQL语句
     * @param passport 执行人
     * @return 计数结果
     */
    Long executeCountSql(String sql, String passport);
}
