package com.example.ayush.project.MirrorAndMuse.modules.user;

import com.example.ayush.project.MirrorAndMuse.common.exceptions.ApiException;
import com.example.ayush.project.MirrorAndMuse.common.exceptions.ResourceNotFoundException;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserRequest;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserResponse;
import com.example.ayush.project.MirrorAndMuse.modules.user.enums.Roles;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public void createUser(UserRequest userRequest) {

        userRepository.findByEmail(userRequest.getEmail())
                .orElseThrow(
                        () -> new ApiException("User already present with the same email")
                );

        User user = modelMapper.map(userRequest, User.class);
        user.setRoles(Roles.USER);
        userRepository.save(user);
    }

    @Override
    public UserResponse getSingleUser(String userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "userId"));

        return modelMapper.map(user, UserResponse.class);
    }

    @Override
    public UserResponse updateUser(
            String userId,
            UserRequest userRequest
    ) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User", "user Id"));

        if (userRequest.getName() != null) user.setName(userRequest.getName());
        if (userRequest.getAge() != null) user.setAge(userRequest.getAge());
        if (userRequest.getEmail() != null) {
            userRepository.findByEmail(userRequest.getEmail()).orElseThrow(
                    () -> new ApiException("User already present with the same email"));
            user.setEmail(userRequest.getEmail());
        }
        if (userRequest.getGender() != null) user.setGender(userRequest.getGender());
        if (userRequest.getPhoneNumber() != null) user.setPhoneNumber(userRequest.getPhoneNumber());

        User updatedUser = userRepository.save(user);

        return modelMapper.map(updatedUser, UserResponse.class);
    }
}
