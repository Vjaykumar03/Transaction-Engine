package com.entropy.bank.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Configuration
public class config {
  @Bean
  public ExecutorService transactionExecutor() {
   return Executors.newFixedThreadPool(10);
  }

}
