package com.jagdish.ai_mock_interview.repository;


import com.jagdish.ai_mock_interview.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Long> {

}
