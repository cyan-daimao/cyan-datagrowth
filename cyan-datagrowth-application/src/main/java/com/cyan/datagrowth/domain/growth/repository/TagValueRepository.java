package com.cyan.datagrowth.domain.growth.repository;

import com.cyan.datagrowth.domain.growth.TagValue;

import java.util.List;

/**
 * 标签值仓储
 *
 * @author cy.Y
 * @since 1.0.0
 */
public interface TagValueRepository {

    /** 保存标签值 */
    TagValue save(TagValue value);

    /** 根据ID查询标签值 */
    TagValue findById(String id);

    /** 根据标签ID和编码查询标签值 */
    TagValue findByTagIdAndValueCode(String tagId, String valueCode);

    /** 查询标签值列表 */
    List<TagValue> listByTagId(String tagId);
}
