package fr.simplon.domedespuys.service;

import fr.simplon.domedespuys.dto.JwtResponse;
import fr.simplon.domedespuys.dto.UserPostDTO;
import fr.simplon.domedespuys.entity.User;
import fr.simplon.domedespuys.security.JwtService;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class JwtAuthenticatorService {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public JwtResponse authenticate(UserPostDTO dto) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(dto.email, dto.password));

        User user = (User) authentication.getPrincipal();
        String token = jwtService.generateToken(user);
        return new JwtResponse(token);
    }

}
