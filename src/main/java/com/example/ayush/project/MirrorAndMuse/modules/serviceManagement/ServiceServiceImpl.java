package com.example.ayush.project.MirrorAndMuse.modules.serviceManagement;

import com.example.ayush.project.MirrorAndMuse.common.exceptions.ApiException;
import com.example.ayush.project.MirrorAndMuse.common.exceptions.ResourceNotFoundException;
import com.example.ayush.project.MirrorAndMuse.common.responses.ListResponse;
import com.example.ayush.project.MirrorAndMuse.modules.serviceManagement.dto.ServiceRequest;
import com.example.ayush.project.MirrorAndMuse.modules.serviceManagement.dto.ServiceResponse;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class ServiceServiceImpl implements ServiceService {

    private final ServiceRepository serviceRepository;
    private final ModelMapper modelMapper;

    private static final Set<String> SORTABLE = Set.of("price", "duration", "isActive", "name", "createdAt", "updatedAt");

    @Override
    public ListResponse<ServiceResponse> getListOfServices(
            String search, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder
    ) {
        String normalizedSortBy = normalizeSortBy(sortBy);

        if (!SORTABLE.contains(normalizedSortBy))
            throw new ApiException("Invalid sortBy field: " + sortBy);

        String normalizedSortOrder = sortOrder == null ? "desc" : sortOrder.trim().toLowerCase();
        if (!normalizedSortOrder.equals("asc") && !normalizedSortOrder.equals("desc"))
            throw new ApiException("Invalid sortOrder: " + sortOrder + ". Use 'asc' or 'desc'.");

        Sort sortByAndOrder = "asc".equals(normalizedSortOrder)
                ? Sort.by(normalizedSortBy).ascending()
                : Sort.by(normalizedSortBy).descending();

        Pageable pageable = PageRequest.of(pageNumber, pageSize, sortByAndOrder);

        Page<ServiceEntity> serviceEntityPage = (search == null || search.isBlank())
                ? serviceRepository.findAll(pageable)
                : serviceRepository.searchNameAndDescription(search, pageable);

        List<ServiceResponse> serviceResponses = serviceEntityPage.getContent()
                .stream()
                .map(serviceEntity -> modelMapper.map(serviceEntity, ServiceResponse.class))
                .collect(Collectors.toList());

        return new ListResponse<>(
                serviceResponses,
                serviceEntityPage.getNumber(),
                serviceEntityPage.getSize(),
                serviceEntityPage.getTotalElements(),
                serviceEntityPage.getSort(),
                serviceEntityPage.getTotalPages(),
                serviceEntityPage.isLast()
        );
    }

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

    private String normalizeSortBy(String sortBy) {
        if (sortBy == null || sortBy.isBlank())
            return "createdAt";

        String value = sortBy.trim();
        return switch (value) {
            case "is_active", "isActive" -> "isActive";
            case "created_at", "createdAt" -> "createdAt";
            case "updated_at", "updatedAt" -> "updatedAt";
            default -> value;
        };
    }
}
