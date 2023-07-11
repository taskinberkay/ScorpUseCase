package com.btaskin.scorpusecase.controller;

import com.btaskin.scorpusecase.dto.PostQ1Dto;
import com.btaskin.scorpusecase.dto.PostQ3Dto;
import com.btaskin.scorpusecase.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.btaskin.scorpusecase.utils.SortUtil.mergePosts;

// Full URL to this controller: http://localhost:8080/api/v1
@RestController
@RequestMapping(path = "api/v1")
public class Controller {
    private final PostService postService;

    @Autowired
    public Controller(PostService postService) {
        this.postService = postService;
    }

    @PostMapping(path = "/q1")
    public List<PostQ1Dto> q1Test(@RequestParam Long userId, @RequestBody List<Long> postIds) {
        return postService.getPosts(userId, postIds);
    }

    @PostMapping(path = "/q2")
    public List<PostQ3Dto> q2Test(@RequestBody List<List<PostQ3Dto>> listOfPosts) {
        return mergePosts(listOfPosts);
    }





}
