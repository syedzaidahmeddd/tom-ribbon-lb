package com.loadbalance.node;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NodeController {

    @Autowired
    private Environment env;

    @GetMapping("/")
    public String ping() {
        return "Node is running";
    }

    @GetMapping("/backend")
    public String handleRequest() {
        String port = env.getProperty("local.server.port");
        System.out.println("[NodeController] Received request on port: " + port);
        return "Response from Backend Node -- Host: localhost -- Port: " + port;
    }
}
