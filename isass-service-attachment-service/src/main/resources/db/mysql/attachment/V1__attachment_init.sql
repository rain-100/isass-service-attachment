CREATE TABLE `ATT_ATTACHMENT` (
                                  `ID`                    VARCHAR(64) COLLATE UTF8MB4_GERMAN2_CI  NOT NULL COMMENT '主键',
                                  `ORIGINAL_FILE_NAME`    VARCHAR(255) COLLATE UTF8MB4_GERMAN2_CI NOT NULL DEFAULT '' COMMENT '原始文件名',
                                  `EXT_NAME`              VARCHAR(32) COLLATE UTF8MB4_GERMAN2_CI  NOT NULL DEFAULT '' COMMENT '扩展名',
                                  `FILE_NAME`             VARCHAR(255) COLLATE UTF8MB4_GERMAN2_CI NOT NULL DEFAULT '' COMMENT '文件名',
                                  `FILE_SIZE`             INT(11)                                 NOT NULL DEFAULT '0' COMMENT '文件大小',
                                  `MD5`                   CHAR(32) COLLATE UTF8MB4_GERMAN2_CI     NOT NULL DEFAULT '' COMMENT 'MD5值',
                                  `BIZ_TYPE`              VARCHAR(32) COLLATE UTF8MB4_GERMAN2_CI  NOT NULL DEFAULT '' COMMENT '业务类型',
                                  `BIZ_ID`                VARCHAR(64) COLLATE UTF8MB4_GERMAN2_CI  NOT NULL DEFAULT '' COMMENT '业务ID',
                                  `REMARK`                VARCHAR(128) COLLATE UTF8MB4_GERMAN2_CI NOT NULL DEFAULT '' COMMENT '备注',
                                  `STORAGE_RELATIVE_PATH` VARCHAR(255) COLLATE UTF8MB4_GERMAN2_CI NOT NULL DEFAULT '' COMMENT '存储相对路径',
                                  `STORAGE_MODE`          TINYINT(8)                              NOT NULL DEFAULT '0' COMMENT '存储方式。0为未知',
                                  `URL`                   VARCHAR(512) COLLATE UTF8MB4_GERMAN2_CI NOT NULL DEFAULT '' COMMENT '附件下载URL',
                                  `APP_NAME`              VARCHAR(32) COLLATE UTF8MB4_GERMAN2_CI  NOT NULL DEFAULT '' COMMENT '应用名(微服务名)',
                                  `MODULE_NAME`           VARCHAR(32) COLLATE UTF8MB4_GERMAN2_CI  NOT NULL DEFAULT '' COMMENT '模块名',
                                  `TENANT_ID`             VARCHAR(64) COLLATE UTF8MB4_GERMAN2_CI  NOT NULL DEFAULT '' COMMENT '租户ID',
                                  `VERSION`               INT(11)                                 NOT NULL DEFAULT '1' COMMENT '版本',
                                  `DELETE_FLAG`           TINYINT(1)                              NOT NULL DEFAULT '0' COMMENT '删除标记',
                                  `CREATE_USER_ID`        VARCHAR(64) COLLATE UTF8MB4_GERMAN2_CI  NOT NULL DEFAULT '' COMMENT '创建用户的 ID',
                                  `CREATE_USER_NAME`      VARCHAR(64) COLLATE UTF8MB4_GERMAN2_CI  NOT NULL DEFAULT '' COMMENT '创建用户的用户名',
                                  `CREATE_TIME`           TIMESTAMP                               NULL     DEFAULT NULL COMMENT '创建时间',
                                  `MODIFY_USER_ID`        VARCHAR(64) COLLATE UTF8MB4_GERMAN2_CI  NOT NULL DEFAULT '' COMMENT '修改用户的 ID',
                                  `MODIFY_USER_NAME`      VARCHAR(64) COLLATE UTF8MB4_GERMAN2_CI  NOT NULL DEFAULT '' COMMENT '修改用户的用户名',
                                  `MODIFY_TIME`           TIMESTAMP                               NULL     DEFAULT NULL COMMENT '修改时间',
                                  PRIMARY KEY (`ID`)
) ENGINE = INNODB
  DEFAULT CHARSET = UTF8MB4
  COLLATE = UTF8MB4_GERMAN2_CI COMMENT = '附件';

CREATE TABLE ATT_ICON
(
    ID               BIGINT(20)    NOT NULL COMMENT '主键',
    ICON_NAME        VARCHAR(32)   NOT NULL DEFAULT '' COMMENT '图标名称',
    ICON_URL         VARCHAR(1024) NOT NULL DEFAULT '' COMMENT '图标URL',
    ICON_GROUP_ID    BIGINT(20)    NULL     DEFAULT NULL COMMENT '图标分组ID',
    ORDER_NUM        INT(11)       NOT NULL DEFAULT '1' COMMENT '排序',
    REMARK           VARCHAR(256)  NOT NULL DEFAULT '' COMMENT '备注',
    CREATE_USER_ID   VARCHAR(64)   NOT NULL DEFAULT '' COMMENT '创建用户的 ID',
    CREATE_USER_NAME VARCHAR(64)   NOT NULL DEFAULT '' COMMENT '创建用户的用户名',
    CREATE_TIME      TIMESTAMP     NULL     DEFAULT NULL COMMENT '创建时间',
    MODIFY_USER_ID   VARCHAR(64)   NOT NULL DEFAULT '' COMMENT '修改用户的 ID',
    MODIFY_USER_NAME VARCHAR(64)   NOT NULL DEFAULT '' COMMENT '修改用户的用户名',
    MODIFY_TIME      TIMESTAMP     NULL     DEFAULT NULL COMMENT '修改时间',
    PRIMARY KEY (ID)
) ENGINE = INNODB
  DEFAULT CHARSET = UTF8MB4 COMMENT ='图标';

CREATE TABLE ATT_ICON_GROUP
(
    ID               BIGINT(20)   NOT NULL COMMENT '主键',
    ICON_GROUP_NAME  VARCHAR(32)  NOT NULL DEFAULT '' COMMENT '图标分组名称',
    REMARK           VARCHAR(256) NOT NULL DEFAULT '' COMMENT '备注',
    CREATE_USER_ID   VARCHAR(64)  NOT NULL DEFAULT '' COMMENT '创建用户的 ID',
    CREATE_USER_NAME VARCHAR(64)  NOT NULL DEFAULT '' COMMENT '创建用户的用户名',
    CREATE_TIME      TIMESTAMP    NULL     DEFAULT NULL COMMENT '创建时间',
    MODIFY_USER_ID   VARCHAR(64)  NOT NULL DEFAULT '' COMMENT '修改用户的 ID',
    MODIFY_USER_NAME VARCHAR(64)  NOT NULL DEFAULT '' COMMENT '修改用户的用户名',
    MODIFY_TIME      TIMESTAMP    NULL     DEFAULT NULL COMMENT '修改时间',
    PRIMARY KEY (ID)
) ENGINE = INNODB
  DEFAULT CHARSET = UTF8MB4 COMMENT ='图标分组';

ALTER TABLE ATT_ICON ADD WIDTH INT NOT NULL DEFAULT 0 COMMENT '宽度(PX)';
ALTER TABLE ATT_ICON ADD HEIGHT INT NOT NULL DEFAULT 0 COMMENT '高度(PX)';