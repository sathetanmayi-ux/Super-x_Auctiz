package com.core2web.interfaces;

import com.core2web.model.UserModel;

public interface LoginOperations {

    public UserModel signIn(String email,String pass);
    public boolean signUp(String email,String pass);
    
} 
