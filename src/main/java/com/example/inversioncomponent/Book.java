package com.example.inversioncomponent;

import lombok.Data;
import org.springframework.stereotype.Component;

@Component
@Data
public class Book {
    long id;
    String name;
    int price;
    int pageCount;

    public Book() {
        id = 3;
        name = "winston";
        price = 20;
        pageCount = 30;


    }

}
