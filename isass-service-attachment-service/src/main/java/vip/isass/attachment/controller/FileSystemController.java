package vip.isass.attachment.controller;

import cn.hutool.core.util.StrUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import vip.isass.attachment.api.model.entity.Attachment;
import vip.isass.attachment.api.model.req.MoveFileReq;
import vip.isass.attachment.api.model.vo.FileVo;
import vip.isass.attachment.service.FileSystemService;
import vip.isass.core.support.FileUtil;
import vip.isass.core.web.Resp;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.springframework.http.MediaType.MULTIPART_FORM_DATA_VALUE;

/**
 * 文件系统服务
 * 基于绝对路径
 */
@Slf4j
@RestController
@Api(tags = "文件系统")
public class FileSystemController {

    @Resource
    private FileSystemService fileSystemService;

    @ApiOperation("文件上传")
    @PostMapping(value = "/attachment-service/fileSystem/upload/", consumes = MULTIPART_FORM_DATA_VALUE)
    public Resp<?> uploadFile(@RequestParam("dir") String dir,
                              @RequestParam(value = "fileName", required = false) String fileName,
                              @ModelAttribute MultipartFile multipartFile) {
        fileSystemService.upload(dir, fileName, multipartFile);
        return Resp.bizSuccess();
    }

    @ApiOperation("获取服务器文件列表")
    @GetMapping("/attachment-service/fileSystem")
    public Resp<List<FileVo>> findSystemFiles(@RequestParam(value = "path", required = false) String path) throws IOException {
        return Resp.bizSuccess(fileSystemService.findSystemFiles(path));
    }

    @ApiOperation(value = "下载服务器文件", notes = "因可以访问服务器所有文件，存在安全风险，请尽量别用，使用\"文件浏览\"-\"下载文件\"代替")
    @GetMapping("/attachment-service/fileSystem/**")
    public ResponseEntity<FileSystemResource> getFileResource(HttpServletRequest request) throws Exception {
        String path = request.getRequestURI();
        path = path.replace("/attachment-service/fileSystem", "");

        // 处理+号
        path = StrUtil.replace(path, "+", "RjiaR");

        // url解码
        path = URLDecoder.decode(path, StandardCharsets.UTF_8.name());

        // 处理+号
        path = StrUtil.replace(path, "RjiaR", "+");

        File file = new File(path);
        if (!file.exists() || file.isDirectory()) {
            return ResponseEntity.notFound().build();
        }
        String contentType = FileUtil.getContentType(file);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, contentType)
                .body(new FileSystemResource(file));
    }

    @ApiOperation(value = "文件(夹)复制", notes = "调试使用,直接传服务器文件路径")
    @PostMapping("/attachment-service/fileSystem/copy")
    public Resp<?> copy(@RequestParam(value = "from") String from,
                        @RequestParam(value = "to") String to,
                        @RequestParam(value = "ignoreHidden", required = false) boolean ignoreHidden) throws FileNotFoundException {
        fileSystemService.copy(from, to, ignoreHidden);
        return Resp.bizSuccess();
    }

    @ApiOperation(value = "文件(夹)移动(重命名)")
    @PostMapping(value = "/attachment-service/fileSystem/move")
    public Resp<Attachment> moveFile(@RequestBody MoveFileReq req) {
        fileSystemService.moveFile(req);
        return Resp.bizSuccess();
    }
}
