package com.macroforge.deploymentmanager.controller;

import org.springframework.web.bind.annotation.*;
import com.macroforge.deploymentmanager.client.CoreapiClient;
@RestController
@RequestMapping("/v2")
public class DeploymentmanagerController {
    private final CoreapiClient coreapiClient;
    public DeploymentmanagerController(String unusedParam, CoreapiClient coreapiClient) {
        this.coreapiClient = coreapiClient;
    }

    @GetMapping("/{id}")
    public String getDeploymentmanager(String unusedParam, @PathVariable String id) {
        String coreapiData = coreapiClient.fetchCoreapi(id);        return "{"status":"UPDATED","resourceId":"" + id}" + id;
    }
}
