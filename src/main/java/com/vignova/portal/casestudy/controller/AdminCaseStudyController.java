package com.vignova.portal.casestudy.controller;

import com.vignova.portal.casestudy.dto.CaseStudyRequest;
import com.vignova.portal.casestudy.dto.CaseStudyResponse;
import com.vignova.portal.casestudy.model.CaseStudy;
import com.vignova.portal.casestudy.service.CaseStudyService;
import com.vignova.portal.common.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/case-studies")
@PreAuthorize("hasRole('ADMIN')")
public class AdminCaseStudyController {

    private final CaseStudyService caseStudyService;

    public AdminCaseStudyController(CaseStudyService caseStudyService) {
        this.caseStudyService = caseStudyService;
    }

    @GetMapping
    public ApiResponse<List<CaseStudyResponse>> listAll() {
        return ApiResponse.of(caseStudyService.listAll().stream().map(CaseStudyResponse::from).toList());
    }

    @PostMapping
    public ApiResponse<CaseStudyResponse> create(@Valid @RequestBody CaseStudyRequest request) {
        CaseStudy c = caseStudyService.create(request);
        return ApiResponse.of(CaseStudyResponse.from(c));
    }

    @PutMapping("/{id}")
    public ApiResponse<CaseStudyResponse> update(@PathVariable Long id, @Valid @RequestBody CaseStudyRequest request) {
        CaseStudy c = caseStudyService.update(id, request);
        return ApiResponse.of(CaseStudyResponse.from(c));
    }

    @PutMapping("/{id}/publish")
    public ApiResponse<String> publish(@PathVariable Long id) {
        caseStudyService.setPublished(id, true);
        return ApiResponse.of("Case study published.");
    }

    @PutMapping("/{id}/unpublish")
    public ApiResponse<String> unpublish(@PathVariable Long id) {
        caseStudyService.setPublished(id, false);
        return ApiResponse.of("Case study unpublished.");
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> delete(@PathVariable Long id) {
        caseStudyService.delete(id);
        return ApiResponse.of("Case study deleted.");
    }
}
