package com.core2web.dao;

import java.time.LocalDateTime;
import java.util.*;
import com.core2web.config.FireBaseAuth;
import com.core2web.model.ReportModel;
import com.google.cloud.firestore.*;

public class ReportDao {
    private final Firestore db = FireBaseAuth.getFireStore();

    public boolean addReport(ReportModel r) {
        try {
            db.collection("Reports").document(r.getReportId()).create(r).get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public ReportModel getReport(String id) {
        try {
            DocumentSnapshot s = db.collection("Reports").document(id).get().get();
            return s.exists() ? s.toObject(ReportModel.class) : null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public List<ReportModel> getAllReports() {
        return by(null, null);
    }

    public List<ReportModel> getByBuyerId(String id) {
        return by("buyerId", id);
    }

    public boolean updateStatus(String id, String status) {
        try {
            Map<String, Object> m = new HashMap<>();
            m.put("status", status);
            m.put(
                    "updatedAt",
                    LocalDateTime.now().toString());
            db.collection("Reports").document(id).update(m).get();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private List<ReportModel> by(String f, String v) {
        List<ReportModel> r = new ArrayList<>();
        try {
            QuerySnapshot s = (f == null ? db.collection("Reports").get()
                    : db.collection("Reports").whereEqualTo(f, v).get()).get();
            for (DocumentSnapshot d : s.getDocuments()) {
                ReportModel x = d.toObject(ReportModel.class);
                if (x != null)
                    r.add(x);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return r;
    }

    public List<ReportModel> getByTargetId(
            String targetId) {

        return by(
                "targetId",
                targetId);
    }
}
