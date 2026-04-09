package com.mohammadnuridin.backend.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class UserController {

    @GetMapping({ "/users/{userId}", "/users/{userId}/posts/{postId}" })
    public String searchUserPostWithMultiPathVariables(@PathVariable Long userId,
            @PathVariable(required = false) Long postId) {
        if (postId != null) {
            return "User ID: " + userId + ", Post ID: " + postId;
        } else {
            return "User ID: " + userId;
        }
    }

    /* customer get order id */
    @GetMapping("/customers/{customerId}/orders/{orderId}")
    public String searchCustomerOrderWithMultiPathVariables(@PathVariable(name = "customerId") Long customerId,
            @PathVariable(name = "orderId") Long orderId) {
        return "Customer ID: " + customerId + ", Order ID: " + orderId;
    }

    /* user get address with path variables Map */
    @GetMapping("/users/{userId}/addresses/{addressId}")
    public String searchUserAddressWithPathVariablesMap(@PathVariable Map<String, String> pathVariables) {
        String userId = pathVariables.get("userId");
        String addressId = pathVariables.get("addressId");
        return "User ID: " + userId + ", Address ID: " + addressId;
    }
}
