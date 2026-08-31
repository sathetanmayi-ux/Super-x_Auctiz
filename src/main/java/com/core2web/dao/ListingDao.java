package com.core2web.dao;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.ListingModel;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

public class ListingDao {

    private final Firestore db =
            FireBaseAuth.getFireStore();

    public boolean addListing(
            ListingModel listing) {

        if (listing == null ||
                listing.getListingId() == null ||
                listing.getListingId().isBlank()) {

            return false;
        }

        try {

            db.collection("Listings")
                    .document(
                            listing.getListingId()
                    )
                    .create(listing)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public List<ListingModel> getAllListings() {

        List<ListingModel> listings =
                new ArrayList<>();

        try {

            ApiFuture<QuerySnapshot> future =
                    db.collection("Listings")
                            .get();

            QuerySnapshot snapshots =
                    future.get();

            for (DocumentSnapshot snapshot :
                    snapshots.getDocuments()) {

                ListingModel listing =
                        snapshot.toObject(
                                ListingModel.class
                        );

                if (listing != null) {
                    listings.add(listing);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return listings;
    }

    public ListingModel getByListingId(
            String listingId) {

        if (listingId == null ||
                listingId.isBlank()) {

            return null;
        }

        try {

            DocumentSnapshot snapshot =
                    db.collection("Listings")
                            .document(listingId)
                            .get()
                            .get();

            if (snapshot.exists()) {

                return snapshot.toObject(
                        ListingModel.class
                );
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return null;
    }

    public List<ListingModel> getByCategory(
            String category) {

        return getByField(
                "category",
                category
        );
    }

    public List<ListingModel> getByListingType(
            String listingType) {

        return getByField(
                "listingType",
                listingType
        );
    }

    public List<ListingModel> getByStatus(
            String status) {

        return getByField(
                "status",
                status
        );
    }

    public List<ListingModel> getByDealerId(
            String dealerId) {

        return getByField(
                "dealerId",
                dealerId
        );
    }

    private List<ListingModel> getByField(
            String field,
            String value) {

        List<ListingModel> listings =
                new ArrayList<>();

        if (field == null ||
                field.isBlank() ||
                value == null ||
                value.isBlank()) {

            return listings;
        }

        try {

            QuerySnapshot snapshots =
                    db.collection("Listings")
                            .whereEqualTo(
                                    field,
                                    value
                            )
                            .get()
                            .get();

            for (DocumentSnapshot snapshot :
                    snapshots.getDocuments()) {

                ListingModel listing =
                        snapshot.toObject(
                                ListingModel.class
                        );

                if (listing != null) {
                    listings.add(listing);
                }
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return listings;
    }

    public boolean updateListing(
            ListingModel listing) {

        if (listing == null ||
                listing.getListingId() == null ||
                listing.getListingId().isBlank()) {

            return false;
        }

        try {

            db.collection("Listings")
                    .document(
                            listing.getListingId()
                    )
                    .set(listing)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteListing(
            String listingId) {

        if (listingId == null ||
                listingId.isBlank()) {

            return false;
        }

        try {

            db.collection("Listings")
                    .document(listingId)
                    .delete()
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean updateStatus(
            String listingId,
            String status) {

        if (listingId == null ||
                listingId.isBlank() ||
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

            db.collection("Listings")
                    .document(listingId)
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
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

            db.collection("Listings")
                    .document(listingId)
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean updateImages(
            String listingId,
            List<String> imageUrls) {

        if (listingId == null ||
                listingId.isBlank()) {

            return false;
        }

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "imageUrls",
                    imageUrls != null
                            ? imageUrls
                            : new ArrayList<>()
            );

            updates.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()
                    )
            );

            db.collection("Listings")
                    .document(listingId)
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }

    public boolean updateSpecifications(
            String listingId,
            Map<String, String> specifications) {

        if (listingId == null ||
                listingId.isBlank()) {

            return false;
        }

        try {

            Map<String, Object> updates =
                    new HashMap<>();

            updates.put(
                    "specifications",
                    specifications != null
                            ? specifications
                            : new HashMap<>()
            );

            updates.put(
                    "updatedAt",
                    String.valueOf(
                            System.currentTimeMillis()
                    )
            );

            db.collection("Listings")
                    .document(listingId)
                    .update(updates)
                    .get();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}