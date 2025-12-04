package com.kevinchicaiza.customerservice;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customerservice")
public class CustomerserviceController {

    @GetMapping("/hello")
    public String hello() {
        return "customer-service is UP";
    }
}
