package com.example.ayush.project.MirrorAndMuse.modules.user;

import com.example.ayush.project.MirrorAndMuse.common.annotation.ApiMessage;
import com.example.ayush.project.MirrorAndMuse.common.responses.EmptyPayload;
import com.example.ayush.project.MirrorAndMuse.common.validation.OnCreate;
import com.example.ayush.project.MirrorAndMuse.common.validation.OnUpdate;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserRequest;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("users")
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("{userId}")
    public ResponseEntity<UserResponse> showSingleUser(@PathVariable String userId) {
        UserResponse user = userService.getSingleUser(userId);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @PostMapping
    @ApiMessage("User created successfully")
    public ResponseEntity<EmptyPayload> createUser(
            @Validated(OnCreate.class) @RequestBody UserRequest userRequest
    ) {
        userService.createUser(userRequest);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("{userId}")
    public ResponseEntity<UserResponse> updateUser(
            @Validated(OnUpdate.class) @RequestBody UserRequest userRequest,
            @PathVariable String userId
    ) {
        UserResponse userResponse = userService.updateUser(userId, userRequest);
        return new ResponseEntity<>(userResponse, HttpStatus.OK);
    }

    @DeleteMapping("{userId}")
    @ApiMessage("User deleted successfully")
    public ResponseEntity<EmptyPayload> deleteUser(@PathVariable String userId) {
        userService.deleteUser(userId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    // Barber Things

}
