package com.mohammadnuridin.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/legacy/versions")
public class LegacyVersionController {

    @GetMapping({ "", "/", "/v1", "/v1/" })
    public ResponseEntity<String> defaultPathVersion() {
        return ResponseEntity.ok("This is the default version of the API.");
    }

    @GetMapping("/v2")
    public ResponseEntity<String> versionTwo() {
        return ResponseEntity.ok("This is version 2 of the API.");
    }

    // request paraneter versioning
    @GetMapping("/version=1")
    public ResponseEntity<String> requestParameterVersionOne() {
        return ResponseEntity.ok("This is version 1 of the API using request parameter versioning.");
    }

    @GetMapping("/version=2")
    public ResponseEntity<String> requestParameterVersionTwo() {
        return ResponseEntity.ok("This is version 2 of the API using request parameter versioning.");
    }

    // request header versioning
    @GetMapping(headers = "X-API-VERSION=1")
    public ResponseEntity<String> requestHeaderVersionOne() {
        return ResponseEntity.ok("This is version 1 of the API using request header versioning.");
    }

    @GetMapping(headers = "X-API-VERSION=2")
    public ResponseEntity<String> requestHeaderVersionTwo() {
        return ResponseEntity.ok("This is version 2 of the API using request header versioning.");
    }

    // content negotiation versioning
    @GetMapping(produces = "application/vnd.company.app-v1+json")
    public ResponseEntity<String> contentNegotiationVersionOne() {
        return ResponseEntity.ok("This is version 1 of the API using content negotiation versioning.");
    }

    @GetMapping(produces = "application/vnd.company.app-v2+json")
    public ResponseEntity<String> contentNegotiationVersionTwo() {
        return ResponseEntity.ok("This is version 2 of the API using content negotiation versioning.");
    }

}