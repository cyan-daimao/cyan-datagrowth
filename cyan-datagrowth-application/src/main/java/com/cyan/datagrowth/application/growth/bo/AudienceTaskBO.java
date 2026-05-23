package com.cyan.datagrowth.application.growth.bo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 人群包任务BO
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class AudienceTaskBO {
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
    private LocalDateTime startedAt;
    /** 完成时间 */
    private LocalDateTime finishedAt;
}
