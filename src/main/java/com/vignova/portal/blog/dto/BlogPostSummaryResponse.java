package com.vignova.portal.blog.dto;

import com.vignova.portal.blog.model.BlogPost;

import java.time.LocalDateTime;

public record BlogPostSummaryResponse(
        Long id,
        String slug,
        String title,
        String excerpt,
        BlogCategoryResponse category,
        LocalDateTime publishedAt
) {
    public static BlogPostSummaryResponse from(BlogPost post) {
        return new BlogPostSummaryResponse(
                post.getId(), post.getSlug(), post.getTitle(), post.getExcerpt(),
                BlogCategoryResponse.from(post.getCategory()), post.getPublishedAt()
        );
    }
}
