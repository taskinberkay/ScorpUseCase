package com.btaskin.scorpusecase.dao;

import com.btaskin.scorpusecase.domain.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PostRepository extends JpaRepository<Post, Long> {
    @Query(value = "SELECT posts FROM POSTS posts WHERE posts.id IN :ids", nativeQuery = true)
    public List<Post> findAllByIds(List<Long> ids);
}
