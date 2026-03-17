package com.srms.service;

import com.srms.model.User;
import com.srms.repository.UserRepository;

public class AuthService {

    private final UserRepository repo=new UserRepository();

    public User login(String username,String password) throws Exception{

        User u=repo.findByUsername(username);

       if(u!=null && u.getPassword().equals(password)){
           return u;
       }
       return null;
    }
}