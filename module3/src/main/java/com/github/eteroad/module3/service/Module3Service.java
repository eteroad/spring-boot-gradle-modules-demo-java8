package com.github.eteroad.module3.service;

import com.github.eteroad.module2.component.Module2Component;
import com.github.eteroad.module2.properties.Module2Properties;
import com.github.eteroad.module2.service.Module2Service;
import org.springframework.stereotype.Service;

@Service
public class Module3Service {

  private final Module2Service module2Service;
  private final Module2Component module2Component;
  private final Module2Properties module2Properties;

  public Module3Service(
      Module2Service module2Service,
      Module2Component module2Component,
      Module2Properties module2Properties
  ) {
    this.module2Service = module2Service;
    this.module2Component = module2Component;
    this.module2Properties = module2Properties;
  }

  public void print() {
    System.out.println(this.getClass().getName());
    System.out.println(module2Properties);
    module2Component.print();
    module2Service.print();
  }

}
