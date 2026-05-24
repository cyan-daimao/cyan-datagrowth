package com.cyan.datagrowth.adapter.growth.controller;

import com.cyan.arch.common.api.Response;
import com.cyan.datagrowth.adapter.growth.controller.convert.GrowthAdapterConvert;
import com.cyan.datagrowth.adapter.growth.controller.dto.TagGroupCreateRequest;
import com.cyan.datagrowth.adapter.growth.controller.dto.TagGroupDTO;
import com.cyan.datagrowth.application.growth.TagGroupService;
import com.cyan.datagrowth.application.growth.bo.TagGroupBO;
import com.cyan.datagrowth.application.growth.cmd.TagGroupCreateCmd;
import com.cyan.employee.login.filter.UserContextHolder;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 标签组控制器
 *
 * @author cy.Y
 * @since 1.0.0
 */
@RestController
@RequestMapping("/api/v1/growth/tag-groups")
@RequiredArgsConstructor
public class TagGroupController {

    /** 标签组应用服务 */
    private final TagGroupService tagGroupService;
    /** 增长适配层转换器 */
    private final GrowthAdapterConvert growthAdapterConvert;

    /**
     * 创建标签组
     */
    @PostMapping
    public Response<TagGroupDTO> create(@RequestBody TagGroupCreateRequest request) {
        TagGroupCreateCmd cmd = growthAdapterConvert.toTagGroupCreateCmd(request);
        TagGroupBO bo = tagGroupService.create(cmd, currentPassport());
        return Response.success(growthAdapterConvert.toTagGroupDTO(bo));
    }

    /**
     * 查询标签组列表
     */
    @GetMapping
    public Response<List<TagGroupDTO>> list(@RequestParam(name = "keyword", required = false) String keyword) {
        List<TagGroupDTO> dtos = tagGroupService.list(keyword).stream()
                .map(growthAdapterConvert::toTagGroupDTO)
                .toList();
        return Response.success(dtos);
    }

    /**
     * 获取当前用户
     */
    private String currentPassport() {
        return UserContextHolder.getCurrentEmployee() == null ? "system" : UserContextHolder.getCurrentEmployee().getPassport();
    }
}
