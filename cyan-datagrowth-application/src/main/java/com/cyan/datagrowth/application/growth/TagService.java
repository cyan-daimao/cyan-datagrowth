package com.cyan.datagrowth.application.growth;

import com.cyan.datagrowth.application.growth.bo.TagBO;
import com.cyan.datagrowth.application.growth.cmd.TagCreateCmd;

import java.util.List;

/**
 * 标签服务
 *
 * @author cy.Y
 * @since 1.0.0
 */
public interface TagService {
    /** 创建标签 */
    TagBO create(TagCreateCmd cmd, String operator);
    /** 查询标签列表 */
    List<TagBO> list(String keyword);
    /** 查询标签详情 */
    TagBO getById(String id);
    /** 运行标签任务 */
    TagBO run(String id, String operator);
}
