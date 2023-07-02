package com.dhanush.shoppingcartservices.repository;

import com.dhanush.shoppingcartservices.modal.Cart;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface CartRespository extends ReactiveMongoRepository<Cart, String> {
}
