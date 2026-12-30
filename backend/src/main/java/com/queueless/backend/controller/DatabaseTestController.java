
package com.queueless.backend.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Map;

@RestController
public class DatabaseTestController {

    private final DataSource dataSource;

    public DatabaseTestController(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    @GetMapping("/api/test/db")
    public Map<String, String> testDatabase() {

        try (Connection connection = dataSource.getConnection()) {

            return Map.of(
                "status", "success",
                "message", "QueueLess connected to MySQL successfully!",
                "database", connection.getCatalog()
            );

        } catch (SQLException e) {

            return Map.of(
                "status", "error",
                "message", "Database connection failed"
            );
        }
    }
}
