package com.jagdish.ai_mock_interview.repository;

import com.jagdish.ai_mock_interview.entity.Answer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface AnswerRepository extends JpaRepository<Answer,Long> {
    Optional<Answer> findByQuestionId(Long questionId);
}
