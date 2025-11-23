package com.macroforge.deploymentmanager.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.deploymentmanager.client.CoreapiClient;
@RestController
@RequestMapping("/deploymentmanager")
public class DeploymentmanagerController {
    private final CoreapiClient coreapiClient;
    public DeploymentmanagerController(CoreapiClient coreapiClient) {
        this.coreapiClient = coreapiClient;
    }

    @GetMapping("/{id}")
    public String getDeploymentmanager(@PathVariable String id) {
        String coreapiData = coreapiClient.fetchCoreapi(id);        return "deployment-manager data for ID: " + id;
    }
}
