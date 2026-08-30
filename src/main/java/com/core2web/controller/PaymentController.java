package com.core2web.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import org.json.JSONObject;

import com.core2web.config.RazorpayConfig;
import com.core2web.dao.AuctionDao;
import com.core2web.dao.PaymentDao;
import com.core2web.model.AuctionModel;
import com.core2web.model.PaymentModel;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.Utils;

public class PaymentController {

    private final PaymentDao paymentDao =
            new PaymentDao();

    private final WalletController walletController =
            new WalletController();

    private final AuctionDao auctionDao =
            new AuctionDao();

    /*
     * ============================================================
     * WALLET RECHARGE - CREATE RAZORPAY ORDER
     * ============================================================
     */

    public String createRazorpayOrder(
            String buyerId,
            double amount) {

        if (buyerId == null ||
                buyerId.isBlank() ||
                amount <= 0) {

            System.out.println(
                    "Invalid buyer ID or amount."
            );

            return null;
        }

        try {

            System.out.println();
            System.out.println(
                    "=========================================="
            );
            System.out.println(
                    "CREATING RAZORPAY ORDER"
            );
            System.out.println(
                    "=========================================="
            );

            /*
             * Get Razorpay client.
             */
            RazorpayClient razorpay =
                    RazorpayConfig.getClient();

            /*
             * Convert rupees to paise.
             */
            long amountInPaise =
                    Math.round(amount * 100);

            System.out.println(
                    "Buyer ID      : " + buyerId
            );

            System.out.println(
                    "Amount        : ₹" + amount
            );

            System.out.println(
                    "Amount Paise  : " + amountInPaise
            );

            /*
             * Create unique receipt.
             */
            String receipt =
                    "WAL-" +
                    buyerId +
                    "-" +
                    System.currentTimeMillis();

            /*
             * Razorpay order request.
             */
            JSONObject orderRequest =
                    new JSONObject();

            orderRequest.put(
                    "amount",
                    amountInPaise);

            orderRequest.put(
                    "currency",
                    "INR");

            orderRequest.put(
                    "receipt",
                    receipt);

            /*
             * Add notes.
             */
            JSONObject notes =
                    new JSONObject();

            notes.put(
                    "buyerId",
                    buyerId);

            notes.put(
                    "paymentType",
                    "WALLET_RECHARGE");

            orderRequest.put(
                    "notes",
                    notes);

            /*
             * Create Razorpay order.
             */
            System.out.println(
                    "Sending order request to Razorpay..."
            );

            Order order =
                    razorpay.orders.create(
                            orderRequest);

            String orderId =
                    order.get("id");

            System.out.println();
            System.out.println(
                    "Razorpay Order Created"
            );

            System.out.println(
                    "Order ID : " + orderId
            );

            /*
             * Save pending payment in Firestore.
             */
            boolean saved =
                    createPendingWalletRecharge(
                            buyerId,
                            amount,
                            orderId);

            if (!saved) {

                System.out.println(
                        "ERROR: Could not save pending payment."
                );

                return null;
            }

            System.out.println(
                    "Pending payment saved successfully."
            );

            System.out.println(
                    "=========================================="
            );

            return orderId;

        } catch (Exception e) {

            System.out.println();
            System.out.println(
                    "ERROR CREATING RAZORPAY ORDER"
            );

            e.printStackTrace();
        }

        return null;
    }

    /*
     * ============================================================
     * CREATE PENDING WALLET RECHARGE
     * ============================================================
     */

