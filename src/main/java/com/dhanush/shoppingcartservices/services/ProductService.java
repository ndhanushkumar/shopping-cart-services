package com.dhanush.shoppingcartservices.services;

import com.dhanush.shoppingcartservices.modal.Product;
import com.dhanush.shoppingcartservices.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;

    public Flux<Product> addProduct(List<Product> items){
        return productRepository.saveAll(items);

    }
    public Flux<Product> retriveAllItems(){
        return productRepository.findAll();

    }
}
