package com.core2web.model;

public class DealerBankDetails {

    private String accountHolderName;
    private String bankName;
    private String accountNumber;
    private String ifscCode;
    private String dealerId;
    private String updatedAt;

    public DealerBankDetails() {
    }

    public DealerBankDetails(
            String accountHolderName,
            String bankName,
            String accountNumber,
            String ifscCode,
            String updatedAt) {

        this.accountHolderName = accountHolderName;
        this.bankName = bankName;
        this.accountNumber = accountNumber;
        this.ifscCode = ifscCode;
        this.updatedAt = updatedAt;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public void setAccountHolderName(
            String accountHolderName) {

        this.accountHolderName = accountHolderName;
    }

    public String getBankName() {
        return bankName;
    }

    public void setBankName(
            String bankName) {

        this.bankName = bankName;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(
            String accountNumber) {

        this.accountNumber = accountNumber;
    }

    public String getIfscCode() {
        return ifscCode;
    }

    public void setIfscCode(
            String ifscCode) {

        this.ifscCode = ifscCode;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(
            String updatedAt) {

        this.updatedAt = updatedAt;
    }
    public void setDealerId(String dealerId) {
    this.dealerId = dealerId;
}

public String getDealerId() {
    return dealerId;
}
}