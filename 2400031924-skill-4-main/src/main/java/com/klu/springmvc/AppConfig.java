package com.klu.springmvc;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student student() {

        Student s = new Student();

        // Setter Injection
        s.setCourse("CSE");
        s.setYear(2);

        return s;
    }
}
