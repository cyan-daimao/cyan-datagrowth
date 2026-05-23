package com.cyan.datagrowth.application.growth;

import com.cyan.datagrowth.application.growth.bo.AudienceBO;
import com.cyan.datagrowth.application.growth.cmd.AudienceCreateCmd;

import java.util.List;

/**
 * 人群包服务
 *
 * @author cy.Y
 * @since 1.0.0
 */
public interface AudienceService {
    /** 创建人群包 */
    AudienceBO create(AudienceCreateCmd cmd, String operator);
    /** 查询人群包列表 */
    List<AudienceBO> list(String keyword);
    /** 查询人群包详情 */
    AudienceBO getById(String id);
    /** 运行人群包任务 */
    AudienceBO run(String id, String operator);
}
