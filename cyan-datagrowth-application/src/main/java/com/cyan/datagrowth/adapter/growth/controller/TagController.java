package com.cyan.datagrowth.adapter.growth.controller;

import com.cyan.arch.common.api.Response;
import com.cyan.datagrowth.adapter.growth.controller.convert.GrowthAdapterConvert;
import com.cyan.datagrowth.adapter.growth.controller.dto.TagCreateRequest;
import com.cyan.datagrowth.adapter.growth.controller.dto.TagDTO;
import com.cyan.datagrowth.application.growth.TagService;
import com.cyan.datagrowth.application.growth.bo.TagBO;
import com.cyan.datagrowth.application.growth.cmd.TagCreateCmd;
import com.cyan.employee.login.filter.UserContextHolder;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 标签控制器
 *
 * @author cy.Y
 * @since 1.0.0
 */
@RestController
@RequestMapping("/api/v1/growth/tags")
@RequiredArgsConstructor
public class TagController {

    /** 标签应用服务 */
    private final TagService tagService;
    /** 增长适配层转换器 */
    private final GrowthAdapterConvert growthAdapterConvert;

    /**
     * 创建标签
     */
    @PostMapping
    public Response<TagDTO> create(@RequestBody TagCreateRequest request) {
        TagCreateCmd cmd = growthAdapterConvert.toTagCreateCmd(request);
        TagBO bo = tagService.create(cmd, currentPassport());
        return Response.success(growthAdapterConvert.toTagDTO(bo));
    }

    /**
     * 查询标签列表
     */
    @GetMapping
    public Response<List<TagDTO>> list(@RequestParam(name = "keyword", required = false) String keyword) {
        List<TagDTO> dtos = tagService.list(keyword).stream()
                .map(growthAdapterConvert::toTagDTO)
                .toList();
        return Response.success(dtos);
    }

    /**
     * 查询标签详情
     */
    @GetMapping("/{id}")
    public Response<TagDTO> getById(@PathVariable("id") String id) {
        return Response.success(growthAdapterConvert.toTagDTO(tagService.getById(id)));
    }

    /**
     * 运行标签任务
     */
    @PostMapping("/{id}/run")
    public Response<TagDTO> run(@PathVariable("id") String id) {
        return Response.success(growthAdapterConvert.toTagDTO(tagService.run(id, currentPassport())));
    }

    /**
     * 获取当前用户
     */
    private String currentPassport() {
        return UserContextHolder.getCurrentEmployee() == null ? "system" : UserContextHolder.getCurrentEmployee().getPassport();
    }
}
