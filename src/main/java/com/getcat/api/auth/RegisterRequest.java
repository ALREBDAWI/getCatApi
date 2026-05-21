package com.getcat.api.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RegisterRequest {

    @NotBlank(message = "firstname is required")
    @Size(
            min = 2,
            max = 20,
            message = "firstname must be between 2 and 20 characters"
    )
    @Pattern(
            regexp = "^[a-zA-Z]+$",
            message = "firstname has invalid characters"
    )
    private String firstname;

    @NotBlank(message = "lastname is required")
    @Size(
            min = 2,
            max = 20,
            message = "lastname must be between 2 and 20 characters"
    )
    @Pattern(
            regexp = "^[a-zA-Z]+$",
            message = "lastname has invalid characters"
    )
    private String lastname;

    @NotBlank(message = "email is required")
    @Email(message = "invalid email format")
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
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*[a-z])(?=.*\\d).*$",
            message = "password must contain uppercase, lowercase and number"
    )
    private String password;
}