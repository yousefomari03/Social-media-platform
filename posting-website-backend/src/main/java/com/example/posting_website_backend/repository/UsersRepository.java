package com.example.posting_website_backend.repository;

import com.example.posting_website_backend.DTOs.UserRequestDto;
import com.example.posting_website_backend.mapper.UserMapper;
import com.example.posting_website_backend.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class UsersRepository {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    @Autowired
    private UserMapper userMapper;

    public Users getUsersById(long id) {
        return jdbcTemplate.queryForObject("SELECT * FROM users WHERE id = ?", new Object[]{id}, userMapper);

    }

    public void creatUser(UserRequestDto dto) {
        jdbcTemplate.update(
                "INSERT  INTO users(name,email, password, date_of_birth) values(?,?,?,?)",
                dto.getName(),
                dto.getEmail(),
                dto.getPassword(),
                dto.getDate_of_birth()
        );
//        public void  creatUser(String name, String email, String password , Date date_of_birth){
//            jdbcTemplate.update(
//                    "INSERT  INTO users(name,email, password, date_of_birth) values(?,?,?,?)",
//                    name,
//                    email,
//                    password,
//                    date_of_birth
//            );


    }


}
