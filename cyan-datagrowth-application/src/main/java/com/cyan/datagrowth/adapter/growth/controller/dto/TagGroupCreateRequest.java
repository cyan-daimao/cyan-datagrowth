package com.cyan.datagrowth.adapter.growth.controller.dto;

import lombok.Data;

/**
 * 创建标签组请求
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class TagGroupCreateRequest {
    /** 标签组编码 */
    private String groupCode;
    /** 标签组名称 */
    private String groupName;
    /** 标签组描述 */
    private String groupDesc;
}
