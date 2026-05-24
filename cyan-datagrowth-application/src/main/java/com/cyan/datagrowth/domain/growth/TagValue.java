package com.cyan.datagrowth.domain.growth;

import com.cyan.arch.common.api.BusinessException;
import com.cyan.datagrowth.domain.growth.repository.TagValueRepository;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 标签值领域对象
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class TagValue {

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
    /** 创建人 */
    private String createBy;
    /** 修改人 */
    private String updateBy;
    /** 创建时间 */
    private LocalDateTime createdAt;
    /** 更新时间 */
    private LocalDateTime updatedAt;

    /**
     * 保存标签值
     *
     * @param repository 标签值仓储
     * @return 标签值
     */
    public TagValue save(TagValueRepository repository) {
        if (tagId == null || tagId.isBlank()) {
            throw new BusinessException("标签ID不能为空");
        }
        if (valueCode == null || valueCode.isBlank()) {
            throw new BusinessException("标签值编码不能为空");
        }
        if (valueName == null || valueName.isBlank()) {
            throw new BusinessException("标签值名称不能为空");
        }
        defaultValue = defaultValue == null ? Boolean.TRUE : defaultValue;
        return repository.save(this);
    }
}
