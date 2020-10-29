CREATE TABLE `att_attachment` (
    `id`                    varchar(64) COLLATE utf8mb4_german2_ci  NOT NULL COMMENT '主键',
    `original_file_name`    varchar(255) COLLATE utf8mb4_german2_ci NOT NULL DEFAULT '' COMMENT '原始文件名',
    `ext_name`              varchar(32) COLLATE utf8mb4_german2_ci  NOT NULL DEFAULT '' COMMENT '扩展名',
    `file_name`             varchar(255) COLLATE utf8mb4_german2_ci NOT NULL DEFAULT '' COMMENT '文件名',
    `file_size`             int(11)                                 NOT NULL DEFAULT '0' COMMENT '文件大小',
    `md5`                   char(32) COLLATE utf8mb4_german2_ci     NOT NULL DEFAULT '' COMMENT 'md5值',
    `biz_type`              varchar(32) COLLATE utf8mb4_german2_ci  NOT NULL DEFAULT '' COMMENT '业务类型',
    `biz_id`                varchar(64) COLLATE utf8mb4_german2_ci  NOT NULL DEFAULT '' COMMENT '业务id',
    `remark`                varchar(128) COLLATE utf8mb4_german2_ci NOT NULL DEFAULT '' COMMENT '备注',
    `storage_relative_path` varchar(255) COLLATE utf8mb4_german2_ci NOT NULL DEFAULT '' COMMENT '存储相对路径',
    `storage_mode`          tinyint(8)                              NOT NULL DEFAULT '0' COMMENT '存储方式。0为未知',
    `url`                   varchar(512) COLLATE utf8mb4_german2_ci NOT NULL DEFAULT '' COMMENT '附件下载url',
    `app_name`              varchar(32) COLLATE utf8mb4_german2_ci  NOT NULL DEFAULT '' COMMENT '应用名(微服务名)',
    `module_name`           varchar(32) COLLATE utf8mb4_german2_ci  NOT NULL DEFAULT '' COMMENT '模块名',
    `tenant_id`             varchar(64) COLLATE utf8mb4_german2_ci  NOT NULL DEFAULT '' COMMENT '租户id',
    `version`               int(11)                                 NOT NULL DEFAULT '1' COMMENT '版本',
    `delete_flag`           tinyint(1)                              NOT NULL DEFAULT '0' COMMENT '删除标记',
    `create_user_id`        varchar(64) COLLATE utf8mb4_german2_ci  NOT NULL DEFAULT '' COMMENT '创建用户的 id',
    `create_user_name`      varchar(64) COLLATE utf8mb4_german2_ci  NOT NULL DEFAULT '' COMMENT '创建用户的用户名',
    `create_time`           timestamp                               NULL     DEFAULT NULL COMMENT '创建时间',
    `modify_user_id`        varchar(64) COLLATE utf8mb4_german2_ci  NOT NULL DEFAULT '' COMMENT '修改用户的 id',
    `modify_user_name`      varchar(64) COLLATE utf8mb4_german2_ci  NOT NULL DEFAULT '' COMMENT '修改用户的用户名',
    `modify_time`           timestamp                               NULL     DEFAULT NULL COMMENT '修改时间',
    PRIMARY KEY (`id`)
) ENGINE = InnoDB
  DEFAULT CHARSET = utf8mb4
  COLLATE = utf8mb4_german2_ci COMMENT = '附件';