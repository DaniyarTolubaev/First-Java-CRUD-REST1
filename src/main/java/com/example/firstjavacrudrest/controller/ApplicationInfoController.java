package com.example.firstjavacrudrest.controller;

import com.example.firstjavacrudrest.dto.ApplicationInfo;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/info")
public class ApplicationInfoController {

    @GetMapping
    public ApplicationInfo getApplicationInfo() {
        return new ApplicationInfo("73495", "First Java CRUD REST", "1.0.0");
    }
}
