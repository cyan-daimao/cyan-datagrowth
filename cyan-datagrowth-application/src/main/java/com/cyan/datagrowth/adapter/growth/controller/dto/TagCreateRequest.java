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
    /** 标签组ID */
    private String groupId;
    /** 标签组编码 */
    private String groupCode;
    /** 标签组名称 */
    private String groupName;
    /** 标签组描述 */
    private String groupDesc;
    /** 标签编码 */
    private String tagCode;
    /** 标签名称 */
    private String tagName;
    /** 标签描述 */
    private String tagDesc;
    /** 实体类型 */
    private String entityType;
    /** 实体ID维度编码 */
    private String entityIdDimCode;
    /** 实体ID物理字段名 */
    private String entityIdColumn;
    /** 标签值编码 */
    private String valueCode;
    /** 标签值名称 */
    private String valueName;
    /** 标签值描述 */
    private String valueDesc;
    /** 指标圈选DSL */
    private MetricAudienceSelectionCmd selection;
}
