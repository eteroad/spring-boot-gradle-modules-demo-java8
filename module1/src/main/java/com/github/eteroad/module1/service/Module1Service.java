package com.github.eteroad.module1.service;

import org.springframework.stereotype.Service;

@Service
public class Module1Service {

  public void print() {
    System.out.println(this.getClass().getName());
  }

}
