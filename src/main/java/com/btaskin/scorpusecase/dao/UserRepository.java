package com.btaskin.scorpusecase.dao;

import com.btaskin.scorpusecase.domain.User;
import com.btaskin.scorpusecase.dto.UserDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    @Query(value = "SELECT EXISTS(SELECT 1 FROM 'LIKE' WHERE USER_ID = :userId AND POST_ID = :postId)", nativeQuery = true)
    public Boolean checkFollow(Long userId, Long postId);
}
