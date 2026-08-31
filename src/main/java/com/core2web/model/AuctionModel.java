package com.core2web.model;

import java.util.List;

public class AuctionModel {

    private String auctionId;
    private String dealerId;

    private String auctionType;

    private String assetName;
    private String category;
    private String description;

    private String startingPrice;
    private String currentBid;

    private String startTime;
    private String endTime;

    private String city;
    private String state;

    private List<String> imageUrls;

    private String highestBidderId;
    private int bidCount;

    private String status;

    private String winnerId;
    private String winningAmount;
    private String paymentStatus;

    private String createdAt;
    private String updatedAt;
    private String verificationStatus;

    public AuctionModel() {
    }

    public AuctionModel(

            String auctionId, String dealerId, String auctionType, String assetName, String category,
            String description, String startingPrice, String currentBid, String startTime, String endTime, String city,
            String state, List<String> imageUrls, String highestBidderId, int bidCount, String status, String winnerId,
            String winningAmount, String createdAt, String updatedAt, String verificationStatus) {
        this.auctionId = auctionId;
        this.dealerId = dealerId;
        this.auctionType = auctionType;

        this.assetName = assetName;
        this.category = category;
        this.description = description;

        this.startingPrice = startingPrice;
        this.currentBid = currentBid;

        this.startTime = startTime;
        this.endTime = endTime;

        this.city = city;
        this.state = state;

        this.imageUrls = imageUrls;

        this.highestBidderId = highestBidderId;
        this.bidCount = bidCount;

        this.status = status;

        this.winnerId = winnerId;
        this.winningAmount = winningAmount;

        this.createdAt = createdAt;
        this.updatedAt = updatedAt;

        this.verificationStatus = verificationStatus;
    }

    public String getAuctionId() {
        return auctionId;
    }

    public void setAuctionId(
            String auctionId) {

        this.auctionId = auctionId;
    }

    public String getDealerId() {
        return dealerId;
    }

    public void setDealerId(
            String dealerId) {

        this.dealerId = dealerId;
    }

    public String getAuctionType() {
        return auctionType;
    }

    public void setAuctionType(
            String auctionType) {

        this.auctionType = auctionType;
    }

    public String getAssetName() {
        return assetName;
    }

    public void setAssetName(
            String assetName) {

        this.assetName = assetName;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(
            String category) {

        this.category = category;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(
            String description) {

        this.description = description;
    }

    public String getStartingPrice() {
        return startingPrice;
    }

    public void setStartingPrice(
            String startingPrice) {

        this.startingPrice = startingPrice;
    }

    public String getCurrentBid() {
        return currentBid;
    }

    public void setCurrentBid(
            String currentBid) {

        this.currentBid = currentBid;
    }

    public String getStartTime() {
        return startTime;
    }

    public void setStartTime(
            String startTime) {

        this.startTime = startTime;
    }

    public String getEndTime() {
        return endTime;
    }

    public void setEndTime(
            String endTime) {

        this.endTime = endTime;
    }

    public String getCity() {
        return city;
    }

    public void setCity(
            String city) {

        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(
            String state) {

        this.state = state;
    }

    public List<String> getImageUrls() {
        return imageUrls;
    }

    public void setImageUrls(
            List<String> imageUrls) {

        this.imageUrls = imageUrls;
    }

    public String getHighestBidderId() {
        return highestBidderId;
    }

    public void setHighestBidderId(
            String highestBidderId) {

        this.highestBidderId = highestBidderId;
    }

    public int getBidCount() {
        return bidCount;
    }

    public void setBidCount(
            int bidCount) {

        this.bidCount = bidCount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status) {

        this.status = status;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public String getWinnerId() {
        return winnerId;
    }

    public void setWinnerId(
            String winnerId) {

        this.winnerId = winnerId;
    }

    public String getWinningAmount() {
        return winningAmount;
    }

    public void setWinningAmount(
            String winningAmount) {

        this.winningAmount = winningAmount;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(
            String createdAt) {

        this.createdAt = createdAt;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(
            String updatedAt) {

        this.updatedAt = updatedAt;
    }

    public String getVerificationStatus() {
        return verificationStatus;
    }

    public void setVerificationStatus(
            String verificationStatus) {

        this.verificationStatus = verificationStatus;
    }

}