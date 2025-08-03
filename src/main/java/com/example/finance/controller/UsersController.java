package com.example.finance.controller;

import com.example.finance.service.UserService;
import com.example.finance.dto.HttpApiResponse;
import com.example.finance.dto.UserRequestDto;
import com.example.finance.dto.UserResponseDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/users")
public class UsersController {

    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<HttpApiResponse<UserResponseDto>> createUser(@RequestBody @Valid UserRequestDto dto){
        HttpApiResponse<UserResponseDto> response = userService.createUser(dto);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    @GetMapping
    public ResponseEntity<HttpApiResponse<UserResponseDto>> getUserById(@RequestParam("userId") Integer id){
        HttpApiResponse<UserResponseDto> response = userService.getUserById(id);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    @PutMapping
    public ResponseEntity<HttpApiResponse<UserResponseDto>> updateUserById(
            @RequestParam("userId") Integer id,
            @RequestBody UserRequestDto dto
    ){
        HttpApiResponse<UserResponseDto> response = userService.updateUserById(id, dto);
        return ResponseEntity.status(response.getStatus()).body(response);
    }

    @DeleteMapping
    public ResponseEntity<HttpApiResponse<UserResponseDto>> deleteUserById(@RequestParam("userId") Integer id){
        HttpApiResponse<UserResponseDto> response = userService.deleteUserById(id);
        return ResponseEntity.status(response.getStatus()).body(response);
    }
}
