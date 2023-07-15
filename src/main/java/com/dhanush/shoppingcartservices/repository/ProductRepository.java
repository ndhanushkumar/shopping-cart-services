package com.dhanush.shoppingcartservices.repository;

import com.dhanush.shoppingcartservices.modal.Product;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends ReactiveMongoRepository<Product,String> {


}
