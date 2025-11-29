package com.github.eteroad.module2.service;

import com.github.eteroad.module1.component.Module1Component;
import com.github.eteroad.module1.properties.Module1Properties;
import com.github.eteroad.module1.service.Module1Service;
import org.springframework.stereotype.Service;

@Service
public class Module2Service {

  private final Module1Service module1Service;
  private final Module1Component module1Component;
  private final Module1Properties module1Properties;

  public Module2Service(Module1Service module1Service, Module1Component module1Component,
      Module1Properties module1Properties
  ) {
    this.module1Service = module1Service;
    this.module1Component = module1Component;
    this.module1Properties = module1Properties;
  }

  public void print() {
    System.out.println(this.getClass().getName());
    System.out.println(module1Properties);
    module1Component.print();
    module1Service.print();
  }

}
