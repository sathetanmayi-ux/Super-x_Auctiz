package com.core2web.controller;

import com.core2web.dao.UserDao;
import com.core2web.model.UserModel;

public class UserController {
    private UserDao userDao = new UserDao();
     public boolean addUser(String uid,String fullName,String email,String phone,String pass,String role,String status){

            UserModel userModel = new UserModel(uid,fullName,email,phone,pass,role,status);
           return userDao.addUser(userModel);

        }
    
    public UserModel getUser(String email){

        return userDao.getUser(email);
    }
}
