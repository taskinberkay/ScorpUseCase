package com.btaskin.scorpusecase.service;

import com.btaskin.scorpusecase.dao.FollowRepository;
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

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@Transactional(rollbackFor = Exception.class)
public class PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final LikeRepository likeRepository;
    private final FollowRepository followRepository;

    @Autowired
    public PostService(PostRepository postRepository, UserRepository userRepository, LikeRepository likeRepository, FollowRepository followRepository) {
        this.postRepository = postRepository;
        this.userRepository = userRepository;
        this.likeRepository = likeRepository;
        this.followRepository = followRepository;
    }


    public List<PostQ1Dto> getPosts(Long userId, List<Long> postIDs) {
        List<PostQ1Dto> postQ1DtoList = new ArrayList<>();
        List<Post> postList = findAllByIdsWithNulls(postIDs);

        List<Long> userIds = postList.stream()
                .filter(Objects::nonNull)
                .map(Post::getUserId)
                .collect(Collectors.toList());

        List<User> users = userRepository.findAllById(userIds);
        Map<Long, User> userMap = users.stream()
                .collect(Collectors.toMap(User::getId, Function.identity()));

        Set<Long> likedPostIds = new HashSet<>(likeRepository.checkLikes(userId, postIDs));
        Set<Long> followedUserIds = new HashSet<>(followRepository.checkFollows(userId, userIds));



        for (Post post : postList) {
            if (post == null) {
                postQ1DtoList.add(null);
                continue;
            }
            PostQ1Dto postQ1Dto = DtoUtils.castPostToPostDto(post);
            postQ1Dto.setLiked(likedPostIds.contains(post.getId()));

            User user = userMap.get(post.getUserId());
            if (user == null) {
                throw new NoSuchElementException("No user found with id " + post.getUserId());
            }
            UserDto userDto = DtoUtils.castUserToUserDto(user);
            userDto.setFollowed(followedUserIds.contains(user.getId()));

            postQ1Dto.setOwner(userDto);
            postQ1DtoList.add(postQ1Dto);
        }
        return postQ1DtoList;
    }

    private List<Post> findAllByIdsWithNulls(List<Long> ids) {
        List<Post> foundPosts = postRepository.findAllByIds(ids);
        Map<Long, Post> foundPostMap = foundPosts.stream()
                .collect(Collectors.toMap(Post::getId, Function.identity()));
        return ids.stream()
                .map(id -> foundPostMap.getOrDefault(id, null))
                .collect(Collectors.toList());
    }

}

