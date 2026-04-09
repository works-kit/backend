package com.mohammadnuridin.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
