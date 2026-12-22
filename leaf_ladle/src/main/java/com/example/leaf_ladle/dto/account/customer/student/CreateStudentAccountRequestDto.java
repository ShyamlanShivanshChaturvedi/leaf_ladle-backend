package com.example.leaf_ladle.dto.account.customer.student;

import com.example.leaf_ladle.entity.account.customer.CustomerLocation;
import com.example.leaf_ladle.entity.account.customer.StudentLocation;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreateStudentAccountRequestDto {
    @NotBlank
    private String userName;

    @Email
    @NotBlank
    private String email;

    @NotBlank
    private String password;

    @NotNull
    private StudentLocation studentLocation;

    @NotNull
    private CustomerLocation location;
}
