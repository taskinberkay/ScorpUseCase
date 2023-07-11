package com.btaskin.scorpusecase.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;

@Entity
@Table(name = "POSTS")
public class Post {
    @SequenceGenerator(name = "POST_ID_GENERATOR", sequenceName = "POST_ID_SEQUENCE")
    @Id
    @GeneratedValue(generator = "POST_ID_GENERATOR", strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "DESCRIPTION")
    private String description;
    @Column(name = "USER_ID")
    private Long userId;
    @Column(name = "IMAGE")
    private String image;
    @Column(name = "CREATED_AT")
    @CreationTimestamp
    private Integer createdAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public Integer getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
