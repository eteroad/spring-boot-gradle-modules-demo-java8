package com.github.eteroad.module3.configuration;

import com.github.eteroad.module3.component.Module3Component;
import com.github.eteroad.module3.properties.Module3Properties;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.PropertySource;

@AutoConfiguration
@PropertySource("classpath:module3.properties")
@EnableConfigurationProperties(Module3Properties.class)
public class Module3AutoConfiguration {

  @Bean
  public Module3Component module3Component() {
    return new Module3Component();
  }

}
