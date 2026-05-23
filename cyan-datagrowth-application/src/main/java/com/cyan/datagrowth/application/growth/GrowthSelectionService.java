package com.cyan.datagrowth.application.growth;

import com.cyan.datagrowth.application.growth.bo.SelectionEstimateBO;
import com.cyan.datagrowth.application.growth.cmd.SelectionEstimateCmd;

/**
 * 增长圈选服务
 *
 * @author cy.Y
 * @since 1.0.0
 */
public interface GrowthSelectionService {
    /** 预估圈选人数 */
    SelectionEstimateBO estimate(SelectionEstimateCmd cmd, String operator);
}
