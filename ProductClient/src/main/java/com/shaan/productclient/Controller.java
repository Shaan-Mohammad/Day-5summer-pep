package com.shaan.productclient;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @Autowired
    private ProductAsyncServices services;

    @GetMapping("/sync")
    public String sync() {

        long start = System.currentTimeMillis();

        String response = services.fetchProductSync();

        long end = System.currentTimeMillis();

        return response + "\nTime Taken : " + (end - start) + " ms";
    }


    @GetMapping("/async")
    public String async() {

        long start = System.currentTimeMillis();

        services.fetchProductAsync();

        long end = System.currentTimeMillis();

        return "Request Accepted.\nTime Taken : " + (end - start) + " ms";
    }
}