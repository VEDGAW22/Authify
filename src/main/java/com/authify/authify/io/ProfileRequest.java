package com.authify.authify.io;

import jakarta.validation.constraints.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProfileRequest {
    @NotBlank(message = "Name Should Be Not Empty")
    private String name;
    @Email(message = "Enter Valid Email")
    @NotNull(message = "Email Should Not Be Empty")
    private String email;
    @Size(min = 6, message = "password must be atleast 6 character")
    private String password;
}
