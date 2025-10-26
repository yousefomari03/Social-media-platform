package com.example.posting_website_backend.model;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Setter
@Getter
public class Users {
    private long id;
    private String name;
    private String email;
    private String password;
    private Date date_of_birth;


    public Users() {

    }

    public Users(long id, String name, String email, String password, Date date_of_birth) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.date_of_birth = date_of_birth;
    }
}