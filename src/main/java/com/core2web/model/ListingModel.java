package com.core2web.model;

public class ListingModel {
    String listingId;
    String assetName;
    String category;
    String dealerId;
    String description;
    String startingPrice;
    String listingType;
    String bidStatus;
    String createdAt;

    public ListingModel() {

    }

    public ListingModel(String listingId, String assetName, String category, String dealerId, String description,
            String startingPrice, String listingType, String bidStatus, String createdAt) {

        this.listingId = listingId;
        this.assetName = assetName;
        this.category = category;
        this.dealerId = dealerId;
        this.description = description;
        this.startingPrice = startingPrice;
        this.listingType = listingType;
        this.bidStatus = bidStatus;
        this.createdAt = createdAt;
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

    public String getbidStatus() {
        return bidStatus;
    }

    public void setbidStatus(String bidStatus) {
        this.bidStatus = bidStatus;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String createdAt) {
        this.createdAt = createdAt;
    }

}
