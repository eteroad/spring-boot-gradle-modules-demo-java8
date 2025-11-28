package com.github.eteroad.module3.configuration;

import com.github.eteroad.module2.component.Module2Component;
import com.github.eteroad.module2.properties.Module2Properties;
import com.github.eteroad.module2.service.Module2Service;
import com.github.eteroad.module3.component.Module3Component;
import com.github.eteroad.module3.properties.Module3Properties;
import com.github.eteroad.module3.service.Module3Service;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.PropertySource;

@AutoConfiguration
@PropertySource("classpath:module3.properties")
@EnableConfigurationProperties(Module3Properties.class)
public class Module3AutoConfiguration {

  private final Module2Service module2Service;
  private final Module2Component module2Component;
  private final Module2Properties module2Properties;

  public Module3AutoConfiguration(
      Module2Service module2Service,
      Module2Component module2Component,
      Module2Properties module2Properties
  ) {
    this.module2Service = module2Service;
    this.module2Component = module2Component;
    this.module2Properties = module2Properties;
  }

  @Bean
  public Module3Component module3Component() {
    return new Module3Component();
  }

  @Bean
  public Module3Service module3Service() {
    return new Module3Service(
        module2Service,
        module2Component,
        module2Properties
    );
  }

}
