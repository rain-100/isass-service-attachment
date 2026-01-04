package vip.isass.attachment.api.model.vo;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class FileVo {

    @JsonSerialize(using = ToStringSerializer.class)
    private Long folderId;

    private String attachmentId;

    private String downloadUrl;

    /**
     * file 的路径
     */
    private String path;

    private String name;

    private Long lastModified;

    private Boolean directoryFlag;

    private Boolean symbolicLinkFlag;

    private Boolean readableFlag;

    private Long length;

    private String ext;

    private Boolean hiddenFlag;

    private String extJson;

}
