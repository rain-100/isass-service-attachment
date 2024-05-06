package vip.isass.attachment.controller;

import cn.hutool.core.util.StrUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import vip.isass.attachment.api.model.vo.FileVo;
import vip.isass.attachment.service.FileBrowseService;
import vip.isass.core.support.FileUtil;
import vip.isass.core.web.Resp;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * 文件浏览服务
 * 基于相对路径
 */
@Slf4j
@RestController
@Api(tags = "文件浏览")
public class FileBrowseController {

    @Resource
    private FileBrowseService fileBrowseService;

    @ApiOperation("获取文件列表")
    @GetMapping("/attachment-service/fileBrowse")
    public Resp<List<FileVo>> findSystemFiles(
            @RequestParam(value = "referenceFile", required = false) String referenceFile,
            @RequestParam(value = "path", required = false) String path) {
        return Resp.bizSuccess(fileBrowseService.findFiles(referenceFile, path));
    }

    @ApiOperation("预览服务器文件")
    @GetMapping("/attachment-service/fileBrowse/**")
    public ResponseEntity<FileSystemResource> previewFile(HttpServletRequest request) throws Exception {
        String path = request.getRequestURI();
        path = path.replace("/attachment-service/fileBrowse/", "");

        // 处理+号
        path = StrUtil.replace(path, "+", "RjiaR");

        // url解码
        path = URLDecoder.decode(path, StandardCharsets.UTF_8.name());

        // 处理+号
        path = StrUtil.replace(path, "RjiaR", "+");


        org.springframework.core.io.Resource resource = fileBrowseService.getFileResource(path);

        if (resource == null) {
            return ResponseEntity.notFound().build();
        }
        String contentType = FileUtil.getContentType(resource.getFile());
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_TYPE, contentType)
                .body((FileSystemResource) resource);
    }

}
