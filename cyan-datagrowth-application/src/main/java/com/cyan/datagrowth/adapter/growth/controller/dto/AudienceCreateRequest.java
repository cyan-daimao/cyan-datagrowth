package com.cyan.datagrowth.adapter.growth.controller.dto;

import com.cyan.datametric.client.audience.request.MetricAudienceSelectionCmd;
import lombok.Data;

/**
 * 创建人群包请求
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class AudienceCreateRequest {
    /** 人群包名称 */
    private String audienceName;
    /** 人群包描述 */
    private String audienceDesc;
    /** 指标圈选DSL */
    private MetricAudienceSelectionCmd selection;
}
