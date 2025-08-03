package com.example.finance.service.impl;

import com.example.finance.dto.HttpApiResponse;
import com.example.finance.dto.UserRequestDto;
import com.example.finance.dto.UserResponseDto;
import com.example.finance.model.Users;
import com.example.finance.repository.UserRepository;
import com.example.finance.service.UserService;
import com.example.finance.service.mapper.UserMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final BCryptPasswordEncoder passwordEncoder;

    @Override
    public HttpApiResponse<UserResponseDto> createUser(UserRequestDto dto) {
        if (userRepository.existsByEmail(dto.getEmail()))
            return HttpApiResponse.<UserResponseDto>builder()
                    .message("User with this email already exists")
                    .responseCode(HttpStatus.BAD_REQUEST.value())
                    .status(HttpStatus.BAD_REQUEST)
                    .success(false)
                    .build();

        Users entity = userMapper.toEntity(dto);
        entity.setPassword(passwordEncoder.encode(dto.getPassword()));

        Users users = userRepository.save(entity);

        return HttpApiResponse.<UserResponseDto>builder()
                .content(userMapper.toDto(users))
                .message("Successfully saved")
                .responseCode(HttpStatus.CREATED.value())
                .status(HttpStatus.CREATED)
                .success(true)
                .build();
    }

    @Override
    public HttpApiResponse<UserResponseDto> getUserById(Integer id) {
        Users users = userRepository.findById(id).orElseThrow(
                ()-> new EntityNotFoundException(String.format("User with %d id is not found", id))
        );

        return HttpApiResponse.<UserResponseDto>builder()
                .success(true)
                .status(HttpStatus.OK)
                .responseCode(HttpStatus.OK.value())
                .message("OK")
                .content(userMapper.toDto(users))
                .build();
    }

    @Override
    public HttpApiResponse<UserResponseDto> updateUserById(Integer id, UserRequestDto dto) {
        Users users = userRepository.findById(id).orElseThrow(
                ()-> new EntityNotFoundException(String.format("User with %d id is not found", id))
        );

        Users updated = userMapper.updateFields(users, dto);
        Users saved = userRepository.save(updated);

        return HttpApiResponse.<UserResponseDto>builder()
                .content(userMapper.toDto(saved))
                .message("Successfully updated")
                .responseCode(HttpStatus.OK.value())
                .status(HttpStatus.OK)
                .success(true)
                .build();
    }

    @Override
    public HttpApiResponse<UserResponseDto> deleteUserById(Integer id) {
        Users users = userRepository.findById(id).orElseThrow(
                ()-> new EntityNotFoundException(String.format("User with %d id is not found", id))
        );

        userRepository.delete(users);

        return HttpApiResponse.<UserResponseDto>builder()
                .success(true)
                .responseCode(HttpStatus.OK.value())
                .status(HttpStatus.OK)
                .message("Successfully deleted")
                .build();
    }
}
