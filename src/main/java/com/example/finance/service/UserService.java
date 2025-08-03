package com.example.finance.service;

import com.example.finance.dto.HttpApiResponse;
import com.example.finance.dto.UserRequestDto;
import com.example.finance.dto.UserResponseDto;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

    HttpApiResponse<UserResponseDto> createUser(UserRequestDto dto);
    HttpApiResponse<UserResponseDto> getUserById(Integer id);
    HttpApiResponse<UserResponseDto> updateUserById(Integer id, UserRequestDto dto);
    HttpApiResponse<UserResponseDto> deleteUserById(Integer id);

}
