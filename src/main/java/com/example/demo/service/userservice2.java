package com.example.demo.service;

import com.example.demo.model.User;

public interface userservice2 {
void signup(User u);
User login(String uname,String pass);
User getbyid(int id);

}
