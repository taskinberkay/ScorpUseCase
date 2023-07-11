package com.btaskin.scorpusecase.service;

import com.btaskin.scorpusecase.dao.LikeRepository;
import com.btaskin.scorpusecase.dao.PostRepository;
import com.btaskin.scorpusecase.dao.UserRepository;
import com.btaskin.scorpusecase.domain.Post;
import com.btaskin.scorpusecase.domain.User;
import com.btaskin.scorpusecase.dto.PostQ1Dto;
import com.btaskin.scorpusecase.dto.UserDto;
import com.btaskin.scorpusecase.utils.DtoUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional(rollbackFor = Exception.class)
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final LikeRepository likeRepository;

    @Autowired
    public PostService(PostRepository postRepository, UserRepository userRepository, LikeRepository likeRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.likeRepository = likeRepository;
    }


    public List<PostQ1Dto> getPosts(Long userId, List<Long> postIDs) {
        List<PostQ1Dto> postQ1DtoList = new ArrayList<>();
        for (Long postId : postIDs) {
            Optional<Post> optionalPost = postRepository.findById(postId);
            if (!optionalPost.isPresent()) {
                postQ1DtoList.add(null);
                continue;
            }
            PostQ1Dto postQ1Dto = DtoUtils.castPostToPostDto(optionalPost.get());
            postQ1Dto.setLiked(likeRepository.checkLike(userId, postId));
            Optional<User> optionalUser = userRepository.findById(optionalPost.get().getUserId());
            UserDto userDto = DtoUtils.castUserToUserDto(optionalUser.get());
            userDto.setFollowed(userRepository.checkFollow(userId, userDto.getId()));
            postQ1Dto.setOwner(userDto);
            postQ1DtoList.add(postQ1Dto);
        }
        return postQ1DtoList;
    }

}

