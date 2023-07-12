package com.btaskin.scorpusecase.dao;

import com.btaskin.scorpusecase.domain.Follow;
import com.btaskin.scorpusecase.domain.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FollowRepository extends JpaRepository<Follow, Long> {
    @Query(value = "SELECT EXISTS(SELECT 1 FROM FOLLOWS WHERE FOLLOWER_ID = :followerId AND FOLLOWING_ID = :followingId)", nativeQuery = true)
    public Boolean checkFollow(Long followerId, Long followingId);

    @Query(value = "SELECT FOLLOWING_ID FROM FOLLOWS WHERE FOLLOWER_ID = :followerId AND FOLLOWING_ID IN :followingIds", nativeQuery = true)
    public List<Long> checkFollows(Long followerId, List<Long> followingIds);
}
