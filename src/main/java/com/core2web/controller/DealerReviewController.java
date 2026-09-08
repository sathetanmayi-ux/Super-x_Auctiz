package com.core2web.controller;

import java.util.List;
import java.util.UUID;

import com.core2web.dao.DealerDao;
import com.core2web.dao.DealerReviewDao;
import com.core2web.model.DealerReview;

public class DealerReviewController {

    private final DealerReviewDao dealerReviewDao =
            new DealerReviewDao();
private final DealerDao dealerDao =
        new DealerDao();
    public boolean addReview(
        String dealerId,
        String buyerId,
        String buyerName,
        double rating,
        String reviewText,
        String listingId,
        String auctionId) {

    if (dealerId == null ||
            dealerId.isBlank()) {

        return false;
    }

    if (buyerId == null ||
            buyerId.isBlank()) {

        return false;
    }

    if (rating < 1 ||
            rating > 5) {

        return false;
    }

    String reviewId =
            UUID.randomUUID().toString();

    String now =
            String.valueOf(
                    System.currentTimeMillis());

    DealerReview review =
            new DealerReview(
                    reviewId,
                    dealerId,
                    buyerId,
                    buyerName,
                    rating,
                    reviewText,
                    listingId,
                    auctionId,
                    now,
                    now,
                    "Active"
            );

    boolean saved =
            dealerReviewDao.addReview(review);

    if (!saved) {
        return false;
    }

 
    double averageRating =
            dealerReviewDao.getAverageRating(
                    dealerId
            );

    int totalReviews =
            dealerReviewDao.getTotalReviews(
                    dealerId
            );

  
    return dealerDao.updateRatingAndReviewCount(
            dealerId,
            averageRating,
            totalReviews
    );
}

    public DealerReview getReview(
            String reviewId) {

        if (reviewId == null ||
                reviewId.isBlank()) {

            return null;
        }

        return dealerReviewDao.getReview(
                reviewId);
    }


    public List<DealerReview> getReviewsByDealer(
            String dealerId) {

        if (dealerId == null ||
                dealerId.isBlank()) {

            return List.of();
        }

        return dealerReviewDao.getReviewsByDealer(
                dealerId);
    }


    public boolean updateReview(
            DealerReview review) {

        if (review == null ||
                review.getReviewId() == null ||
                review.getReviewId().isBlank()) {

            return false;
        }

        if (review.getRating() < 1 ||
                review.getRating() > 5) {

            return false;
        }

        return dealerReviewDao.updateReview(
                review);
    }

    public boolean deleteReview(
            String reviewId) {

        if (reviewId == null ||
                reviewId.isBlank()) {

            return false;
        }

        return dealerReviewDao.deleteReview(
                reviewId);
    }

    public double getAverageRating(
            String dealerId) {

        if (dealerId == null ||
                dealerId.isBlank()) {

            return 0.0;
        }

        return dealerReviewDao.getAverageRating(
                dealerId);
    }

    public int getTotalReviews(
            String dealerId) {

        if (dealerId == null ||
                dealerId.isBlank()) {

            return 0;
        }

        return dealerReviewDao.getTotalReviews(
                dealerId);
    }
}