package com.jagdish.ai_mock_interview.service;

import com.jagdish.ai_mock_interview.dto.UserRequest;
import com.jagdish.ai_mock_interview.entity.User;
import com.jagdish.ai_mock_interview.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;


    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public User createUser(UserRequest userRequest){
        User user = new User();
        user.setName(userRequest.getName());
        user.setEmail(userRequest.getEmail());
        user.setPassword(userRequest.getPassword());
        return userRepository.save(user);
    }
public List<User> getAllUsers(){
return userRepository.findAll();
}
public User getUserById(Long id){
        return  userRepository.findById(id).orElse(null);
}
public User updateUserById( User user){
        return userRepository.save(user);
}
public void deleteUserById(Long id){
        userRepository.deleteById(id);
}
}
