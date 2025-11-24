package com.portfolio.visitorcounter.controller;

import com.portfolio.visitorcounter.dto.VisitorCountResponse;
import com.portfolio.visitorcounter.service.VisitorCounterService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/visitor")
public class VisitorCounterController {

    private static final Logger logger = LoggerFactory.getLogger(VisitorCounterController.class);

    private final VisitorCounterService visitorCounterService;

    public VisitorCounterController(VisitorCounterService visitorCounterService) {
        this.visitorCounterService = visitorCounterService;
    }

    @PostMapping("/increment")
    public ResponseEntity<VisitorCountResponse> incrementVisitor() {
        try {
            Long count = visitorCounterService.incrementAndGetCount();
            VisitorCountResponse response = new VisitorCountResponse(count, "Visitor count incremented successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error incrementing visitor count", e);
            VisitorCountResponse response = new VisitorCountResponse(0L, "Failed to increment visitor count");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/count")
    public ResponseEntity<VisitorCountResponse> getVisitorCount() {
        try {
            Long count = visitorCounterService.getCount();
            VisitorCountResponse response = new VisitorCountResponse(count, "Visitor count retrieved successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error getting visitor count", e);
            VisitorCountResponse response = new VisitorCountResponse(0L, "Failed to get visitor count");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @DeleteMapping("/reset")
    public ResponseEntity<VisitorCountResponse> resetVisitorCount() {
        try {
            visitorCounterService.resetCount();
            VisitorCountResponse response = new VisitorCountResponse(0L, "Visitor count reset successfully");
            return ResponseEntity.ok(response);
        } catch (Exception e) {
            logger.error("Error resetting visitor count", e);
            VisitorCountResponse response = new VisitorCountResponse(0L, "Failed to reset visitor count");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(response);
        }
    }

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("Visitor Counter API is running");
    }
}
