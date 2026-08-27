package com.core2web.controller;

import java.time.LocalDateTime;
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
                buyerId.isBlank() ||
                type == null ||
                type.isBlank() ||
                targetId == null ||
                targetId.isBlank() ||
                reason == null ||
                reason.isBlank()) {

            return false;
        }

        if (!type.equals("Dealer") &&
                !type.equals("Auction") &&
                !type.equals("Listing") &&
                !type.equals("Buyer")) {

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
                        buyerId,
                        type,
                        targetId,
                        reason,
                        description,
                        "Pending",
                        now,
                        now
                );

        return dao.addReport(
                report
        );
    }

    public ReportModel getReport(
            String id) {

        if (id == null ||
                id.isBlank()) {

            return null;
        }

        return dao.getReport(id);
    }

    public List<ReportModel> getAllReports() {

        return dao.getAllReports();
    }

    public List<ReportModel> getByBuyerId(
            String buyerId) {

        if (buyerId == null ||
                buyerId.isBlank()) {

            return new java.util.ArrayList<>();
        }

        return dao.getByBuyerId(
                buyerId
        );
    }

    public boolean updateStatus(
            String id,
            String status) {

        if (id == null ||
                id.isBlank() ||
                status == null ||
                status.isBlank()) {

            return false;
        }

        if (!status.equals("Pending") &&
                !status.equals("Under Review") &&
                !status.equals("Resolved") &&
                !status.equals("Rejected")) {

            return false;
        }

        ReportModel report =
                dao.getReport(id);

        if (report == null) {
            return false;
        }

        return dao.updateStatus(
                id,
                status
        );
    }
    public List<ReportModel> getByTargetId(
        String targetId) {

    if (targetId == null ||
            targetId.isBlank()) {

        return new java.util.ArrayList<>();
    }

    return dao.getByTargetId(
            targetId
    );
}
}