package com.dhanush.shoppingcartservices.controller;

import com.dhanush.shoppingcartservices.modal.Product;
import com.dhanush.shoppingcartservices.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
@RequestMapping("api/v1")
@CrossOrigin
public class ProductController {
    @Autowired
    private ProductService productService;

    @PostMapping("add-item")
    public Flux<Product> addItem(@RequestBody List<Product> items){
        return productService.addProduct(items);
    }
    @GetMapping("get-all-items")
    public Flux<Product> getAllItems(){
        return productService.retriveAllItems();
    }
}
