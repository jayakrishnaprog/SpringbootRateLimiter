package com.jaya.demo.ratelimiter;

import org.springframework.stereotype.Service;

import java.util.concurrent.ConcurrentHashMap;

@Service
public class RateLimiterService {

    private ConcurrentHashMap<String , Integer> requestCounts = new ConcurrentHashMap<>();

    public boolean allowRequest(String userId) {

        requestCounts.compute(userId,
                (key, value) -> (value == null) ? 1 : value + 1);

        int count = requestCounts.get(userId);

        return count <= 5;
    }
}
