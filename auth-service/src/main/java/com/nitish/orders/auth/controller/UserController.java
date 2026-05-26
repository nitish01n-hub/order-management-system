package com.nitish.orders.auth.controller;

import com.nitish.orders.auth.dto.UserProfileResponse;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @GetMapping("/profile")
    public UserProfileResponse getProfile(Authentication authentication) {
        return new UserProfileResponse(
                authentication.getName(),
                authentication.getAuthorities().iterator().next().getAuthority()
        );
    }
}
