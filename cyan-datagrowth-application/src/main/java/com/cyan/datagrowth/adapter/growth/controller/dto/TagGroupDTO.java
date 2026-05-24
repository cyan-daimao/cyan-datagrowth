package com.cyan.datagrowth.adapter.growth.controller.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 标签组DTO
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class TagGroupDTO {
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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createdAt;
    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updatedAt;
}
