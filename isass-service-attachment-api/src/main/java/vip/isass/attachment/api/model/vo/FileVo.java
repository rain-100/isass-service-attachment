package vip.isass.attachment.api.model.vo;

import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

@Getter
@Setter
@Accessors(chain = true)
public class FileVo {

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

}
