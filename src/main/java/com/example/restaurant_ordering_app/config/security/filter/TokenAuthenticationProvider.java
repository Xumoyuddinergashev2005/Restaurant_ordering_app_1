package com.example.restaurant_ordering_app.config.security.filter;

import com.example.restaurant_ordering_app.entity.User.User;
import com.example.restaurant_ordering_app.exception.InvalidTokenException;
import com.example.restaurant_ordering_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TokenAuthenticationProvider implements AuthenticationProvider {

    private final UserRepository userRepository;

    @Override
    public Authentication authenticate(Authentication authentication) {
        String token = authentication.getCredentials().toString();

        User user = userRepository.findByToken(token)
                .orElseThrow(() -> new InvalidTokenException("Invalid Token"));


        if(!user.getIsActive()){
            throw new InvalidTokenException("User is blocked");
        }

        TokenAuthentication auth = new TokenAuthentication(token);
        auth.setUser(user);
        auth.setAuthenticated(true);
        return auth;
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return TokenAuthentication.class.isAssignableFrom(authentication);
    }
}