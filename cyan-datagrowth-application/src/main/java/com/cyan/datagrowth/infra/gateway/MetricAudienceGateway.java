package com.cyan.datagrowth.infra.gateway;

import com.alibaba.fastjson2.JSON;
import com.cyan.arch.common.api.BusinessException;
import com.cyan.arch.common.api.Response;
import com.cyan.datagrowth.domain.growth.gateway.AudienceSelectionGateway;
import com.cyan.datagrowth.domain.growth.value.AudienceSelectionEstimate;
import com.cyan.datagrowth.domain.growth.value.AudienceSelectionSql;
import com.cyan.datametric.client.audience.MetricAudienceSelectionClient;
import com.cyan.datametric.client.audience.dto.MetricAudienceEstimateDTO;
import com.cyan.datametric.client.audience.dto.MetricAudienceSelectionSqlDTO;
import com.cyan.datametric.client.audience.request.MetricAudienceSelectionCmd;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

/**
 * 指标人群圈选网关
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Component
@RequiredArgsConstructor
public class MetricAudienceGateway implements AudienceSelectionGateway {

    /** 指标人群圈选客户端 */
    private final MetricAudienceSelectionClient metricAudienceSelectionClient;

    /**
     * 编译圈选SQL
     *
     * @param ruleJson 圈选规则JSON
     * @param operator 操作人
     * @return 圈选SQL
     */
    @Override
    public AudienceSelectionSql compile(String ruleJson, String operator) {
        MetricAudienceSelectionCmd cmd = JSON.parseObject(ruleJson, MetricAudienceSelectionCmd.class);
        Response<MetricAudienceSelectionSqlDTO> response = metricAudienceSelectionClient.compile(cmd);
        if (response == null || response.getData() == null) {
            throw new BusinessException(response != null ? response.getMessage() : "圈选SQL编译失败");
        }
        MetricAudienceSelectionSqlDTO dto = response.getData();
        AudienceSelectionSql sql = new AudienceSelectionSql();
        sql.setQueryHash(dto.getQueryHash());
        sql.setCountSql(dto.getCountSql());
        sql.setMemberSql(dto.getMemberSql());
        sql.setEntityIdColumn(dto.getEntityIdColumn());
        return sql;
    }

    /**
     * 预估圈选人数
     *
     * @param ruleJson 圈选规则JSON
     * @param operator 操作人
     * @return 预估结果
     */
    @Override
    public AudienceSelectionEstimate estimate(String ruleJson, String operator) {
        MetricAudienceSelectionCmd cmd = JSON.parseObject(ruleJson, MetricAudienceSelectionCmd.class);
        Response<MetricAudienceEstimateDTO> response = metricAudienceSelectionClient.estimate(cmd);
        if (response == null || response.getData() == null) {
            throw new BusinessException(response != null ? response.getMessage() : "圈选人数预估失败");
        }
        MetricAudienceEstimateDTO dto = response.getData();
        AudienceSelectionEstimate estimate = new AudienceSelectionEstimate();
        estimate.setQueryHash(dto.getQueryHash());
        estimate.setEstimatedCount(dto.getEstimatedCount());
        estimate.setCountSql(dto.getCountSql());
        return estimate;
    }
}
