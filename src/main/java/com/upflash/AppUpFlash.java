package com.upflash;

import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import jakarta.annotation.PostConstruct;

@Data
@Slf4j
@Configuration
@ConfigurationProperties(prefix = "app.behavior")
public class AppUpFlash {
    private boolean featureEnabled;
    private int maxRetryAttempts;

    // TODO remove this whole class
    @PostConstruct
    public void init() {
        log.info("App Behavior configuration loaded: featureEnabled={}, maxRetryAttempts={}",
                featureEnabled, maxRetryAttempts);
    }
}
