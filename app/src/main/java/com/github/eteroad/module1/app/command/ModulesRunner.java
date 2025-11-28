package com.github.eteroad.module1.app.command;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.eteroad.module3.component.Module3Component;
import com.github.eteroad.module3.properties.Module3Properties;
import com.github.eteroad.module3.service.Module3Service;
import lombok.val;
import org.springframework.stereotype.Component;

@Component
public class ModulesRunner implements org.springframework.boot.CommandLineRunner {

  private final Module3Properties module3Properties;
  private final Module3Component module3Component;
  private final Module3Service module3Service;

  public ModulesRunner(
      Module3Properties module3Properties, Module3Component module3Component,
      Module3Service module3Service
  ) {
    this.module3Properties = module3Properties;
    this.module3Component = module3Component;
    this.module3Service = module3Service;
  }

  @Override
  public void run(String... args) throws Exception {
    val mapper = new ObjectMapper();
    System.out.println(mapper.writeValueAsString(module3Properties));
    module3Component.print();
    module3Service.print();
  }

}
