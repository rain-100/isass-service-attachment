package vip.isass.attachment;

import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.redisson.api.RedissonClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.SmartLifecycle;
import org.springframework.context.annotation.Configuration;
import vip.isass.framework.mq.core.MqAutoConfiguration;
import vip.isass.framework.mq.core.consumer.IMqMessageHandler;
import vip.isass.framework.mq.redisstream.RedisStreamMqFactory;

import java.util.List;

/**
 * MQ生命周期管理器
 * 使用SmartLifecycle确保在Spring容器关闭时正确清理MQ资源
 * 通过@DependsOn确保redissonClient在MqLifecycleManager之后初始化，
 * 从而在销毁时MqLifecycleManager先被销毁，保证redissonClient可用
 */
@Slf4j
@Configuration
public class MqLifecycleManager implements SmartLifecycle {

    @Resource
    private MqPropertiesFactory propertiesFactory;

    @Resource
    private MqConfiguration mqConfiguration;

    @Resource
    private RedissonClient redissonClient;

    @Autowired(required = false)
    private List<IMqMessageHandler> mdaMessageHandlers;

    private volatile boolean running = false;

    private MqAutoConfiguration mqAutoConfiguration;

    @Override
    public void start() {
        log.info("mq 生命周期管理 开始启动");
        try {
            // 初始化Redis Stream MQ工厂
            RedisStreamMqFactory.setRedissonClient(redissonClient);

            // 设置MQ属性
            propertiesFactory.setup(mqConfiguration.getMq());

            // 创建并初始化MqAutoConfiguration
            mqAutoConfiguration = new MqAutoConfiguration(mqConfiguration.getMq(), mdaMessageHandlers);
            mqAutoConfiguration.init();

            running = true;
            log.info("mq 生命周期管理 启动成功");
        } catch (Exception e) {
            log.error("mq 生命周期管理 启动失败", e);
        }
    }

    @Override
    public void stop() {
        log.info("mq 生命周期管理 开始停止");
        stopMqResources();
        running = false;
        log.info("mq 生命周期管理 停止成功");
    }

    @Override
    public boolean isRunning() {
        return running;
    }

    // @Override
    // public int getPhase() {
    //     // 设置较低的phase值，确保在其他组件之前停止，特别是redissonClient之前
    //     // 这样可以保证在redissonClient被销毁前执行stopMqResources方法
    //     return Integer.MIN_VALUE + 1000;
    // }

    /**
     * 停止MQ资源
     * 注意：此方法必须在redissonClient销毁前调用，否则无法通过redissonClient删除消费者释放资源
     */
    private void stopMqResources() {
        try {
            if (mqAutoConfiguration != null) {
                MqAutoConfiguration.close();
                log.info("mq 资源删除成功");
            }
        } catch (Exception e) {
            log.error("mq 资源删除成功", e);
        }
    }
}
