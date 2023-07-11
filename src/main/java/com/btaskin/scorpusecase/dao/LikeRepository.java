package com.btaskin.scorpusecase.dao;

import com.btaskin.scorpusecase.domain.Like;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface LikeRepository extends JpaRepository<Like, Long> {
    @Query(value = "SELECT EXISTS(SELECT 1 FROM LIKES WHERE USER_ID = :userId AND POST_ID = :postID) ", nativeQuery = true)
    public Boolean checkLike(Long userId, Long postID);
}
