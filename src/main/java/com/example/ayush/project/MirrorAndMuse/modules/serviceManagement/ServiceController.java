package com.example.ayush.project.MirrorAndMuse.modules.serviceManagement;

import com.example.ayush.project.MirrorAndMuse.common.annotation.ApiMessage;
import com.example.ayush.project.MirrorAndMuse.common.config.AppConstants;
import com.example.ayush.project.MirrorAndMuse.common.responses.EmptyPayload;
import com.example.ayush.project.MirrorAndMuse.common.responses.ListResponse;
import com.example.ayush.project.MirrorAndMuse.common.validation.OnCreate;
import com.example.ayush.project.MirrorAndMuse.common.validation.OnUpdate;
import com.example.ayush.project.MirrorAndMuse.modules.serviceManagement.dto.ServiceRequest;
import com.example.ayush.project.MirrorAndMuse.modules.serviceManagement.dto.ServiceResponse;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserRequest;
import com.example.ayush.project.MirrorAndMuse.modules.user.dto.UserResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("services")
@AllArgsConstructor
public class ServiceController {
    private final ServiceService serviceService;

    @GetMapping()
    @ApiMessage("Successfully fetch all List Response of Services")
    public ResponseEntity<ListResponse<ServiceResponse>> showListOfServices(
            @RequestParam(name = "search", required = false) String search,
            @RequestParam(name = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER) Integer pageNumber,
            @RequestParam(name = "pageSize", defaultValue = AppConstants.PAGE_SIZE) Integer pageSize,
            @RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_BY) String sortBy,
            @RequestParam(name = "sortOrder", defaultValue = AppConstants.SORT_ORDER) String sortOrder

    ) {
        ListResponse<ServiceResponse> response = serviceService.getListOfServices(search, pageNumber, pageSize, sortBy, sortOrder);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }

    @GetMapping("{serviceId}")
    public ResponseEntity<ServiceResponse> showSingleService(@PathVariable String serviceId) {
        ServiceResponse serviceResponse = serviceService.getSingleService(serviceId);
        return new ResponseEntity<>(serviceResponse, HttpStatus.OK);
    }

    @PostMapping("admin")
    @ApiMessage("Serviced Added successfully")
    public ResponseEntity<EmptyPayload> addService(
            @Validated(OnCreate.class) @RequestBody ServiceRequest serviceRequest
    ) {
        serviceService.addService(serviceRequest);
        return new ResponseEntity<>(HttpStatus.OK);
    }

    @PutMapping("{serviceId}")
    public ResponseEntity<ServiceResponse> updateService(
            @Validated(OnUpdate.class) @RequestBody ServiceRequest serviceRequest,
            @PathVariable String serviceId
    ) {
        ServiceResponse serviceResponse = serviceService.updateService(serviceId, serviceRequest);
        return new ResponseEntity<>(serviceResponse, HttpStatus.OK);
    }

    @DeleteMapping("{serviceId}")
    @ApiMessage("Service deleted successfully")
    public ResponseEntity<EmptyPayload> deleteService(@PathVariable String serviceId) {
        serviceService.deleteService(serviceId);
        return new ResponseEntity<>(HttpStatus.OK);
    }

}
