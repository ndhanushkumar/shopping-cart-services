package com.dhanush.shoppingcartservices.modal;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

@Document
@Data
@AllArgsConstructor
public class CartItem {
    private Integer id;
    private Integer quantity;
}
