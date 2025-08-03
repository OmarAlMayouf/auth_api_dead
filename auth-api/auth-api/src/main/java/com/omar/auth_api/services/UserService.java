package com.omar.auth_api.services;

import com.omar.auth_api.entities.User;
import com.omar.auth_api.repository.UserRepository;

import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@FieldDefaults(level = AccessLevel.PRIVATE)
@RequiredArgsConstructor
public class UserService {

    final UserRepository userRepository;

    public List<User> allUsers() {

        List<User> users = new ArrayList<>();
        return userRepository.findAll();
//        return users;
    }
}
