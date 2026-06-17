package ma.fstg.docker.web;

import java.time.Instant;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DockerDemoController {

    @Value("${spring.application.name}")
    private String applicationName;

    @GetMapping("/")
    public Map<String, String> home() {
        return Map.of(
                "application", applicationName,
                "message", "TP15 - Spring Boot running with Docker",
                "timestamp", Instant.now().toString()
        );
    }

    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        return Map.of(
                "status", "OK",
                "message", "Hello from a containerized Spring Boot application"
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "UP");
    }
}
