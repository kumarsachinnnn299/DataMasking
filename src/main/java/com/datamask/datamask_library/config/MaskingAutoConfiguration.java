package com.datamask.datamask_library.config;


import com.datamask.datamask_library.core.MaskingSerializerModifier;
import com.fasterxml.jackson.databind.Module;
import com.fasterxml.jackson.databind.module.SimpleModule;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(MaskingProperties.class)
@ConditionalOnProperty(name = "masking.enabled", havingValue = "true")
public class MaskingAutoConfiguration {

    @Bean
    public Module maskingJacksonModule(MaskingProperties properties) {
        SimpleModule module = new SimpleModule("DataMaskingModule");
        module.setSerializerModifier(new MaskingSerializerModifier(properties));
        return module;
    }
}
