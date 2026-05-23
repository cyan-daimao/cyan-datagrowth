package com.cyan.datagrowth.application.growth.cmd;

import com.cyan.datametric.client.audience.request.MetricAudienceSelectionCmd;
import lombok.Data;

/**
 * 创建人群包命令
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class AudienceCreateCmd {
    /** 人群包名称 */
    private String audienceName;
    /** 人群包描述 */
    private String audienceDesc;
    /** 指标圈选DSL */
    private MetricAudienceSelectionCmd selection;
}
