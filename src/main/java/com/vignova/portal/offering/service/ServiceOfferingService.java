package com.vignova.portal.offering.service;

import com.vignova.portal.common.exception.ResourceNotFoundException;
import com.vignova.portal.offering.dto.ServiceOfferingRequest;
import com.vignova.portal.offering.model.ServiceOffering;
import com.vignova.portal.offering.repository.ServiceOfferingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ServiceOfferingService {

    private final ServiceOfferingRepository serviceOfferingRepository;

    public ServiceOfferingService(ServiceOfferingRepository serviceOfferingRepository) {
        this.serviceOfferingRepository = serviceOfferingRepository;
    }

    public List<ServiceOffering> listActive() {
        return serviceOfferingRepository.findByActiveTrueOrderByDisplayOrderAsc();
    }

    public List<ServiceOffering> listAll() {
        return serviceOfferingRepository.findAll();
    }

    @Transactional
    public ServiceOffering create(ServiceOfferingRequest request) {
        ServiceOffering offering = new ServiceOffering();
        applyRequest(offering, request);
        return serviceOfferingRepository.save(offering);
    }

    @Transactional
    public ServiceOffering update(Long id, ServiceOfferingRequest request) {
        ServiceOffering offering = getById(id);
        applyRequest(offering, request);
        return serviceOfferingRepository.save(offering);
    }

    @Transactional
    public void setActive(Long id, boolean active) {
        ServiceOffering offering = getById(id);
        offering.setActive(active);
        serviceOfferingRepository.save(offering);
    }

    @Transactional
    public void delete(Long id) {
        if (!serviceOfferingRepository.existsById(id)) {
            throw new ResourceNotFoundException("Service offering", id);
        }
        serviceOfferingRepository.deleteById(id);
    }

    private ServiceOffering getById(Long id) {
        return serviceOfferingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service offering", id));
    }

    private void applyRequest(ServiceOffering offering, ServiceOfferingRequest request) {
        offering.setTitle(request.getTitle());
        offering.setDescription(request.getDescription());
        offering.setPipelineStage(request.getPipelineStage());
        offering.setDisplayOrder(request.getDisplayOrder());
    }
}
