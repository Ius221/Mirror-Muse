package com.example.ayush.project.MirrorAndMuse.modules.serviceManagement;

import com.example.ayush.project.MirrorAndMuse.common.exceptions.ApiException;
import com.example.ayush.project.MirrorAndMuse.common.exceptions.ResourceNotFoundException;
import com.example.ayush.project.MirrorAndMuse.modules.serviceManagement.dto.ServiceRequest;
import com.example.ayush.project.MirrorAndMuse.modules.serviceManagement.dto.ServiceResponse;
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

    @Override
    public ServiceResponse getSingleService(String serviceId) {
        ServiceEntity serviceEntity = serviceRepository.findById(serviceId)
                .orElseThrow(() -> new ResourceNotFoundException("Service", "serviceId"));

        return modelMapper.map(serviceEntity, ServiceResponse.class);
    }

    @Override
    public ServiceResponse updateService(String serviceId, ServiceRequest serviceRequest) {
        ServiceEntity serviceEntity = serviceRepository.findById(serviceId)
                .orElseThrow(() -> new ResourceNotFoundException("Service", "serviceId"));

        if (serviceRequest.getName() != null) {
            ServiceEntity checkAvailability = serviceRepository.findByName(serviceRequest.getName()).orElse(null);
            if (checkAvailability != null)
                throw new ApiException("Service already present with this name");
            serviceEntity.setName(serviceRequest.getName());
        }
        if (serviceRequest.getIsActive() != null)
            serviceEntity.setIsActive(serviceRequest.getIsActive());

        if (serviceRequest.getDescription() != null)
            serviceEntity.setDescription(serviceRequest.getDescription());
        if (serviceRequest.getDuration() != null)
            serviceEntity.setDuration(serviceRequest.getDuration());
        if (serviceRequest.getPrice() != null)
            serviceEntity.setPrice(serviceRequest.getPrice().doubleValue());

        ServiceEntity updatedService = serviceRepository.save(serviceEntity);

        return modelMapper.map(updatedService, ServiceResponse.class);
    }

    @Override
    public void deleteService(String serviceId) {
        ServiceEntity serviceEntity = serviceRepository.findById(serviceId)
                .orElseThrow(() -> new ResourceNotFoundException("Service", "serviceId"));

        serviceRepository.delete(serviceEntity);
    }
}
