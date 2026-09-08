package com.core2web.dao;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.DealerBankDetails;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;

import java.util.HashMap;
import java.util.Map;

public class DealerBankDetailsDao {

    private final Firestore db =
            FireBaseAuth.getFireStore();

    public boolean saveBankDetails(
            String dealerId,
            DealerBankDetails details) {

        if (dealerId == null ||
                dealerId.isBlank() ||
                details == null) {

            return false;
        }

        try {

            Map<String, Object> data =
                    new HashMap<>();

            data.put(
                    "accountHolderName",
                    details.getAccountHolderName()
            );

            data.put(
                    "bankName",
                    details.getBankName()
            );

            data.put(
                    "accountNumber",
                    details.getAccountNumber()
            );

            data.put(
                    "ifscCode",
                    details.getIfscCode()
            );

            data.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()
                    )
            );

            db.collection("Dealers")
                    .document(dealerId)
                    .collection("bankDetails")
                    .document("details")
                    .set(data)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public DealerBankDetails getBankDetails(
            String dealerId) {

        if (dealerId == null ||
                dealerId.isBlank()) {

            return null;
        }

        try {

            DocumentSnapshot snapshot =
                    db.collection("Dealers")
                            .document(dealerId)
                            .collection("bankDetails")
                            .document("details")
                            .get()
                            .get();

            if (snapshot.exists()) {

                return snapshot.toObject(
                        DealerBankDetails.class
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }
}