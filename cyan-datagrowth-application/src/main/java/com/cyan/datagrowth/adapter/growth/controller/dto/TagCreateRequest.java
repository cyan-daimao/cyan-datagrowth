package com.cyan.datagrowth.adapter.growth.controller.dto;

import com.cyan.datametric.client.audience.request.MetricAudienceSelectionCmd;
import lombok.Data;

/**
 * 创建标签请求
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class TagCreateRequest {
    /** 标签编码 */
    private String tagCode;
    /** 标签名称 */
    private String tagName;
    /** 标签描述 */
    private String tagDesc;
    /** 命中标签值 */
    private String tagValue;
    /** 指标圈选DSL */
    private MetricAudienceSelectionCmd selection;
}
