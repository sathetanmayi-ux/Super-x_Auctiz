package com.core2web.model;

public class BidModel {

    private String bidId;

    private String auctionId;

    private String buyerId;

    private String bidAmount;

    private String bidTime;


    public BidModel() {
    }


    public BidModel(
            String bidId,
            String auctionId,
            String buyerId,
            String bidAmount,
            String bidTime) {

        this.bidId = bidId;
        this.auctionId = auctionId;
        this.buyerId = buyerId;
        this.bidAmount = bidAmount;
        this.bidTime = bidTime;
    }


    public String getBidId() {
        return bidId;
    }

    public void setBidId(
            String bidId) {

        this.bidId = bidId;
    }


    public String getAuctionId() {
        return auctionId;
    }

    public void setAuctionId(
            String auctionId) {

        this.auctionId = auctionId;
    }


    public String getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(
            String buyerId) {

        this.buyerId = buyerId;
    }


    public String getBidAmount() {
        return bidAmount;
    }

    public void setBidAmount(
            String bidAmount) {

        this.bidAmount = bidAmount;
    }


    public String getBidTime() {
        return bidTime;
    }

    public void setBidTime(
            String bidTime) {

        this.bidTime = bidTime;
    }
}