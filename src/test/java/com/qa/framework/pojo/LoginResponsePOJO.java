package com.qa.framework.pojo;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

// This POJO (Plain Old Java Object) class is used to represent the response from the login API.
// It contains three fields: token, userId, and message, which correspond to the keys in the JSON response returned by the API.
// The Jackson library automatically maps the JSON response to an instance of this class when
// the response is received, allowing for easy access to the data in a structured way


@Data // This Lombok annotation automatically generates getters, setters, toString(), equals(), and hashCode() methods for the class
@AllArgsConstructor // This Lombok annotation automatically generates a constructor with parameters for all fields in the class
@NoArgsConstructor // This Lombok annotation automatically generates a no-argument constructor for the class
@JsonIgnoreProperties (ignoreUnknown = true) // This Jackson annotation tells the JSON parser to ignore any unknown properties in the JSON response that do not match fields in this class

public class LoginResponsePOJO {

    private String token;
    private String userId;
    private String message;

}
