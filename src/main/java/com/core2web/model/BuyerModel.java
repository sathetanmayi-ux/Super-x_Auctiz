package com.core2web.model;

import java.util.ArrayList;
import java.util.List;

public class BuyerModel {
    
    private String fullName;
    private String buyerId;
    private String email;
    private String phone;
    private String status;

    private String address;
    private String city;
    private String state;
    private String pincode;

    private List<String> preferredCategories;
    private List<String> watchlistIds;

    private int totalPurchases;

    private String createdAt;
    private String updatedAt;

    public BuyerModel() {

        preferredCategories = new ArrayList<>();
        watchlistIds = new ArrayList<>();
    }

    public BuyerModel(String fullName,String buyerId,String email,String phone,String status,String address, String city, String state,  String pincode,List<String> preferredCategories,List<String> watchlistIds,int totalPurchases,String createdAt,String updatedAt) {

        this.fullName=fullName;
        this.buyerId = buyerId;
        this.email= email;
        this.phone=phone;
        this.status=status;
        this.address = address;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
        this.preferredCategories = preferredCategories;
          this.watchlistIds = watchlistIds;
        this.totalPurchases = totalPurchases;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        
    }
    
    
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(String buyerId) {
        this.buyerId = buyerId;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
    public String getPhone(){
        return phone;
    }
    public void setPhone(String phone){
        this.phone=phone;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public List<String> getPreferredCategories() {
        return preferredCategories;
    }

    public void setPreferredCategories(List<String> preferredCategories) {
        this.preferredCategories = preferredCategories;
    }

    public List<String> getWatchlistIds() {
        return watchlistIds;
    }

    public void setWatchlistIds(List<String> watchlistIds) {
        this.watchlistIds = watchlistIds;
    }

    public int getTotalPurchases() {
        return totalPurchases;
    }

    public void setTotalPurchases(int totalPurchases) {
        this.totalPurchases = totalPurchases;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String updatedAt) {
        this.updatedAt = updatedAt;
    }

    // 1. Add field for profile image URL/URI
private String profileImage;

// 2. Add getter & setter for profileImage
public String getProfileImage() {
    return profileImage;
}

public void setProfileImage(String profileImage) {
    this.profileImage = profileImage;
}

// 3. Add setters for editable fields (if not already present)
public void setFullName1(String fullName) {
    this.fullName = fullName;
}

public void setPhone1(String phone) {
    this.phone = phone;
}

public void setCity1(String city) {
    this.city = city;
}

public void setState1(String state) {
    this.state = state;
}
}