package com.cyan.datagrowth.enums;

/**
 * 标签状态
 *
 * @author cy.Y
 * @since 1.0.0
 */
public enum TagStatus {

    /**
     * 草稿
     */
    DRAFT("DRAFT", "草稿"),

    /**
     * 已就绪
     */
    READY("READY", "已就绪"),

    /**
     * 失败
     */
    FAILED("FAILED", "失败");

    /**
     * 编码
     */
    private final String code;

    /**
     * 描述
     */
    private final String desc;

    TagStatus(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    /**
     * 获取编码
     *
     * @return 编码
     */
    public String getCode() {
        return code;
    }

    /**
     * 获取描述
     *
     * @return 描述
     */
    public String getDesc() {
        return desc;
    }
}
