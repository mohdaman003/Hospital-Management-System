package io.github.amanullah.hospitalsystem.dto;
import lombok.Data;


@Data
public class RegisterRequest {
    private String username;
    private String password;
    private java.util.List<String> roles;
    // getters/setters
}