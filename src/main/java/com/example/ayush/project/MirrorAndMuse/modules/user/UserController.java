package com.example.ayush.project.MirrorAndMuse.modules.user;

import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserRequest;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/v1/users")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<String> createUser(@Valid @RequestBody UserRequest userRequest){

        userService.createUser(userRequest);

        return new ResponseEntity<>("profile created successfully",HttpStatus.OK);
    }
}
