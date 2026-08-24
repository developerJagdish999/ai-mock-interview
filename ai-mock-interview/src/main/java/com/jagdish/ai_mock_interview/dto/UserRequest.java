package com.jagdish.ai_mock_interview.dto;

import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;

@Getter
@Setter
public class UserRequest {
    private String name;
    private String email;
    private String password;

}
