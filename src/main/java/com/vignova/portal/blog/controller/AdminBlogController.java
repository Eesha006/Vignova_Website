package com.vignova.portal.blog.controller;

import com.vignova.portal.auth.model.AdminUser;
import com.vignova.portal.auth.repository.AdminUserRepository;
import com.vignova.portal.blog.dto.BlogPostDetailResponse;
import com.vignova.portal.blog.dto.BlogPostRequest;
import com.vignova.portal.blog.model.BlogPost;
import com.vignova.portal.blog.service.BlogService;
import com.vignova.portal.common.ApiResponse;
import com.vignova.portal.common.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * ADMIN and EDITOR can both manage posts — Blog is the one module an
 * EDITOR role exists for (Application Architecture, Section 11).
 * Deleting a post is ADMIN-only, narrowed at the method level.
 */
@RestController
@RequestMapping("/api/admin/blog/posts")
@PreAuthorize("hasAnyRole('ADMIN', 'EDITOR')")
public class AdminBlogController {

    private final BlogService blogService;
    private final AdminUserRepository adminUserRepository;

    public AdminBlogController(BlogService blogService, AdminUserRepository adminUserRepository) {
        this.blogService = blogService;
        this.adminUserRepository = adminUserRepository;
    }

    @PostMapping
    public ApiResponse<BlogPostDetailResponse> create(@Valid @RequestBody BlogPostRequest request, Authentication authentication) {
        AdminUser author = currentAdmin(authentication);
        BlogPost post = blogService.create(request, author);
        return ApiResponse.of(BlogPostDetailResponse.from(post));
    }

    @PutMapping("/{id}")
    public ApiResponse<BlogPostDetailResponse> update(@PathVariable Long id, @Valid @RequestBody BlogPostRequest request) {
        BlogPost post = blogService.update(id, request);
        return ApiResponse.of(BlogPostDetailResponse.from(post));
    }

    @PostMapping("/{id}/publish")
    public ApiResponse<BlogPostDetailResponse> publish(@PathVariable Long id) {
        BlogPost post = blogService.publish(id);
        return ApiResponse.of(BlogPostDetailResponse.from(post));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ApiResponse<String> delete(@PathVariable Long id) {
        blogService.delete(id);
        return ApiResponse.of("Post deleted.");
    }

    private AdminUser currentAdmin(Authentication authentication) {
        String email = authentication.getName();
        return adminUserRepository.findByEmailAndActiveTrue(email)
                .orElseThrow(() -> new ResourceNotFoundException("Admin user", email));
    }
}
