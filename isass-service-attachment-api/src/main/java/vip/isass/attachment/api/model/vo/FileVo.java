package vip.isass.attachment.api.model.vo;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.databind.ser.std.ToStringSerializer;
import io.swagger.annotations.ApiParam;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.Accessors;

import java.util.List;

@Getter
@Setter
@Accessors(chain = true)
public class FileVo {

    @JsonSerialize(using = ToStringSerializer.class)
    @ApiParam("id，对应folder表的Id")
    private Long id;

    @JsonSerialize(using = ToStringSerializer.class)
    @ApiParam("父id，对应folder表的parentId")
    private Long parentId;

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

    /**
     * 子文件列表，用于支持目录深度查询
     */
    private List<FileVo> children;

}
