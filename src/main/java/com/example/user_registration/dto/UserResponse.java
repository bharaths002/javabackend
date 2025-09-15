// UserRegistration/src/main/java/com/example/user_registration/dto/UserResponse.java

package com.example.user_registration.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    private String username;
    private String email;
}