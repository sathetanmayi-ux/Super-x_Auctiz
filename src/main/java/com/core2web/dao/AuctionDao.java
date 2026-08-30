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

        try {

            db.collection("Auctions")
                    .document(
                            auction.getAuctionId()
                    )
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

        return getByField(
                "dealerId",
                dealerId
        );
    }

    public List<AuctionModel> getByStatus(
            String status) {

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

        try {

            auction.setUpdatedAt(
                    String.valueOf(
                            System.currentTimeMillis()
                    )
            );

            db.collection("Auctions")
                    .document(
                            auction.getAuctionId()
                    )
                    .set(auction)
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