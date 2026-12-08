package fr.simplon.domedespuys.controller;

import fr.simplon.domedespuys.dto.JwtResponse;
import fr.simplon.domedespuys.dto.LoginDTO;
import fr.simplon.domedespuys.service.JwtAuthenticatorService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class SecurityController {

    private final JwtAuthenticatorService jwtAuthenticatorService;

    @PostMapping("/api/login")
    public JwtResponse login(@Valid @RequestBody LoginDTO dto) {
        return jwtAuthenticatorService.authenticate(dto);
    }

}
