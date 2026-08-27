package com.core2web.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.BuyerModel;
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

        try {

            db.collection("Dealers")
                    .document(dealer.getDealerId())
                    .create(dealer);

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public DealerModel getDealer(String dealerId) {

    try {

        ApiFuture<DocumentSnapshot> future =
                db.collection("Dealers").document(dealerId).get();

        DocumentSnapshot snapshot =
                future.get();

        if (snapshot.exists()) {

           

            return snapshot.toObject(
                    DealerModel.class
            );
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return null;
}
  public DealerModel getDealerByEmail(
            String email) {

       try {

        ApiFuture<QuerySnapshot> future =
                db.collection("Dealers")
                        .whereEqualTo(
                                "email",
                                email
                        )
                        .get();

        QuerySnapshot snapshot =
                future.get();

        if (!snapshot.isEmpty()) {

            DocumentSnapshot document =
                    snapshot.getDocuments()
                            .get(0);

            return document.toObject(
                    DealerModel.class
            );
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

            for (DocumentSnapshot doc :
                    snapshot.getDocuments()) {

                DealerModel dealer =
                        doc.toObject(
                                DealerModel.class
                        );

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

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "businessName",
                    dealer.getBusinessName()
            );

            updates.put(
                    "ownerName",
                    dealer.getOwnerName()
            );

            updates.put(
                    "businessType",
                    dealer.getBusinessType()
            );

            updates.put(
                    "gstNumber",
                    dealer.getGstNumber()
            );

            updates.put(
                    "email",
                    dealer.getEmail()
            );

            updates.put(
                    "phone",
                    dealer.getPhone()
            );

            updates.put(
                    "address",
                    dealer.getAddress()
            );

            updates.put(
                    "city",
                    dealer.getCity()
            );

            updates.put(
                    "state",
                    dealer.getState()
            );

            updates.put(
                    "pincode",
                    dealer.getPincode()
            );

            updates.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()
                    )
            );

            db.collection("Dealers")
                    .document(dealer.getDealerId())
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

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "verificationStatus",
                    status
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

    public boolean deleteDealer(
            String dealerId) {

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