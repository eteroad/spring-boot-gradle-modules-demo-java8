package com.github.eteroad.module2.configuration;

import com.github.eteroad.module2.component.Module2Component;
import com.github.eteroad.module2.properties.Module2Properties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.PropertySource;

@AutoConfiguration
@PropertySource("classpath:module2.properties")
@EnableConfigurationProperties(Module2Properties.class)
public class Module2AutoConfiguration {

  @Bean
  public Module2Component module2Component() {
    return new Module2Component();
  }

}
