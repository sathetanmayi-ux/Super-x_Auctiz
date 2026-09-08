package com.core2web.controller;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.time.LocalDateTime;
import java.util.HexFormat;
import java.util.List;
import java.util.UUID;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

import org.json.JSONObject;

import com.core2web.config.RazorpayConfig;
import com.core2web.dao.AuctionDao;
import com.core2web.dao.ListingDao;
import com.core2web.dao.PaymentDao;
import com.core2web.model.AuctionModel;
import com.core2web.model.ListingModel;
import com.core2web.model.PaymentModel;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;

public class PaymentController {

    private final PaymentDao paymentDao =
            new PaymentDao();

    private final WalletController walletController =
            new WalletController();

    private final AuctionDao auctionDao =
            new AuctionDao();


  
    public String createRazorpayOrder(
            String buyerId,
            double amount) {

        if (buyerId == null ||
                buyerId.isBlank() ||
                Double.isNaN(amount) ||
                Double.isInfinite(amount) ||
                amount <= 0) {

            System.out.println(
                    "Invalid buyer ID or amount.");

            return null;
        }

        try {

            System.out.println();
            System.out.println(
                    "==========================================");

            System.out.println(
                    "CREATING RAZORPAY ORDER");

            System.out.println(
                    "==========================================");

            System.out.println(
                    "Buyer ID : "
                            + buyerId);

            System.out.println(
                    "Amount : ₹"
                            + amount);


            RazorpayClient razorpay =
                    RazorpayConfig.getClient();


            long amountInPaise =
                    Math.round(
                            amount * 100);


            String receipt =
                    "WAL-" +
                    buyerId +
                    "-" +
                    System.currentTimeMillis();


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


            Order order =
                    razorpay.orders.create(
                            orderRequest);


            String orderId =
                    order.get("id");


            System.out.println(
                    "Razorpay Order ID : "
                            + orderId);


            boolean saved =
                    createPendingWalletRecharge(
                            buyerId,
                            amount,
                            orderId);


            if (!saved) {

                System.out.println(
                        "ERROR: Pending payment could not be saved.");

                return null;
            }


            System.out.println(
                    "Pending payment saved.");

            return orderId;


        } catch (Exception e) {

            System.out.println(
                    "ERROR CREATING RAZORPAY ORDER");

            e.printStackTrace();

            return null;
        }
    }


   
    public boolean createPendingWalletRecharge(
            String buyerId,
            double amount,
            String razorpayOrderId) {

        if (buyerId == null ||
                buyerId.isBlank() ||
                Double.isNaN(amount) ||
                Double.isInfinite(amount) ||
                amount <= 0 ||
                razorpayOrderId == null ||
                razorpayOrderId.isBlank()) {

            return false;
        }

        try {

            PaymentModel existing =
                    paymentDao.getByRazorpayOrderId(
                            razorpayOrderId);


            if (existing != null) {

                System.out.println(
                        "Payment already exists.");

                return false;
            }


            String paymentId =
                    "PAY-" +
                    UUID.randomUUID()
                            .toString()
                            .substring(
                                    0,
                                    8)
                            .toUpperCase();


            String now =
                    LocalDateTime.now()
                            .toString();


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


   
    public boolean verifyRazorpayPaymentByPaymentId(
            String buyerId,
            String razorpayOrderId,
            String razorpayPaymentId) {

        System.out.println();
        System.out.println(
                "==========================================");

        System.out.println(
                "RAZORPAY PAYMENT ID VERIFICATION");

        System.out.println(
                "==========================================");

        System.out.println(
                "Buyer ID : "
                        + buyerId);

        System.out.println(
                "Order ID : "
                        + razorpayOrderId);

        System.out.println(
                "Payment ID : "
                        + razorpayPaymentId);

        System.out.println(
                "==========================================");


      
        if (buyerId == null ||
                buyerId.isBlank()) {

            System.out.println(
                    "ERROR: Invalid buyer ID.");

            return false;
        }


        if (razorpayOrderId == null ||
                razorpayOrderId.isBlank()) {

            System.out.println(
                    "ERROR: Invalid Razorpay Order ID.");

            return false;
        }


        if (razorpayPaymentId == null ||
                razorpayPaymentId.isBlank()) {

            System.out.println(
                    "ERROR: Invalid Razorpay Payment ID.");

            return false;
        }


        try {

          
            PaymentModel payment =
                    paymentDao.getByRazorpayOrderId(
                            razorpayOrderId);


            if (payment == null) {

                System.out.println(
                        "ERROR: Payment record not found.");

                return false;
            }


            System.out.println(
                    "Firestore Internal Payment ID : "
                            + payment.getPaymentId());

            System.out.println(
                    "Firestore Status : "
                            + payment.getStatus());


           
            if (!buyerId.equals(
                    payment.getBuyerId())) {

                System.out.println(
                        "ERROR: Buyer ID mismatch.");

                return false;
            }


          
            if (!"WALLET_RECHARGE".equalsIgnoreCase(
                    payment.getPaymentType())) {

                System.out.println(
                        "ERROR: This is not a wallet recharge.");

                return false;
            }


          
            PaymentModel alreadyProcessed =
                    paymentDao.getByRazorpayPaymentId(
                            razorpayPaymentId);


            if (alreadyProcessed != null) {

                System.out.println(
                        "==========================================");

                System.out.println(
                        "PAYMENT ID ALREADY PROCESSED");

                System.out.println(
                        "Payment ID : "
                                + razorpayPaymentId);

                System.out.println(
                        "Firestore Status : "
                                + alreadyProcessed.getStatus());

                System.out.println(
                        "==========================================");


                /*
                 * Do NOT credit wallet again.
                 */

                if ("SUCCESS".equalsIgnoreCase(
                        alreadyProcessed.getStatus())) {

                    return true;
                }

                return false;
            }


          
            RazorpayClient razorpay =
                    RazorpayConfig.getClient();


        
            System.out.println(
                    "Fetching Razorpay Payment...");


            com.razorpay.Payment razorpayPayment =
                    razorpay.payments.fetch(
                            razorpayPaymentId);


            if (razorpayPayment == null) {

                System.out.println(
                        "ERROR: Razorpay payment not found.");

                return false;
            }


         
            String returnedPaymentId =
                    razorpayPayment.get("id");


            System.out.println(
                    "Razorpay returned Payment ID : "
                            + returnedPaymentId);


            if (!razorpayPaymentId.equals(
                    returnedPaymentId)) {

                System.out.println(
                        "ERROR: Payment ID mismatch.");

                return false;
            }


              String returnedOrderId =
                    razorpayPayment.get(
                            "order_id");


            System.out.println(
                    "Razorpay Order ID : "
                            + returnedOrderId);


            if (returnedOrderId == null ||
                    !razorpayOrderId.equals(
                            returnedOrderId)) {

                System.out.println(
                        "ERROR: Payment does not belong to this order.");

                return false;
            }


          
          Number amountValue =
        razorpayPayment.get(
                "amount");

if (amountValue == null) {

    System.out.println(
            "ERROR: Razorpay amount is missing.");

    return false;
}

long actualAmount =
        amountValue.longValue();


            long expectedAmount =
                    Math.round(
                            payment.getAmount() * 100);


            System.out.println(
                    "Expected Amount : "
                            + expectedAmount);


            System.out.println(
                    "Razorpay Amount : "
                            + actualAmount);


            if (actualAmount != expectedAmount) {

                System.out.println(
                        "ERROR: Payment amount mismatch.");

                return false;
            }


           
            String currency =
                    razorpayPayment.get(
                            "currency");


            System.out.println(
                    "Currency : "
                            + currency);


            if (!"INR".equalsIgnoreCase(
                    currency)) {

                System.out.println(
                        "ERROR: Currency is not INR.");

                return false;
            }


          
            String status =
                    razorpayPayment.get(
                            "status");


            System.out.println(
                    "Razorpay Payment Status : "
                            + status);


            if (!"captured".equalsIgnoreCase(
                    status)) {

                System.out.println(
                        "Payment is not captured yet.");

                return false;
            }


          
            System.out.println();
            System.out.println(
                    "Payment verified successfully.");

            System.out.println(
                    "Crediting wallet...");

            System.out.println(
                    "Amount : ₹"
                            + payment.getAmount());


            boolean walletUpdated =
                    walletController.addBalance(
                            buyerId,
                            payment.getAmount());


            if (!walletUpdated) {

                System.out.println(
                        "ERROR: Wallet could not be updated.");

                return false;
            }


            System.out.println(
                    "Wallet updated successfully.");


          
            boolean firestoreUpdated =
                    paymentDao.completeRazorpayPayment(
                            payment.getPaymentId(),
                            razorpayPaymentId,
                            "");


            if (!firestoreUpdated) {

                System.out.println(
                        "ERROR: Payment ID could not be saved.");

                

                return false;
            }


           
            System.out.println();
            System.out.println(
                    "==========================================");

            System.out.println(
                    "PAYMENT COMPLETED SUCCESSFULLY");

            System.out.println(
                    "==========================================");

            System.out.println(
                    "Razorpay Payment ID : "
                            + razorpayPaymentId);

            System.out.println(
                    "Wallet Credit : ₹"
                            + payment.getAmount());

            System.out.println(
                    "Firestore Status : SUCCESS");

            System.out.println(
                    "==========================================");


            return true;


        } catch (Exception e) {

            System.out.println();
            System.out.println(
                    "==========================================");

            System.out.println(
                    "RAZORPAY PAYMENT VERIFICATION ERROR");

            System.out.println(
                    "==========================================");

            e.printStackTrace();

            return false;
        }
    }


  
  public boolean verifyRazorpayPayment(
        String buyerId,
        String orderId,
        String paymentId,
        String signature) {

    try {

        if (buyerId == null || buyerId.isBlank()
                || orderId == null || orderId.isBlank()
                || paymentId == null || paymentId.isBlank()
                || signature == null || signature.isBlank()) {

            System.out.println(
                    "Razorpay verification failed: missing parameters."
            );

            return false;
        }

        String secret = RazorpayConfig.getKeySecret();

        String payload =
                orderId + "|" + paymentId;

        Mac mac =
                Mac.getInstance("HmacSHA256");

        SecretKeySpec secretKey =
                new SecretKeySpec(
                        secret.getBytes(StandardCharsets.UTF_8),
                        "HmacSHA256"
                );

        mac.init(secretKey);

        byte[] hash =
                mac.doFinal(
                        payload.getBytes(StandardCharsets.UTF_8)
                );

        String generatedSignature =
                HexFormat.of().formatHex(hash);

       
        boolean signatureValid =
                MessageDigest.isEqual(
                        generatedSignature
                                .getBytes(StandardCharsets.UTF_8),
                        signature
                                .getBytes(StandardCharsets.UTF_8)
                );

        if (!signatureValid) {

            System.out.println(
                    "Razorpay verification failed: invalid signature."
            );

            return false;
        }

        System.out.println(
                "Razorpay signature verified successfully."
        );

       
        return verifyRazorpayPaymentByPaymentId(
                buyerId,
                orderId,
                paymentId
        );

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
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


        AuctionModel auction =
                auctionDao.getAuction(
                        auctionId);


        if (auction == null) {
            return false;
        }


        if (!"Completed".equalsIgnoreCase(
                auction.getStatus())) {

            return false;
        }


        if ("PAID".equalsIgnoreCase(
                auction.getPaymentStatus())) {

            return false;
        }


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


        double balance =
                walletController.getBalance(
                        buyerId);


        if (balance < winningAmount) {
            return false;
        }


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
                        .substring(
                                0,
                                8)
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


        boolean saved =
                paymentDao.addPayment(
                        payment);


        if (!saved) {

            walletController.addBalance(
                    buyerId,
                    winningAmount);

            return false;
        }


        boolean auctionUpdated =
                auctionDao.updatePaymentStatus(
                        auctionId,
                        "PAID");


        if (!auctionUpdated) {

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
 
public boolean payForListing(
        String buyerId,
        String listingId) {

    if (buyerId == null ||
            buyerId.isBlank() ||
            listingId == null ||
            listingId.isBlank()) {

        return false;
    }

    try {

        ListingDao listingDao =
                new ListingDao();

        ListingModel listing =
                listingDao.getByListingId(
                        listingId
                );

        if (listing == null) {
            return false;
        }

  
        if (!"Approved".equalsIgnoreCase(
                listing.getVerificationStatus())) {

            return false;
        }

        if (!"Active".equalsIgnoreCase(
                listing.getStatus())) {

            return false;
        }


        List<PaymentModel> buyerPayments =
                paymentDao.getByBuyerId(
                        buyerId
                );

        for (PaymentModel payment :
                buyerPayments) {

            if (payment == null) {
                continue;
            }

            if (!"LISTING_PURCHASE".equalsIgnoreCase(
                    payment.getPaymentType())) {

                continue;
            }

        

            if (listingId.equals(
                    payment.getAuctionId())) {

                if ("SUCCESS".equalsIgnoreCase(
                        payment.getStatus())) {

                    return false;
                }
            }
        }

        double amount;

        try {

            amount =
                    Double.parseDouble(
                            listing.getStartingPrice()
                    );

        } catch (Exception e) {

            return false;
        }

        if (amount <= 0) {
            return false;
        }

      
        double balance =
                walletController.getBalance(
                        buyerId
                );

        if (balance < amount) {
            return false;
        }


        boolean deducted =
                walletController.deductBalance(
                        buyerId,
                        amount
                );

        if (!deducted) {
            return false;
        }

        String paymentId =
                "PAY-" +
                UUID.randomUUID()
                        .toString()
                        .substring(
                                0,
                                8
                        )
                        .toUpperCase();

        String now =
                LocalDateTime.now()
                        .toString();

   
        PaymentModel payment =
                new PaymentModel(
                        paymentId,
                        buyerId,
                        listingId,
                        amount,
                        "LISTING_PURCHASE",
                        "WALLET",
                        "",
                        "",
                        "",
                        "SUCCESS",
                        now,
                        now
                );

        boolean paymentSaved =
                paymentDao.addPayment(
                        payment
                );

        if (!paymentSaved) {

          
            walletController.addBalance(
                    buyerId,
                    amount
            );

            return false;
        }

      
        boolean listingUpdated =
                listingDao.updateStatus(
                        listingId,
                        "Inactive"
                );

        if (!listingUpdated) {

          

            walletController.addBalance(
                    buyerId,
                    amount
            );

            paymentDao.updateStatus(
                    paymentId,
                    "FAILED"
            );

            return false;
        }

        return true;

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}

public boolean payForListingBooking(
        String buyerId,
        String listingId,
        double bookingAmount) {

    if (buyerId == null ||
            buyerId.isBlank() ||
            listingId == null ||
            listingId.isBlank() ||
            Double.isNaN(bookingAmount) ||
            Double.isInfinite(bookingAmount) ||
            bookingAmount <= 0) {

        return false;
    }

    try {

        ListingDao listingDao = new ListingDao();

      
        ListingModel listing =
                listingDao.getByListingId(listingId);

        if (listing == null) {
            return false;
        }

       
        if (!"Approved".equalsIgnoreCase(
                listing.getVerificationStatus())) {

            return false;
        }

      
        if (!"Active".equalsIgnoreCase(
                listing.getStatus())) {

            return false;
        }

       
        List<PaymentModel> buyerPayments =
                paymentDao.getByBuyerId(buyerId);

        for (PaymentModel payment : buyerPayments) {

            if (payment == null) {
                continue;
            }

            if (!"LISTING_BOOKING".equalsIgnoreCase(
                    payment.getPaymentType())) {

                continue;
            }

           
            if (listingId.equals(
                    payment.getAuctionId())) {

                if ("SUCCESS".equalsIgnoreCase(
                        payment.getStatus())) {

                  
                    return false;
                }
            }
        }

      
        double listingPrice;

        try {

            listingPrice =
                    Double.parseDouble(
                            listing.getStartingPrice()
                                    .replace(",", "")
                                    .trim());

        } catch (Exception e) {

            return false;
        }

        if (listingPrice <= 0) {
            return false;
        }

       
        double expectedBookingAmount =
                Math.round(
                        listingPrice * 0.05 * 100.0
                ) / 100.0;

       
        if (Math.abs(
                bookingAmount - expectedBookingAmount
        ) > 0.01) {

            return false;
        }

      
        double balance =
                walletController.getBalance(buyerId);

        if (balance < expectedBookingAmount) {
            return false;
        }

       
        boolean deducted =
                walletController.deductBalance(
                        buyerId,
                        expectedBookingAmount);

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
                LocalDateTime.now().toString();

        PaymentModel payment =
                new PaymentModel(
                        paymentId,
                        buyerId,
                        listingId,
                        expectedBookingAmount,
                        "LISTING_BOOKING",
                        "WALLET",
                        "",
                        "",
                        "",
                        "SUCCESS",
                        now,
                        now
                );

      
        boolean paymentSaved =
                paymentDao.addPayment(payment);

        if (!paymentSaved) {

          
            walletController.addBalance(
                    buyerId,
                    expectedBookingAmount);

            return false;
        }


        return true;

    } catch (Exception e) {

        e.printStackTrace();

        return false;
    }
}

public boolean isListingBookingPaid(
        String buyerId,
        String listingId) {

    if (buyerId == null ||
            buyerId.isBlank() ||
            listingId == null ||
            listingId.isBlank()) {

        return false;
    }

    try {

        List<PaymentModel> payments =
                paymentDao.getByBuyerId(buyerId);

        if (payments == null) {
            return false;
        }

        for (PaymentModel payment : payments) {

            if (payment == null) {
                continue;
            }

           
            if (!"LISTING_BOOKING".equalsIgnoreCase(
                    payment.getPaymentType())) {

                continue;
            }

           if (!listingId.equals(
                    payment.getAuctionId())) {

                continue;
            }

          
            if ("SUCCESS".equalsIgnoreCase(
                    payment.getStatus())) {

                return true;
            }
        }

    } catch (Exception e) {

        System.out.println(
                "ERROR: Unable to check listing booking payment."
        );

        e.printStackTrace();
    }

    return false;
}
}