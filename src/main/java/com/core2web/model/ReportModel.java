package com.core2web.model;

public class ReportModel {
    private String reportId, buyerId, targetType, targetId, reason, description, status, createdAt, updatedAt;

    public ReportModel(String reportId,String buyerId,String targetType, String targetId, String reason, String description,String status, String createdAt, String updatedAt) {
        this.reportId=reportId;
        this.buyerId=buyerId;
        this.targetType=targetType;
        this.targetId=targetId;
        this.reason=reason;
        this.description=description;
        this.status =status;
        this.createdAt=createdAt;
        this.updatedAt=updatedAt;
    
    }
    public ReportModel() {
}
    public String getReportId() {
        return reportId;
    }

    public void setReportId(String v) {
        reportId = v;
    }

    public String getBuyerId() {
        return buyerId;
    }

    public void setBuyerId(String v) {
        buyerId = v;
    }

    public String getTargetType() {
        return targetType;
    }

    public void setTargetType(String v) {
        targetType = v;
    }

    public String getTargetId() {
        return targetId;
    }

    public void setTargetId(String v) {
        targetId = v;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String v) {
        reason = v;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String v) {
        description = v;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String v) {
        status = v;
    }

    public String getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(String v) {
        createdAt = v;
    }

    public String getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(String v) {
        updatedAt = v;
    }
}
