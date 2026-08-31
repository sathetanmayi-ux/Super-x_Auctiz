package com.core2web.dao;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.WalletModel;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;

public class WalletDao {

    private final Firestore db =
            FireBaseAuth.getFireStore();

    public boolean addWallet(
            WalletModel wallet) {

        try {

            db.collection("Wallets")
                    .document(
                            wallet.getWalletId()
                    )
                    .create(wallet)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public WalletModel getWallet(
            String walletId) {

        try {

            ApiFuture<DocumentSnapshot> future =
                    db.collection("Wallets")
                            .document(walletId)
                            .get();

            DocumentSnapshot snapshot =
                    future.get();

            if (snapshot.exists()) {

                return snapshot.toObject(
                        WalletModel.class
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public WalletModel getByBuyerId(
            String buyerId) {

        try {

            ApiFuture<com.google.cloud.firestore.QuerySnapshot> future =
                    db.collection("Wallets")
                            .whereEqualTo(
                                    "buyerId",
                                    buyerId
                            )
                            .limit(1)
                            .get();

            com.google.cloud.firestore.QuerySnapshot snapshot =
                    future.get();

            for (DocumentSnapshot document :
                    snapshot.getDocuments()) {

                WalletModel wallet =
                        document.toObject(
                                WalletModel.class
                        );

                if (wallet != null) {

                    return wallet;
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public boolean updateWallet(
            WalletModel wallet) {

        try {

            db.collection("Wallets")
                    .document(
                            wallet.getWalletId()
                    )
                    .set(wallet)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

   
   public boolean addBalance(
        String walletId,
        double amount) {

    System.out.println();
    System.out.println("==========================================");
    System.out.println("ADDING MONEY TO WALLET");
    System.out.println("==========================================");

    System.out.println(
            "Wallet ID : " + walletId);

    System.out.println(
            "Amount    : ₹" + amount);

    if (walletId == null ||
            walletId.isBlank()) {

        System.out.println(
                "ERROR: Wallet ID is null or blank.");

        return false;
    }

    if (Double.isNaN(amount) ||
            Double.isInfinite(amount) ||
            amount <= 0) {

        System.out.println(
                "ERROR: Invalid amount.");

        return false;
    }

    try {

        DocumentSnapshot snapshot =
                db.collection("Wallets")
                        .document(walletId)
                        .get()
                        .get();

        if (!snapshot.exists()) {

            System.out.println(
                    "ERROR: Wallet document does not exist.");

            return false;
        }

        System.out.println(
                "Wallet document found.");

        System.out.println(
                "Wallet Data : "
                        + snapshot.getData());

        /*
         * IMPORTANT:
         *
         * Do NOT use:
         *
         * snapshot.get("balance", Number.class)
         *
         * Firestore does not support Number.class
         * for this operation.
         */

        Object balanceObject =
                snapshot.get("balance");

        double currentBalance = 0.0;

        if (balanceObject instanceof Number) {

            currentBalance =
                    ((Number) balanceObject)
                            .doubleValue();

        } else if (balanceObject != null) {

            try {

                currentBalance =
                        Double.parseDouble(
                                balanceObject.toString());

            } catch (NumberFormatException e) {

                System.out.println(
                        "ERROR: Invalid balance value in Firestore: "
                                + balanceObject);

                return false;
            }
        }

        System.out.println(
                "Current Balance : ₹"
                        + currentBalance);

        double newBalance =
                currentBalance + amount;

        System.out.println(
                "New Balance     : ₹"
                        + newBalance);

        Map<String, Object> updates =
                new HashMap<>();

        updates.put(
                "balance",
                newBalance);

        updates.put(
                "updatedAt",
                LocalDateTime.now().toString());

        db.collection("Wallets")
                .document(walletId)
                .update(updates)
                .get();

        System.out.println(
                "Wallet balance updated successfully.");

        System.out.println(
                "==========================================");

        return true;

    } catch (Exception e) {

        System.out.println();
        System.out.println(
                "ERROR WHILE UPDATING WALLET");

        System.out.println(
                "Wallet ID : " + walletId);

        System.out.println(
                "Amount    : ₹" + amount);

        e.printStackTrace();

        System.out.println(
                "==========================================");

        return false;
    }
}

  
    public boolean deductBalance(
            String walletId,
            double amount) {

        if (walletId == null ||
                walletId.isBlank() ||
                amount <= 0) {

            return false;
        }

        try {

            db.runTransaction(transaction -> {

                DocumentSnapshot snapshot =
                        transaction.get(
                                db.collection("Wallets")
                                        .document(walletId)
                        ).get();

                if (!snapshot.exists()) {

                    throw new IllegalStateException(
                            "Wallet does not exist"
                    );
                }

                Double currentBalance =
                        snapshot.getDouble("balance");

                if (currentBalance == null) {

                    currentBalance = 0.0;
                }

                if (currentBalance < amount) {

                    throw new IllegalStateException(
                            "Insufficient wallet balance"
                    );
                }

                double newBalance =
                        currentBalance - amount;

                Map<String, Object> updates =
                        new HashMap<>();

                updates.put(
                        "balance",
                        newBalance
                );

                updates.put(
                        "updatedAt",
                        String.valueOf(
                                System.currentTimeMillis()
                        )
                );

                transaction.update(
                        db.collection("Wallets")
                                .document(walletId),
                        updates
                );

                return null;

            }).get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteWallet(
            String walletId) {

        try {

            db.collection("Wallets")
                    .document(walletId)
                    .delete()
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}