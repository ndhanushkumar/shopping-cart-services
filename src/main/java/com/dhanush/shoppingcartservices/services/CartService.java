package com.dhanush.shoppingcartservices.services;

import com.dhanush.shoppingcartservices.modal.Action;
import com.dhanush.shoppingcartservices.modal.Cart;
import com.dhanush.shoppingcartservices.modal.CartItem;
import com.dhanush.shoppingcartservices.repository.CartRespository;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

@Service
@Slf4j
public class CartService {
    Logger logger = LoggerFactory.getLogger(CartService.class);
    @Autowired
    private CartRespository cartRespository;


    public Mono<Cart> createCart(Cart cart){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        Mono<Cart> cartMono = cartRespository.findByUserId(cart.getUserId()).next()
                .switchIfEmpty(
                   cartRespository.save(newCart(cart))
        );
        cartMono.subscribe(s->logger.info("create-cart -> "+s.getCartId()));

        return cartMono;
    }
    private Cart newCart(Cart cart){
        cart.setCreateDateTime(LocalDateTime.now());
        cart.setUpdateDateTime(LocalDateTime.now());
        return cart;
    }

    public Mono<Cart> retrieveCart(String cartId) {
//        try {
//            Thread.sleep(1000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
        logger.info("retrieve-cart -> "+cartId);
        return cartRespository.findById(cartId);
    }
    public Mono<Cart> updateCart(String id, Integer productId, Action action){
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        logger.info("update-cart -> "+id+ " action: "+ action.toString());
       return cartRespository.findById(id)
                .map(cart -> this.addorRemoveCart(cart,productId,action))
                .flatMap(cartRespository::save);



    }

    public Mono<Void> deleteCart(String id){
        logger.info("delete-cart -> "+id);
        return cartRespository.deleteById(id);
    }

    private Cart addorRemoveCart(Cart cart,Integer productId,Action action){
        AtomicBoolean updated= new AtomicBoolean(false);
        if (Action.ADD.equals(action)) {

                cart.getCartItems().forEach(cartItem1 -> {
                    if (Objects.equals(cartItem1.getId(), productId)) {
                        cartItem1.setQuantity(cartItem1.getQuantity() + 1);
                        updated.set(true);
                    }
                });

            if (!updated.get()) {
                cart.getCartItems().add(new CartItem(productId, 1));
            }
        }
        if (Action.REMOVE.equals(action)) {
            cart.getCartItems().forEach(cartItem1 -> {
                if (Objects.equals(cartItem1.getId(), productId) && cartItem1.getQuantity()==1) {
                    cart.setCartItems(
                            cart.getCartItems().stream().filter(i-> !Objects.equals(i.getId(), productId)).collect(Collectors.toList())
                    );

                } else if (Objects.equals(cartItem1.getId(), productId)) {
                    cartItem1.setQuantity(cartItem1.getQuantity()-1);

                }
            });


        }
        if (Action.DELETE.equals(action)){
            cart.setCartItems(
                    cart.getCartItems().stream().filter(i-> !Objects.equals(i.getId(), productId)).collect(Collectors.toList())
            );
        }
        cart.setUpdateDateTime(LocalDateTime.now());
        return cart;

    }
}
