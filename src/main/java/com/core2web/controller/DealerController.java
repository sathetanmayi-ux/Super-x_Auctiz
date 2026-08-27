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
                DealerModel dealer = new DealerModel(dealerId,businessName,ownerName,businessName,gstNumber,email,phone,address,city,state,pincode,verificationStatus,rating,totalReviews,createdAt,updatedAt);

        return dealerDao.addDealer(dealer);
    }

    public DealerModel getDealer(
            String buyerId) {

        return dealerDao.getDealer(buyerId);
    }

    public DealerModel getDealerByEmail(String email){

        return dealerDao.getDealerByEmail(email);
    }

    public List<DealerModel> getAllDealers() {

        return dealerDao.getAllDealers();
    }

    public boolean updateDealer(
            DealerModel dealer) {

        return dealerDao.updateDealer(dealer);
    }

    public boolean updateVerificationStatus(
            String dealerId,
            String status) {

        return dealerDao.updateVerificationStatus(
                dealerId,
                status
        );
    }

    public boolean deleteDealer(
            String dealerId) {

        return dealerDao.deleteDealer(
                dealerId
        );
    }
}