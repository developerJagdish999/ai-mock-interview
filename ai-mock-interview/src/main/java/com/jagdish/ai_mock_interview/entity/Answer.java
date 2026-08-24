package com.jagdish.ai_mock_interview.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "answers")
@Getter
@Setter

public class Answer{


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    @Lob//is used for too long answers Long obj
    private String answerText;
    private  Double answerScore;
     @Lob
    private String feedback;

    private LocalDateTime answeredAt;
    @OneToOne
    @JoinColumn(name = "question_id")
    private Question question;

}
