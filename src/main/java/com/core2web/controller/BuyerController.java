package com.core2web.controller;

import java.util.List;

import com.core2web.dao.BuyerDao;
import com.core2web.model.BuyerModel;

public class BuyerController {

    private final BuyerDao buyerDao =
            new BuyerDao();
    private final WalletController walletController = new WalletController();
    public boolean addBuyer(
            String fullName,String buyerId,String email,String phone,String status,String address,String city,String state,String pincode,List<String> preferredCategories,List<String> watchlistIds,int totalPurchases,String createdAt,String updatedAt) {
                walletController.createWallet(buyerId);
                BuyerModel buyer = new BuyerModel(fullName,buyerId,email,phone,status,address,city,state,pincode,preferredCategories,watchlistIds,totalPurchases,createdAt,updatedAt);
        return buyerDao.addBuyer(buyer);
    }
    public List<BuyerModel> getAllBuyers(){
        return buyerDao.getAllBuyers();
    }
    public BuyerModel getBuyerByEmail(
            String buyerId) {

        return buyerDao.getBuyerByEmail(buyerId);
    }
   

    public boolean updateBuyer(
            BuyerModel buyer) {

        return buyerDao.updateBuyer(
                buyer
        );
    }

    public boolean deleteBuyer(
            String buyerId) {

        return buyerDao.deleteBuyer(
                buyerId
        );
    }
    public BuyerModel getBuyerById(
        String buyerId) {

    if (buyerId == null ||
            buyerId.isBlank()) {

        return null;
    }

    return buyerDao.getBuyerById(
            buyerId
    );
}
}