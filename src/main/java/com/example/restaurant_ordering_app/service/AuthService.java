package com.example.restaurant_ordering_app.service;

import com.example.restaurant_ordering_app.dto.request.UserLoginDto;
import com.example.restaurant_ordering_app.dto.request.UserRegisterDto;
import com.example.restaurant_ordering_app.dto.response.TokenResponse;
import com.example.restaurant_ordering_app.entity.User.User;
import com.example.restaurant_ordering_app.entity.User.UserRole;
import com.example.restaurant_ordering_app.exception.AlreadyExistException;
import com.example.restaurant_ordering_app.exception.BadCredentialsException;
import com.example.restaurant_ordering_app.exception.NotFoundException;
import com.example.restaurant_ordering_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder encoder;
    private final Random random;


    public void register(UserRegisterDto dto) {

        if (userRepository.existsByEmail(dto.username())) {
            throw new AlreadyExistException("User with username " + dto.username() + " already exist");
        }

        User user = User.builder()
                .username(dto.username())
                .password(encoder.encode(dto.password()))
                .firstname(dto.firstname())
                .isActive(true)
                .email(dto.email())
                .role(UserRole.USER)
                .build();

        userRepository.save(user);
    }

    public TokenResponse login(UserLoginDto dto) {

        User user = userRepository.findByUsername(dto.username())
                .orElseThrow(() -> new NotFoundException("User not with email: " + dto.username()));

        if (user.getIsActive() == false) {
            throw new BadCredentialsException("User is not active");
        }

        if (!encoder.matches(dto.password(), user.getPassword())) {
            throw new BadCredentialsException("Invalid password or email");
        }

        String token = UUID.randomUUID().toString();

        user.setToken(token);
        User saveUser = userRepository.save(user);

        return TokenResponse.builder().token(token).id(saveUser.getId()).role(user.getRole().name()).build();
    }
}
