package com.sangngo552004.autoconfigure;

import com.sangngo552004.processor.CustomLogBeanPostProcessor;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.context.annotation.Bean;

@AutoConfiguration
@ConditionalOnClass(CustomLogBeanPostProcessor.class)
public class CustomLogAutoConfiguration {

    @Bean
    public static CustomLogBeanPostProcessor customLogBeanPostProcessor() {
        return new CustomLogBeanPostProcessor();
    }
}
