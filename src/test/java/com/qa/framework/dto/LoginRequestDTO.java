package com.qa.framework.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// These Lombok annotations automatically write your getters, setters, and constructors behind the scenes!
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class LoginRequestDTO {

    // The variable names must exactly match the keys in your Postman JSON body
    private String userEmail;
    private String userPassword;

}