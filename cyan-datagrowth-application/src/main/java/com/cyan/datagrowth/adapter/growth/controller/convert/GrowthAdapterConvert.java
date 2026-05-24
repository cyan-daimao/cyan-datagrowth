package com.cyan.datagrowth.adapter.growth.controller.convert;

import com.cyan.arch.base.mapstruct.MapstructConvert;
import com.cyan.datagrowth.adapter.growth.controller.dto.*;
import com.cyan.datagrowth.application.growth.bo.*;
import com.cyan.datagrowth.application.growth.cmd.*;
import org.mapstruct.Mapper;

/**
 * 增长适配层转换器
 *
 * @author cy.Y
 * @since 1.0.0
 */
@Mapper(componentModel = "spring", uses = MapstructConvert.class)
public interface GrowthAdapterConvert {
    /** 转换预估命令 */
    SelectionEstimateCmd toSelectionEstimateCmd(SelectionEstimateRequest request);
    /** 转换预估DTO */
    SelectionEstimateDTO toSelectionEstimateDTO(SelectionEstimateBO bo);
    /** 转换创建人群包命令 */
    AudienceCreateCmd toAudienceCreateCmd(AudienceCreateRequest request);
    /** 转换人群包DTO */
    AudienceDTO toAudienceDTO(AudienceBO bo);
    /** 转换人群包任务DTO */
    AudienceTaskDTO toAudienceTaskDTO(AudienceTaskBO bo);
    /** 转换创建标签命令 */
    TagCreateCmd toTagCreateCmd(TagCreateRequest request);
    /** 转换标签DTO */
    TagDTO toTagDTO(TagBO bo);
    /** 转换标签任务DTO */
    TagTaskDTO toTagTaskDTO(TagTaskBO bo);
    /** 转换创建标签组命令 */
    TagGroupCreateCmd toTagGroupCreateCmd(TagGroupCreateRequest request);
    /** 转换标签组DTO */
    TagGroupDTO toTagGroupDTO(TagGroupBO bo);
    /** 转换标签值DTO */
    TagValueDTO toTagValueDTO(TagValueBO bo);
}
