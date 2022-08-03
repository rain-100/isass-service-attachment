CREATE TABLE att_attachment
(
    id                    VARCHAR(64)  NOT NULL,
    original_file_name    VARCHAR(255) NOT NULL DEFAULT '',
    ext_name              VARCHAR(32)  NOT NULL DEFAULT '',
    file_name             VARCHAR(255) NOT NULL DEFAULT '',
    file_size             INT          NOT NULL DEFAULT '0',
    md5                   CHAR(32)     NOT NULL DEFAULT '',
    biz_type              VARCHAR(32)  NOT NULL DEFAULT '',
    biz_id                VARCHAR(64)  NOT NULL DEFAULT '',
    remark                VARCHAR(128) NOT NULL DEFAULT '',
    storage_relative_path VARCHAR(255) NOT NULL DEFAULT '',
    storage_mode          INT          NOT NULL DEFAULT '0',
    url                   VARCHAR(512) NOT NULL DEFAULT '',
    app_name              VARCHAR(32)  NOT NULL DEFAULT '',
    module_name           VARCHAR(32)  NOT NULL DEFAULT '',
    tenant_id             VARCHAR(64)  NOT NULL DEFAULT '',
    version               INT          NOT NULL DEFAULT '1',
    delete_flag           TINYINT      NOT NULL DEFAULT '0',
    create_user_id        VARCHAR(64)  NOT NULL DEFAULT '',
    create_user_name      VARCHAR(64)  NOT NULL DEFAULT '',
    create_time           TIMESTAMP    NULL DEFAULT NULL,
    modify_user_id        VARCHAR(64)  NOT NULL DEFAULT '',
    modify_user_name      VARCHAR(64)  NOT NULL DEFAULT '',
    modify_time           TIMESTAMP    NULL DEFAULT NULL,
    PRIMARY KEY (id)
);
COMMENT ON TABLE att_attachment IS '附件';
COMMENT ON COLUMN att_attachment.id IS '主键';
COMMENT ON COLUMN att_attachment.original_file_name IS '原始文件名';
COMMENT ON COLUMN att_attachment.ext_name IS '扩展名';
COMMENT ON COLUMN att_attachment.file_name IS '文件名';
COMMENT ON COLUMN att_attachment.file_size IS '文件大小';
COMMENT ON COLUMN att_attachment.md5 IS 'md5值';
COMMENT ON COLUMN att_attachment.biz_type IS '业务类型';
COMMENT ON COLUMN att_attachment.biz_id IS '业务id';
COMMENT ON COLUMN att_attachment.remark IS '备注';
COMMENT ON COLUMN att_attachment.storage_relative_path IS '存储相对路径';
COMMENT ON COLUMN att_attachment.storage_mode IS '存储方式。0为未知';
COMMENT ON COLUMN att_attachment.url IS '附件下载url';
COMMENT ON COLUMN att_attachment.app_name IS '应用名(微服务名)';
COMMENT ON COLUMN att_attachment.module_name IS '模块名';
COMMENT ON COLUMN att_attachment.tenant_id IS '租户id';
COMMENT ON COLUMN att_attachment.version IS '版本';
COMMENT ON COLUMN att_attachment.delete_flag IS '删除标记';
COMMENT ON COLUMN att_attachment.create_user_id IS '创建用户的 id';
COMMENT ON COLUMN att_attachment.create_user_name IS '创建用户的用户名';
COMMENT ON COLUMN att_attachment.create_time IS '创建时间';
COMMENT ON COLUMN att_attachment.modify_user_id IS '修改用户的 id';
COMMENT ON COLUMN att_attachment.modify_user_name IS '修改用户的用户名';
COMMENT ON COLUMN att_attachment.modify_time IS '修改时间';