package com.example.posting_website_backend.service;


import com.example.posting_website_backend.DTOs.UserRequestDto;
import com.example.posting_website_backend.DTOs.UserResponseDto;
import com.example.posting_website_backend.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.posting_website_backend.repository.UsersRepository;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    UsersRepository usersRepository;

    public UserResponseDto getUsersById(long id){
        Optional<Users> user = Optional.ofNullable(usersRepository.getUsersById(id));
        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setName(user.get().getName());
        responseDto.setEmail(user.get().getEmail());
        responseDto.setDate_of_birth(user.get().getDate_of_birth());



        // Note: Do NOT expose the password hash!

        return responseDto;
    }
//    public void creatUser(String name, String email, String password , Date date_of_birth){
//        usersRepository.creatUser(name,email,password,date_of_birth);
//    }
public void creatUser(UserRequestDto dto){
    usersRepository.creatUser(dto);
}

}
