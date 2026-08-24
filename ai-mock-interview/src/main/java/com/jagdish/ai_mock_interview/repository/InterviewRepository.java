package com.jagdish.ai_mock_interview.repository;

import com.jagdish.ai_mock_interview.entity.Interview;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InterviewRepository extends JpaRepository<Interview, Long> {
}