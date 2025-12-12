package vip.isass.attachment.controller;

import cn.hutool.core.util.StrUtil;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import vip.isass.attachment.MqConfiguration;
import vip.isass.attachment.api.model.entity.V2Attachment;
import vip.isass.attachment.api.model.vo.FileVo;
import vip.isass.attachment.service.FileManagerService;
import vip.isass.framework.common.service.Resp;
import vip.isass.framework.common.util.LocalDateTimeUtil;
import vip.isass.framework.mq.core.MqUtil;
import vip.isass.framework.mq.core.message.MqMessage;
import vip.isass.framework.springboot.starter.SpringContextUtil;

import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;

/**
 * 文件浏览服务
 * 基于相对路径
 */
@Slf4j
@RestController
public class FileBrowseController {

    @Resource
    private FileManagerService fileManagerService;

    /**
     * 文件列表
     *
     * @param path 目标文件夹
     * @return
     */
    @GetMapping("/attachment-service/fileBrowse")
    public Resp<List<FileVo>> listFiles(@RequestParam(value = "path", required = false) String path) {
        return Resp.bizSuccess(fileManagerService.listFiles(path));
    }

    /**
     * 下载文件
     *
     * @param request
     * @return
     * @throws Exception
     */
    @GetMapping("/attachment-service/fileBrowse/**")
    public ResponseEntity<org.springframework.core.io.Resource> previewFile(HttpServletRequest request) throws Exception {
        String path = request.getRequestURI();
        path = path.replace("/attachment-service/fileBrowse/", "");

        // 处理+号
        path = StrUtil.replace(path, "+", "RjiaR");

        // url解码
        path = URLDecoder.decode(path, StandardCharsets.UTF_8);

        // 处理+号
        path = StrUtil.replace(path, "RjiaR", "+");

        return fileManagerService.getFileResource(path);
    }

    @GetMapping("/attachment-service/sendEvent")
    public Resp<?> sendEvent() {
        MqConfiguration bean = SpringContextUtil.getBean(MqConfiguration.class);
        MqUtil.send(MqMessage.builder()
                .topic("test.topic")
                .key("test-key")
                .payload(V2Attachment.builder().id("23423").appName("sdg").fileSize(555L).createTime(LocalDateTimeUtil.now()).build())
                .build());


        MqUtil.send(MqMessage.builder()
                .mqSource("redisstream-test")
                .topic("test.topic")
                .tag("ttt")
                .key("test-key")
                .payload("hello world!")
                .build());

        MqUtil.send(MqMessage.builder()
                .mqSource("redisstream-test")
                .topic("test.topic")
                .tag("ttt")
                .key("test-key")
                .payload(235)
                .build());

        Byte[] bytes = new Byte[]{1, 2, 3};
        MqUtil.send(MqMessage.builder()
                .mqSource("redisstream-test")
                .topic("test.topic")
                .tag("ttt")
                .key("test-key")
                .payload(bytes)
                .build());
        return Resp.bizSuccess();
    }

}
