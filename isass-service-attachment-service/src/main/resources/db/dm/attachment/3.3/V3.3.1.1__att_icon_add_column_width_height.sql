ALTER TABLE att_icon ADD COLUMN width INT NOT NULL DEFAULT 0;
COMMENT ON COLUMN att_icon.width IS '宽度(px)';
ALTER TABLE att_icon ADD COLUMN height INT NOT NULL DEFAULT 0;
COMMENT ON COLUMN att_icon.height IS '高度(px)';