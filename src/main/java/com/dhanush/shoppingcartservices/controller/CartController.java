package com.dhanush.shoppingcartservices.controller;

import com.dhanush.shoppingcartservices.modal.Cart;
import com.dhanush.shoppingcartservices.modal.CartDto;
import com.dhanush.shoppingcartservices.modal.CartItem;
import com.dhanush.shoppingcartservices.services.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("api/v1")
@CrossOrigin
public class CartController {
    @Autowired
    private CartService cartService;

    @GetMapping("/retrieve-cart/{cartId}")
    public Mono<Cart> getCart(@PathVariable String cartId){
        return cartService.retrieveCart(cartId);
    }


    @PostMapping("create-cart")
    public Mono<Cart> createCart(@RequestBody Cart cart){
        return cartService.createCart(cart);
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
