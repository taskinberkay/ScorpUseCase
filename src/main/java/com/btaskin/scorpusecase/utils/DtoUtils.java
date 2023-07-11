package com.btaskin.scorpusecase.utils;

import com.btaskin.scorpusecase.domain.Post;
import com.btaskin.scorpusecase.domain.User;
import com.btaskin.scorpusecase.dto.PostQ1Dto;
import com.btaskin.scorpusecase.dto.UserDto;

public abstract class DtoUtils {
    public static PostQ1Dto castPostToPostDto(Post post) {
        PostQ1Dto postQ1Dto = new PostQ1Dto();
        if (post.getId() != null) {
            postQ1Dto.setId(post.getId());
        }
        if (post.getDescription() != null) {
            postQ1Dto.setDescription(post.getDescription());
        }
        if (post.getImage() != null) {
            postQ1Dto.setImage(post.getImage());
        }
        if (post.getCreatedAt() != null) {
            postQ1Dto.setCreatedAt(post.getCreatedAt());
        }
        return postQ1Dto;
    }

    public static UserDto castUserToUserDto(User user) {
        UserDto userDto = new UserDto();
        if (user.getId() != null) {
            userDto.setId(user.getId());
        }
        if (user.getUsername() != null) {
            userDto.setUsername(user.getUsername());
        }
        if (user.getFullName() != null) {
            userDto.setFullName(user.getFullName());
        }
        if (user.getProfilePicture() != null) {
            userDto.setProfilePicture(user.getProfilePicture());
        }
        return userDto;
    }
}
