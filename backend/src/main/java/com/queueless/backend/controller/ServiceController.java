
package com.queueless.backend.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.queueless.backend.dto.ServiceRequest;
import com.queueless.backend.dto.ServiceResponse;
import com.queueless.backend.dto.ServiceStatusRequest;
import com.queueless.backend.service.ServiceManagementService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api")
public class ServiceController {

    private final ServiceManagementService serviceManagementService;

    public ServiceController(
            ServiceManagementService serviceManagementService) {
        this.serviceManagementService = serviceManagementService;
    }

    // Public: view active services
    @GetMapping("/services/active")
    public ResponseEntity<List<ServiceResponse>> getActiveServices() {
        return ResponseEntity.ok(
            serviceManagementService.getActiveServices()
        );
    }

    // Admin: view all services
    @GetMapping("/admin/services")
    public ResponseEntity<List<ServiceResponse>> getAllServices() {
        return ResponseEntity.ok(
            serviceManagementService.getAllServices()
        );
    }

    // Admin: view one service
    @GetMapping("/admin/services/{id}")
    public ResponseEntity<ServiceResponse> getServiceById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
            serviceManagementService.getServiceById(id)
        );
    }

    // Admin: create service
    @PostMapping("/admin/services")
    public ResponseEntity<ServiceResponse> createService(
            @Valid @RequestBody ServiceRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
            .body(serviceManagementService.createService(request));
    }

    // Admin: update service
    @PutMapping("/admin/services/{id}")
    public ResponseEntity<ServiceResponse> updateService(
            @PathVariable Long id,
            @Valid @RequestBody ServiceRequest request) {

        return ResponseEntity.ok(
            serviceManagementService.updateService(id, request)
        );
    }

    // Admin: activate or deactivate service
    @PatchMapping("/admin/services/{id}/status")
    public ResponseEntity<ServiceResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody ServiceStatusRequest request) {

        return ResponseEntity.ok(
            serviceManagementService.updateStatus(
                id, request.active()
            )
        );
    }

    // Admin: delete service without queue records
    @DeleteMapping("/admin/services/{id}")
    public ResponseEntity<Void> deleteService(
            @PathVariable Long id) {

        serviceManagementService.deleteService(id);
        return ResponseEntity.noContent().build();
    }
}
