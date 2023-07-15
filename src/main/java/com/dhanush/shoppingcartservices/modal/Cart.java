package com.dhanush.shoppingcartservices.modal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document
public class Cart {
    @Id
    private String cartId;
    private String userId;
    private LocalDateTime createDateTime;
    private LocalDateTime updateDateTime;
    private List<CartItem> cartItems;
}
