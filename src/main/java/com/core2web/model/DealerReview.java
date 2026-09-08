package com.core2web.model;

public class DealerReview {

    private String reviewId;
    private String dealerId;

    private String buyerId;
    private String buyerName;

    private double rating;
    private String review;

    private String listingId;
    private String auctionId;

    private String createdAt;
    private String updatedAt;

    private String status;


    
    public DealerReview() {
    }


    public DealerReview(
            String reviewId,
            String dealerId,
            String buyerId,
            String buyerName,
            double rating,
            String review,
            String listingId,
            String auctionId,
            String createdAt,
            String updatedAt,
            String status) {

        this.reviewId = reviewId;
        this.dealerId = dealerId;
        this.buyerId = buyerId;
        this.buyerName = buyerName;
        this.rating = rating;
        this.review = review;
        this.listingId = listingId;
        this.auctionId = auctionId;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.status = status;
    }


    public String getReviewId() {
        return reviewId;
    }

    public void setReviewId(String reviewId) {
        this.reviewId = reviewId;
    }


    public String getDealerId() {
        return dealerId;
    }

    public void setDealerId(String dealerId) {
        this.dealerId = dealerId;
    }


    public String getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(String buyerId) {
        this.buyerId = buyerId;
    }


    public String getBuyerName() {
        return buyerName;
    }

    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }


    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }


    public String getReview() {
        return review;
    }

    public void setReview(String review) {
        this.review = review;
    }


    public String getListingId() {
        return listingId;
    }

    public void setListingId(String listingId) {
        this.listingId = listingId;
    }


    public String getAuctionId() {
        return auctionId;
    }

    public void setAuctionId(String auctionId) {
        this.auctionId = auctionId;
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


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}