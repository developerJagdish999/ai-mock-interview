package com.jagdish.ai_mock_interview.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "questions")
@Getter
@Setter
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String questionText;

    private String questionType;

    private Integer questionNumber;
@ManyToOne
@JoinColumn(name = "interview_id")
    private Interview interview;
}
