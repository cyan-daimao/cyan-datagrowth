CREATE TABLE IF NOT EXISTS growth_audience (
    id BIGINT PRIMARY KEY COMMENT '主键',
    audience_name VARCHAR(128) NOT NULL COMMENT '人群包名称',
    audience_desc VARCHAR(512) COMMENT '人群包描述',
    entity_type VARCHAR(32) NOT NULL DEFAULT 'USER' COMMENT '实体类型',
    status VARCHAR(32) NOT NULL DEFAULT 'DRAFT' COMMENT '状态',
    latest_task_id BIGINT COMMENT '最近任务ID',
    latest_snapshot_id VARCHAR(64) COMMENT '最近快照ID',
    latest_count BIGINT DEFAULT 0 COMMENT '最近人数',
    create_by VARCHAR(64) COMMENT '创建人',
    update_by VARCHAR(64) COMMENT '修改人',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted_at DATETIME DEFAULT NULL COMMENT '逻辑删除时间',
    INDEX idx_audience_name (audience_name),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='人群包表';

CREATE TABLE IF NOT EXISTS growth_audience_rule (
    id BIGINT PRIMARY KEY COMMENT '主键',
    audience_id BIGINT NOT NULL COMMENT '人群包ID',
    rule_json TEXT NOT NULL COMMENT '规则DSL快照',
    query_hash VARCHAR(64) COMMENT '查询特征哈希',
    create_by VARCHAR(64) COMMENT '创建人',
    update_by VARCHAR(64) COMMENT '修改人',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted_at DATETIME DEFAULT NULL COMMENT '逻辑删除时间',
    UNIQUE KEY uk_audience_id (audience_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='人群包规则表';

CREATE TABLE IF NOT EXISTS growth_audience_task (
    id BIGINT PRIMARY KEY COMMENT '主键',
    audience_id BIGINT NOT NULL COMMENT '人群包ID',
    rule_id BIGINT NOT NULL COMMENT '规则ID',
    snapshot_id VARCHAR(64) COMMENT '快照ID',
    query_hash VARCHAR(64) COMMENT '查询特征哈希',
    status VARCHAR(32) NOT NULL COMMENT '任务状态',
    count_sql TEXT COMMENT '预估SQL',
    member_sql TEXT COMMENT '成员SQL',
    result_count BIGINT DEFAULT 0 COMMENT '结果人数',
    error_message TEXT COMMENT '失败原因',
    started_at DATETIME COMMENT '开始时间',
    finished_at DATETIME COMMENT '完成时间',
    create_by VARCHAR(64) COMMENT '创建人',
    update_by VARCHAR(64) COMMENT '修改人',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted_at DATETIME DEFAULT NULL COMMENT '逻辑删除时间',
    INDEX idx_audience_id (audience_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='人群包计算任务表';

CREATE TABLE IF NOT EXISTS growth_tag_group (
    id BIGINT PRIMARY KEY COMMENT '主键',
    group_code VARCHAR(64) NOT NULL COMMENT '标签组编码',
    group_name VARCHAR(128) NOT NULL COMMENT '标签组名称',
    group_desc VARCHAR(512) COMMENT '标签组描述',
    status VARCHAR(32) NOT NULL DEFAULT 'ENABLE' COMMENT '状态',
    create_by VARCHAR(64) COMMENT '创建人',
    update_by VARCHAR(64) COMMENT '修改人',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted_at DATETIME DEFAULT NULL COMMENT '逻辑删除时间',
    UNIQUE KEY uk_group_code (group_code),
    INDEX idx_group_name (group_name)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='标签组表';

CREATE TABLE IF NOT EXISTS growth_tag (
    id BIGINT PRIMARY KEY COMMENT '主键',
    group_id BIGINT NOT NULL COMMENT '标签组ID',
    tag_code VARCHAR(64) NOT NULL COMMENT '标签编码',
    tag_name VARCHAR(128) NOT NULL COMMENT '标签名称',
    tag_desc VARCHAR(512) COMMENT '标签描述',
    entity_type VARCHAR(32) NOT NULL DEFAULT 'USER' COMMENT '实体类型',
    entity_id_dim_code VARCHAR(64) NOT NULL COMMENT '实体ID维度编码',
    entity_id_column VARCHAR(64) COMMENT '实体ID物理字段',
    status VARCHAR(32) NOT NULL DEFAULT 'DRAFT' COMMENT '状态',
    latest_task_id BIGINT COMMENT '最近任务ID',
    latest_snapshot_id VARCHAR(64) COMMENT '最近快照ID',
    latest_count BIGINT DEFAULT 0 COMMENT '最近命中人数',
    create_by VARCHAR(64) COMMENT '创建人',
    update_by VARCHAR(64) COMMENT '修改人',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted_at DATETIME DEFAULT NULL COMMENT '逻辑删除时间',
    UNIQUE KEY uk_tag_code (tag_code),
    INDEX idx_group_id (group_id),
    INDEX idx_tag_name (tag_name),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='标签表';

CREATE TABLE IF NOT EXISTS growth_tag_value (
    id BIGINT PRIMARY KEY COMMENT '主键',
    tag_id BIGINT NOT NULL COMMENT '标签ID',
    value_code VARCHAR(64) NOT NULL COMMENT '标签值编码',
    value_name VARCHAR(128) NOT NULL COMMENT '标签值名称',
    value_desc VARCHAR(512) COMMENT '标签值描述',
    default_value TINYINT(1) NOT NULL DEFAULT 0 COMMENT '是否默认命中值',
    create_by VARCHAR(64) COMMENT '创建人',
    update_by VARCHAR(64) COMMENT '修改人',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted_at DATETIME DEFAULT NULL COMMENT '逻辑删除时间',
    UNIQUE KEY uk_tag_value_code (tag_id, value_code),
    INDEX idx_tag_id (tag_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='标签值表';

CREATE TABLE IF NOT EXISTS growth_tag_rule (
    id BIGINT PRIMARY KEY COMMENT '主键',
    tag_id BIGINT NOT NULL COMMENT '标签ID',
    tag_value_id BIGINT NOT NULL COMMENT '标签值ID',
    rule_json TEXT NOT NULL COMMENT '规则DSL快照',
    query_hash VARCHAR(64) COMMENT '查询特征哈希',
    create_by VARCHAR(64) COMMENT '创建人',
    update_by VARCHAR(64) COMMENT '修改人',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted_at DATETIME DEFAULT NULL COMMENT '逻辑删除时间',
    UNIQUE KEY uk_tag_value_id (tag_value_id),
    INDEX idx_tag_id (tag_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='标签规则表';

CREATE TABLE IF NOT EXISTS growth_tag_task (
    id BIGINT PRIMARY KEY COMMENT '主键',
    tag_id BIGINT NOT NULL COMMENT '标签ID',
    tag_value_id BIGINT NOT NULL COMMENT '标签值ID',
    rule_id BIGINT NOT NULL COMMENT '规则ID',
    snapshot_id VARCHAR(64) COMMENT '快照ID',
    query_hash VARCHAR(64) COMMENT '查询特征哈希',
    status VARCHAR(32) NOT NULL COMMENT '任务状态',
    count_sql TEXT COMMENT '预估SQL',
    member_sql TEXT COMMENT '成员SQL',
    result_count BIGINT DEFAULT 0 COMMENT '结果人数',
    error_message TEXT COMMENT '失败原因',
    started_at DATETIME COMMENT '开始时间',
    finished_at DATETIME COMMENT '完成时间',
    create_by VARCHAR(64) COMMENT '创建人',
    update_by VARCHAR(64) COMMENT '修改人',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted_at DATETIME DEFAULT NULL COMMENT '逻辑删除时间',
    INDEX idx_tag_id (tag_id),
    INDEX idx_tag_value_id (tag_value_id),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='标签计算任务表';

CREATE TABLE IF NOT EXISTS growth_audience_member_snapshot (
    snapshot_id VARCHAR(64) NOT NULL COMMENT '快照ID',
    audience_id BIGINT NOT NULL COMMENT '人群包ID',
    user_id VARCHAR(128) NOT NULL COMMENT '用户ID',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted_at DATETIME DEFAULT NULL COMMENT '逻辑删除时间',
    PRIMARY KEY (snapshot_id, user_id),
    INDEX idx_audience_id (audience_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='人群包成员快照表';

CREATE TABLE IF NOT EXISTS growth_entity_tag_snapshot (
    snapshot_id VARCHAR(64) NOT NULL COMMENT '快照ID',
    entity_type VARCHAR(32) NOT NULL COMMENT '实体类型',
    entity_id VARCHAR(128) NOT NULL COMMENT '实体ID',
    tag_id BIGINT NOT NULL COMMENT '标签ID',
    tag_code VARCHAR(64) NOT NULL COMMENT '标签编码',
    tag_value_id BIGINT NOT NULL COMMENT '标签值ID',
    tag_value VARCHAR(128) NOT NULL COMMENT '标签值',
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted_at DATETIME DEFAULT NULL COMMENT '逻辑删除时间',
    PRIMARY KEY (snapshot_id, entity_type, entity_id, tag_code, tag_value_id),
    INDEX idx_entity (entity_type, entity_id),
    INDEX idx_tag_id (tag_id),
    INDEX idx_tag_value_id (tag_value_id),
    INDEX idx_tag_code (tag_code)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='实体标签快照表';
