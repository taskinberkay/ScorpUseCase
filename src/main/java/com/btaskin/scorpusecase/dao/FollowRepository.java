package com.btaskin.scorpusecase.dao;

import com.btaskin.scorpusecase.domain.Follow;
import com.btaskin.scorpusecase.domain.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface FollowRepository extends JpaRepository<Follow, Long> {
    @Query(value = "SELECT EXISTS(SELECT 1 FROM FOLLOWS WHERE FOLLOWER_ID = :followerId AND FOLLOWING_ID = :followingId)", nativeQuery = true)
    public Boolean checkFollow(Long followerId, Long followingId);

}
