package com.cyan.datagrowth.application.growth.bo;

import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 标签BO
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class TagBO {
    /** 主键ID */
    private String id;
    /** 标签组ID */
    private String groupId;
    /** 标签组编码 */
    private String groupCode;
    /** 标签组名称 */
    private String groupName;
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
    /** 默认标签值编码 */
    private String valueCode;
    /** 默认标签值名称 */
    private String valueName;
    /** 状态 */
    private String status;
    /** 最近任务ID */
    private String latestTaskId;
    /** 最近快照ID */
    private String latestSnapshotId;
    /** 最近命中人数 */
    private Long latestCount;
    /** 创建人 */
    private String createBy;
    /** 创建时间 */
    private LocalDateTime createdAt;
    /** 更新时间 */
    private LocalDateTime updatedAt;
    /** 规则JSON */
    private String ruleJson;
    /** 标签值列表 */
    private List<TagValueBO> values;
    /** 最近任务 */
    private TagTaskBO latestTask;
}
