package com.cyan.datagrowth.adapter.growth.controller;

import com.cyan.arch.common.api.Response;
import com.cyan.datagrowth.adapter.growth.controller.convert.GrowthAdapterConvert;
import com.cyan.datagrowth.adapter.growth.controller.dto.AudienceCreateRequest;
import com.cyan.datagrowth.adapter.growth.controller.dto.AudienceDTO;
import com.cyan.datagrowth.application.growth.AudienceService;
import com.cyan.datagrowth.application.growth.bo.AudienceBO;
import com.cyan.datagrowth.application.growth.cmd.AudienceCreateCmd;
import com.cyan.employee.login.filter.UserContextHolder;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 人群包控制器
 *
 * @author cy.Y
 * @since 1.0.0
 */
@RestController
@RequestMapping("/api/v1/growth/audiences")
@RequiredArgsConstructor
public class AudienceController {

    /** 人群包应用服务 */
    private final AudienceService audienceService;
    /** 增长适配层转换器 */
    private final GrowthAdapterConvert growthAdapterConvert;

    /**
     * 创建人群包
     */
    @PostMapping
    public Response<AudienceDTO> create(@RequestBody AudienceCreateRequest request) {
        AudienceCreateCmd cmd = growthAdapterConvert.toAudienceCreateCmd(request);
        AudienceBO bo = audienceService.create(cmd, currentPassport());
        return Response.success(growthAdapterConvert.toAudienceDTO(bo));
    }

    /**
     * 查询人群包列表
     */
    @GetMapping
    public Response<List<AudienceDTO>> list(@RequestParam(name = "keyword", required = false) String keyword) {
        List<AudienceDTO> dtos = audienceService.list(keyword).stream()
                .map(growthAdapterConvert::toAudienceDTO)
                .toList();
        return Response.success(dtos);
    }

    /**
     * 查询人群包详情
     */
    @GetMapping("/{id}")
    public Response<AudienceDTO> getById(@PathVariable("id") String id) {
        return Response.success(growthAdapterConvert.toAudienceDTO(audienceService.getById(id)));
    }

    /**
     * 运行人群包任务
     */
    @PostMapping("/{id}/run")
    public Response<AudienceDTO> run(@PathVariable("id") String id) {
        return Response.success(growthAdapterConvert.toAudienceDTO(audienceService.run(id, currentPassport())));
    }

    /**
     * 获取当前用户
     */
    private String currentPassport() {
        return UserContextHolder.getCurrentEmployee() == null ? "system" : UserContextHolder.getCurrentEmployee().getPassport();
    }
}
