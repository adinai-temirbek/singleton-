package com.example.singleton;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

@Component
public class DemoRunner implements CommandLineRunner {

    private final ApplicationContext context;

    public DemoRunner(ApplicationContext context) {
        this.context = context;
    }

    @Override
    public void run(String... args) {
        System.out.println("Bean 1: " + context.getBean(IdBean.class).getId());
        System.out.println("Bean 2: " + context.getBean(IdBean.class).getId());
    }
}
