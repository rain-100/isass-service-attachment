package vip.isass.attachment.api.feign;

import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableFeignClients(basePackages = "vip.isass.attachment.api.feign")
public class AttachmentFeignAutoConfiguration {
}
