package com.shaan.productclient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ProductAsyncServices {

    @Autowired
    private RestTemplate restTemplate;

    public String fetchProductSync() {

        System.out.println("Sync Started : " + Thread.currentThread().getName());

        String response = restTemplate.getForObject(
                "http://localhost:8081/product",
                String.class);

        System.out.println("Sync Completed");

        return response;
    }


    @Async
    public void fetchProductAsync() {

        System.out.println("Async Started : " + Thread.currentThread().getName());

        String response = restTemplate.getForObject(
                "http://localhost:8081/product",
                String.class);

        System.out.println(response);

        System.out.println("Async Completed");
    }
}