CREATE TABLE att_icon
(
    id               bigint(20)    NOT NULL COMMENT '主键',
    icon_name        varchar(32)   NOT NULL DEFAULT '' COMMENT '图标名称',
    icon_url         varchar(1024) NOT NULL DEFAULT '' COMMENT '图标url',
    icon_group_id    bigint(20)    NULL     DEFAULT NULL COMMENT '图标分组id',
    order_num        int(11)       NOT NULL DEFAULT '1' COMMENT '排序',
    remark           varchar(256)  NOT NULL DEFAULT '' COMMENT '备注',
    create_user_id   varchar(64)   NOT NULL DEFAULT '' COMMENT '创建用户的 id',
    create_user_name varchar(64)   NOT NULL DEFAULT '' COMMENT '创建用户的用户名',
    create_time      timestamp     NULL     DEFAULT NULL COMMENT '创建时间',
    modify_user_id   varchar(64)   NOT NULL DEFAULT '' COMMENT '修改用户的 id',
    modify_user_name varchar(64)   NOT NULL DEFAULT '' COMMENT '修改用户的用户名',
    modify_time      timestamp     NULL     DEFAULT NULL COMMENT '修改时间',
    PRIMARY KEY (id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='图标';

CREATE TABLE att_icon_group
(
    id               bigint(20)   NOT NULL COMMENT '主键',
    icon_group_name  varchar(32)  NOT NULL DEFAULT '' COMMENT '图标分组名称',
    remark           varchar(256) NOT NULL DEFAULT '' COMMENT '备注',
    create_user_id   varchar(64)  NOT NULL DEFAULT '' COMMENT '创建用户的 id',
    create_user_name varchar(64)  NOT NULL DEFAULT '' COMMENT '创建用户的用户名',
    create_time      timestamp    NULL     DEFAULT NULL COMMENT '创建时间',
    modify_user_id   varchar(64)  NOT NULL DEFAULT '' COMMENT '修改用户的 id',
    modify_user_name varchar(64)  NOT NULL DEFAULT '' COMMENT '修改用户的用户名',
    modify_time      timestamp    NULL     DEFAULT NULL COMMENT '修改时间',
    PRIMARY KEY (id)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4 COMMENT ='图标分组';