package com.apexcare.appointment;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Map;

@FeignClient(
    name = "BILLING-SERVICE",
    url = "http://localhost:8084",
    path = "/bills"
)
public interface BillingClient {

    @PostMapping
    Map<String, Object> create(@RequestBody Map<String, Object> bill);
}