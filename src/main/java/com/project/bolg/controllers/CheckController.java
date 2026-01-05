package com.project.bolg.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController()
@RequestMapping(path = "/api/v1/health")
public class CheckController {

    @GetMapping
    public String getChecked() {
        return "The application is running";
    }
}
