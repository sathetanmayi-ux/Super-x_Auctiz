package com.core2web.dao;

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

        try {

            WalletModel wallet =
                    getWallet(walletId);

            if (wallet == null) {
                return false;
            }

            double newBalance =
                    wallet.getBalance() + amount;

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

            db.collection("Wallets")
                    .document(walletId)
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public boolean deductBalance(
            String walletId,
            double amount) {

        try {

            WalletModel wallet =
                    getWallet(walletId);

            if (wallet == null) {
                return false;
            }

            if (wallet.getBalance() < amount) {
                return false;
            }

            double newBalance =
                    wallet.getBalance() - amount;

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

            db.collection("Wallets")
                    .document(walletId)
                    .update(updates)
                    .get();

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