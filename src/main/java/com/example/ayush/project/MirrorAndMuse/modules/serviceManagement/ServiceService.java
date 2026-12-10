package com.example.ayush.project.MirrorAndMuse.modules.serviceManagement;

import com.example.ayush.project.MirrorAndMuse.common.responses.ListResponse;
import com.example.ayush.project.MirrorAndMuse.modules.serviceManagement.dto.ServiceRequest;
import com.example.ayush.project.MirrorAndMuse.modules.serviceManagement.dto.ServiceResponse;

public interface ServiceService {
    void addService(ServiceRequest serviceRequest);

    ServiceResponse getSingleService(String serviceId);

    ServiceResponse updateService(String serviceId, ServiceRequest serviceRequest);

    void deleteService(String serviceId);

    ListResponse<ServiceResponse> getListOfServices(String search, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);
}
