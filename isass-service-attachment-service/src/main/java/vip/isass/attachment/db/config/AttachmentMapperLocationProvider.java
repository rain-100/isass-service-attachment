package vip.isass.attachment.db.config;

import org.springframework.stereotype.Component;
import vip.isass.core.database.mybatisplus.config.IMapperLocationProvider;

import java.util.Collections;
import java.util.List;

/**
 * @author rain
 */
@Component
public class AttachmentMapperLocationProvider implements IMapperLocationProvider {

    @Override
    public List<String> getMapperLocations() {
        return Collections.singletonList("classpath*:/vip/isass/attachment/db/**/mapper/**/*Mapper.xml");
    }

}
