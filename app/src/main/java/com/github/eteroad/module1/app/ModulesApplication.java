package com.github.eteroad.module1.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ModulesApplication {

  public static void main(String[] args) {
    ConfigurableApplicationContext context = SpringApplication.run(ModulesApplication.class, args);
    context.close();
  }

}
