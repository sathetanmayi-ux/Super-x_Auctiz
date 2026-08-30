package com.core2web.controller;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import com.core2web.dao.ListingDao;
import com.core2web.model.ListingModel;

public class ListingsController {

    private final ListingDao listingDao =new ListingDao();

  
   public boolean addListing(
        String assetName,
        String category,
        String description,
        String startingPrice,
        String city,
        String state,
        String dealerId,
        List<String> imageUrls) {

    ListingModel listing = new ListingModel();

   
    listing.setListingId(
            "LST-" + System.currentTimeMillis()
    );

    listing.setAssetName(assetName);
    listing.setCategory(category);
    listing.setDealerId(dealerId);
    listing.setDescription(description);
    listing.setStartingPrice(startingPrice);

   
    listing.setListingType("Fixed Price");

    listing.setCity(city);
    listing.setState(state);

    listing.setImageUrls(
            imageUrls != null
                    ? imageUrls
                    : new ArrayList<>()
    );

    listing.setStatus("Active");
    listing.setVerificationStatus("Pending");

    String now =
            LocalDateTime.now().toString();

    listing.setCreatedAt(now);
    listing.setUpdatedAt(now);

    return listingDao.addListing(listing);
}

    public List<ListingModel> getAllListings() {

        return listingDao.getAllListings();
    }

    public ListingModel getByListingId(String listingId) {

        return listingDao.getByListingId(listingId);
    }

    public List<ListingModel> getByCategory(
            String category) {

        return listingDao.getByCategory(
                category
        );
    }

    
    public List<ListingModel> getByListingType(
            String listingType) {

        return listingDao.getByListingType(
                listingType
        );
    }

    public List<ListingModel> getByStatus(
            String status) {

        return listingDao.getByStatus(
                status
        );
    }

    public List<ListingModel> getByDealerId(
            String dealerId) {

        return listingDao.getByDealerId(
                dealerId
        );
    }

   public boolean updateListing(
        String listingId,
        String assetName,
        String category,
        String description,
        String startingPrice,
        String city,
        String state,
        List<String> imageUrls) {

    ListingModel listing =
            listingDao.getByListingId(listingId);

    if (listing == null) {
        return false;
    }

    listing.setAssetName(assetName);
    listing.setCategory(category);
    listing.setDescription(description);
    listing.setStartingPrice(startingPrice);
    listing.setCity(city);
    listing.setState(state);

    listing.setListingType("Fixed Price");

    if (imageUrls != null) {
        listing.setImageUrls(imageUrls);
    }

    listing.setUpdatedAt(
            LocalDateTime.now().toString()
    );

    return listingDao.updateListing(listing);
}

    public boolean deleteListing(
            String listingId) {

        return listingDao.deleteListing(
                listingId
        );
    }

    public boolean updateStatus(
            String listingId,
            String status) {

        return listingDao.updateStatus(
                listingId,
                status
        );
    }
    public boolean updateVerificationStatus(
        String listingId,
        String verificationStatus) {

    return listingDao.updateVerificationStatus(
            listingId,
            verificationStatus
    );
}

    public boolean updateImages(
            String listingId,
            List<String> imageUrls) {

        return listingDao.updateImages(
                listingId,
                imageUrls
        );
    }

    public boolean updateSpecifications(
            String listingId,
            Map<String, String> specifications) {

        return listingDao.updateSpecifications(
                listingId,
                specifications
        );
    }
}