package com.cyan.datagrowth.application.growth.cmd;

import lombok.Data;

/**
 * 创建标签组命令
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class TagGroupCreateCmd {
    /** 标签组编码 */
    private String groupCode;
    /** 标签组名称 */
    private String groupName;
    /** 标签组描述 */
    private String groupDesc;
}
