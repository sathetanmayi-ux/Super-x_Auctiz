package com.core2web.controller;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import com.core2web.dao.ListingDao;
import com.core2web.model.ListingModel;

public class ListingsController {

    private final ListingDao listingDao =
            new ListingDao();

    public boolean addListing(
            String assetName,
            String category,
            String description,
            String startingPrice,
            String city,
            String state,
            String dealerId,
            List<String> imageUrls) {

        if (dealerId == null ||
                dealerId.isBlank() ||
                assetName == null ||
                assetName.isBlank() ||
                category == null ||
                category.isBlank() ||
                startingPrice == null ||
                startingPrice.isBlank()) {

            return false;
        }

        ListingModel listing =
                new ListingModel();

        String now =
                LocalDateTime.now().toString();

        listing.setListingId(
                "LST-" +
                System.currentTimeMillis()
        );

        listing.setAssetName(
                assetName.trim()
        );

        listing.setCategory(
                category.trim()
        );

        listing.setDescription(
                description
        );

        listing.setStartingPrice(
                startingPrice.trim()
        );

        listing.setListingType(
                "Fixed Price"
        );

        listing.setCity(
                city
        );

        listing.setState(
                state
        );

        listing.setDealerId(
                dealerId
        );

        listing.setImageUrls(
                imageUrls != null
                        ? new ArrayList<>(imageUrls)
                        : new ArrayList<>()
        );

        listing.setStatus(
                "Active"
        );

        listing.setVerificationStatus(
                "Pending"
        );

        listing.setCreatedAt(
                now
        );

        listing.setUpdatedAt(
                now
        );

        return listingDao.addListing(
                listing
        );
    }

    public List<ListingModel> getAllListings() {

        return listingDao.getAllListings();
    }

    public ListingModel getByListingId(
            String listingId) {

        if (listingId == null ||
                listingId.isBlank()) {

            return null;
        }

        return listingDao.getByListingId(
                listingId
        );
    }

    public List<ListingModel> getByCategory(
            String category) {

        if (category == null ||
                category.isBlank()) {

            return new ArrayList<>();
        }

        return listingDao.getByCategory(
                category
        );
    }

    public List<ListingModel> getByListingType(
            String listingType) {

        if (listingType == null ||
                listingType.isBlank()) {

            return new ArrayList<>();
        }

        return listingDao.getByListingType(
                listingType
        );
    }

    public List<ListingModel> getByStatus(
            String status) {

        if (status == null ||
                status.isBlank()) {

            return new ArrayList<>();
        }

        return listingDao.getByStatus(
                status
        );
    }

    public List<ListingModel> getByDealerId(
            String dealerId) {

        if (dealerId == null ||
                dealerId.isBlank()) {

            return new ArrayList<>();
        }

        return listingDao.getByDealerId(
                dealerId
        );
    }

    public boolean updateListing(
            String dealerId,
            String listingId,
            String assetName,
            String category,
            String description,
            String startingPrice,
            String city,
            String state,
            List<String> imageUrls) {

        if (dealerId == null ||
                dealerId.isBlank() ||
                listingId == null ||
                listingId.isBlank() ||
                assetName == null ||
                assetName.isBlank() ||
                category == null ||
                category.isBlank() ||
                startingPrice == null ||
                startingPrice.isBlank()) {

            return false;
        }

        ListingModel listing =
                listingDao.getByListingId(
                        listingId
                );

        if (listing == null) {
            return false;
        }

        if (!dealerId.equals(
                listing.getDealerId()
        )) {

            return false;
        }

        listing.setAssetName(
                assetName.trim()
        );

        listing.setCategory(
                category.trim()
        );

        listing.setDescription(
                description
        );

        listing.setStartingPrice(
                startingPrice.trim()
        );

        listing.setCity(
                city
        );

        listing.setState(
                state
        );

        listing.setListingType(
                "Fixed Price"
        );

        if (imageUrls != null) {

            listing.setImageUrls(
                    new ArrayList<>(
                            imageUrls
                    )
            );
        }

        listing.setUpdatedAt(
                LocalDateTime.now().toString()
        );

        return listingDao.updateListing(
                listing
        );
    }

    public boolean deleteListing(
            String dealerId,
            String listingId) {

        if (dealerId == null ||
                dealerId.isBlank() ||
                listingId == null ||
                listingId.isBlank()) {

            return false;
        }

        ListingModel listing =
                listingDao.getByListingId(
                        listingId
                );

        if (listing == null) {
            return false;
        }

        if (!dealerId.equals(
                listing.getDealerId()
        )) {

            return false;
        }

        return listingDao.deleteListing(
                listingId
        );
    }

    public boolean updateStatus(
            String dealerId,
            String listingId,
            String status) {

        if (dealerId == null ||
                dealerId.isBlank() ||
                listingId == null ||
                listingId.isBlank() ||
                status == null ||
                status.isBlank()) {

            return false;
        }

        if (!status.equals("Active") &&
                !status.equals("Inactive")) {

            return false;
        }

        ListingModel listing =
                listingDao.getByListingId(
                        listingId
                );

        if (listing == null) {
            return false;
        }

        if (!dealerId.equals(
                listing.getDealerId()
        )) {

            return false;
        }

        if (!"Approved".equalsIgnoreCase(
                listing.getVerificationStatus()
        )) {

            return false;
        }

        return listingDao.updateStatus(
                listingId,
                status
        );
    }

    public boolean updateVerificationStatus(
            String listingId,
            String verificationStatus) {

        if (listingId == null ||
                listingId.isBlank() ||
                verificationStatus == null ||
                verificationStatus.isBlank()) {

            return false;
        }

        if (!verificationStatus.equals("Pending") &&
                !verificationStatus.equals("Approved") &&
                !verificationStatus.equals("Rejected")) {

            return false;
        }

        return listingDao.updateVerificationStatus(
                listingId,
                verificationStatus
        );
    }

    public boolean updateImages(
            String dealerId,
            String listingId,
            List<String> imageUrls) {

        if (dealerId == null ||
                dealerId.isBlank() ||
                listingId == null ||
                listingId.isBlank()) {

            return false;
        }

        ListingModel listing =
                listingDao.getByListingId(
                        listingId
                );

        if (listing == null) {
            return false;
        }

        if (!dealerId.equals(
                listing.getDealerId()
        )) {

            return false;
        }

        if (imageUrls == null) {
            return false;
        }

        return listingDao.updateImages(
                listingId,
                new ArrayList<>(
                        imageUrls
                )
        );
    }

    public boolean updateSpecifications(
            String dealerId,
            String listingId,
            Map<String, String> specifications) {

        if (dealerId == null ||
                dealerId.isBlank() ||
                listingId == null ||
                listingId.isBlank()) {

            return false;
        }

        ListingModel listing =
                listingDao.getByListingId(
                        listingId
                );

        if (listing == null) {
            return false;
        }

        if (!dealerId.equals(
                listing.getDealerId()
        )) {

            return false;
        }

        return listingDao.updateSpecifications(
                listingId,
                specifications
        );
    }
}