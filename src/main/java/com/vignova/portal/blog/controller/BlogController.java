package com.vignova.portal.blog.controller;

import com.vignova.portal.blog.dto.BlogCategoryResponse;
import com.vignova.portal.blog.dto.BlogPostDetailResponse;
import com.vignova.portal.blog.dto.BlogPostSummaryResponse;
import com.vignova.portal.blog.service.BlogService;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Public. Response shapes are plain (not ApiResponse-wrapped) to match
 * vignova-website/src/api/blog.js exactly — that frontend module was
 * written against this documented contract before this controller
 * existed, so this is the contract, not a shortcut.
 */
@RestController
@RequestMapping("/api/blog")
public class BlogController {

    private final BlogService blogService;

    public BlogController(BlogService blogService) {
        this.blogService = blogService;
    }

    @GetMapping("/posts")
    public List<BlogPostSummaryResponse> listPublished() {
        // First 50 published posts, newest first — pagination controls can be
        // added to this endpoint later without breaking the response shape.
        return blogService.listPublished(PageRequest.of(0, 50)).stream()
                .map(BlogPostSummaryResponse::from)
                .toList();
    }

    @GetMapping("/posts/{slug}")
    public BlogPostDetailResponse getBySlug(@PathVariable String slug) {
        return BlogPostDetailResponse.from(blogService.getPublishedBySlug(slug));
    }

    @GetMapping("/categories")
    public List<BlogCategoryResponse> listCategories() {
        return blogService.listCategories().stream()
                .map(BlogCategoryResponse::from)
                .toList();
    }
}
