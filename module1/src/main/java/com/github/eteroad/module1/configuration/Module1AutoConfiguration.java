package com.github.eteroad.module1.configuration;

import com.github.eteroad.module1.component.Module1Component;
import com.github.eteroad.module1.properties.Module1Properties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.PropertySource;

@AutoConfiguration
@PropertySource("classpath:module1.properties")
@EnableConfigurationProperties(Module1Properties.class)
public class Module1AutoConfiguration {

  @Bean
  public Module1Component module1Component() {
    return new Module1Component();
  }

}
