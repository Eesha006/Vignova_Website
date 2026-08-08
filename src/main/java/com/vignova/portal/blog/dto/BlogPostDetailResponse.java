package com.vignova.portal.blog.dto;

import com.vignova.portal.blog.model.BlogPost;

import java.time.LocalDateTime;

public record BlogPostDetailResponse(
        Long id,
        String slug,
        String title,
        String excerpt,
        String body,
        BlogCategoryResponse category,
        AuthorInfo author,
        LocalDateTime publishedAt
) {
    /** AdminUser has no bio field today — name-only is enough for the
     * frontend's author card, which renders bio only when present. */
    public record AuthorInfo(String name) {
    }

    public static BlogPostDetailResponse from(BlogPost post) {
        AuthorInfo author = post.getAuthor() != null ? new AuthorInfo(post.getAuthor().getName()) : null;
        return new BlogPostDetailResponse(
                post.getId(), post.getSlug(), post.getTitle(), post.getExcerpt(), post.getBody(),
                BlogCategoryResponse.from(post.getCategory()), author, post.getPublishedAt()
        );
    }
}
