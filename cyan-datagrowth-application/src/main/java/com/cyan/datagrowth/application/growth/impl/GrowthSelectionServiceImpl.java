package com.cyan.datagrowth.application.growth.impl;

import com.alibaba.fastjson2.JSON;
import com.cyan.datagrowth.application.growth.GrowthSelectionService;
import com.cyan.datagrowth.application.growth.bo.SelectionEstimateBO;
import com.cyan.datagrowth.application.growth.cmd.SelectionEstimateCmd;
import com.cyan.datagrowth.domain.growth.gateway.AudienceSelectionGateway;
import com.cyan.datagrowth.domain.growth.value.AudienceSelectionEstimate;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * 增长圈选服务实现
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Service
@RequiredArgsConstructor
public class GrowthSelectionServiceImpl implements GrowthSelectionService {

    /** 指标圈选网关 */
    private final AudienceSelectionGateway audienceSelectionGateway;

    @Override
    public SelectionEstimateBO estimate(SelectionEstimateCmd cmd, String operator) {
        AudienceSelectionEstimate estimate = audienceSelectionGateway.estimate(JSON.toJSONString(cmd.getSelection()), operator);
        SelectionEstimateBO bo = new SelectionEstimateBO();
        bo.setQueryHash(estimate.getQueryHash());
        bo.setEstimatedCount(estimate.getEstimatedCount());
        bo.setCountSql(estimate.getCountSql());
        return bo;
    }
}
