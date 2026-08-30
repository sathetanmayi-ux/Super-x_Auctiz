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

    private final PaymentDao paymentDao = new PaymentDao();

    private final WalletController walletController = new WalletController();

    private final AuctionDao auctionDao = new AuctionDao();

    public boolean createWalletRechargePayment(
            String buyerId,
            double amount,
            String razorpayOrderId,
            String razorpayPaymentId) {

        if (buyerId == null ||
                buyerId.isBlank() ||
                amount <= 0) {

            return false;
        }

        if (razorpayOrderId == null ||
                razorpayOrderId.isBlank() ||
                razorpayPaymentId == null ||
                razorpayPaymentId.isBlank()) {

            return false;
        }

        String paymentId = "PAY-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();

        String now = LocalDateTime.now()
                .toString();

        PaymentModel payment = new PaymentModel(
                paymentId,
                buyerId,
                "",
                amount,
                "WALLET_RECHARGE",
                "RAZORPAY",
                razorpayOrderId,
                razorpayPaymentId,
                "SUCCESS",
                now,
                now);

        boolean saved = paymentDao.addPayment(
                payment);

        if (!saved) {
            return false;
        }

        boolean walletUpdated = walletController.addBalance(
                buyerId,
                amount);

        if (!walletUpdated) {

            paymentDao.updateStatus(
                    paymentId,
                    "FAILED");

            return false;
        }

        return true;
    }

    public boolean payForAuction(
            String buyerId,
            String auctionId) {

        if (buyerId == null ||
                buyerId.isBlank() ||
                auctionId == null ||
                auctionId.isBlank()) {

            return false;
        }

        AuctionModel auction = auctionDao.getAuction(
                auctionId);

        if (auction == null) {
            return false;
        }

        if (!"Completed".equalsIgnoreCase(
                auction.getStatus())) {

            return false;
        }

        if (!buyerId.equals(
                auction.getWinnerId())) {

            return false;
        }

        double winningAmount;

        try {

            winningAmount = Double.parseDouble(
                    auction.getWinningAmount());

        } catch (Exception e) {

            return false;
        }

        if (winningAmount <= 0) {
            return false;
        }

        double balance = walletController.getBalance(
                buyerId);

        if (balance < winningAmount) {
            return false;
        }

        boolean deducted = walletController.deductBalance(
                buyerId,
                winningAmount);

        if (!deducted) {
            return false;
        }

        String paymentId = "PAY-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();

        String now = LocalDateTime.now()
                .toString();

        PaymentModel payment = new PaymentModel(
                paymentId,
                buyerId,
                auctionId,
                winningAmount,
                "AUCTION_PAYMENT",
                "WALLET",
                "",
                "",
                "SUCCESS",
                now,
                now);

        boolean saved = paymentDao.addPayment(
                payment);

        if (!saved) {

            walletController.addBalance(
                    buyerId,
                    winningAmount);

            return false;
        }

        return true;
    }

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

    public String createRazorpayOrder(
            String buyerId,
            double amount) {

        if (buyerId == null ||
                buyerId.isBlank() ||
                amount <= 0) {

            return null;
        }

        try {

            RazorpayClient razorpay = RazorpayConfig.getClient();

            long amountInPaise = Math.round(amount * 100);

            String receipt = "WAL-" +
                    buyerId +
                    "-" +
                    System.currentTimeMillis();

            JSONObject orderRequest = new JSONObject();

            orderRequest.put(
                    "amount",
                    amountInPaise);

            orderRequest.put(
                    "currency",
                    "INR");

            orderRequest.put(
                    "receipt",
                    receipt);

            JSONObject notes = new JSONObject();

            notes.put(
                    "buyerId",
                    buyerId);

            notes.put(
                    "paymentType",
                    "WALLET_RECHARGE");

            orderRequest.put(
                    "notes",
                    notes);

            Order order = razorpay.orders.create(
                    orderRequest);

            String orderId = order.get("id");

            boolean saved = createPendingWalletRecharge(
                    buyerId,
                    amount,
                    orderId);

            if (!saved) {
                return null;
            }

            return orderId;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public boolean verifyRazorpayPayment(
            String buyerId,
            String razorpayOrderId,
            String razorpayPaymentId,
            String razorpaySignature) {

        if (buyerId == null ||
                buyerId.isBlank() ||
                razorpayOrderId == null ||
                razorpayOrderId.isBlank() ||
                razorpayPaymentId == null ||
                razorpayPaymentId.isBlank() ||
                razorpaySignature == null ||
                razorpaySignature.isBlank()) {

            return false;
        }
        PaymentModel existingPayment = paymentDao.getByRazorpayPaymentId(
                razorpayPaymentId);

        if (existingPayment != null) {
            return false;
        }

        try {

            PaymentModel payment = paymentDao.getByRazorpayOrderId(
                    razorpayOrderId);

            if (payment == null) {
                return false;
            }

            if (!buyerId.equals(
                    payment.getBuyerId())) {
                return false;
            }

            if (!"WALLET_RECHARGE".equals(
                    payment.getPaymentType())) {
                return false;
            }

            if (!"Pending".equalsIgnoreCase(
                    payment.getStatus())) {
                return false;
            }

            JSONObject options = new JSONObject();

            options.put(
                    "razorpay_order_id",
                    razorpayOrderId);

            options.put(
                    "razorpay_payment_id",
                    razorpayPaymentId);

            options.put(
                    "razorpay_signature",
                    razorpaySignature);

            boolean verified = Utils.verifyPaymentSignature(
                    options,
                    RazorpayConfig.getKeySecret());

            if (!verified) {

                paymentDao.updateStatus(
                        payment.getPaymentId(),
                        "FAILED");

                return false;
            }

            boolean walletUpdated = walletController.addBalance(
                    buyerId,
                    payment.getAmount());

            if (!walletUpdated) {

                paymentDao.updateStatus(
                        payment.getPaymentId(),
                        "FAILED");

                return false;
            }

            payment.setRazorpayPaymentId(
                    razorpayPaymentId);

            payment.setStatus(
                    "SUCCESS");

            payment.setUpdatedAt(
                    LocalDateTime.now()
                            .toString());

            return paymentDao.updatePayment(
                    payment);

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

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

        PaymentModel existing = paymentDao.getByRazorpayOrderId(
                razorpayOrderId);

        if (existing != null) {
            return false;
        }

        String paymentId = "PAY-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();

        String now = LocalDateTime.now()
                .toString();

        PaymentModel payment = new PaymentModel(
                paymentId,
                buyerId,
                "",
                amount,
                "WALLET_RECHARGE",
                "RAZORPAY",
                razorpayOrderId,
                "",
                "Pending",
                now,
                now);

        return paymentDao.addPayment(
                payment);
    }
}