package com.pgmanagement.authservice.service;

import com.pgmanagement.authservice.dto.UserResponse;
import com.pgmanagement.authservice.exception.AuthExceptions.UserNotFoundException;
import com.pgmanagement.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public UserResponse getById(Long userId) {
        return userRepository.findById(userId)
                .map(user -> new UserResponse(user.getId(), user.getName(), user.getRole()))
                .orElseThrow(UserNotFoundException::new);
    }
}