    public boolean createPendingWalletRecharge(
            String buyerId,
            double amount,
            String razorpayOrderId) {

        if (buyerId == null ||
                buyerId.isBlank() ||
                amount <= 0 ||
                razorpayOrderId == null ||
                razorpayOrderId.isBlank()) {

            return false;
        }

        try {

            /*
             * Check whether this Razorpay order
             * has already been stored.
             */
            PaymentModel existing =
                    paymentDao.getByRazorpayOrderId(
                            razorpayOrderId);

            if (existing != null) {

                System.out.println(
                        "Payment already exists for order: "
                                + razorpayOrderId
                );

                return false;
            }

            /*
             * Generate our own payment ID.
             */
            String paymentId =
                    "PAY-" +
                    UUID.randomUUID()
                            .toString()
                            .substring(0, 8)
                            .toUpperCase();

            String now =
                    LocalDateTime.now()
                            .toString();

            /*
             * Create pending payment.
             */
            PaymentModel payment =
                    new PaymentModel(
                            paymentId,
                            buyerId,
                            "",
                            amount,
                            "WALLET_RECHARGE",
                            "RAZORPAY",
                            razorpayOrderId,
                            "",
                            "",
                            "PENDING",
                            now,
                            now);

            return paymentDao.addPayment(
                    payment);

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    /*
     * ============================================================
     * VERIFY RAZORPAY PAYMENT
     * ============================================================
     */

    public boolean verifyRazorpayPayment(
            String buyerId,
            String razorpayOrderId,
            String razorpayPaymentId,
            String razorpaySignature) {

        /*
         * ========================================================
         * BASIC VALIDATION
         * ========================================================
         */

        if (buyerId == null ||
                buyerId.isBlank()) {

            System.out.println(
                    "Verification failed: invalid buyer ID."
            );

            return false;
        }

        if (razorpayOrderId == null ||
                razorpayOrderId.isBlank()) {

            System.out.println(
                    "Verification failed: missing order ID."
            );

            return false;
        }

        if (razorpayPaymentId == null ||
                razorpayPaymentId.isBlank()) {

            System.out.println(
                    "Verification failed: missing payment ID."
            );

            return false;
        }

        if (razorpaySignature == null ||
                razorpaySignature.isBlank()) {

            System.out.println(
                    "Verification failed: missing signature."
            );

            return false;
        }

        try {

            System.out.println();
            System.out.println(
                    "=========================================="
            );
            System.out.println(
                    "STARTING RAZORPAY PAYMENT VERIFICATION"
            );
            System.out.println(
                    "=========================================="
            );

            System.out.println(
                    "Buyer ID     : " + buyerId
            );

            System.out.println(
                    "Order ID     : " + razorpayOrderId
            );

            System.out.println(
                    "Payment ID   : " + razorpayPaymentId
            );


            /*
             * ====================================================
             * 1. FIND FIRESTORE PAYMENT
             * ====================================================
             */

            PaymentModel payment =
                    paymentDao.getByRazorpayOrderId(
                            razorpayOrderId);

            if (payment == null) {

                System.out.println(
                        "ERROR: Firestore payment record not found."
                );

                return false;
            }

            System.out.println(
                    "Firestore Payment ID : "
                            + payment.getPaymentId()
            );

            System.out.println(
                    "Firestore Status     : "
                            + payment.getStatus()
            );


            /*
             * ====================================================
             * 2. VERIFY BUYER
             * ====================================================
             */

            if (!buyerId.equals(
                    payment.getBuyerId())) {

                System.out.println(
                        "ERROR: Buyer ID mismatch."
                );

                return false;
            }


            /*
             * ====================================================
             * 3. VERIFY PAYMENT TYPE
             * ====================================================
             */

            if (!"WALLET_RECHARGE".equalsIgnoreCase(
                    payment.getPaymentType())) {

                System.out.println(
                        "ERROR: Payment is not a wallet recharge."
                );

                return false;
            }


            /*
             * ====================================================
             * 4. VERIFY PAYMENT METHOD
             * ====================================================
             */

            if (!"RAZORPAY".equalsIgnoreCase(
                    payment.getPaymentMethod())) {

                System.out.println(
                        "ERROR: Payment method is not Razorpay."
                );

                return false;
            }


            /*
             * ====================================================
             * 5. CHECK CURRENT PAYMENT STATUS
             * ====================================================
             */

            if ("SUCCESS".equalsIgnoreCase(
                    payment.getStatus())) {

                System.out.println(
                        "Payment has already been completed."
                );

                return true;
            }


            /*
             * ====================================================
             * 6. GET RAZORPAY CLIENT
             * ====================================================
             */

            RazorpayClient razorpay =
                    RazorpayConfig.getClient();


            /*
             * ====================================================
             * 7. FETCH RAZORPAY ORDER
             * ====================================================
             */

            System.out.println(
                    "Fetching Razorpay order..."
            );

            Order order =
                    razorpay.orders.fetch(
                            razorpayOrderId);


            /*
             * ====================================================
             * 8. VERIFY ORDER ID
             * ====================================================
             */

            String returnedOrderId =
                    order.get("id");

            if (!razorpayOrderId.equals(
                    returnedOrderId)) {

                System.out.println(
                        "ERROR: Order ID mismatch."
                );

                paymentDao.updateStatus(
                        payment.getPaymentId(),
                        "FAILED");

                return false;
            }


            /*
             * ====================================================
             * 9. VERIFY ORDER AMOUNT
             * ====================================================
             */

            long razorpayOrderAmount =
                    order.get("amount");

            long expectedAmount =
                    Math.round(
                            payment.getAmount() * 100);

            System.out.println(
                    "Razorpay Order Amount : "
                            + razorpayOrderAmount
            );

            System.out.println(
                    "Expected Amount       : "
                            + expectedAmount
            );

            if (razorpayOrderAmount != expectedAmount) {

                System.out.println(
                        "ERROR: Amount mismatch."
                );

                paymentDao.updateStatus(
                        payment.getPaymentId(),
                        "FAILED");

                return false;
            }


            /*
             * ====================================================
             * 10. PRINT ORDER STATUS
             * ====================================================
             */

            String orderStatus =
                    order.get("status");

            System.out.println(
                    "Razorpay Order Status : "
                            + orderStatus
            );


            /*
             * ====================================================
             * 11. VERIFY SIGNATURE
             * ====================================================
             */

            System.out.println(
                    "Verifying Razorpay signature..."
            );

            JSONObject options =
                    new JSONObject();

            options.put(
                    "razorpay_order_id",
                    razorpayOrderId);

            options.put(
                    "razorpay_payment_id",
                    razorpayPaymentId);

            options.put(
                    "razorpay_signature",
                    razorpaySignature);

            boolean signatureVerified =
                    Utils.verifyPaymentSignature(
                            options,
                            RazorpayConfig.getKeySecret());

            System.out.println(
                    "Signature Verified : "
                            + signatureVerified
            );


            if (!signatureVerified) {

                System.out.println(
                        "ERROR: Signature verification failed."
                );

                paymentDao.updateStatus(
                        payment.getPaymentId(),
                        "FAILED");

                return false;
            }


            /*
             * ====================================================
             * 12. FETCH ACTUAL RAZORPAY PAYMENT
             * ====================================================
             */

            System.out.println(
                    "Fetching Razorpay payment..."
            );

            com.razorpay.Payment razorpayPayment =
                    razorpay.payments.fetch(
                            razorpayPaymentId);


            String actualPaymentStatus =
                    razorpayPayment.get("status");

            System.out.println(
                    "Razorpay Payment Status : "
                            + actualPaymentStatus
            );


            /*
             * ====================================================
             * 13. VERIFY PAYMENT AMOUNT
             * ====================================================
             */

            long actualPaymentAmount =
                    razorpayPayment.get("amount");

            System.out.println(
                    "Razorpay Payment Amount : "
                            + actualPaymentAmount
            );

            if (actualPaymentAmount != expectedAmount) {

                System.out.println(
                        "ERROR: Payment amount mismatch."
                );

                paymentDao.updateStatus(
                        payment.getPaymentId(),
                        "FAILED");

                return false;
            }


            /*
             * ====================================================
             * 14. PAYMENT MUST BE CAPTURED
             * ====================================================
             */

            if (!"captured".equalsIgnoreCase(
                    actualPaymentStatus)) {

                System.out.println(
                        "Payment is not captured yet."
                );

                /*
                 * Do NOT mark the payment FAILED.
                 *
                 * It may still be processing.
                 */
                return false;
            }


            /*
             * ====================================================
             * 15. CREDIT WALLET
             * ====================================================
             */

            System.out.println();
            System.out.println(
                    "Payment verified."
            );

            System.out.println(
                    "Crediting wallet..."
            );

            System.out.println(
                    "Amount : ₹"
                            + payment.getAmount()
            );


            boolean walletUpdated =
                    walletController.addBalance(
                            buyerId,
                            payment.getAmount());


            if (!walletUpdated) {

                System.out.println(
                        "ERROR: Wallet could not be updated."
                );

                paymentDao.updateStatus(
                        payment.getPaymentId(),
                        "FAILED");

                return false;
            }


            /*
             * ====================================================
             * 16. COMPLETE FIRESTORE PAYMENT
             * ====================================================
             */

            System.out.println(
                    "Updating Firestore payment..."
            );

            boolean paymentCompleted =
                    paymentDao.completeRazorpayPayment(
                            payment.getPaymentId(),
                            razorpayPaymentId,
                            razorpaySignature);


            if (!paymentCompleted) {

                System.out.println(
                        "ERROR: Firestore payment could not be completed."
                );

                return false;
            }


            /*
             * ====================================================
             * SUCCESS
             * ====================================================
             */

            System.out.println();
            System.out.println(
                    "=========================================="
            );

            System.out.println(
                    "PAYMENT VERIFICATION SUCCESSFUL"
            );

            System.out.println(
                    "Wallet updated successfully."
            );

            System.out.println(
                    "Firestore payment marked SUCCESS."
            );

            System.out.println(
                    "=========================================="
            );

            return true;


        } catch (Exception e) {

            System.out.println();
            System.out.println(
                    "=========================================="
            );

            System.out.println(
                    "PAYMENT VERIFICATION ERROR"
            );

            System.out.println(
                    "=========================================="
            );

            e.printStackTrace();

            return false;
        }
    }


    /*
     * ============================================================
     * AUCTION PAYMENT - WALLET
     * ============================================================
     */

    public boolean payForAuction(
            String buyerId,
            String auctionId) {

        if (buyerId == null ||
                buyerId.isBlank() ||
                auctionId == null ||
                auctionId.isBlank()) {

            return false;
        }

        AuctionModel auction =
                auctionDao.getAuction(
                        auctionId);

        if (auction == null) {
            return false;
        }

        /*
         * Auction must be completed.
         */
        if (!"Completed".equalsIgnoreCase(
                auction.getStatus())) {

            return false;
        }

        /*
         * Auction must not already be paid.
         */
        if ("PAID".equalsIgnoreCase(
                auction.getPaymentStatus())) {

            return false;
        }

        /*
         * Only the winner can pay.
         */
        if (!buyerId.equals(
                auction.getWinnerId())) {

            return false;
        }

        double winningAmount;

        try {

            winningAmount =
                    Double.parseDouble(
                            auction.getWinningAmount());

        } catch (Exception e) {

            return false;
        }

        if (winningAmount <= 0) {
            return false;
        }

        /*
         * Check wallet balance.
         */
        double balance =
                walletController.getBalance(
                        buyerId);

        if (balance < winningAmount) {
            return false;
        }

        /*
         * Deduct wallet balance.
         */
        boolean deducted =
                walletController.deductBalance(
                        buyerId,
                        winningAmount);

        if (!deducted) {
            return false;
        }

        String paymentId =
                "PAY-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();

        String now =
                LocalDateTime.now()
                        .toString();

        PaymentModel payment =
                new PaymentModel(
                        paymentId,
                        buyerId,
                        auctionId,
                        winningAmount,
                        "AUCTION_PAYMENT",
                        "WALLET",
                        "",
                        "",
                        "",
                        "SUCCESS",
                        now,
                        now);

        /*
         * Save payment record.
         */
        boolean saved =
                paymentDao.addPayment(
                        payment);

        if (!saved) {

            /*
             * Attempt rollback.
             */
            walletController.addBalance(
                    buyerId,
                    winningAmount);

            return false;
        }

        /*
         * Mark auction as paid.
         */
        boolean auctionUpdated =
                auctionDao.updatePaymentStatus(
                        auctionId,
                        "PAID");

        if (!auctionUpdated) {

            /*
             * Attempt rollback.
             */
            walletController.addBalance(
                    buyerId,
                    winningAmount);

            paymentDao.updateStatus(
                    paymentId,
                    "FAILED");

            return false;
        }

        return true;
    }


    /*
     * ============================================================
     * PAYMENT QUERIES
     * ============================================================
     */

    public PaymentModel getPayment(
            String paymentId) {

        if (paymentId == null ||
                paymentId.isBlank()) {

            return null;
        }

        return paymentDao.getPayment(
                paymentId);
    }


    public List<PaymentModel> getAllPayments() {

        return paymentDao.getAllPayments();
    }


    public List<PaymentModel> getByBuyerId(
            String buyerId) {

        if (buyerId == null ||
                buyerId.isBlank()) {

            return new java.util.ArrayList<>();
        }

        return paymentDao.getByBuyerId(
                buyerId);
    }


    public List<PaymentModel> getByAuctionId(
            String auctionId) {

        if (auctionId == null ||
                auctionId.isBlank()) {

            return new java.util.ArrayList<>();
        }

        return paymentDao.getByAuctionId(
                auctionId);
    }


    public List<PaymentModel> getByStatus(
            String status) {

        if (status == null ||
                status.isBlank()) {

            return new java.util.ArrayList<>();
        }

        return paymentDao.getByStatus(
                status);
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

        return paymentDao.updateStatus(
                paymentId,
                status);
    }
    public boolean verifyRazorpayPaymentByOrder(
        String buyerId,
        String razorpayOrderId) {

    if (buyerId == null ||
            buyerId.isBlank() ||
            razorpayOrderId == null ||
            razorpayOrderId.isBlank()) {

        return false;
    }

    try {

        System.out.println();
        System.out.println(
                "=========================================="
        );

        System.out.println(
                "VERIFYING PAYMENT FROM RAZORPAY"
        );

        System.out.println(
                "Buyer ID : " + buyerId
        );

        System.out.println(
                "Order ID : " + razorpayOrderId
        );

        System.out.println(
                "=========================================="
        );


        /*
         * Find our Firestore payment.
         */
        PaymentModel payment =
                paymentDao.getByRazorpayOrderId(
                        razorpayOrderId);

        if (payment == null) {

            System.out.println(
                    "ERROR: Firestore payment not found."
            );

            return false;
        }


        /*
         * Verify buyer.
         */
        if (!buyerId.equals(
                payment.getBuyerId())) {

            System.out.println(
                    "ERROR: Buyer mismatch."
            );

            return false;
        }


        /*
         * Already successful?
         */
        if ("SUCCESS".equalsIgnoreCase(
                payment.getStatus())) {

            System.out.println(
                    "Payment is already SUCCESS."
            );

            return true;
        }


        /*
         * Get Razorpay client.
         */
        RazorpayClient razorpay =
                RazorpayConfig.getClient();


        /*
         * Fetch payments belonging to
         * this Razorpay order.
         */
        System.out.println(
                "Fetching payments for order..."
        );

        List<com.razorpay.Payment> payments =
                razorpay.orders.fetchPayments(
                        razorpayOrderId);


        if (payments == null ||
                payments.isEmpty()) {

            System.out.println(
                    "No Razorpay payment found yet."
            );

            return false;
        }


        /*
         * Look for a successful/captured payment.
         */
        for (com.razorpay.Payment razorpayPayment :
                payments) {

            String status =
                    razorpayPayment.get("status");

            String paymentId =
                    razorpayPayment.get("id");

            long razorpayAmount =
                    razorpayPayment.get("amount");

            long expectedAmount =
                    Math.round(
                            payment.getAmount() * 100);


            System.out.println(
                    "--------------------------------"
            );

            System.out.println(
                    "Payment ID : "
                            + paymentId
            );

            System.out.println(
                    "Status     : "
                            + status
            );

            System.out.println(
                    "Amount     : "
                            + razorpayAmount
            );


            /*
             * We only accept captured payments.
             */
            if (!"captured".equalsIgnoreCase(
                    status)) {

                continue;
            }


            /*
             * Verify amount.
             */
            if (razorpayAmount != expectedAmount) {

                System.out.println(
                        "ERROR: Amount mismatch."
                );

                paymentDao.updateStatus(
                        payment.getPaymentId(),
                        "FAILED");

                return false;
            }


            /*
             * Prevent duplicate processing.
             */
            PaymentModel existingPayment =
                    paymentDao.getByRazorpayPaymentId(
                            paymentId);

            if (existingPayment != null) {

                System.out.println(
                        "Payment already exists in Firestore."
                );

                return false;
            }


            /*
             * ==================================================
             * CREDIT WALLET
             * ==================================================
             */

            System.out.println(
                    "Payment captured."
            );

            System.out.println(
                    "Adding ₹"
                            + payment.getAmount()
                            + " to wallet..."
            );


            boolean walletUpdated =
                    walletController.addBalance(
                            buyerId,
                            payment.getAmount());


            if (!walletUpdated) {

                System.out.println(
                        "ERROR: Wallet update failed."
                );

                return false;
            }


            /*
             * ==================================================
             * COMPLETE PAYMENT RECORD
             * ==================================================
             *
             * There is no checkout signature available in
             * this browser/manual-confirmation architecture.
             *
             * We have already verified the payment directly
             * against Razorpay using the authenticated API.
             */

            boolean completed =
                    paymentDao.completeRazorpayPayment(
                            payment.getPaymentId(),
                            paymentId,
                            "");


            if (!completed) {

                System.out.println(
                        "ERROR: Firestore payment update failed."
                );

                return false;
            }


            System.out.println();
            System.out.println(
                    "=========================================="
            );

            System.out.println(
                    "PAYMENT VERIFIED SUCCESSFULLY"
            );

            System.out.println(
                    "Payment ID : " + paymentId
            );

            System.out.println(
                    "Wallet credited : ₹"
                            + payment.getAmount()
            );

            System.out.println(
                    "=========================================="
            );


            return true;
        }


        System.out.println(
                "No captured payment found."
        );

        return false;


    } catch (Exception e) {

        System.out.println();
        System.out.println(
                "PAYMENT VERIFICATION ERROR"
        );

        e.printStackTrace();

        return false;
    }
}
}