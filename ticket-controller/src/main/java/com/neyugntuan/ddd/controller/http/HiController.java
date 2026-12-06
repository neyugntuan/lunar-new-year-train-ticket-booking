package com.neyugntuan.ddd.controller.http;


import com.neyugntuan.ddd.application.service.event.EventAppService;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.security.SecureRandom;

@RestController
@RequestMapping("/hello")
public class HiController {
    @Autowired
    private EventAppService eventAppService;

    private RestTemplate restTemplate = new RestTemplate();

    @RateLimiter(name =  "backendA", fallbackMethod = "fallbackHello")
    @GetMapping("/hi")
    public String hello() {
        return eventAppService.sayHi("ME");
    }

    public String fallbackHello(Throwable throwable) {
        return "Too many request";
    }

    private static final SecureRandom random = new SecureRandom();
    @CircuitBreaker(name = "checkRandom", fallbackMethod = "fallBackCB")
    @GetMapping("/circuit/breaker")
    public String cb() {
        int productId = random.nextInt(20)+1;
        String url = "https://fakestoreapi.com/products/"+productId;

        return restTemplate.getForObject(url, String.class);
    }

    public String fallBackCB(Throwable throwable) {
        return "service fakestoreapi error";
    }

}
