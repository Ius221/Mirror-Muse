package com.example.ayush.project.MirrorAndMuse.modules.barber;

import com.example.ayush.project.MirrorAndMuse.common.annotation.ApiMessage;
import com.example.ayush.project.MirrorAndMuse.common.responses.EmptyPayload;
import com.example.ayush.project.MirrorAndMuse.common.validation.OnCreate;
import com.example.ayush.project.MirrorAndMuse.common.validation.OnUpdate;
import com.example.ayush.project.MirrorAndMuse.modules.barber.dto.BarberRequest;
import com.example.ayush.project.MirrorAndMuse.modules.barber.dto.BarberResponse;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserBarberResponse;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("barbers")
@AllArgsConstructor
public class BarberController {

    private BarberService barberService;

    @GetMapping("{userId}")
    public ResponseEntity<UserBarberResponse> showSingleUser(@PathVariable String userId) {
        UserBarberResponse user = barberService.getBarberUser(userId);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @PostMapping()
    @ApiMessage("Barber create successfully")
    public ResponseEntity<EmptyPayload> createBarber(
            @Validated(OnCreate.class) @RequestBody BarberRequest barberRequest
    ) {
        barberService.createBarberUser(barberRequest);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("{userId}")
    @ApiMessage("Barber updated successfully")
    public ResponseEntity<UserBarberResponse> updateSingleBarberUser(
            @PathVariable String userId,
            @Validated(OnUpdate.class) @RequestBody BarberRequest barberRequest
    ) {
        UserBarberResponse user = barberService.updateSingleBarberUser(userId, barberRequest);
        return new ResponseEntity<>(user, HttpStatus.OK);
    }

    @DeleteMapping("{userId}")
    @ApiMessage("Barber deleted successfully")
    public ResponseEntity<EmptyPayload> deleteBarber(@PathVariable String userId) {
        barberService.deleteBarberUser(userId);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
