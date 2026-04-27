package org.example.backend.config;


import jakarta.annotation.PostConstruct;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@Data
@ConfigurationProperties(prefix = "lnpbqc.properties")
@Slf4j
public class CustomProperties {

    private String uploadPath;

    @PostConstruct
    public void init() {
      log.info("Projects upload path: {}", uploadPath);
    }
}
