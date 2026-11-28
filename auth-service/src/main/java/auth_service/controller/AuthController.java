package auth_service.controller;

import auth_service.LoginRequest;
import auth_service.util.JwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody LoginRequest request) {

        if ("admin".equals(request.getUsername())
                && "admin123".equals(request.getPassword())) {

            String token = JwtUtil.generateToken(request.getUsername());

            return Map.of(
                    "message", "Login successful",
                    "token", token
            );
        }

        return Map.of(
                "message", "Invalid username or password"
        );
    }
}