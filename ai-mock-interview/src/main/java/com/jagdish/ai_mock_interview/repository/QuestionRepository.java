package com.jagdish.ai_mock_interview.repository;

import com.jagdish.ai_mock_interview.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface QuestionRepository extends JpaRepository<Question,Long> {
    List<Question> findByInterviewId(Long interviewId);
}
