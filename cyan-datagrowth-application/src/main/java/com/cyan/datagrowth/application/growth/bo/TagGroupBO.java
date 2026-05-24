package com.cyan.datagrowth.application.growth.bo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 标签组BO
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class TagGroupBO {
    /** 主键ID */
    private String id;
    /** 标签组编码 */
    private String groupCode;
    /** 标签组名称 */
    private String groupName;
    /** 标签组描述 */
    private String groupDesc;
    /** 状态 */
    private String status;
    /** 创建人 */
    private String createBy;
    /** 创建时间 */
    private LocalDateTime createdAt;
    /** 更新时间 */
    private LocalDateTime updatedAt;
}
