package com.dhanush.shoppingcartservices.modal;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CartDto {
    private String cartId;
    private Integer productId;
    private Action action;
}
