package com.core2web.controller;

import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import com.core2web.dao.AuctionDao;
import com.core2web.model.AuctionModel;

public class AuctionController {

    private final AuctionDao auctionDao =
            new AuctionDao();

    public boolean addAuction(
            String dealerId,
            String auctionType,
            String assetName,
            String category,
            String description,
            String startingPrice,
            String startTime,
            String endTime,
            String city,
            String state,
            List<String> imageUrls) {

        if (dealerId == null ||
                dealerId.isBlank() ||
                assetName == null ||
                assetName.isBlank() ||
                startingPrice == null ||
                startingPrice.isBlank() ||
                startTime == null ||
                startTime.isBlank() ||
                endTime == null ||
                endTime.isBlank()) {

            return false;
        }

        String now =
                LocalDateTime.now().toString();

        AuctionModel auction =
                new AuctionModel(
                        "AUC-" +
                                System.currentTimeMillis(),
                        dealerId,
                        auctionType,
                        assetName,
                        category,
                        description,
                        startingPrice,
                        startingPrice,
                        startTime,
                        endTime,
                        city,
                        state,
                        imageUrls != null
                                ? imageUrls
                                : new ArrayList<>(),
                        "",
                        0,
                        determineInitialStatus(
                                startTime
                        ),
                        "",
                        "",
                        now,
                        now,
                        "Pending"
                );

        return auctionDao.addAuction(
                auction
        );
    }

    private String determineInitialStatus(
            String startTime) {

        try {

            LocalDateTime start =
                    LocalDateTime.parse(
                            startTime
                    );

            LocalDateTime now =
                    LocalDateTime.now();

            if (now.isBefore(start)) {

                return "Scheduled";
            }

            return "Live";

        } catch (Exception e) {

            return "Scheduled";
        }
    }

    public AuctionModel getAuction(
            String auctionId) {

        if (auctionId == null ||
                auctionId.isBlank()) {

            return null;
        }

        return auctionDao.getAuction(
                auctionId
        );
    }

    public List<AuctionModel> getAllAuctions() {

        return auctionDao.getAllAuctions();
    }

    public List<AuctionModel> getByDealerId(
            String dealerId) {

        if (dealerId == null ||
                dealerId.isBlank()) {

            return new ArrayList<>();
        }

        return auctionDao.getByDealerId(
                dealerId
        );
    }

    public List<AuctionModel> getByStatus(
            String status) {

        if (status == null ||
                status.isBlank()) {

            return new ArrayList<>();
        }

        return auctionDao.getByStatus(
                status
        );
    }

    public boolean updateAuction(
            AuctionModel auction) {

        if (auction == null ||
                auction.getAuctionId() == null ||
                auction.getAuctionId().isBlank()) {

            return false;
        }

        return auctionDao.updateAuction(
                auction
        );
    }

    public boolean synchronizeStatus(
            String auctionId) {

        AuctionModel auction =
                auctionDao.getAuction(
                        auctionId
                );

        if (auction == null) {
            return false;
        }

        if (!"Approved".equalsIgnoreCase(
                auction.getVerificationStatus()
        )) {

            return false;
        }

        if ("Completed".equalsIgnoreCase(
                auction.getStatus()
        )) {

            return false;
        }

        if ("Cancelled".equalsIgnoreCase(
                auction.getStatus()
        )) {

            return false;
        }

        try {

            String startTime =
                    auction.getStartTime();

            String endTime =
                    auction.getEndTime();

            if (startTime == null ||
                    startTime.isBlank() ||
                    endTime == null ||
                    endTime.isBlank()) {

                return false;
            }

            LocalDateTime start =
                    LocalDateTime.parse(
                            startTime
                    );

            LocalDateTime end =
                    LocalDateTime.parse(
                            endTime
                    );

            LocalDateTime now =
                    LocalDateTime.now();

            if (now.isBefore(start)) {

                if (!"Scheduled".equalsIgnoreCase(
                        auction.getStatus()
                )) {

                    return updateStatus(
                            auctionId,
                            "Scheduled"
                    );
                }

                return true;
            }

            if (now.isBefore(end)) {

                if (!"Live".equalsIgnoreCase(
                        auction.getStatus()
                )) {

                    return updateStatus(
                            auctionId,
                            "Live"
                    );
                }

                return true;
            }

            if (!"Completed".equalsIgnoreCase(
                    auction.getStatus()
            )) {

                return completeAuction(
                        auctionId
                );
            }

            return true;

        } catch (DateTimeParseException e) {

            return false;

        } catch (Exception e) {

            e.printStackTrace();

            return false;
        }
    }

    public boolean updateStatus(
            String auctionId,
            String status) {

        if (auctionId == null ||
                auctionId.isBlank() ||
                status == null ||
                status.isBlank()) {

            return false;
        }

        if (!status.equals("Scheduled") &&
                !status.equals("Live") &&
                !status.equals("Completed") &&
                !status.equals("Cancelled")) {

            return false;
        }

        AuctionModel auction =
                auctionDao.getAuction(
                        auctionId
                );

        if (auction == null) {
            return false;
        }

        return auctionDao.updateStatus(
                auctionId,
                status
        );
    }

    public boolean updateVerificationStatus(
            String auctionId,
            String verificationStatus) {

        if (auctionId == null ||
                auctionId.isBlank() ||
                verificationStatus == null ||
                verificationStatus.isBlank()) {

            return false;
        }

        if (!verificationStatus.equals("Pending") &&
                !verificationStatus.equals("Approved") &&
                !verificationStatus.equals("Rejected")) {

            return false;
        }

        AuctionModel auction =
                auctionDao.getAuction(
                        auctionId
                );

        if (auction == null) {
            return false;
        }

        return auctionDao.updateVerificationStatus(
                auctionId,
                verificationStatus
        );
    }

    public boolean updateCurrentBid(
            String auctionId,
            String currentBid,
            int bidCount,
            String highestBidderId) {

        if (auctionId == null ||
                auctionId.isBlank() ||
                currentBid == null ||
                currentBid.isBlank() ||
                bidCount < 0) {

            return false;
        }

        return auctionDao.updateCurrentBid(
                auctionId,
                currentBid,
                bidCount,
                highestBidderId
        );
    }

    public boolean completeAuction(
            String auctionId) {

        if (auctionId == null ||
                auctionId.isBlank()) {

            return false;
        }

        AuctionModel auction =
                auctionDao.getAuction(
                        auctionId
                );

        if (auction == null) {
            return false;
        }

        if ("Completed".equalsIgnoreCase(
                auction.getStatus()
        )) {

            return true;
        }

        if ("Cancelled".equalsIgnoreCase(
                auction.getStatus()
        )) {

            return false;
        }

        String winnerId =
                auction.getHighestBidderId();

        String winningAmount =
                auction.getCurrentBid();

        if (winnerId == null ||
                winnerId.isBlank()) {

            winnerId = "";
            winningAmount = "";
        }

        return auctionDao.completeAuction(
                auctionId,
                winnerId,
                winningAmount
        );
    }

    public boolean updatePaymentStatus(
            String auctionId,
            String paymentStatus) {

        if (auctionId == null ||
                auctionId.isBlank() ||
                paymentStatus == null ||
                paymentStatus.isBlank()) {

            return false;
        }

        return auctionDao.updatePaymentStatus(
                auctionId,
                paymentStatus
        );
    }

    public boolean deleteAuction(
            String auctionId) {

        if (auctionId == null ||
                auctionId.isBlank()) {

            return false;
        }

        return auctionDao.deleteAuction(
                auctionId
        );
    }
}