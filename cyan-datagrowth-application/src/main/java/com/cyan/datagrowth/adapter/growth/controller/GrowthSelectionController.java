package com.cyan.datagrowth.adapter.growth.controller;

import com.cyan.arch.common.api.Response;
import com.cyan.datagrowth.adapter.growth.controller.convert.GrowthAdapterConvert;
import com.cyan.datagrowth.adapter.growth.controller.dto.SelectionEstimateDTO;
import com.cyan.datagrowth.adapter.growth.controller.dto.SelectionEstimateRequest;
import com.cyan.datagrowth.application.growth.GrowthSelectionService;
import com.cyan.datagrowth.application.growth.bo.SelectionEstimateBO;
import com.cyan.datagrowth.application.growth.cmd.SelectionEstimateCmd;
import com.cyan.employee.login.filter.UserContextHolder;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 增长圈选控制器
 *
 * @author cy.Y
 * @since 1.0.0
 */
@RestController
@RequestMapping("/api/v1/growth/selection")
@RequiredArgsConstructor
public class GrowthSelectionController {

    /** 增长圈选应用服务 */
    private final GrowthSelectionService growthSelectionService;
    /** 增长适配层转换器 */
    private final GrowthAdapterConvert growthAdapterConvert;

    /**
     * 预估圈选人数
     */
    @PostMapping("/estimate")
    public Response<SelectionEstimateDTO> estimate(@RequestBody SelectionEstimateRequest request) {
        SelectionEstimateCmd cmd = growthAdapterConvert.toSelectionEstimateCmd(request);
        SelectionEstimateBO bo = growthSelectionService.estimate(cmd, currentPassport());
        return Response.success(growthAdapterConvert.toSelectionEstimateDTO(bo));
    }

    /**
     * 获取当前用户
     */
    private String currentPassport() {
        return UserContextHolder.getCurrentEmployee() == null ? "system" : UserContextHolder.getCurrentEmployee().getPassport();
    }
}
