package com.core2web.controller;

import java.util.List;

import com.core2web.dao.UserDao;
import com.core2web.model.UserModel;

public class UserController{

    private UserDao userDao = new UserDao();
    
    public boolean addUser(String uid,String fullName,String email,String phone,String role,String status){

            UserModel userModel = new UserModel(uid,fullName,email,phone,role,status);
           return userDao.addUser(userModel);

        }
    
    public UserModel getUser(String email){

        return userDao.getUser(email);

    }

      public List<UserModel> getAllUsers(){


        return userDao.getAllUsers();
    }

    public List<UserModel> getBuyers(){

        return userDao.getBuyers();
    }

    public List<UserModel> getDealers(){

        return userDao.getDealers();
    }

    public List<String> getUids(){

        return userDao.getUids();
    }

   
}


