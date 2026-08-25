package com.qa.framework.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


// This DTO (Data Transfer Object) class is used to represent the payload
// for the login API request. It contains two fields: userEmail and userPassword,
// which correspond to the keys in the JSON body sent in the Postman request.

// Serialization and deserialization of this class is handled by Jackson,
// which converts the JSON payload into an instance of  this class when
// sending the request, and vice versa when receiving a response.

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