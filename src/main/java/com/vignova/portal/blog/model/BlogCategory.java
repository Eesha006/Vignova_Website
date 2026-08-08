package com.vignova.portal.blog.model;

import jakarta.persistence.*;

@Entity
@Table(name = "blog_categories", uniqueConstraints = @UniqueConstraint(columnNames = "slug"))
public class BlogCategory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String slug;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PillarColor pillarColor;

    public BlogCategory() {
    }

    public BlogCategory(String name, String slug, PillarColor pillarColor) {
        this.name = name;
        this.slug = slug;
        this.pillarColor = pillarColor;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSlug() {
        return slug;
    }

    public void setSlug(String slug) {
        this.slug = slug;
    }

    public PillarColor getPillarColor() {
        return pillarColor;
    }

    public void setPillarColor(PillarColor pillarColor) {
        this.pillarColor = pillarColor;
    }
}
