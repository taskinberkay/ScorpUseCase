package com.btaskin.scorpusecase.dao;

import com.btaskin.scorpusecase.domain.User;
import com.btaskin.scorpusecase.dto.UserDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
}
