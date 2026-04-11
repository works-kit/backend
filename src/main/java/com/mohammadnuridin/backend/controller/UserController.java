package com.mohammadnuridin.backend.controller;

import java.lang.reflect.Type;
import java.net.URI;
import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.RequestEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.mohammadnuridin.backend.dto.RequestUser;

@RestController
@RequestMapping("/users")
public class UserController {

    @GetMapping({ "/{userId}", "/{userId}/posts/{postId}" })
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
    @GetMapping("/{userId}/addresses/{addressId}")
    public String searchUserAddressWithPathVariablesMap(@PathVariable Map<String, String> pathVariables) {
        String userId = pathVariables.get("userId");
        String addressId = pathVariables.get("addressId");
        return "User ID: " + userId + ", Address ID: " + addressId;
    }

    @GetMapping("/search")
    public String searchUserWithQueryParams(
            @RequestParam String name,
            @RequestParam(required = false, defaultValue = "Not Specified") String gender,
            @RequestParam(name = "age") Integer umur) {
        if (gender != null) {
            return "Name: " + name + ", Gender: " + gender + ", Age: " + umur;
        } else {
            return "Name: " + name + ", Gender: " + gender;
        }
    }

    // search user with query params Map
    @GetMapping("/search/map")
    public String searchUserWithQueryParamsMap(@RequestParam Map<String, String> queryParams) {
        String name = queryParams.get("name");
        String gender = queryParams.get("gender");
        String age = queryParams.get("age");
        return "Name: " + name + ", Gender: " + gender + ", Age: " + age;
    }

    // read request header user agent and user location is required false with
    // default value "Unknown"
    @GetMapping("/headers")
    public String readRequestHeaders(@RequestHeader("User-Agent") String userAgent,
            @RequestHeader(value = "User-Location", required = false, defaultValue = "Unknown") String userLocation) {
        return "User Agent: " + userAgent + ", User Location: " + userLocation;
    }

    // read request header user agent and user location is required false with
    // default value "Unknown" using Map
    @GetMapping("/headers/map")
    public String readRequestHeadersMap(@RequestHeader Map<String, String> headers) {
        String userAgent = headers.get("User-Agent");
        String userLocation = headers.getOrDefault("User-Location", "Unknown");
        return "User Agent: " + userAgent + ", User Location: " + userLocation;
    }

    // read request header using HttpHeaders object
    @GetMapping("/headers/http")
    public HttpHeaders readRequestHeadersHttp(@RequestHeader HttpHeaders headers) {
        return headers;
    }

    // create user use post mapping and read request body with RequestUser dto
    @PostMapping
    public String createUser(@RequestBody RequestUser user) {
        return "User created: " + user.toString();
    }

    // create user by request entity object using
    @PostMapping("/entity")
    public String createUserWithRequestEntity(RequestEntity<RequestUser> user) {
        // extract all the information from RequestEntity
        RequestUser body = user.getBody();
        HttpHeaders headers = user.getHeaders();
        HttpMethod method = user.getMethod();
        URI url = user.getUrl();
        Type type = user.getType();

        return "User created with RequestEntity: "
                + body.toString()
                + ", Headers: " + headers.toString()
                + ", Method: " + method.toString()
                + ", URL: " + url.toString()
                + ", Type: " + type.toString();

    }

}