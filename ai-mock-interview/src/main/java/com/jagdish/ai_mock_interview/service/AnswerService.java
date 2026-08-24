package com.jagdish.ai_mock_interview.service;

import com.jagdish.ai_mock_interview.entity.Answer;
import com.jagdish.ai_mock_interview.entity.Interview;
import com.jagdish.ai_mock_interview.entity.Question;
import com.jagdish.ai_mock_interview.repository.AnswerRepository;
import com.jagdish.ai_mock_interview.repository.InterviewRepository;
import com.jagdish.ai_mock_interview.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AnswerService {
    private final AnswerRepository answerRepository;
    private final InterviewRepository interviewRepository;
    private final QuestionRepository questionRepository;
    public AnswerService(AnswerRepository answerRepository, InterviewRepository interviewRepository, QuestionRepository questionRepository) {
        this.answerRepository = answerRepository;
        this.interviewRepository = interviewRepository;
        this.questionRepository = questionRepository;
    }

    public Answer createAnswer(Answer answer) {

        Question question = answer.getQuestion();

        if (question == null || question.getId() == null) {
            throw new RuntimeException("Question is required");
        }

        Question existingQuestion = questionRepository
                .findById(question.getId())
                .orElseThrow(() -> new RuntimeException("Question not found"));

        Interview interview = existingQuestion.getInterview();

        if (interview == null) {
            throw new RuntimeException("Interview not found for this question");
        }

        Answer existingAnswer = answerRepository
                .findByQuestionId(existingQuestion.getId())
                .orElse(null);

        Answer savedAnswer;

        if (existingAnswer != null) {

            existingAnswer.setAnswerText(answer.getAnswerText());
            existingAnswer.setAnswerScore(answer.getAnswerScore());
            existingAnswer.setFeedback(answer.getFeedback());
            existingAnswer.setAnsweredAt(answer.getAnsweredAt());

            savedAnswer = answerRepository.save(existingAnswer);

        } else {

            answer.setQuestion(existingQuestion);

            savedAnswer = answerRepository.save(answer);
        }

        List<Question> questions =
                questionRepository.findByInterviewId(interview.getId());

        double totalScore = 0.0;

        for (Question q : questions) {

            Answer existing =
                    answerRepository.findByQuestionId(q.getId()).orElse(null);

            if (existing != null && existing.getAnswerScore() != null) {
                totalScore += existing.getAnswerScore();
            }
        }

        interview.setTotalScore(totalScore);
        interviewRepository.save(interview);

        return savedAnswer;
    }
    public Answer findById(Long id){
        return answerRepository.findById(id).orElse(null);
    }

    public List<Answer> getAllAnswers() {
        return answerRepository.findAll();
    }
    public Answer updateAnswer(Answer answer){
        return answerRepository.save(answer);
    }
    public void deleteById(Long id){
        answerRepository.deleteById(id);
    }

}
