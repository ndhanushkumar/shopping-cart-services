package com.dhanush.shoppingcartservices.utlity;

import com.dhanush.shoppingcartservices.repository.CartRespository;
import com.dhanush.shoppingcartservices.services.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import reactor.core.Disposable;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class UtilFunctions {
    @Autowired
    private CartRespository cartRespository;
    @Autowired
    private CartService cartService;

    @Bean
    public Disposable deleteCartIfExpired(){
        return Flux.interval(Duration.ofDays(1))
                .flatMap((i)->cartRespository.findAll())
                .filter(cart -> cart.getCreateDateTime().isBefore(LocalDateTime.now().minusDays(10)))
                .doOnNext((cart)-> System.out.println("Cart "+ cart.getCartId()))
                .flatMap((cart)->cartRespository.deleteById(cart.getCartId())).subscribe();

    }
}
