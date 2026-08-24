package com.jagdish.ai_mock_interview.service;

import com.jagdish.ai_mock_interview.entity.Interview;
import com.jagdish.ai_mock_interview.repository.InterviewRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
@Service
public class InterviewService {
    private final InterviewRepository interviewRepository;
    public InterviewService(InterviewRepository interviewRepository) {
        this.interviewRepository = interviewRepository;
    }
    public Interview createInterview(Interview interview){
        return interviewRepository.save(interview);
    }
public List<Interview> findAllInterviews(){
        return interviewRepository.findAll();
}
public Interview findInterviewById(Long id){
        return interviewRepository.findById(id).orElse(null);
}
public Interview updateInterview(Interview interview){
        return interviewRepository.save(interview);
}
    public Interview completeInterview(Interview interview) {

        Interview existingInterview = findInterviewById(interview.getId());
          if(existingInterview==null){
              throw new RuntimeException("Interview Not Found");
          }
        existingInterview.setStatus("COMPLETED");
        existingInterview.setCompletedAt(LocalDateTime.now());

        return interviewRepository.save(existingInterview);
    }
public  void deleteInterview(Long id){
        interviewRepository.deleteById(id);
}

}
