package com.core2web.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.DealerModel;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

public class DealerDao {

    private final Firestore db =
            FireBaseAuth.getFireStore();

    public boolean addDealer(
            DealerModel dealer) {

        if (dealer == null ||
                dealer.getDealerId() == null ||
                dealer.getDealerId().isBlank()) {

            return false;
        }

        try {

            db.collection("Dealers")
                    .document(dealer.getDealerId())
                    .create(dealer)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public DealerModel getDealer(
            String dealerId) {

        if (dealerId == null ||
                dealerId.isBlank()) {

            return null;
        }

        try {

            ApiFuture<DocumentSnapshot> future =
                    db.collection("Dealers")
                            .document(dealerId)
                            .get();

            DocumentSnapshot snapshot =
                    future.get();

            if (snapshot.exists()) {

                return snapshot.toObject(
                        DealerModel.class);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public DealerModel getDealerByEmail(
            String email) {

        if (email == null ||
                email.isBlank()) {

            return null;
        }

        try {

            ApiFuture<QuerySnapshot> future =
                    db.collection("Dealers")
                            .whereEqualTo(
                                    "email",
                                    email)
                            .limit(1)
                            .get();

            QuerySnapshot snapshot =
                    future.get();

            for (DocumentSnapshot document :
                    snapshot.getDocuments()) {

                DealerModel dealer =
                        document.toObject(
                                DealerModel.class);

                if (dealer != null) {
                    return dealer;
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public List<DealerModel> getAllDealers() {

        List<DealerModel> dealers =
                new ArrayList<>();

        try {

            ApiFuture<QuerySnapshot> future =
                    db.collection("Dealers")
                            .get();

            QuerySnapshot snapshot =
                    future.get();

            for (DocumentSnapshot document :
                    snapshot.getDocuments()) {

                DealerModel dealer =
                        document.toObject(
                                DealerModel.class);

                if (dealer != null) {

                    dealers.add(dealer);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return dealers;
    }

    public boolean updateDealer(
            DealerModel dealer) {

        if (dealer == null ||
                dealer.getDealerId() == null ||
                dealer.getDealerId().isBlank()) {

            return false;
        }

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "businessName",
                    dealer.getBusinessName());

            updates.put(
                    "ownerName",
                    dealer.getOwnerName());

            updates.put(
                    "businessType",
                    dealer.getBusinessType());

            updates.put(
                    "gstNumber",
                    dealer.getGstNumber());

            updates.put(
                    "email",
                    dealer.getEmail());

            updates.put(
                    "phone",
                    dealer.getPhone());

            updates.put(
                    "address",
                    dealer.getAddress());

            updates.put(
                    "city",
                    dealer.getCity());

            updates.put(
                    "state",
                    dealer.getState());

            updates.put(
                    "pincode",
                    dealer.getPincode());

            updates.put(
                    "profileImagePath",
                    dealer.getProfileImagePath());

            updates.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()));

            db.collection("Dealers")
                    .document(
                            dealer.getDealerId())
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public boolean updateRatingAndReviewCount(
        String dealerId,
        double rating,
        int totalReviews) {

    if (dealerId == null ||
            dealerId.isBlank()) {

        return false;
    }

    try {

        Map<String, Object> updates =
                new HashMap<>();

        updates.put(
                "rating",
                rating
        );

        updates.put(
                "totalReviews",
                totalReviews
        );

        updates.put(
                "updatedAt",
                String.valueOf(
                        System.currentTimeMillis()
                )
        );

        db.collection("Dealers")
                .document(dealerId)
                .update(updates)
                .get();

        return true;

    } catch (Exception e) {

        e.printStackTrace();
    }

    return false;
}

    public boolean updateVerificationStatus(
            String dealerId,
            String status) {

        if (dealerId == null ||
                dealerId.isBlank() ||
                status == null ||
                status.isBlank()) {

            return false;
        }

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "verificationStatus",
                    status);

            updates.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()));

            db.collection("Dealers")
                    .document(dealerId)
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteDealer(
            String dealerId) {

        if (dealerId == null ||
                dealerId.isBlank()) {

            return false;
        }

        try {

            db.collection("Dealers")
                    .document(dealerId)
                    .delete()
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}