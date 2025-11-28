package com.github.eteroad.module2.configuration;

import com.github.eteroad.module1.component.Module1Component;
import com.github.eteroad.module1.properties.Module1Properties;
import com.github.eteroad.module1.service.Module1Service;
import com.github.eteroad.module2.component.Module2Component;
import com.github.eteroad.module2.properties.Module2Properties;
import com.github.eteroad.module2.service.Module2Service;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.PropertySource;

@AutoConfiguration
@PropertySource("classpath:module2.properties")
@EnableConfigurationProperties(Module2Properties.class)
public class Module2AutoConfiguration {

  private final Module1Service module1Service;
  private final Module1Component module1Component;
  private final Module1Properties module1Properties;

  public Module2AutoConfiguration(
      Module1Service module1Service,
      Module1Component module1Component,
      Module1Properties module1Properties
  ) {
    this.module1Service = module1Service;
    this.module1Component = module1Component;
    this.module1Properties = module1Properties;
  }

  @Bean
  public Module2Component module2Component() {
    return new Module2Component();
  }

  @Bean
  public Module2Service module2Service() {
    return new Module2Service(
        module1Service,
        module1Component,
        module1Properties
    );
  }

}
