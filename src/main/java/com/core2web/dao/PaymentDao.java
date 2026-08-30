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

        if (payment == null ||
                payment.getPaymentId() == null ||
                payment.getPaymentId().isBlank()) {

            System.out.println(
                    "PaymentDao: Invalid payment.");

            return false;
        }

        try {

            System.out.println();
            System.out.println(
                    "==========================================");

            System.out.println(
                    "ADDING PAYMENT TO FIRESTORE");

            System.out.println(
                    "Internal Payment ID : "
                            + payment.getPaymentId());

            System.out.println(
                    "Buyer ID : "
                            + payment.getBuyerId());

            System.out.println(
                    "Amount : ₹"
                            + payment.getAmount());

            System.out.println(
                    "Payment Type : "
                            + payment.getPaymentType());

            System.out.println(
                    "Payment Method : "
                            + payment.getPaymentMethod());

            System.out.println(
                    "Razorpay Order ID : "
                            + payment.getRazorpayOrderId());

            System.out.println(
                    "Status : "
                            + payment.getStatus());

            System.out.println(
                    "==========================================");


            db.collection("Payments")
                    .document(
                            payment.getPaymentId())
                    .create(payment)
                    .get();


            System.out.println(
                    "Payment added successfully.");

            return true;

        } catch (Exception e) {

            System.out.println(
                    "ERROR: Unable to add payment.");

            e.printStackTrace();

            return false;
        }
    }


   
    public PaymentModel getPayment(
            String paymentId) {

        if (paymentId == null ||
                paymentId.isBlank()) {

            return null;
        }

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

            System.out.println(
                    "ERROR: Unable to get payment.");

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

        if (buyerId == null ||
                buyerId.isBlank()) {

            return new ArrayList<>();
        }

        return getByField(
                "buyerId",
                buyerId);
    }


    public List<PaymentModel> getByAuctionId(
            String auctionId) {

        if (auctionId == null ||
                auctionId.isBlank()) {

            return new ArrayList<>();
        }

        return getByField(
                "auctionId",
                auctionId);
    }


   
    public List<PaymentModel> getByStatus(
            String status) {

        if (status == null ||
                status.isBlank()) {

            return new ArrayList<>();
        }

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

            System.out.println(
                    "ERROR: Unable to fetch payments.");

            e.printStackTrace();
        }

        return payments;
    }


 
    public boolean updatePayment(
            PaymentModel payment) {

        if (payment == null ||
                payment.getPaymentId() == null ||
                payment.getPaymentId().isBlank()) {

            return false;
        }

        try {

            db.collection("Payments")
                    .document(
                            payment.getPaymentId())
                    .set(payment)
                    .get();

            return true;

        } catch (Exception e) {

            System.out.println(
                    "ERROR: Unable to update payment.");

            e.printStackTrace();

            return false;
        }
    }



    public boolean updateStatus(
            String paymentId,
            String status) {

        if (paymentId == null ||
                paymentId.isBlank() ||
                status == null ||
                status.isBlank()) {

            return false;
        }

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

            System.out.println(
                    "Payment status updated: "
                            + status);

            return true;

        } catch (Exception e) {

            System.out.println(
                    "ERROR: Unable to update payment status.");

            e.printStackTrace();

            return false;
        }
    }


  
    public PaymentModel getByRazorpayOrderId(
            String razorpayOrderId) {

        if (razorpayOrderId == null ||
                razorpayOrderId.isBlank()) {

            return null;
        }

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

            System.out.println(
                    "ERROR: Unable to find payment by Order ID.");

            e.printStackTrace();
        }

        return null;
    }


 
    public PaymentModel getByRazorpayPaymentId(
            String razorpayPaymentId) {

        if (razorpayPaymentId == null ||
                razorpayPaymentId.isBlank()) {

            return null;
        }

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

            System.out.println(
                    "ERROR: Unable to find payment by Razorpay Payment ID.");

            e.printStackTrace();
        }

        return null;
    }


 
    public boolean completeRazorpayPayment(
            String paymentId,
            String razorpayPaymentId,
            String razorpaySignature) {

        if (paymentId == null ||
                paymentId.isBlank()) {

            return false;
        }

        if (razorpayPaymentId == null ||
                razorpayPaymentId.isBlank()) {

            return false;
        }

        try {

            System.out.println();
            System.out.println(
                    "==========================================");

            System.out.println(
                    "UPDATING PAYMENT IN FIRESTORE");

            System.out.println(
                    "Internal Payment ID : "
                            + paymentId);

            System.out.println(
                    "Razorpay Payment ID : "
                            + razorpayPaymentId);

            System.out.println(
                    "==========================================");


            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "razorpayPaymentId",
                    razorpayPaymentId);

            updates.put(
                    "razorpaySignature",
                    razorpaySignature == null
                            ? ""
                            : razorpaySignature);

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


            System.out.println(
                    "Firestore payment updated successfully.");

            System.out.println(
                    "Status : SUCCESS");

            System.out.println(
                    "Razorpay Payment ID : "
                            + razorpayPaymentId);

            return true;

        } catch (Exception e) {

            System.out.println(
                    "ERROR: Unable to complete Razorpay payment.");

            e.printStackTrace();

            return false;
        }
    }
}