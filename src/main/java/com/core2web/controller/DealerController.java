package com.core2web.controller;

import java.util.List;

import com.core2web.dao.DealerDao;
import com.core2web.model.DealerModel;

public class DealerController {

    private final DealerDao dealerDao =
            new DealerDao();

    public boolean addDealer(
            String dealerId,
            String businessName,
            String ownerName,
            String businessType,
            String gstNumber,
            String email,
            String phone,
            String address,
            String city,
            String state,
            String pincode,
            String verificationStatus,
            double rating,
            int totalReviews,
            String createdAt,
            String updatedAt) {

        if (dealerId == null ||
                dealerId.isBlank()) {

            return false;
        }

        DealerModel dealer =
                new DealerModel(
                        dealerId,
                        businessName,
                        ownerName,
                        businessType,
                        gstNumber,
                        email,
                        phone,
                        address,
                        city,
                        state,
                        pincode,
                        verificationStatus,
                        rating,
                        totalReviews,
                        createdAt,
                        updatedAt);

        return dealerDao.addDealer(
                dealer);
    }

    public DealerModel getDealer(
            String dealerId) {

        if (dealerId == null ||
                dealerId.isBlank()) {

            return null;
        }

        return dealerDao.getDealer(
                dealerId);
    }

    public DealerModel getDealerByEmail(
            String email) {

        if (email == null ||
                email.isBlank()) {

            return null;
        }

        return dealerDao.getDealerByEmail(
                email);
    }

    public List<DealerModel> getAllDealers() {

        return dealerDao.getAllDealers();
    }

    public boolean updateDealer(
            DealerModel dealer) {

        if (dealer == null) {
            return false;
        }

        return dealerDao.updateDealer(
                dealer);
    }

    public boolean updateVerificationStatus(
            String dealerId,
            String status) {

        if (dealerId == null ||
                dealerId.isBlank() ||
                status == null ||
                status.isBlank()) {

            return false;
        }

        return dealerDao.updateVerificationStatus(
                dealerId,
                status);
    }

    public boolean deleteDealer(
            String dealerId) {

        if (dealerId == null ||
                dealerId.isBlank()) {

            return false;
        }

        return dealerDao.deleteDealer(
                dealerId);
    }
}