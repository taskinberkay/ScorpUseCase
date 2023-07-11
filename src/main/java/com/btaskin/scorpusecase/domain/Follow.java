package com.btaskin.scorpusecase.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "FOLLOWS")
public class Follow {
    @SequenceGenerator(name = "FOLLOW_ID_GENERATOR", sequenceName = "FOLLOW_ID_SEQUENCE")
    @Id
    @GeneratedValue(generator = "FOLLOW_ID_GENERATOR", strategy = GenerationType.AUTO)
    private Long id;

    @Column(name = "FOLLOWER_ID")
    private Long followerId;

    @Column(name = "FOLLOWING_ID")
    private Long followingId;

    @Column(name = "CREATED_AT")
    @CreationTimestamp
    private Integer createdAt;

    public Long getFollowerId() {
        return followerId;
    }

    public void setFollowerId(Long followerId) {
        this.followerId = followerId;
    }

    public Long getFollowingId() {
        return followingId;
    }

    public void setFollowingId(Long followingId) {
        this.followingId = followingId;
    }

    public Integer getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
