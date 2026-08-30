package com.core2web.controller;

import java.util.List;

import com.core2web.dao.UserDao;
import com.core2web.model.UserModel;

public class UserController {

    private UserDao userDao = new UserDao();

    public boolean addUser( String email, String role, String status) {

        UserModel userModel = new UserModel(email, role, status);
        return userDao.addUser(userModel);

    }

    public UserModel getUser(String email) {

        return userDao.getUser(email);

    }

    public List<UserModel> getAllUsers() {

        return userDao.getAllUsers();
    }

    public List<String> getEmails() {

        return userDao.getEmails();
    }

    public boolean deleteUser(String email) {

        return userDao.deleteUser(email);
    }

    public boolean getUserEmail(String eamil) {

        return userDao.getUserEmail(eamil);
    }
}
