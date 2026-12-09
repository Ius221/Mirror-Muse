package com.example.ayush.project.MirrorAndMuse.modules.serviceManagement;

import com.example.ayush.project.MirrorAndMuse.common.exceptions.ApiException;
import com.example.ayush.project.MirrorAndMuse.modules.serviceManagement.dto.ServiceRequest;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ServiceServiceImpl implements ServiceService {

    private final ServiceRepository serviceRepository;
    private final ModelMapper modelMapper;

    @Override
    public void addService(ServiceRequest serviceRequest) {
        ServiceEntity service = serviceRepository.findByName(serviceRequest.getName()).orElse(null);
        if (service != null) throw new ApiException("Service already present with the given name");

        service = modelMapper.map(serviceRequest, ServiceEntity.class);

        serviceRepository.save(service);
    }
}
