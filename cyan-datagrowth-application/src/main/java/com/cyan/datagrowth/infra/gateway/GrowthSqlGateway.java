package com.cyan.datagrowth.infra.gateway;

import com.cyan.arch.common.api.BusinessException;
import com.cyan.arch.common.api.Response;
import com.cyan.datagrowth.domain.growth.gateway.GrowthSqlExecutor;
import com.cyan.datagateway.client.SqlGatewayClient;
import com.cyan.datagateway.client.cmd.SqlExecuteCmd;
import com.cyan.datagateway.client.dto.SqlExecuteResultDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Map;

/**
 * 增长SQL网关
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Component
@RequiredArgsConstructor
public class GrowthSqlGateway implements GrowthSqlExecutor {

    /** 数据网关客户端 */
    private final SqlGatewayClient sqlGatewayClient;

    /**
     * 执行指标SQL
     *
     * @param sql SQL语句
     * @param passport 执行人
     */
    @Override
    public void executeMetricSql(String sql, String passport) {
        execute(sql, passport);
    }

    /**
     * 执行计数SQL
     *
     * @param sql SQL语句
     * @param passport 执行人
     * @return 计数结果
     */
    @Override
    public Long executeCountSql(String sql, String passport) {
        SqlExecuteResultDTO result = execute(sql, passport);
        if (result.getData() == null || result.getData().isEmpty()) {
            return 0L;
        }
        Map<String, Object> row = result.getData().get(0);
        Object total = row.get("total");
        if (total instanceof Number number) {
            return number.longValue();
        }
        return total == null ? 0L : Long.parseLong(String.valueOf(total));
    }

    /**
     * 执行SQL并校验响应
     *
     * @param sql SQL语句
     * @param passport 执行人
     * @return 执行结果
     */
    private SqlExecuteResultDTO execute(String sql, String passport) {
        SqlExecuteCmd cmd = new SqlExecuteCmd().setSql(sql).setPassport(passport);
        Response<SqlExecuteResultDTO> response = sqlGatewayClient.executeMetricSql(cmd);
        if (response == null || response.getData() == null) {
            throw new BusinessException(response != null ? response.getMessage() : "SQL执行失败");
        }
        SqlExecuteResultDTO result = response.getData();
        if ("FAILED".equalsIgnoreCase(result.getStatus())) {
            throw new BusinessException(result.getErrorMessage() != null ? result.getErrorMessage() : "SQL执行失败");
        }
        return result;
    }
}
