package com.apexvelocity.config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.MapPropertySource;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

/**
 * Automatically converts Render/Heroku style DATABASE_URL (postgres:// or postgresql:// or mysql://)
 * into Spring Boot JDBC datasource properties before DataSource initialization.
 */
public class DatabaseUrlEnvironmentPostProcessor implements EnvironmentPostProcessor {
    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        String rawUrl = environment.getProperty("DATABASE_URL");
        if (rawUrl == null || rawUrl.isBlank()) {
            return;
        }

        try {
            if (rawUrl.startsWith("jdbc:")) {
                Map<String, Object> props = new HashMap<>();
                props.put("spring.datasource.url", rawUrl);
                environment.getPropertySources().addFirst(new MapPropertySource("renderDatabaseUrl", props));
                return;
            }

            URI uri = URI.create(rawUrl.trim());
            String scheme = uri.getScheme() != null ? uri.getScheme().toLowerCase() : "";
            String host = uri.getHost();
            int port = uri.getPort();
            String path = uri.getPath() != null ? uri.getPath().replaceFirst("^/", "") : "";
            String query = uri.getRawQuery();

            String jdbcUrl;
            if (scheme.equals("postgres") || scheme.equals("postgresql")) {
                int pgPort = port > 0 ? port : 5432;
                jdbcUrl = "jdbc:postgresql://" + host + ":" + pgPort + "/" + path + (query != null ? "?" + query : "");
            } else if (scheme.equals("mysql")) {
                int myPort = port > 0 ? port : 3306;
                jdbcUrl = "jdbc:mysql://" + host + ":" + myPort + "/" + path + (query != null ? "?" + query : "?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
            } else {
                return;
            }

            Map<String, Object> props = new HashMap<>();
            props.put("spring.datasource.url", jdbcUrl);

            String userInfo = uri.getRawUserInfo();
            if (userInfo != null && !userInfo.isBlank()) {
                String[] parts = userInfo.split(":", 2);
                props.put("spring.datasource.username", URLDecoder.decode(parts[0], StandardCharsets.UTF_8));
                if (parts.length > 1) {
                    props.put("spring.datasource.password", URLDecoder.decode(parts[1], StandardCharsets.UTF_8));
                }
            }

            environment.getPropertySources().addFirst(new MapPropertySource("renderDatabaseUrl", props));
        } catch (Exception ignored) {
            // Fall back to standard Spring datasource configuration if URI parsing fails
        }
    }
}
