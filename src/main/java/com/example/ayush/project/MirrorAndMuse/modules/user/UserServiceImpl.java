package com.example.ayush.project.MirrorAndMuse.modules.user;

import com.example.ayush.project.MirrorAndMuse.common.exceptions.ApiException;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserRequest;
import com.example.ayush.project.MirrorAndMuse.modules.user.enums.Roles;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    @Override
    public void createUser(UserRequest userRequest) {

        User presentedUser = userRepository.findByEmail(userRequest.getEmail()).orElse(null);
        if (presentedUser != null)
            throw new ApiException("User already present with the same email");

        User user = modelMapper.map(userRequest, User.class);

        user.setRoles(Roles.USER);

        userRepository.save(user);
    }
}
