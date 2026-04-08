package com.klu.springmvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringmvcDemo1Application {

    public static void main(String[] args) {

        ApplicationContext context =
                SpringApplication.run(SpringmvcDemo1Application.class, args);

        Student s = context.getBean(Student.class);
        s.display();
    }
}
