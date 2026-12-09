package com.luminamind.server;

import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.data.mongodb.core.MongoTemplate;

@RestController
public class HealthController {

    private final MongoTemplate mongoTemplate;

    public HealthController(MongoTemplate mongoTemplate) {
        this.mongoTemplate = mongoTemplate;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        mongoTemplate.executeCommand("{ ping: 1 }");
        return Map.of(
                "status", "ok",
                "database", mongoTemplate.getDb().getName()
        );
    }
}