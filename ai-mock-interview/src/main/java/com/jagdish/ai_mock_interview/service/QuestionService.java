package com.jagdish.ai_mock_interview.service;

import com.jagdish.ai_mock_interview.entity.Question;
import com.jagdish.ai_mock_interview.repository.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;
    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }
    public Question createQuestion(Question question){
        return questionRepository.save(question);
    }
    public List<Question> getAllQuestions(){
        return questionRepository.findAll();
    }
    public Question findQuestionById(Long id){
        return questionRepository.findById(id).orElse(null);
    }
    public Question updateQuestions( Question question){
        return questionRepository.save(question);
    }
    public void deleteQuestionById(Long id){
        questionRepository.deleteById(id);
    }
}
