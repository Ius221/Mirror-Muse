package com.example.ayush.project.MirrorAndMuse.modules.serviceManagement;

import com.example.ayush.project.MirrorAndMuse.common.annotation.ApiMessage;
import com.example.ayush.project.MirrorAndMuse.common.responses.EmptyPayload;
import com.example.ayush.project.MirrorAndMuse.common.validation.OnCreate;
import com.example.ayush.project.MirrorAndMuse.modules.serviceManagement.dto.ServiceRequest;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserRequest;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("services")
@AllArgsConstructor
public class ServiceController {
    private final ServiceService serviceService;

    @PostMapping("admin")
    @ApiMessage("Serviced Added successfully")
    public ResponseEntity<EmptyPayload> addService(
            @Validated(OnCreate.class) @RequestBody ServiceRequest serviceRequest
    ) {
        serviceService.addService(serviceRequest);
        return new ResponseEntity<>(HttpStatus.OK);
    }
}
