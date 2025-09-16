package es.jose.microservicio.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class UserController {

    @GetMapping("/api/whoami")
    public Map<String, Object> whoAmI(@AuthenticationPrincipal UserDetails user) {
        if(user == null) {
            return Map.of("username", null);
        }
        return Map.of(
            "username", user.getUsername(),
            "roles", user.getAuthorities()
        );
    }
}
