package com.josamtechie.insurance.client.api.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
public class ClientController
{

    @Lazy
    public RestTemplate restTemplate;

    public ClientController(RestTemplate restTemplate)
    {
        this.restTemplate = restTemplate;
    }

    @Value("${insurance.provider.url}")
    private String url;

    @GetMapping("/getPlans")
    public List<String> getPlans()
    {
       List<String> plans = restTemplate.getForObject(url, List.class);
        return plans;
    }
}
