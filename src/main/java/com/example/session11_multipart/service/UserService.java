package com.example.session11_multipart.service;

import com.example.session11_multipart.model.entity.User;
import com.example.session11_multipart.model.dto.UserLoginDTO;
import com.example.session11_multipart.model.dto.UserRegisterDTO;
import com.example.session11_multipart.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private CloudinaryService cloudinaryService;

    public boolean checkUsernameExisted(String username) {
        return userRepository.findUserByUsername(username) != null;
    }

    public User login(UserLoginDTO userLogin){
       return userRepository.login(userLogin.getUsername(), userLogin.getPassword());
    }
    public User register(UserRegisterDTO userRegisterDTO){
        User user = User.builder()
                .email(userRegisterDTO.getEmail())
                .username(userRegisterDTO.getUsername())
                .password(userRegisterDTO.getPassword())
                .build();
        if(userRegisterDTO.getAvatar() != null && !userRegisterDTO.getAvatar().isEmpty()){
            String urlImage  = cloudinaryService.upload(userRegisterDTO.getAvatar());
            user.setAvatar(urlImage);
        }
        return userRepository.register(user);
    }


}
