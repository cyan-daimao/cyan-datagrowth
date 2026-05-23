package com.cyan.datagrowth.domain.growth.repository;

import com.cyan.datagrowth.domain.growth.Tag;

import java.util.List;

/**
 * 标签仓储
 *
 * @author cy.Y
 * @since 1.0.0
 */
public interface TagRepository {

    /** 保存标签 */
    Tag save(Tag tag);

    /** 更新标签 */
    Tag update(Tag tag);

    /** 根据ID查询标签 */
    Tag findById(String id);

    /** 根据编码查询标签 */
    Tag findByTagCode(String tagCode);

    /** 查询标签列表 */
    List<Tag> list(String keyword);
}
