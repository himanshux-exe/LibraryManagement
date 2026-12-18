package com.Library.LibraryManagement.controller;

import com.Library.LibraryManagement.dto.LoginRequestDto;
import com.Library.LibraryManagement.dto.LoginResponseDto;
import com.Library.LibraryManagement.dto.RegisterRequestDto;
import com.Library.LibraryManagement.entity.User;
import com.Library.LibraryManagement.service.AuthenticationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    private AuthenticationService authenticationService;

    @PostMapping("/register-user")
    public ResponseEntity<User> registerNormalUser(@RequestBody RegisterRequestDto registerRequestDto){
        return ResponseEntity.ok(authenticationService.registerNoramlUser(registerRequestDto));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDto> login(@RequestBody LoginRequestDto loginRequestDto){
        return ResponseEntity.ok(authenticationService.login(loginRequestDto));
    }


}
