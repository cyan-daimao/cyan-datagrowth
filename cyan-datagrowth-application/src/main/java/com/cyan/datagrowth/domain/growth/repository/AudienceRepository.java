package com.cyan.datagrowth.domain.growth.repository;

import com.cyan.datagrowth.domain.growth.Audience;

import java.util.List;

/**
 * 人群包仓储
 *
 * @author cy.Y
 * @since 1.0.0
 */
public interface AudienceRepository {

    /** 保存人群包 */
    Audience save(Audience audience);

    /** 更新人群包 */
    Audience update(Audience audience);

    /** 根据ID查询人群包 */
    Audience findById(String id);

    /** 查询人群包列表 */
    List<Audience> list(String keyword);
}
