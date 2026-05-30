package com.jaya.demo.ratelimiter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api")
public class RateLimiterController {

    @Autowired
    private RateLimiterService rateLimiterService;

    @GetMapping("/ratelimiter/v1")
    public String hello(HttpServletRequest httpServletRequest){
        String userIp = httpServletRequest.getRemoteAddr();

        boolean isAllowed =
                rateLimiterService.allowRequest(userIp);

        if(!isAllowed) {
            return "Rate limit exceeded! NOT Allowed for the USER";
        }

        return "Request Allowed for the USER";
    }
}
