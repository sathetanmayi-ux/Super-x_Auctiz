package com.core2web.dao;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.ReportModel;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.Query;
import com.google.cloud.firestore.QuerySnapshot;

public class ReportDao {

    private final Firestore db =
            FireBaseAuth.getFireStore();

  
    public boolean addReport(ReportModel report) {

        try {

            if (report == null ||
                    report.getReportId() == null ||
                    report.getReportId().isBlank()) {

                return false;
            }

            db.collection("Reports")
                    .document(report.getReportId())
                    .create(report)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }


    public ReportModel getReport(String reportId) {

        try {

            if (reportId == null ||
                    reportId.isBlank()) {

                return null;
            }

            DocumentSnapshot snapshot =
                    db.collection("Reports")
                            .document(reportId)
                            .get()
                            .get();

            if (!snapshot.exists()) {
                return null;
            }

            return snapshot.toObject(
                    ReportModel.class
            );

        } catch (Exception e) {

            e.printStackTrace();
            return null;
        }
    }

 
    public List<ReportModel> getAllReports() {

        return getByField(null, null);
    }

 
    public List<ReportModel> getByBuyerId(
            String buyerId) {

        return getByField(
                "buyerId",
                buyerId
        );
    }

  
    public List<ReportModel> getByTargetId(
            String targetId) {

        return getByField(
                "targetId",
                targetId
        );
    }

  
    public boolean updateStatus(
            String reportId,
            String status) {

        try {

            if (reportId == null ||
                    reportId.isBlank() ||
                    status == null ||
                    status.isBlank()) {

                return false;
            }

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "status",
                    status
            );

            updates.put(
                    "updatedAt",
                    LocalDateTime.now().toString()
            );

            db.collection("Reports")
                    .document(reportId)
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

 
    private List<ReportModel> getByField(
            String field,
            String value) {

        List<ReportModel> reports =
                new ArrayList<>();

        try {

            Query query =
                    db.collection("Reports");

            if (field != null &&
                    value != null) {

                query = query.whereEqualTo(
                        field,
                        value
                );
            }

            QuerySnapshot snapshot =
                    query.get().get();

            for (DocumentSnapshot document :
                    snapshot.getDocuments()) {

                ReportModel report =
                        document.toObject(
                                ReportModel.class
                        );

                if (report != null) {
                    reports.add(report);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return reports;
    }
}