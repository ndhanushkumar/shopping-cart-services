package com.dhanush.shoppingcartservices.repository;

import com.dhanush.shoppingcartservices.modal.Cart;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface CartRespository extends ReactiveMongoRepository<Cart, String> {


    Flux<Cart> findByUserId(String userId);
}
