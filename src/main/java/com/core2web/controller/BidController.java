package com.core2web.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.TreeSet;

import com.core2web.dao.AuctionDao;
import com.core2web.dao.BidDao;
import com.core2web.model.AuctionModel;
import com.core2web.model.BidModel;
import com.core2web.utility.AuctionLockManager;

public class BidController {

    private final BidDao bidDao =
            new BidDao();

    private final AuctionDao auctionDao =
            new AuctionDao();

    private final AuctionController auctionController =
            new AuctionController();

    public boolean placeBid(
            String auctionId,
            String buyerId,
            String bidAmount) {

        if (auctionId == null ||
                auctionId.isBlank() ||
                buyerId == null ||
                buyerId.isBlank() ||
                bidAmount == null ||
                bidAmount.isBlank()) {

            return false;
        }

        synchronized (
                AuctionLockManager.getLock(
                        auctionId
                )
        ) {

            try {

                AuctionModel auction =
                        auctionDao.getAuction(
                                auctionId
                        );

                if (auction == null) {
                    return false;
                }

                auctionController
                        .synchronizeStatus(
                                auctionId
                        );

                auction =
                        auctionDao.getAuction(
                                auctionId
                        );

                if (auction == null) {
                    return false;
                }

                if (!"Live".equalsIgnoreCase(
                        auction.getStatus()
                )) {

                    return false;
                }

                LocalDateTime now =
                        LocalDateTime.now();

                LocalDateTime start =
                        LocalDateTime.parse(
                                auction.getStartTime()
                        );

                LocalDateTime end =
                        LocalDateTime.parse(
                                auction.getEndTime()
                        );

                if (now.isBefore(start) ||
                        !now.isBefore(end)) {

                    auctionController
                            .synchronizeStatus(
                                    auctionId
                            );

                    return false;
                }

                double newBid;

                try {

                    newBid =
                            Double.parseDouble(
                                    bidAmount
                                            .replace(",", "")
                                            .trim()
                            );

                } catch (
                        NumberFormatException e
                ) {

                    return false;
                }

                if (newBid <= 0) {
                    return false;
                }

                double startingPrice = 0;

                if (auction.getStartingPrice() != null &&
                        !auction.getStartingPrice().isBlank()) {

                    try {

                        startingPrice =
                                Double.parseDouble(
                                        auction
                                                .getStartingPrice()
                                                .replace(",", "")
                                                .trim()
                                );

                    } catch (
                            NumberFormatException e
                    ) {

                        return false;
                    }
                }

                if (newBid < startingPrice) {
                    return false;
                }

                double currentBid =
                        startingPrice;

                if (auction.getCurrentBid() != null &&
                        !auction.getCurrentBid().isBlank()) {

                    try {

                        currentBid =
                                Double.parseDouble(
                                        auction
                                                .getCurrentBid()
                                                .replace(",", "")
                                                .trim()
                                );

                    } catch (
                            NumberFormatException e
                    ) {

                        currentBid =
                                startingPrice;
                    }
                }

                boolean hasPreviousBids =
                        auction.getBidCount() > 0;

                if (hasPreviousBids &&
                        newBid <= currentBid) {

                    return false;
                }

                String normalizedBid =
                        String.valueOf(
                                newBid
                        );

                BidModel bid =
                        new BidModel(
                                "BID-" +
                                System.currentTimeMillis(),
                                auctionId,
                                buyerId,
                                normalizedBid,
                                LocalDateTime.now()
                                        .toString()
                        );

                boolean bidSaved =
                        bidDao.addBid(
                                bid
                        );

                if (!bidSaved) {
                    return false;
                }

                int newBidCount =
                        auction.getBidCount() + 1;

                boolean auctionUpdated =
                        auctionDao.updateCurrentBid(
                                auctionId,
                                normalizedBid,
                                newBidCount,
                                buyerId
                        );

                if (!auctionUpdated) {

                    bidDao.deleteBid(
                            bid.getBidId()
                    );

                    return false;
                }

                return true;

            } catch (Exception e) {

                e.printStackTrace();

                return false;
            }
        }
    }

    public List<BidModel> getAuctionBids(
            String auctionId) {

        if (auctionId == null ||
                auctionId.isBlank()) {

            return new java.util.ArrayList<>();
        }

        return bidDao.getByAuctionId(
                auctionId
        );
    }

    public List<BidModel> getBuyerBids(
            String buyerId) {

        if (buyerId == null ||
                buyerId.isBlank()) {

            return new java.util.ArrayList<>();
        }

        return bidDao.getByBuyerId(
                buyerId
        );
    }

    public List<BidModel> getAllBids() {

        return bidDao.getAllBids();
    }

    public TreeSet<String> getUniqueBuyerIds(
            String auctionId) {

        TreeSet<String> buyerIds =
                new TreeSet<>();

        if (auctionId == null ||
                auctionId.isBlank()) {

            return buyerIds;
        }

        List<BidModel> bids =
                bidDao.getByAuctionId(
                        auctionId
                );

        for (BidModel bid : bids) {

            if (bid != null &&
                    bid.getBuyerId() != null &&
                    !bid.getBuyerId().isBlank()) {

                buyerIds.add(
                        bid.getBuyerId()
                );
            }
        }

        return buyerIds;
    }
}