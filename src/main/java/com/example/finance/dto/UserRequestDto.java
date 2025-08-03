package com.example.finance.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserRequestDto {

    @NotBlank(message = "firstname should not be null, blank or empty")
    private String firstName;
    @NotBlank(message = "lastname should not be null, blank or empty")
    private String lastName;
    @Email(message = "use correct format of email")
    private String email;
    @NotBlank(message = "password should not be null, blank or empty")
    private String password;
    private Double balance;

}
