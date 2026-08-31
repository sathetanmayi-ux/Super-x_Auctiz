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
 public boolean updateBuyer1(BuyerModel buyer) {
    // Example DAO / repository update logic:
    // return buyerDAO.updateBuyer(buyer);
    
    // If using in-memory or database, execute your UPDATE query here:
    /*
    String sql = "UPDATE buyers SET full_name = ?, phone = ?, city = ?, state = ?, profile_image = ? WHERE buyer_id = ?";
    ...
    */
    return true;
}
public boolean addToWatchlist(
        String buyerId,
        String watchlistId) {

    if (buyerId == null ||
            buyerId.isBlank() ||
            watchlistId == null ||
            watchlistId.isBlank()) {

        return false;
    }

    return buyerDao.addToWatchlist(
            buyerId,
            watchlistId
    );
}


public boolean removeFromWatchlist(
        String buyerId,
        String watchlistId) {

    if (buyerId == null ||
            buyerId.isBlank() ||
            watchlistId == null ||
            watchlistId.isBlank()) {

        return false;
    }

    return buyerDao.removeFromWatchlist(
            buyerId,
            watchlistId
    );
}


public boolean isInWatchlist(
        String buyerId,
        String watchlistId) {

    if (buyerId == null ||
            buyerId.isBlank() ||
            watchlistId == null ||
            watchlistId.isBlank()) {

        return false;
    }

    return buyerDao.isInWatchlist(
            buyerId,
            watchlistId
    );
}
}