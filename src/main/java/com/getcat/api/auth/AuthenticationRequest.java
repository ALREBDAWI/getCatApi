package com.getcat.api.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthenticationRequest {

    @NotBlank(message = "email is required")
    @Email
    @Size(
            max = 100,
            message = "email cannot be more than 100 characters"
    )
    private String email;

    @NotBlank(message = "password is required")
    @Size(
            min = 3,
            max = 100,
            message = "password must be between 8 and 100 characters"
    )
    private String password;
}
