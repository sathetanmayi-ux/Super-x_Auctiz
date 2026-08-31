package com.core2web.dao;

import java.util.ArrayList;
import java.util.List;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.BidModel;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

public class BidDao {

    private final Firestore db =
            FireBaseAuth.getFireStore();



    public boolean addBid(
            BidModel bid) {

        try {

            db.collection("Bids")
                    .document(
                            bid.getBidId()
                    )
                    .create(bid)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


 
    public BidModel getBid(
            String bidId) {

        try {

            ApiFuture<DocumentSnapshot> future =
                    db.collection("Bids")
                            .document(bidId)
                            .get();

            DocumentSnapshot snapshot =
                    future.get();

            if (snapshot.exists()) {

                return snapshot.toObject(
                        BidModel.class
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }


   
    public List<BidModel> getAllBids() {

        return getByField(
                null,
                null
        );
    }


    public List<BidModel> getByAuctionId(
            String auctionId) {

        return getByField(
                "auctionId",
                auctionId
        );
    }


   
    public List<BidModel> getByBuyerId(
            String buyerId) {

        return getByField(
                "buyerId",
                buyerId
        );
    }


    private List<BidModel> getByField(
            String field,
            String value) {

        List<BidModel> bids =
                new ArrayList<>();

        try {

            ApiFuture<QuerySnapshot> future;

            if (field == null) {

                future =
                        db.collection("Bids")
                                .get();

            } else {

                future =
                        db.collection("Bids")
                                .whereEqualTo(
                                        field,
                                        value
                                )
                                .get();
            }

            QuerySnapshot snapshot =
                    future.get();

            for (DocumentSnapshot doc :
                    snapshot.getDocuments()) {

                BidModel bid =
                        doc.toObject(
                                BidModel.class
                        );

                if (bid != null) {

                    bids.add(bid);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return bids;
    }


    public boolean deleteBid(
            String bidId) {

        try {

            db.collection("Bids")
                    .document(bidId)
                    .delete()
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
}