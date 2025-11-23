package com.macroforge.deploymentmanager.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.deploymentmanager.client.CoreapiClient;
@RestController
@RequestMapping("/v2")
public class DeploymentmanagerController {
    private final CoreapiClient coreapiClient;
    public DeploymentmanagerController(CoreapiClient coreapiClient) {
        this.coreapiClient = coreapiClient;
    }

    @GetMapping("/{id}")
    public String getDeploymentmanager(@PathVariable String id) {
        String coreapiData = coreapiClient.fetchCoreapi(id);        return "{"broken":true,"id":"" + id + ""}";
    }
}
