package com.example.posting_website_backend.DTOs;


import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter
public class UserResponseDto {
    private String name;
    private String email;
    private Date date_of_birth;

}
