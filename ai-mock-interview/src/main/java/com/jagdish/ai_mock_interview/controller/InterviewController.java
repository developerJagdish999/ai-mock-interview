package com.jagdish.ai_mock_interview.controller;

import com.jagdish.ai_mock_interview.entity.Interview;
import com.jagdish.ai_mock_interview.service.InterviewService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interviews")
public class InterviewController {
    private final InterviewService interviewService;

   public InterviewController(InterviewService interviewService){
       this.interviewService = interviewService;
   }
   @PostMapping
   public Interview createInterview(@RequestBody Interview interview){
       return interviewService.createInterview(interview);
   }
@GetMapping
    public List<Interview> getAllInterviews(){
 return interviewService.findAllInterviews();
}
@GetMapping("{id}")
    public Interview getInterviewById(@PathVariable Long id){
       return interviewService.findInterviewById(id);
}
@PutMapping
    public Interview updateInterviewById(@RequestBody Interview interview){
       return interviewService.updateInterview(interview);
}
@DeleteMapping("{id}")
    public void deleteInterviewById(@PathVariable Long id){
       interviewService.deleteInterview(id);
}
@PutMapping("/{id}/complete")
public Interview completeInterviewById(@PathVariable Long id){
       Interview interview = interviewService.findInterviewById(id);
       return interviewService.completeInterview(interview);
}
}
