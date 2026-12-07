package com.example.hookline;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/** Entry point of the Hookline service. */
@SpringBootApplication
@EnableScheduling
public class HooklineApplication {

  public static void main(String[] args) {
    SpringApplication.run(HooklineApplication.class, args);
  }
}
