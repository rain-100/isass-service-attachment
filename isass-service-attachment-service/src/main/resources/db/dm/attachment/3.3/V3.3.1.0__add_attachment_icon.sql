CREATE TABLE att_icon
(
    id               BIGINT        NOT NULL,
    icon_name        VARCHAR(64)   NOT NULL DEFAULT '',
    icon_url         VARCHAR(1024) NOT NULL DEFAULT '',
    icon_group_id    BIGINT        NULL DEFAULT NULL,
    order_num        INT           NOT NULL DEFAULT '1',
    remark           VARCHAR(512)  NOT NULL DEFAULT '',
    create_user_id   VARCHAR(64)   NOT NULL DEFAULT '',
    create_user_name VARCHAR(128)  NOT NULL DEFAULT '',
    create_time      TIMESTAMP     NULL DEFAULT NULL,
    modify_user_id   VARCHAR(64)   NOT NULL DEFAULT '',
    modify_user_name VARCHAR(128)  NOT NULL DEFAULT '',
    modify_time      TIMESTAMP     NULL DEFAULT NULL,
    PRIMARY KEY (id)
);
COMMENT ON TABLE att_icon IS '图标';
COMMENT ON COLUMN att_icon.id IS '主键';
COMMENT ON COLUMN att_icon.icon_name IS '图标名称';
COMMENT ON COLUMN att_icon.icon_url IS '图标url';
COMMENT ON COLUMN att_icon.order_num IS '排序';
COMMENT ON COLUMN att_icon.remark IS '备注';
COMMENT ON COLUMN att_icon.create_user_id IS '创建用户的 id';
COMMENT ON COLUMN att_icon.create_user_name IS '创建用户的用户名';
COMMENT ON COLUMN att_icon.create_time IS '创建时间';
COMMENT ON COLUMN att_icon.modify_user_id IS '修改用户的 id';
COMMENT ON COLUMN att_icon.modify_user_name IS '修改用户的用户名';
COMMENT ON COLUMN att_icon.modify_time IS '修改时间';

CREATE TABLE att_icon_group
(
    id               BIGINT       NOT NULL,
    icon_group_name  VARCHAR(64)  NOT NULL DEFAULT '',
    remark           VARCHAR(512) NOT NULL DEFAULT '',
    create_user_id   VARCHAR(64)  NOT NULL DEFAULT '',
    create_user_name VARCHAR(128) NOT NULL DEFAULT '',
    create_time      TIMESTAMP    NULL DEFAULT NULL,
    modify_user_id   VARCHAR(64)  NOT NULL DEFAULT '',
    modify_user_name VARCHAR(128) NOT NULL DEFAULT '',
    modify_time      TIMESTAMP    NULL DEFAULT NULL,
    PRIMARY KEY (id)
);
COMMENT ON TABLE att_icon_group IS '图标分组';
COMMENT ON COLUMN att_icon_group.id IS '主键';
COMMENT ON COLUMN att_icon_group.icon_group_name IS '图标分组名称';
COMMENT ON COLUMN att_icon_group.remark IS '备注';
COMMENT ON COLUMN att_icon_group.create_user_id IS '创建用户的 id';
COMMENT ON COLUMN att_icon_group.create_user_name IS '创建用户的用户名';
COMMENT ON COLUMN att_icon_group.create_time IS '创建时间';
COMMENT ON COLUMN att_icon_group.modify_user_id IS '修改用户的 id';
COMMENT ON COLUMN att_icon_group.modify_user_name IS '修改用户的用户名';
COMMENT ON COLUMN att_icon_group.modify_time IS '修改时间';