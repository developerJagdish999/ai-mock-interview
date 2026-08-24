package com.jagdish.ai_mock_interview.controller;

import com.jagdish.ai_mock_interview.entity.Question;
import com.jagdish.ai_mock_interview.service.QuestionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {
private final QuestionService questionService;
public QuestionController(QuestionService questionService){
    this.questionService = questionService;
}
@PostMapping
public Question createQuestion(@RequestBody Question question){
    return questionService.createQuestion(question);
}
@GetMapping
public List<Question> getAllQuestions(){
    return questionService.getAllQuestions();
}
@GetMapping("{id}")
    public Question getQuestionById(@PathVariable Long id){
        return questionService.findQuestionById(id);
}
@PutMapping
public Question updateQuestion(@RequestBody Question question){
    return questionService.updateQuestions(question);
}
@DeleteMapping("{id}")
public void deleteQuestionById(@PathVariable Long id){
    questionService.deleteQuestionById(id);
}
}
