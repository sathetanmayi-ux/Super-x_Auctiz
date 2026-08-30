package com.core2web.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.PaymentModel;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

public class PaymentDao {

    private final Firestore db =
            FireBaseAuth.getFireStore();

    public boolean addPayment(
            PaymentModel payment) {

        try {

            db.collection("Payments")
                    .document(
                            payment.getPaymentId())
                    .create(payment)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public PaymentModel getPayment(
            String paymentId) {

        try {

            ApiFuture<DocumentSnapshot> future =
                    db.collection("Payments")
                        .document(paymentId)
                        .get();

            DocumentSnapshot snapshot =
                    future.get();

            if (snapshot.exists()) {

                return snapshot.toObject(
                        PaymentModel.class);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public List<PaymentModel> getAllPayments() {

        return getByField(
                null,
                null);
    }

    public List<PaymentModel> getByBuyerId(
            String buyerId) {

        return getByField(
                "buyerId",
                buyerId);
    }

    public List<PaymentModel> getByAuctionId(
            String auctionId) {

        return getByField(
                "auctionId",
                auctionId);
    }

    public List<PaymentModel> getByStatus(
            String status) {

        return getByField(
                "status",
                status);
    }

    private List<PaymentModel> getByField(
            String field,
            String value) {

        List<PaymentModel> payments =
                new ArrayList<>();

        try {

            ApiFuture<QuerySnapshot> future;

            if (field == null) {

                future =
                        db.collection("Payments")
                                .get();

            } else {

                future =
                        db.collection("Payments")
                                .whereEqualTo(
                                        field,
                                        value)
                                .get();
            }

            QuerySnapshot snapshot =
                    future.get();

            for (DocumentSnapshot document :
                    snapshot.getDocuments()) {

                PaymentModel payment =
                        document.toObject(
                                PaymentModel.class);

                if (payment != null) {

                    payments.add(payment);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return payments;
    }

    public boolean updatePayment(
            PaymentModel payment) {

        try {

            db.collection("Payments")
                    .document(
                            payment.getPaymentId())
                    .set(payment)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public boolean updateStatus(
            String paymentId,
            String status) {

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "status",
                    status);

            updates.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()));

            db.collection("Payments")
                    .document(paymentId)
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public PaymentModel getByRazorpayOrderId(
            String razorpayOrderId) {

        try {

            ApiFuture<QuerySnapshot> future =
                    db.collection("Payments")
                            .whereEqualTo(
                                    "razorpayOrderId",
                                    razorpayOrderId)
                            .limit(1)
                            .get();

            QuerySnapshot snapshot =
                    future.get();

            for (DocumentSnapshot document :
                    snapshot.getDocuments()) {

                PaymentModel payment =
                        document.toObject(
                                PaymentModel.class);

                if (payment != null) {

                    return payment;
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public PaymentModel getByRazorpayPaymentId(
            String razorpayPaymentId) {

        try {

            ApiFuture<QuerySnapshot> future =
                    db.collection("Payments")
                            .whereEqualTo(
                                    "razorpayPaymentId",
                                    razorpayPaymentId)
                            .limit(1)
                            .get();

            QuerySnapshot snapshot =
                    future.get();

            for (DocumentSnapshot document :
                    snapshot.getDocuments()) {

                PaymentModel payment =
                        document.toObject(
                                PaymentModel.class);

                if (payment != null) {

                    return payment;
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public boolean completeRazorpayPayment(
            String paymentId,
            String razorpayPaymentId,
            String razorpaySignature) {

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "razorpayPaymentId",
                    razorpayPaymentId);

            updates.put(
                    "razorpaySignature",
                    razorpaySignature);

            updates.put(
                    "status",
                    "SUCCESS");

            updates.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()));

            db.collection("Payments")
                    .document(paymentId)
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}