package com.mohammadnuridin.backend.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/version/{version}")
// @RequestMapping("/api/version")
public class VersionController {

    // create a method to return the version of the API
    @GetMapping(version = "1.0")
    public ResponseEntity<String> getVersion() {
        return ResponseEntity.ok().body("Version 1.0");
    }

    // create a method to return the version of the API
    @GetMapping(version = "2.0")
    public ResponseEntity<String> getVersion2() {
        return ResponseEntity.ok().body("Version 2.0");
    }

    @GetMapping(version = "2.0+")
    public ResponseEntity<String> getVersionGreaterThan2Version() {
        return ResponseEntity.ok().body("Version 2.0+");
    }
}
