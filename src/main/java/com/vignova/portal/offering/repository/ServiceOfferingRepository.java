package com.vignova.portal.offering.repository;

import com.vignova.portal.offering.model.ServiceOffering;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ServiceOfferingRepository extends JpaRepository<ServiceOffering, Long> {
    List<ServiceOffering> findByActiveTrueOrderByDisplayOrderAsc();
}
