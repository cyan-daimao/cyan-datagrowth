package com.cyan.datagrowth.domain.growth.repository;

import com.cyan.datagrowth.domain.growth.TagGroup;

import java.util.List;

/**
 * 标签组仓储
 *
 * @author cy.Y
 * @since 1.0.0
 */
public interface TagGroupRepository {

    /** 保存标签组 */
    TagGroup save(TagGroup group);

    /** 根据ID查询标签组 */
    TagGroup findById(String id);

    /** 根据编码查询标签组 */
    TagGroup findByGroupCode(String groupCode);

    /** 查询标签组列表 */
    List<TagGroup> list(String keyword);
}
