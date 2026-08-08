package com.vignova.portal.casestudy.controller;

import com.vignova.portal.casestudy.dto.CaseStudyResponse;
import com.vignova.portal.casestudy.model.Industry;
import com.vignova.portal.casestudy.service.CaseStudyService;
import com.vignova.portal.common.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/case-studies")
public class CaseStudyController {

    private final CaseStudyService caseStudyService;

    public CaseStudyController(CaseStudyService caseStudyService) {
        this.caseStudyService = caseStudyService;
    }

    @GetMapping
    public ApiResponse<List<CaseStudyResponse>> listPublished(@RequestParam(required = false) Industry industry) {
        List<CaseStudyResponse> studies = caseStudyService.listPublished(industry).stream()
                .map(CaseStudyResponse::from)
                .toList();
        return ApiResponse.of(studies);
    }
}
