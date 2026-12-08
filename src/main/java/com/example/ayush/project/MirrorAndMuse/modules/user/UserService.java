package com.example.ayush.project.MirrorAndMuse.modules.user;

import com.example.ayush.project.MirrorAndMuse.modules.barber.dto.BarberRequest;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserRequest;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserResponse;
import jakarta.validation.Valid;

public interface UserService {
    void createUser(@Valid UserRequest userRequest);

    UserResponse getSingleUser(String userId);

    UserResponse updateUser(String userId, @Valid UserRequest userRequest);

    void deleteUser(String userId);
}
