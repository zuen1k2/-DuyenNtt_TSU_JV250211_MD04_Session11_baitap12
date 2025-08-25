package com.example.session11_multipart.validator;

import com.example.session11_multipart.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class UniqueUsernameValidator implements ConstraintValidator<UniqueUsername, String> {
    @Autowired
    private UserService userService;
    @Override
    public boolean isValid (String username, ConstraintValidatorContext constraintValidatorContext) {
        return username != null && !userService.checkUsernameExisted(username);

    }


}
