package com.core2web.model;

public class PaymentModel {

    private String paymentId;

    private String buyerId;
    private String auctionId;

    private double amount;

    private String paymentType;
    private String paymentMethod;
    private String razorpaySignature;
  

    private String razorpayOrderId;
    private String razorpayPaymentId;

    private String status;

    private String createdAt;
    private String updatedAt;

    public PaymentModel() {
    }

    public PaymentModel(
            String paymentId,
            String buyerId,
            String auctionId,
            double amount,
            String paymentType,
            String paymentMethod,
            String razorpayOrderId,
            String razorpayPaymentId,
            String razorpaySignature,
            String status,
            String createdAt,
            String updatedAt) {

        this.paymentId = paymentId;
        this.buyerId = buyerId;
        this.auctionId = auctionId;
        this.amount = amount;
        this.paymentType = paymentType;
        this.paymentMethod = paymentMethod;
        this.razorpayOrderId = razorpayOrderId;
        this.razorpayPaymentId = razorpayPaymentId;
        this.razorpaySignature=razorpaySignature;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(
            String paymentId) {

        this.paymentId = paymentId;
    }

    public String getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(
            String buyerId) {

        this.buyerId = buyerId;
    }

    public String getAuctionId() {
        return auctionId;
    }

    public void setAuctionId(
            String auctionId) {

        this.auctionId = auctionId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(
            double amount) {

        this.amount = amount;
    }

    public String getPaymentType() {
        return paymentType;
    }

    public void setPaymentType(
            String paymentType) {

        this.paymentType = paymentType;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(
            String paymentMethod) {

        this.paymentMethod = paymentMethod;
    }

    public String getRazorpayOrderId() {
        return razorpayOrderId;
    }

    public void setRazorpayOrderId(
            String razorpayOrderId) {

        this.razorpayOrderId = razorpayOrderId;
    }

    public String getRazorpayPaymentId() {
        return razorpayPaymentId;
    }

    public void setRazorpayPaymentId(
            String razorpayPaymentId) {

        this.razorpayPaymentId = razorpayPaymentId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(
            String status) {

        this.status = status;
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
      public String getRazorpaySignature() {
        return razorpaySignature;
    }
    
    public void setRazorpaySignature(String razorpaySignature) {
        this.razorpaySignature = razorpaySignature;
    }
}