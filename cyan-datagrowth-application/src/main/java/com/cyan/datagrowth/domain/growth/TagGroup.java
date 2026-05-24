package com.cyan.datagrowth.domain.growth;

import com.cyan.arch.common.api.BusinessException;
import com.cyan.datagrowth.domain.growth.repository.TagGroupRepository;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 标签组领域对象
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class TagGroup {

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
    /** 修改人 */
    private String updateBy;
    /** 创建时间 */
    private LocalDateTime createdAt;
    /** 更新时间 */
    private LocalDateTime updatedAt;

    /**
     * 保存标签组
     *
     * @param repository 标签组仓储
     * @return 标签组
     */
    public TagGroup save(TagGroupRepository repository) {
        if (groupCode == null || groupCode.isBlank()) {
            throw new BusinessException("标签组编码不能为空");
        }
        if (groupName == null || groupName.isBlank()) {
            throw new BusinessException("标签组名称不能为空");
        }
        status = status == null || status.isBlank() ? "ENABLE" : status;
        return repository.save(this);
    }
}
