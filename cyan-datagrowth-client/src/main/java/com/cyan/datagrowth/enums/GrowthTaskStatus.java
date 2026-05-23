package com.cyan.datagrowth.enums;

/**
 * 增长任务状态
 *
 * @author cy.Y
 * @since 1.0.0
 */
public enum GrowthTaskStatus {

    /**
     * 等待执行
     */
    PENDING("PENDING", "等待执行"),

    /**
     * 执行中
     */
    RUNNING("RUNNING", "执行中"),

    /**
     * 执行成功
     */
    SUCCESS("SUCCESS", "执行成功"),

    /**
     * 执行失败
     */
    FAILED("FAILED", "执行失败");

    /**
     * 编码
     */
    private final String code;

    /**
     * 描述
     */
    private final String desc;

    GrowthTaskStatus(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    /**
     * 根据编码获取枚举
     *
     * @param code 编码
     * @return 任务状态
     */
    public static GrowthTaskStatus of(String code) {
        for (GrowthTaskStatus status : values()) {
            if (status.code.equals(code)) {
                return status;
            }
        }
        return null;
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
