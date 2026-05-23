package com.cyan.datagrowth.adapter.growth.controller.dto;

import com.cyan.datametric.client.audience.request.MetricAudienceSelectionCmd;
import lombok.Data;

/**
 * 圈选预估请求
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class SelectionEstimateRequest {
    /** 指标圈选DSL */
    private MetricAudienceSelectionCmd selection;
}
