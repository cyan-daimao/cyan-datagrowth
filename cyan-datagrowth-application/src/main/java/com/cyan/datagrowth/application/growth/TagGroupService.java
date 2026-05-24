package com.cyan.datagrowth.application.growth;

import com.cyan.datagrowth.application.growth.bo.TagGroupBO;
import com.cyan.datagrowth.application.growth.cmd.TagGroupCreateCmd;

import java.util.List;

/**
 * 标签组服务
 *
 * @author cy.Y
 * @since 1.0.0
 */
public interface TagGroupService {

    /**
     * 创建标签组
     *
     * @param cmd 创建命令
     * @param operator 操作人
     * @return 标签组
     */
    TagGroupBO create(TagGroupCreateCmd cmd, String operator);

    /**
     * 查询标签组列表
     *
     * @param keyword 关键字
     * @return 标签组列表
     */
    List<TagGroupBO> list(String keyword);
}
