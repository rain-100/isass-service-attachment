package vip.isass.attachment.controller;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.system.OsInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import vip.isass.attachment.api.model.vo.FileVo;
import vip.isass.core.web.Resp;

import javax.activation.MimetypesFileTypeMap;
import javax.servlet.http.HttpServletRequest;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@RestController
@Api(tags = "文件系统")
public class FileSystemController {

    private static final boolean isWindows = new OsInfo().isWindows();

    @ApiOperation("获取服务器文件列表")
    @GetMapping("/attachment-service/fileSystem")
    public Resp<List<FileVo>> getSystemFiles(@RequestParam(value = "path", required = false) String path) throws FileNotFoundException {
        File[] files = null;
        if (StrUtil.isBlank(path)) {
            files = isWindows ? File.listRoots() : new File("/").listFiles();
        } else {
            files = new File(path).listFiles();
        }

        if (files == null) {
            throw new FileNotFoundException(path);
        }
        List<FileVo> dirFileVos = new ArrayList<>(files.length);
        List<FileVo> fileFileVos = new ArrayList<>();
        for (File f : files) {
            FileVo fileVo = new FileVo()
                    .setName(f.getName())
                    .setPath(f.getAbsolutePath().replaceAll("\\\\", "/"))
                    .setDirectoryFlag(f.isDirectory())
                    .setExt(FileUtil.extName(f.getName()))
                    .setLastModified(f.lastModified());
            if (StrUtil.isBlank(fileVo.getName())) {
                fileVo.setName(fileVo.getPath());
            }
            if (fileVo.getDirectoryFlag()) {
                dirFileVos.add(fileVo);
            } else {
                fileFileVos.add(fileVo.setLength(f.length()));
            }
        }
        dirFileVos.addAll(fileFileVos);
        return Resp.bizSuccess(dirFileVos);
    }

    @ApiOperation("下载服务器文件")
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

        FileSystemResource fileSystemResource = new FileSystemResource(path);
        if (!fileSystemResource.exists()) {
            return ResponseEntity.notFound().build();
        }

        File file = fileSystemResource.getFile();
        if (file.isDirectory()) {
            return ResponseEntity.notFound().build();
        }
        String contentType = getContentType(file);
        return ResponseEntity.ok().contentType(MediaType.parseMediaType(contentType)).body(fileSystemResource);

    }

    private String getContentType(File file) {
        //利用nio提供的类判断文件ContentType
        String contentType = null;
        try {
            contentType = Files.probeContentType(file.toPath());
        } catch (IOException e) {
            log.error(e.getMessage());
        }
        //若失败则调用另一个方法进行判断
        if (contentType == null) {
            contentType = new MimetypesFileTypeMap().getContentType(file);
        }
        return contentType;
    }

}
