package com.Library.LibraryManagement.service;

import com.Library.LibraryManagement.dto.LoginRequestDto;
import com.Library.LibraryManagement.dto.LoginResponseDto;
import com.Library.LibraryManagement.dto.RegisterRequestDto;
import com.Library.LibraryManagement.jwt.JwtService;
import com.Library.LibraryManagement.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import com.Library.LibraryManagement.entity.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthenticationService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtService jwtService;

    public User registerNoramlUser(RegisterRequestDto registerRequestDto){

        if(userRepository.findByUsername(registerRequestDto.getUsername()).isPresent()){
            throw new RuntimeException("user already register");
        }
        Set<String> roles = new HashSet<>();
        roles.add("ROLE_USER");

        User user = new User();
        user.setUsername(registerRequestDto.getUsername());
        user.setEmail(registerRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDto.getPassword()));
        user.setRoles(roles);

        return userRepository.save(user);
    }
    public User registerAdminUser(RegisterRequestDto registerRequestDto) {

        if (userRepository.findByUsername(registerRequestDto.getUsername()).isPresent()) {
            throw new RuntimeException("User already registered");
        }
        User user = new User();

        user.setUsername(registerRequestDto.getUsername());
        user.setEmail(registerRequestDto.getEmail());
        user.setPassword(passwordEncoder.encode(registerRequestDto.getPassword()));

        user.setRoles(Set.of("ROLE_ADMIN"));

        return userRepository.save(user);
    }

    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequestDto.getUsername(),
                        loginRequestDto.getPassword()
                )
        );

        User user = userRepository.findByUsername(authentication.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));

        String token = jwtService.generateToken(user.getUsername());

        return LoginResponseDto.builder()
                .token(token)
                .username(user.getUsername())
                .roles(user.getRoles())
                .build();
    }



}
