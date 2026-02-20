package com.example.inversioncomponent;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class InversionComponentApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context=SpringApplication.run(InversionComponentApplication.class, args);
        Book theBook =context.getBean("book" , Book.class );
        System.out.println(theBook.getId());
        System.out.println(theBook.getName());
        System.out.println(theBook.getPrice());
        System.out.println(theBook.getPageCount());

    }

}
