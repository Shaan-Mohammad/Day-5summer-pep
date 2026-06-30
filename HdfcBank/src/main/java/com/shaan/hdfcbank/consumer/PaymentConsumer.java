package com.shaan.hdfcbank.consumer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.List;
@Component
public class PaymentConsumer {

        @Autowired
        private DiscoveryClient discoveryClient;
        public String getPaymentData(){
            //fins CART-SERVICE instance from eureka
            List<ServiceInstance> instances = discoveryClient.getInstances("PAYMENTSERVICE");
            if(instances==null || instances.isEmpty()){
                return "CART-SERVICE not available right now";
            }
            // Pick first available instance
            ServiceInstance instance=instances.get(0);
            //crrate url to call cart-service
            String url= instance.getUri()+"/payment/data";
//call cart service
            RestTemplate restTemplate= new RestTemplate();
            return restTemplate.getForObject(url,String.class);

        }
    }
