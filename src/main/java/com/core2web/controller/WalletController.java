package com.core2web.controller;

import java.time.LocalDateTime;
import java.util.UUID;

import com.core2web.dao.WalletDao;
import com.core2web.model.WalletModel;

public class WalletController {

    private final WalletDao walletDao =
            new WalletDao();

    public boolean createWallet(
            String buyerId) {

        if (buyerId == null ||
                buyerId.isBlank()) {

            return false;
        }

        WalletModel existing =
                walletDao.getByBuyerId(
                        buyerId);

        if (existing != null) {
            return false;
        }

        String walletId =
                "WAL-" +
                UUID.randomUUID()
                        .toString()
                        .substring(0, 8)
                        .toUpperCase();

        String now =
                LocalDateTime.now()
                        .toString();

        WalletModel wallet =
                new WalletModel(
                        walletId,
                        buyerId,
                        0.0,
                        now,
                        now
                );

        return walletDao.addWallet(
                wallet
        );
    }

    public WalletModel getWallet(
            String walletId) {

        if (walletId == null ||
                walletId.isBlank()) {

            return null;
        }

        return walletDao.getWallet(
                walletId
        );
    }

    public WalletModel getByBuyerId(
            String buyerId) {

        if (buyerId == null ||
                buyerId.isBlank()) {

            return null;
        }

        return walletDao.getByBuyerId(
                buyerId
        );
    }

    public boolean addBalance(
            String buyerId,
            double amount) {

        if (buyerId == null ||
                buyerId.isBlank() ||
                Double.isNaN(amount) ||
                Double.isInfinite(amount) ||
                amount <= 0) {

            return false;
        }

        WalletModel wallet =
                walletDao.getByBuyerId(
                        buyerId);

        if (wallet == null) {
            return false;
        }

        return walletDao.addBalance(
                wallet.getWalletId(),
                amount
        );
    }

    public boolean deductBalance(
            String buyerId,
            double amount) {

        if (buyerId == null ||
                buyerId.isBlank() ||
                Double.isNaN(amount) ||
                Double.isInfinite(amount) ||
                amount <= 0) {

            return false;
        }

        WalletModel wallet =
                walletDao.getByBuyerId(
                        buyerId);

        if (wallet == null) {
            return false;
        }

        return walletDao.deductBalance(
                wallet.getWalletId(),
                amount
        );
    }

    public double getBalance(
            String buyerId) {

        if (buyerId == null ||
                buyerId.isBlank()) {

            return 0.0;
        }

        WalletModel wallet =
                walletDao.getByBuyerId(
                        buyerId);

        if (wallet == null) {
            return 0.0;
        }

        return wallet.getBalance();
    }

    public boolean updateWallet(
            WalletModel wallet) {

        if (wallet == null ||
                wallet.getWalletId() == null ||
                wallet.getWalletId().isBlank()) {

            return false;
        }

        return walletDao.updateWallet(
                wallet
        );
    }

    public boolean deleteWallet(
            String walletId) {

        if (walletId == null ||
                walletId.isBlank()) {

            return false;
        }

        return walletDao.deleteWallet(
                walletId
        );
    }
}