package com.example.configparser.controller;

import com.example.configparser.config.ConfigStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/config")
public class ConfigController {

    @Autowired
    private ConfigStore configStore;

    // API to get config by service name
    @GetMapping("/{serviceName}")
    public ResponseEntity<?> getServiceConfig(@PathVariable String serviceName) {
        Map<String, Object> serviceConfig = configStore.getServiceConfig(serviceName);

        if (serviceConfig == null) {
            return ResponseEntity.notFound().build();
        }

        // Convert comma-separated string to array for 'topic'
        if (serviceConfig.containsKey("topic") && serviceConfig.get("topic") instanceof String) {
            String topics = (String) serviceConfig.get("topic");
            String[] topicArray = topics.split("\\s*,\\s*"); // split by comma & trim spaces
            serviceConfig.put("topic", topicArray);
        }

        return ResponseEntity.ok(serviceConfig);
    }
}
