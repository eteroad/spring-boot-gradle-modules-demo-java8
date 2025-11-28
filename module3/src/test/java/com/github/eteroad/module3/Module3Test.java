package com.github.eteroad.module3;

import com.github.eteroad.module3.component.Module3Component;
import com.github.eteroad.module3.properties.Module3Properties;
import com.github.eteroad.module3.service.Module3Service;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class Module3Test {

  @Autowired
  private Module3Properties module3Properties;
  @Autowired
  private Module3Service module3Service;
  @Autowired
  private Module3Component module3Component;

  @Test
  public void test() {
    System.out.println(module3Properties);
    module3Component.print();
    module3Service.print();
  }

}