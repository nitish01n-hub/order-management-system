package com.nitish.orders.auth.dto;

public class UserProfileResponse {
    private String email;
    private String role;

    public UserProfileResponse(String email, String role) {
        this.email = email;
        this.role = role;
    }

    public String getEmail() { return email; }
    public String getRole() { return role; }
}
