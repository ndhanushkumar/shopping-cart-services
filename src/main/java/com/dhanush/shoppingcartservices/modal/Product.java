package com.dhanush.shoppingcartservices.modal;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "items")
@Data
public class Product {
    @Id
    private Long id;
    private String name;
    private Double price;
    private Integer quantity;
    private String imgUrl;
}
