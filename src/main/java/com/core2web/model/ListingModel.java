package com.core2web.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ListingModel {

    private String listingId;
    private String assetName;
    private String category;

    private String dealerId;

    private String description;

    private String startingPrice;

    private String listingType;

    private String status;

    private List<String> imageUrls;

    private String city;
    private String state;

    private String verificationStatus;

    private int viewCount;

    private String createdAt;
    private String updatedAt;

    private Map<String, String> specifications;

    public ListingModel() {

        imageUrls = new ArrayList<>();

        specifications = new HashMap<>();
    }

    public ListingModel(
            String listingId,
            String assetName,
            String category,
            String dealerId,
            String description,
            String startingPrice,
            String listingType,
            String status,
            List<String> imageUrls,
            String city,
            String state,
            String verificationStatus,
            int viewCount,
            String createdAt,
            String updatedAt,
            Map<String, String> specifications) {

        this.listingId = listingId;
        this.assetName = assetName;
        this.category = category;
        this.dealerId = dealerId;
        this.description = description;
        this.startingPrice = startingPrice;
        this.listingType = listingType;
        this.status = status;
        this.imageUrls = imageUrls;
        this.city = city;
        this.state = state;
        this.verificationStatus = verificationStatus;
        this.viewCount = viewCount;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.specifications = specifications;
    }

    public String getListingId() {
        return listingId;
    }

    public void setListingId(String listingId) {
        this.listingId = listingId;
    }

    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(String assetName) {
        this.assetName = assetName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getDealerId() {
        return dealerId;
    }

    public void setDealerId(String dealerId) {
        this.dealerId = dealerId;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStartingPrice() {
        return startingPrice;
    }

    public void setStartingPrice(String startingPrice) {
        this.startingPrice = startingPrice;
    }

    public String getListingType() {
        return listingType;
    }

    public void setListingType(String listingType) {
        this.listingType = listingType;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<String> getImageUrls() {
        return imageUrls;
    }

    public void setImageUrls(
            List<String> imageUrls) {

        this.imageUrls = imageUrls;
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

    public String getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(
            String verificationStatus) {

        this.verificationStatus =
                verificationStatus;
    }

    public int getViewCount() {
        return viewCount;
    }

    public void setViewCount(int viewCount) {
        this.viewCount = viewCount;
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

    public Map<String, String> getSpecifications() {
        return specifications;
    }

    public void setSpecifications(
            Map<String, String> specifications) {

        this.specifications = specifications;
    }

        // --- Add these fields ---
    private String id;
    private String title;
    private double price;

    // --- Add these getters & setters ---
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}