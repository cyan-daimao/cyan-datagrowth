package com.cyan.datagrowth.adapter.growth.controller.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 人群包任务DTO
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class AudienceTaskDTO {
    /** 主键ID */
    private String id;
    /** 快照ID */
    private String snapshotId;
    /** 状态 */
    private String status;
    /** 结果人数 */
    private Long resultCount;
    /** 失败原因 */
    private String errorMessage;
    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime startedAt;
    /** 完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private LocalDateTime finishedAt;
}
