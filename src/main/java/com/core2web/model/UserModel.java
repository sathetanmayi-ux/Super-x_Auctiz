package com.core2web.model;

public class UserModel {
    
    private String email;
    private String role;
    private String status;
    

    public UserModel(){

    }
    public UserModel(String email , String role,String status){
       
        this.email=email;
      
        this.role=role;
        this.status=status;
        
    }
  
    
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
  
    public String getRole() {
        return role;
    }
    public void setRole(String role) {
        this.role = role;
    }
    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }
}
