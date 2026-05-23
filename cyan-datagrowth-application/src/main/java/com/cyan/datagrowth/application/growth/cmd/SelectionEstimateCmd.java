package com.cyan.datagrowth.application.growth.cmd;

import com.cyan.datametric.client.audience.request.MetricAudienceSelectionCmd;
import lombok.Data;

/**
 * 圈选预估命令
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Data
public class SelectionEstimateCmd {
    /** 指标圈选DSL */
    private MetricAudienceSelectionCmd selection;
}
