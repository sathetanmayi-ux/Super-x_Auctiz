package com.core2web.model;

public class DealerModel {

    private String dealerId;

    private String businessName;
    private String ownerName;

    private String businessType;
    private String gstNumber;

    private String email;
    private String phone;

    private String address;
    private String city;
    private String state;
    private String pincode;

    private String verificationStatus;

    private double rating;
    private int totalReviews;

    private String createdAt;
    private String updatedAt;

    public DealerModel() {
    }

    public DealerModel(
            String dealerId,
            String businessName,
            String ownerName,
            String businessType,
            String gstNumber,
            String email,
            String phone,
            String address,
            String city,
            String state,
            String pincode,
            String verificationStatus,
            double rating,
            int totalReviews,
            String createdAt,
            String updatedAt) {

        this.dealerId = dealerId;
        this.businessName = businessName;
        this.ownerName = ownerName;
        this.businessType = businessType;
        this.gstNumber = gstNumber;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
        this.verificationStatus = verificationStatus;
        this.rating = rating;
        this.totalReviews = totalReviews;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getDealerId() {
        return dealerId;
    }

    public void setDealerId(String dealerId) {
        this.dealerId = dealerId;
    }

    public String getBusinessName() {
        return businessName;
    }

    public void setBusinessName(String businessName) {
        this.businessName = businessName;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public void setOwnerName(String ownerName) {
        this.ownerName = ownerName;
    }

    public String getBusinessType() {
        return businessType;
    }

    public void setBusinessType(String businessType) {
        this.businessType = businessType;
    }

    public String getGstNumber() {
        return gstNumber;
    }

    public void setGstNumber(String gstNumber) {
        this.gstNumber = gstNumber;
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

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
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

    public String getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(String verificationStatus) {
        this.verificationStatus = verificationStatus;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public int getTotalReviews() {
        return totalReviews;
    }

    public void setTotalReviews(int totalReviews) {
        this.totalReviews = totalReviews;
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
     // 1. Add the field
private String profileImagePath;

// 2. Add getter and setter
public String getProfileImagePath() {
    return profileImagePath;
}

public void setProfileImagePath(String profileImagePath) {
    this.profileImagePath = profileImagePath;
}
}