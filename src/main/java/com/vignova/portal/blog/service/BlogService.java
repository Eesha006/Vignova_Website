package com.vignova.portal.blog.service;

import com.vignova.portal.auth.model.AdminUser;
import com.vignova.portal.blog.dto.BlogPostRequest;
import com.vignova.portal.blog.model.BlogCategory;
import com.vignova.portal.blog.model.BlogPost;
import com.vignova.portal.blog.model.PostStatus;
import com.vignova.portal.blog.repository.BlogCategoryRepository;
import com.vignova.portal.blog.repository.BlogPostRepository;
import com.vignova.portal.common.exception.BusinessValidationException;
import com.vignova.portal.common.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Locale;

@Service
public class BlogService {

    private final BlogPostRepository blogPostRepository;
    private final BlogCategoryRepository blogCategoryRepository;

    public BlogService(BlogPostRepository blogPostRepository, BlogCategoryRepository blogCategoryRepository) {
        this.blogPostRepository = blogPostRepository;
        this.blogCategoryRepository = blogCategoryRepository;
    }

    public Page<BlogPost> listPublished(Pageable pageable) {
        return blogPostRepository.findByStatusOrderByPublishedAtDesc(PostStatus.PUBLISHED, pageable);
    }

    public BlogPost getPublishedBySlug(String slug) {
        return blogPostRepository.findBySlugAndStatus(slug, PostStatus.PUBLISHED)
                .orElseThrow(() -> new ResourceNotFoundException("Published blog post", slug));
    }

    public List<BlogCategory> listCategories() {
        return blogCategoryRepository.findAll();
    }

    @Transactional
    public BlogPost create(BlogPostRequest request, AdminUser author) {
        BlogCategory category = blogCategoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Blog category", request.getCategoryId()));

        BlogPost post = new BlogPost();
        post.setTitle(request.getTitle());
        post.setSlug(generateUniqueSlug(request.getTitle()));
        post.setExcerpt(request.getExcerpt());
        post.setBody(request.getBody());
        post.setCategory(category);
        post.setAuthor(author);
        post.setStatus(PostStatus.DRAFT);

        return blogPostRepository.save(post);
    }

    @Transactional
    public BlogPost update(Long postId, BlogPostRequest request) {
        BlogPost post = getById(postId);
        BlogCategory category = blogCategoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Blog category", request.getCategoryId()));

        post.setTitle(request.getTitle());
        post.setExcerpt(request.getExcerpt());
        post.setBody(request.getBody());
        post.setCategory(category);
        post.touch();

        return blogPostRepository.save(post);
    }

    @Transactional
    public BlogPost publish(Long postId) {
        BlogPost post = getById(postId);
        if (post.getStatus() == PostStatus.PUBLISHED) {
            throw new BusinessValidationException("This post is already published.");
        }
        post.setStatus(PostStatus.PUBLISHED);
        post.setPublishedAt(LocalDateTime.now());
        return blogPostRepository.save(post);
    }

    @Transactional
    public void delete(Long postId) {
        if (!blogPostRepository.existsById(postId)) {
            throw new ResourceNotFoundException("Blog post", postId);
        }
        blogPostRepository.deleteById(postId);
    }

    public BlogPost getById(Long postId) {
        return blogPostRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Blog post", postId));
    }

    private String generateUniqueSlug(String title) {
        String base = title.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9\\s-]", "")
                .trim()
                .replaceAll("\\s+", "-");
        String slug = base;
        int suffix = 2;
        while (blogPostRepository.existsBySlug(slug)) {
            slug = base + "-" + suffix++;
        }
        return slug;
    }
}
