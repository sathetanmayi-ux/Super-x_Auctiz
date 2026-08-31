package com.core2web.model;

public class WalletModel {

    private String walletId;
    private String buyerId;

    private double balance;

    private String createdAt;
    private String updatedAt;

    public WalletModel() {
    }

    public WalletModel(
            String walletId,
            String buyerId,
            double balance,
            String createdAt,
            String updatedAt) {

        this.walletId = walletId;
        this.buyerId = buyerId;
        this.balance = balance;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public String getWalletId() {
        return walletId;
    }

    public void setWalletId(
            String walletId) {

        this.walletId = walletId;
    }

    public String getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(
            String buyerId) {

        this.buyerId = buyerId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(
            double balance) {

        this.balance = balance;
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
}