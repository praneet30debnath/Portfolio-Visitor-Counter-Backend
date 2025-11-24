package com.portfolio.visitorcounter.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class VisitorCounterService {

    private static final Logger logger = LoggerFactory.getLogger(VisitorCounterService.class);
    private static final String VISITOR_COUNT_KEY = "portfolio:visitor:count";

    private final RedisTemplate<String, Long> redisTemplate;

    public VisitorCounterService(RedisTemplate<String, Long> redisTemplate) {
        this.redisTemplate = redisTemplate;
    }

    public Long incrementAndGetCount() {
        try {
            Long count = redisTemplate.opsForValue().increment(VISITOR_COUNT_KEY);
            logger.info("Visitor count incremented to: {}", count);
            return count != null ? count : 0L;
        } catch (Exception e) {
            logger.error("Error incrementing visitor count", e);
            throw new RuntimeException("Failed to increment visitor count", e);
        }
    }

    public Long getCount() {
        try {
            Long count = redisTemplate.opsForValue().get(VISITOR_COUNT_KEY);
            logger.info("Current visitor count: {}", count);
            return count != null ? count : 0L;
        } catch (Exception e) {
            logger.error("Error getting visitor count", e);
            throw new RuntimeException("Failed to get visitor count", e);
        }
    }

    public void resetCount() {
        try {
            redisTemplate.delete(VISITOR_COUNT_KEY);
            logger.info("Visitor count reset");
        } catch (Exception e) {
            logger.error("Error resetting visitor count", e);
            throw new RuntimeException("Failed to reset visitor count", e);
        }
    }
}
