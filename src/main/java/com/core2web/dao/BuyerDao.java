package com.core2web.dao;

import java.util.ArrayList;
import java.util.List;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.BuyerModel;
import com.core2web.model.DealerModel;
import com.core2web.model.UserModel;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

public class BuyerDao {

    private final Firestore db =
            FireBaseAuth.getFireStore();

    public boolean addBuyer(
            BuyerModel buyer) {

        try {

            db.collection("Buyers")
                    .document(buyer.getBuyerId())
                    .create(buyer);

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    

    public BuyerModel getBuyerByEmail(
            String email) {

       try {

        ApiFuture<QuerySnapshot> future =
                db.collection("Buyers")
                        .whereEqualTo(
                                "email",
                                email
                        )
                        .get();

        QuerySnapshot snapshot =
                future.get();

        if (!snapshot.isEmpty()) {

            DocumentSnapshot document =
                    snapshot.getDocuments()
                            .get(0);

            return document.toObject(
                    BuyerModel.class
            );
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return null;
    }
     public List<BuyerModel> getAllBuyers(){

        List<BuyerModel> list = new ArrayList<>();

        try {
            ApiFuture<QuerySnapshot> future = db.collection("Buyers").get();

            QuerySnapshot snapshot = future.get();

            for(DocumentSnapshot doc :snapshot.getDocuments() ){

                BuyerModel user = doc.toObject(BuyerModel.class);
                list.add(user);
            }
        } catch (Exception e) {
          
                e.printStackTrace();
        }

            return list;
    }
    public boolean updateBuyer(
            BuyerModel buyer) {

        try {

            db.collection("Buyers")
                    .document(buyer.getBuyerId())
                    .set(buyer)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }

    public boolean deleteBuyer(
            String uid) {

        try {

            db.collection("Buyers")
                    .document(uid)
                    .delete()
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }
    public BuyerModel getBuyerById(
        String buyerId) {

    try {

        ApiFuture<DocumentSnapshot> future =
                db.collection("Buyers")
                        .document(buyerId)
                        .get();

        DocumentSnapshot snapshot =
                future.get();

        if (snapshot.exists()) {

            return snapshot.toObject(
                    BuyerModel.class
            );
        }

    } catch (Exception e) {

        e.printStackTrace();
    }

    return null;
}
public boolean addToWatchlist(
        String buyerId,
        String watchlistId) {

    try {

        DocumentSnapshot snapshot =
                db.collection("Buyers")
                        .document(buyerId)
                        .get()
                        .get();

        if (!snapshot.exists()) {
            return false;
        }

        BuyerModel buyer =
                snapshot.toObject(
                        BuyerModel.class
                );

        if (buyer == null) {
            return false;
        }

        List<String> watchlist =
                buyer.getWatchlistIds();

        if (watchlist == null) {
            watchlist = new ArrayList<>();
        }

        if (!watchlist.contains(watchlistId)) {

            watchlist.add(watchlistId);

            db.collection("Buyers")
                    .document(buyerId)
                    .update(
                            "watchlistIds",
                            watchlist
                    )
                    .get();
        }

        return true;

    } catch (Exception e) {

        e.printStackTrace();
        return false;
    }
}


public boolean removeFromWatchlist(
        String buyerId,
        String watchlistId) {

    try {

        DocumentSnapshot snapshot =
                db.collection("Buyers")
                        .document(buyerId)
                        .get()
                        .get();

        if (!snapshot.exists()) {
            return false;
        }

        BuyerModel buyer =
                snapshot.toObject(
                        BuyerModel.class
                );

        if (buyer == null) {
            return false;
        }

        List<String> watchlist =
                buyer.getWatchlistIds();

        if (watchlist == null) {
            return false;
        }

        if (!watchlist.remove(watchlistId)) {
            return false;
        }

        db.collection("Buyers")
                .document(buyerId)
                .update(
                        "watchlistIds",
                        watchlist
                )
                .get();

        return true;

    } catch (Exception e) {

        e.printStackTrace();
        return false;
    }
}


public boolean isInWatchlist(
        String buyerId,
        String watchlistId) {

    try {

        DocumentSnapshot snapshot =
                db.collection("Buyers")
                        .document(buyerId)
                        .get()
                        .get();

        if (!snapshot.exists()) {
            return false;
        }

        BuyerModel buyer =
                snapshot.toObject(
                        BuyerModel.class
                );

        if (buyer == null ||
                buyer.getWatchlistIds() == null) {

            return false;
        }

        return buyer.getWatchlistIds()
                .contains(watchlistId);

    } catch (Exception e) {

        e.printStackTrace();
        return false;
    }
}
}