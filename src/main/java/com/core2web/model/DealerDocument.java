package com.core2web.model;

public class DealerDocument {

    private String documentId;

    private String dealerId;

    private String documentType;

    private String documentName;

    private String cloudinaryUrl;

    private String status;

    private String uploadedAt;


   
    public DealerDocument() {
    }


    public DealerDocument(
            String documentId,
            String dealerId,
            String documentType,
            String documentName,
            String cloudinaryUrl
    ) {

        this.documentId = documentId;
        this.dealerId = dealerId;
        this.documentType = documentType;
        this.documentName = documentName;
        this.cloudinaryUrl = cloudinaryUrl;
        this.status = "Pending";
        this.uploadedAt =
                String.valueOf(
                        System.currentTimeMillis()
                );
    }


    public String getDocumentId() {
        return documentId;
    }

    public void setDocumentId(String documentId) {
        this.documentId = documentId;
    }


    public String getDealerId() {
        return dealerId;
    }

    public void setDealerId(String dealerId) {
        this.dealerId = dealerId;
    }


    public String getDocumentType() {
        return documentType;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }


    public String getDocumentName() {
        return documentName;
    }

    public void setDocumentName(String documentName) {
        this.documentName = documentName;
    }


    public String getCloudinaryUrl() {
        return cloudinaryUrl;
    }

    public void setCloudinaryUrl(String cloudinaryUrl) {
        this.cloudinaryUrl = cloudinaryUrl;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public String getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(String uploadedAt) {
        this.uploadedAt = uploadedAt;
    }
}