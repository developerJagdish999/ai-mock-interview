package com.jagdish.ai_mock_interview.controller;

import com.jagdish.ai_mock_interview.entity.Answer;
import com.jagdish.ai_mock_interview.service.AnswerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/answers")
public class AnswerController {
    private final AnswerService  answerService;
    public AnswerController(AnswerService answerService) {
        this.answerService = answerService;
    }
    @PostMapping
    public Answer createAnswer(@RequestBody Answer answer)
    {
        return answerService.createAnswer(answer);
    }
    @GetMapping
    public List<Answer> getAllAnswers()
    {
        return answerService.getAllAnswers();
    }
    @GetMapping("{id}")
    public Answer getAnswerById(@PathVariable Long id)
    {
        return answerService.findById(id);

    }
    @PutMapping
    public Answer updateAnswer(@RequestBody Answer answer)
    {
        return answerService.updateAnswer(answer);
    }
    @DeleteMapping("{id}")
    public void deleteAnswer(@PathVariable Long id){
        answerService.deleteById(id);
    }
}
