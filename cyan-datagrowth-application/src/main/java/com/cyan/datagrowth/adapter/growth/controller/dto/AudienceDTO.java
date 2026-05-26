package com.cyan.datagrowth.adapter.growth.controller.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 人群包DTO
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class AudienceDTO {
    /** 主键ID */
    private String id;
    /** 人群包名称 */
    private String audienceName;
    /** 人群包描述 */
    private String audienceDesc;
    /** 实体类型 */
    private String entityType;
    /** 实体ID维度编码 */
    private String entityIdDimCode;
    /** 实体ID物理字段名 */
    private String entityIdColumn;
    /** 状态 */
    private String status;
    /** 最近任务ID */
    private String latestTaskId;
    /** 最近快照ID */
    private String latestSnapshotId;
    /** 最近人数 */
    private Long latestCount;
    /** 创建人 */
    private String createBy;
    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime createdAt;
    /** 更新时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime updatedAt;
    /** 规则JSON */
    private String ruleJson;
    /** 最近任务 */
    private AudienceTaskDTO latestTask;
}
