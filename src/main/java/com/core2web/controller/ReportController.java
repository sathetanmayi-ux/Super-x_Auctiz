package com.core2web.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import com.core2web.dao.ReportDao;
import com.core2web.model.ReportModel;

public class ReportController {

    private final ReportDao dao =
            new ReportDao();

  
    public boolean submitReport(
            String buyerId,
            String type,
            String targetId,
            String reason,
            String description) {

     
        if (buyerId == null ||
                buyerId.isBlank()) {

            return false;
        }

        if (type == null ||
                type.isBlank()) {

            return false;
        }

        if (targetId == null ||
                targetId.isBlank()) {

            return false;
        }

        if (reason == null ||
                reason.isBlank()) {

            return false;
        }

        if (description == null ||
                description.isBlank()) {

            return false;
        }

      
        if (!isValidTargetType(type)) {
            return false;
        }

   
        String now =
                LocalDateTime.now()
                        .toString();

  
        String reportId =
                "RPT-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();

    
        ReportModel report =
                new ReportModel(
                        reportId,
                        buyerId.trim(),
                        type.trim(),
                        targetId.trim(),
                        reason.trim(),
                        description.trim(),
                        "Pending",
                        now,
                        now
                );

     
        return dao.addReport(report);
    }

    private boolean isValidTargetType(
            String type) {

        return type.equals("Auction")
                || type.equals("Item / Product")
                || type.equals("Seller / Dealer")
                || type.equals("Payment")
                || type.equals("Account")
                || type.equals("Other");
    }

  
    public ReportModel getReport(
            String reportId) {

        if (reportId == null ||
                reportId.isBlank()) {

            return null;
        }

        return dao.getReport(
                reportId.trim()
        );
    }

   
    public List<ReportModel> getAllReports() {

        return dao.getAllReports();
    }

   
    public List<ReportModel> getByBuyerId(
            String buyerId) {

        if (buyerId == null ||
                buyerId.isBlank()) {

            return new ArrayList<>();
        }

        return dao.getByBuyerId(
                buyerId.trim()
        );
    }

  
    public List<ReportModel> getByTargetId(
            String targetId) {

        if (targetId == null ||
                targetId.isBlank()) {

            return new ArrayList<>();
        }

        return dao.getByTargetId(
                targetId.trim()
        );
    }

  
    public boolean updateStatus(
            String reportId,
            String status) {

        if (reportId == null ||
                reportId.isBlank()) {

            return false;
        }

        if (status == null ||
                status.isBlank()) {

            return false;
        }

      
        if (!isValidStatus(status)) {
            return false;
        }

       
        ReportModel report =
                dao.getReport(
                        reportId.trim()
                );

        if (report == null) {
            return false;
        }

      
        return dao.updateStatus(
                reportId.trim(),
                status.trim()
        );
    }

    private boolean isValidStatus(
            String status) {

        return status.equals("Pending")
                || status.equals("Under Review")
                || status.equals("Resolved")
                || status.equals("Rejected");
    }
}