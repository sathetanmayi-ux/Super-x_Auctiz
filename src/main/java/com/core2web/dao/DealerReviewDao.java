package com.core2web.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.DealerReview;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

public class DealerReviewDao {

    private final Firestore db =
            FireBaseAuth.getFireStore();


    public boolean addReview(
            DealerReview review) {

        if (review == null ||
                review.getReviewId() == null ||
                review.getReviewId().isBlank()) {

            return false;
        }

        try {

            db.collection("DealerReviews")
                    .document(review.getReviewId())
                    .create(review)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    public DealerReview getReview(
            String reviewId) {

        if (reviewId == null ||
                reviewId.isBlank()) {

            return null;
        }

        try {

            ApiFuture<DocumentSnapshot> future =
                    db.collection("DealerReviews")
                            .document(reviewId)
                            .get();

            DocumentSnapshot snapshot =
                    future.get();

            if (snapshot.exists()) {

                return snapshot.toObject(
                        DealerReview.class);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public List<DealerReview> getReviewsByDealer(
            String dealerId) {

        List<DealerReview> reviews =
                new ArrayList<>();

        if (dealerId == null ||
                dealerId.isBlank()) {

            return reviews;
        }

        try {

            ApiFuture<QuerySnapshot> future =
                    db.collection("DealerReviews")
                            .whereEqualTo(
                                    "dealerId",
                                    dealerId)
                            .get();

            QuerySnapshot snapshot =
                    future.get();

            for (DocumentSnapshot document :
                    snapshot.getDocuments()) {

                DealerReview review =
                        document.toObject(
                                DealerReview.class);

                if (review != null) {

                    reviews.add(review);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return reviews;
    }


    public boolean updateReview(
            DealerReview review) {

        if (review == null ||
                review.getReviewId() == null ||
                review.getReviewId().isBlank()) {

            return false;
        }

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "rating",
                    review.getRating());

            updates.put(
                    "review",
                    review.getReview());

            updates.put(
                    "status",
                    review.getStatus());

            updates.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()));

            db.collection("DealerReviews")
                    .document(
                            review.getReviewId())
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


   
    public boolean deleteReview(
            String reviewId) {

        if (reviewId == null ||
                reviewId.isBlank()) {

            return false;
        }

        try {

            db.collection("DealerReviews")
                    .document(reviewId)
                    .delete()
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return false;
    }


    public double getAverageRating(
            String dealerId) {

        List<DealerReview> reviews =
                getReviewsByDealer(dealerId);

        double total = 0;
        int count = 0;

        for (DealerReview review : reviews) {

            if (review == null) {
                continue;
            }

            if (!"Active".equalsIgnoreCase(
                    review.getStatus())) {

                continue;
            }

            total += review.getRating();
            count++;
        }

        if (count == 0) {
            return 0.0;
        }

        return total / count;
    }


    public int getTotalReviews(
            String dealerId) {

        List<DealerReview> reviews =
                getReviewsByDealer(dealerId);

        int count = 0;

        for (DealerReview review : reviews) {

            if (review == null) {
                continue;
            }

            if ("Active".equalsIgnoreCase(
                    review.getStatus())) {

                count++;
            }
        }

        return count;
    }
}