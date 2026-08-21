package com.core2web.controller;

import com.core2web.dao.LoginDao;
import com.core2web.interfaces.LoginOperations;
import com.core2web.model.UserModel;

public class LoginController implements LoginOperations{

        private LoginDao loginDao = new LoginDao();

        public UserModel signIn(String email,String pass){

            return loginDao.signIn(email, pass);
        }

        public boolean signUp(String email, String pass){

            return loginDao.signUp(email, pass);
        }
    
}
