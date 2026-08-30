package com.core2web.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.AuctionModel;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

public class AuctionDao {

    private final Firestore db =
            FireBaseAuth.getFireStore();

    public boolean addAuction(
            AuctionModel auction) {

        if (auction == null ||
                auction.getAuctionId() == null ||
                auction.getAuctionId().isBlank()) {

            return false;
        }

        try {

            db.collection("Auctions")
                    .document(auction.getAuctionId())
                    .create(auction)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public AuctionModel getAuction(
            String auctionId) {

        if (auctionId == null ||
                auctionId.isBlank()) {

            return null;
        }

        try {

            ApiFuture<DocumentSnapshot> future =
                    db.collection("Auctions")
                            .document(auctionId)
                            .get();

            DocumentSnapshot snapshot =
                    future.get();

            if (snapshot.exists()) {

                return snapshot.toObject(
                        AuctionModel.class
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public List<AuctionModel> getAllAuctions() {

        return getByField(
                null,
                null
        );
    }

    public List<AuctionModel> getByDealerId(
            String dealerId) {

        if (dealerId == null ||
                dealerId.isBlank()) {

            return new ArrayList<>();
        }

        return getByField(
                "dealerId",
                dealerId
        );
    }

    public List<AuctionModel> getByStatus(
            String status) {

        if (status == null ||
                status.isBlank()) {

            return new ArrayList<>();
        }

        return getByField(
                "status",
                status
        );
    }

    private List<AuctionModel> getByField(
            String field,
            String value) {

        List<AuctionModel> auctions =
                new ArrayList<>();

        try {

            ApiFuture<QuerySnapshot> future;

            if (field == null) {

                future =
                        db.collection("Auctions")
                                .get();

            } else {

                future =
                        db.collection("Auctions")
                                .whereEqualTo(
                                        field,
                                        value
                                )
                                .get();
            }

            QuerySnapshot snapshot =
                    future.get();

            for (DocumentSnapshot document :
                    snapshot.getDocuments()) {

                AuctionModel auction =
                        document.toObject(
                                AuctionModel.class
                        );

                if (auction != null) {

                    auctions.add(auction);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return auctions;
    }

    public boolean updateAuction(
            AuctionModel auction) {

        if (auction == null ||
                auction.getAuctionId() == null ||
                auction.getAuctionId().isBlank()) {

            return false;
        }

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "dealerId",
                    auction.getDealerId()
            );

            updates.put(
                    "auctionType",
                    auction.getAuctionType()
            );

            updates.put(
                    "assetName",
                    auction.getAssetName()
            );

            updates.put(
                    "category",
                    auction.getCategory()
            );

            updates.put(
                    "description",
                    auction.getDescription()
            );

            updates.put(
                    "startingPrice",
                    auction.getStartingPrice()
            );

            updates.put(
                    "currentBid",
                    auction.getCurrentBid()
            );

            updates.put(
                    "startTime",
                    auction.getStartTime()
            );

            updates.put(
                    "endTime",
                    auction.getEndTime()
            );

            updates.put(
                    "city",
                    auction.getCity()
            );

            updates.put(
                    "state",
                    auction.getState()
            );

            updates.put(
                    "imageUrls",
                    auction.getImageUrls()
            );

            updates.put(
                    "highestBidderId",
                    auction.getHighestBidderId()
            );

            updates.put(
                    "bidCount",
                    auction.getBidCount()
            );

            updates.put(
                    "status",
                    auction.getStatus()
            );

            updates.put(
                    "winnerId",
                    auction.getWinnerId()
            );

            updates.put(
                    "winningAmount",
                    auction.getWinningAmount()
            );

            updates.put(
                    "paymentStatus",
                    auction.getPaymentStatus()
            );

            updates.put(
                    "verificationStatus",
                    auction.getVerificationStatus()
            );

            updates.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()
                    )
            );

            db.collection("Auctions")
                    .document(
                            auction.getAuctionId()
                    )
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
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

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "status",
                    status
            );

            updates.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()
                    )
            );

            db.collection("Auctions")
                    .document(auctionId)
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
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

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "verificationStatus",
                    verificationStatus
            );

            updates.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()
                    )
            );

            db.collection("Auctions")
                    .document(auctionId)
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public boolean updateCurrentBid(
            String auctionId,
            String currentBid,
            int bidCount,
            String highestBidderId) {

        if (auctionId == null ||
                auctionId.isBlank()) {

            return false;
        }

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "currentBid",
                    currentBid
            );

            updates.put(
                    "bidCount",
                    bidCount
            );

            updates.put(
                    "highestBidderId",
                    highestBidderId
            );

            updates.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()
                    )
            );

            db.collection("Auctions")
                    .document(auctionId)
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public boolean completeAuction(
            String auctionId,
            String winnerId,
            String winningAmount) {

        if (auctionId == null ||
                auctionId.isBlank()) {

            return false;
        }

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "status",
                    "Completed"
            );

            updates.put(
                    "winnerId",
                    winnerId
            );

            updates.put(
                    "winningAmount",
                    winningAmount
            );

            updates.put(
                    "paymentStatus",
                    "PENDING"
            );

            updates.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()
                    )
            );

            db.collection("Auctions")
                    .document(auctionId)
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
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

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "paymentStatus",
                    paymentStatus
            );

            updates.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()
                    )
            );

            db.collection("Auctions")
                    .document(auctionId)
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteAuction(
            String auctionId) {

        if (auctionId == null ||
                auctionId.isBlank()) {

            return false;
        }

        try {

            db.collection("Auctions")
                    .document(auctionId)
                    .delete()
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}