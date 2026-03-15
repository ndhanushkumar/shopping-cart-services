package com.dhanush.shoppingcartservices.controller;

import com.dhanush.shoppingcartservices.modal.Cart;
import com.dhanush.shoppingcartservices.modal.CartDto;
import com.dhanush.shoppingcartservices.services.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("shopping-cart")
@CrossOrigin(origins = "*")
public class CartController {
    @Autowired
    private CartService cartService;

    @GetMapping("/retrieve-cart/{cartId}")
    public Mono<Cart> getCart(@PathVariable String cartId){
        return cartService.retrieveCart(cartId);
    }


    @PostMapping("create-cart")
    public Mono<ResponseEntity> createCart(@RequestBody Cart cart){

        HttpHeaders headers=new HttpHeaders();
      //  headers.add("Access-Control-Allow-Origin","*");

        return cartService.createCart(cart)
                .map(c->ResponseEntity.ok().headers(headers).body(c));
    }

    @PostMapping("update-cart")
    public Mono<Cart> updateCart(@RequestBody CartDto cartDto){
        return cartService.updateCart(cartDto.getCartId(),cartDto.getProductId(),cartDto.getAction());
    }

    @DeleteMapping("delete-cart/{cartId}")
    public Mono<Void> deleteCart(@PathVariable String cartId){
        return cartService.deleteCart(cartId);
    }
}
