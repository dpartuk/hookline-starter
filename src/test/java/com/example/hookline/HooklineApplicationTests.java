package com.example.hookline;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = "hookline.sample-events.enabled=false")
class HooklineApplicationTests {

  @Test
  void contextLoads() {}
}
