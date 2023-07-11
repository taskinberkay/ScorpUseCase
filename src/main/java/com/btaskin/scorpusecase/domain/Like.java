package com.btaskin.scorpusecase.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "LIKES")
public class Like {
    @SequenceGenerator(name = "LIKE_ID_GENERATOR", sequenceName = "LIKE_ID_SEQUENCE")
    @Id
    @GeneratedValue(generator = "LIKE_ID_GENERATOR", strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "POST_ID")
    private Long postId;
    @Column(name = "USER_ID")
    private Long userId;
    @Column(name = "CREATED_AT")
    @CreationTimestamp
    private Integer createdAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Integer getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
    }
}
