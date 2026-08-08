package com.vignova.portal.blog.repository;

import com.vignova.portal.blog.model.BlogPost;
import com.vignova.portal.blog.model.PostStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Public read methods filter to PUBLISHED here, at the repository layer
 * — not as an afterthought in the Controller — so it's structurally
 * impossible to leak a draft through a forgotten filter. Per the
 * Application Architecture doc, Section 18.
 */
public interface BlogPostRepository extends JpaRepository<BlogPost, Long> {

    Page<BlogPost> findByStatusOrderByPublishedAtDesc(PostStatus status, Pageable pageable);

    Optional<BlogPost> findBySlugAndStatus(String slug, PostStatus status);

    boolean existsBySlug(String slug);
}
