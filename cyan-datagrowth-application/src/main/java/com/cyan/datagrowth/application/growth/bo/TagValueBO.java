package com.cyan.datagrowth.application.growth.bo;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 标签值BO
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class TagValueBO {
    /** 主键ID */
    private String id;
    /** 标签ID */
    private String tagId;
    /** 标签值编码 */
    private String valueCode;
    /** 标签值名称 */
    private String valueName;
    /** 标签值描述 */
    private String valueDesc;
    /** 是否默认命中值 */
    private Boolean defaultValue;
    /** 创建时间 */
    private LocalDateTime createdAt;
    /** 更新时间 */
    private LocalDateTime updatedAt;
}
