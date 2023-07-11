package com.btaskin.scorpusecase.domain;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;

import javax.naming.Name;

@Entity
@Table(name = "USERS")
public class User {
    @SequenceGenerator(name = "USER_ID_GENERATOR", sequenceName = "USER_ID_SEQUENCE")
    @Id
    @GeneratedValue(generator = "USER_ID_GENERATOR", strategy = GenerationType.AUTO)
    private Long id;
    @Column(name = "USERNAME")
    private String username;
    @Column(name = "EMAIL")
    private String email;
    @Column(name = "FULL_NAME")
    private String fullName;
    @Column(name = "PROFILE_PICTURE")
    private String profilePicture;
    @Column(name = "BIO")
    private String bio;
    @Column(name = "CREATED_AT")
    @CreationTimestamp
    private Integer createdAt;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getProfilePicture() {
        return profilePicture;
    }

    public void setProfilePicture(String profilePicture) {
        this.profilePicture = profilePicture;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public Integer getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Integer createdAt) {
        this.createdAt = createdAt;
    }
}
