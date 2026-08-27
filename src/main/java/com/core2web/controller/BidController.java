package com.core2web.controller;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import com.core2web.utility.AuctionLockManager;
import com.core2web.dao.AuctionDao;
import com.core2web.dao.BidDao;
import com.core2web.model.AuctionModel;
import com.core2web.model.BidModel;

public class BidController {

        private final BidDao bidDao = new BidDao();

        private final AuctionDao auctionDao = new AuctionDao();

        private final AuctionController auctionController = new AuctionController();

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

                synchronized (AuctionLockManager.getLock(auctionId)) {

                        try {

                                AuctionModel auction = auctionDao.getAuction(
                                                auctionId);

                                if (auction == null) {
                                        return false;
                                }

                                auctionController
                                                .synchronizeStatus(
                                                                auctionId);

                                auction = auctionDao.getAuction(
                                                auctionId);

                                if (auction == null) {
                                        return false;
                                }

                                if (!"Live".equalsIgnoreCase(
                                                auction.getStatus())) {

                                        return false;
                                }

                                LocalDateTime now = LocalDateTime.now();

                                LocalDateTime start = LocalDateTime.parse(
                                                auction.getStartTime());

                                LocalDateTime end = LocalDateTime.parse(
                                                auction.getEndTime());

                                if (now.isBefore(start) ||
                                                !now.isBefore(end)) {

                                        auctionController
                                                        .synchronizeStatus(
                                                                        auctionId);

                                        return false;
                                }

                                double newBid;

                                try {

                                        newBid = Double.parseDouble(
                                                        bidAmount);

                                } catch (NumberFormatException e) {

                                        return false;
                                }

                                if (newBid <= 0) {
                                        return false;
                                }

                                double currentBid = 0;

                                if (auction.getCurrentBid() != null &&
                                                !auction.getCurrentBid().isBlank()) {

                                        currentBid = Double.parseDouble(
                                                        auction.getCurrentBid());

                                } else if (auction.getStartingPrice() != null &&
                                                !auction.getStartingPrice().isBlank()) {

                                        currentBid = Double.parseDouble(
                                                        auction.getStartingPrice());
                                }

                                if (newBid <= currentBid) {
                                        return false;
                                }

                                BidModel bid = new BidModel("BID-" +
                                                System.currentTimeMillis(), auctionId, buyerId, bidAmount,
                                                LocalDateTime.now()
                                                                .toString());

                                boolean bidSaved = bidDao.addBid(
                                                bid);

                                if (!bidSaved) {
                                        return false;
                                }

                                int newBidCount = auction.getBidCount() + 1;

                                boolean auctionUpdated = auctionDao.updateCurrentBid(
                                                auctionId,
                                                bidAmount,
                                                newBidCount,
                                                buyerId);

                                if (!auctionUpdated) {

                                        bidDao.deleteBid(
                                                        bid.getBidId());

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
                                auctionId);
        }

        public List<BidModel> getBuyerBids(
                        String buyerId) {

                if (buyerId == null ||
                                buyerId.isBlank()) {

                        return new java.util.ArrayList<>();
                }

                return bidDao.getByBuyerId(
                                buyerId);
        }

        public List<BidModel> getAllBids() {

                return bidDao.getAllBids();
        }

        public TreeSet<String> getUniqueBuyerIds(
                        String auctionId) {

                TreeSet<String> buyerIds = new TreeSet<>();

                if (auctionId == null ||
                                auctionId.isBlank()) {

                        return buyerIds;
                }

                List<BidModel> bids = bidDao.getByAuctionId(
                                auctionId);

                for (BidModel bid : bids) {

                        if (bid != null &&
                                        bid.getBuyerId() != null &&
                                        !bid.getBuyerId().isBlank()) {

                                buyerIds.add(
                                                bid.getBuyerId());
                        }
                }

                return buyerIds;
        }
}