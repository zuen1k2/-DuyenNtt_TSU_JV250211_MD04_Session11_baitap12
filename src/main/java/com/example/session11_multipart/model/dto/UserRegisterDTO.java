package com.example.session11_multipart.model.dto;

import com.example.session11_multipart.validator.UniqueUsername;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotBlank;
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder

public class UserRegisterDTO {
    @NotBlank
   @UniqueUsername(message = "username extisted")
    private String username;
    @NotBlank
    private String password;
    @Email
    @NotBlank
    private String email;
    private MultipartFile avatar;
}
