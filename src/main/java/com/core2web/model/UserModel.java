package com.core2web.model;

public class UserModel {
    private String uid;
    private String fullName;
    private String email;
    private String phone;
    private String role;
    private String status;
    private String password;

    public UserModel(){

    }
    public UserModel(String uid, String fullName, String email , String phone,String password,String role,String status  ){
        this.uid = uid;
        this.fullName = fullName;
        this.email=email;
        this.phone=phone;
        this.role=role;
        this.status=status;
        this.password=password;
    }
    public String getUid() {
        return uid;
    }
    public String getPassword() {
        return password;
    }
    public void setPassword(String password) {
        this.password = password;
    }
    public void setUid(String uid) {
        this.uid = uid;
    }
    public String getFullName() {
        return fullName;
    }
    public void setFullName(String fullName) {
        this.fullName = fullName;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhone() {
        return phone;
    }
    public void setPhone(String phone) {
        this.phone = phone;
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
