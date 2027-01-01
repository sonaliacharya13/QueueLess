
package com.queueless.backend.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.queueless.backend.dto.ServiceRequest;
import com.queueless.backend.dto.ServiceResponse;
import com.queueless.backend.repository.ServiceRepository;

@org.springframework.stereotype.Service
public class ServiceManagementService {

    private final ServiceRepository serviceRepository;

    public ServiceManagementService(
            ServiceRepository serviceRepository) {
        this.serviceRepository = serviceRepository;
    }

    @Transactional(readOnly = true)
    public List<ServiceResponse> getActiveServices() {
        return serviceRepository.findByActiveTrue()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public List<ServiceResponse> getAllServices() {
        return serviceRepository.findAll()
            .stream()
            .map(this::toResponse)
            .toList();
    }

    @Transactional(readOnly = true)
    public ServiceResponse getServiceById(Long id) {
        return toResponse(findService(id));
    }

    @Transactional
    public ServiceResponse createService(ServiceRequest request) {
        com.queueless.backend.entity.Service service =
            new com.queueless.backend.entity.Service();

        service.setName(request.name().trim());
        service.setDescription(request.description());

        return toResponse(serviceRepository.save(service));
    }

    @Transactional
    public ServiceResponse updateService(
            Long id, ServiceRequest request) {

        com.queueless.backend.entity.Service service =
            findService(id);

        service.setName(request.name().trim());
        service.setDescription(request.description());

        return toResponse(serviceRepository.save(service));
    }

    @Transactional
    public ServiceResponse updateStatus(
            Long id, boolean active) {

        com.queueless.backend.entity.Service service =
            findService(id);

        service.setActive(active);

        return toResponse(serviceRepository.save(service));
    }

    @Transactional
    public void deleteService(Long id) {
        com.queueless.backend.entity.Service service =
            findService(id);

        if (!service.getQueues().isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Cannot delete a service that has queue records. Deactivate it instead."
            );
        }

        serviceRepository.delete(service);
    }

    private com.queueless.backend.entity.Service findService(
            Long id) {

        return serviceRepository.findById(id)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Service not found"
                )
            );
    }

    private ServiceResponse toResponse(
            com.queueless.backend.entity.Service service) {

        return new ServiceResponse(
            service.getId(),
            service.getName(),
            service.getDescription(),
            service.isActive()
        );
    }
}
