package com.core2web.dao;

import java.util.ArrayList;
import java.util.List;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.ListingModel;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

public class ListingDao {
        private Firestore db = FireBaseAuth.getFireStore();
         public boolean addListing(ListingModel list){
        
        try {
            
            db.collection("Listings").document(list.getListingId()).create(list);
            return true;

        } catch (Exception e) {
        
            e.printStackTrace();
            
        }

        return false;
    }

     public List<ListingModel> getAllListings(){

        List<ListingModel> list = new ArrayList<>();

        try {
            ApiFuture<QuerySnapshot> future = db.collection("Listings").get();

            QuerySnapshot snapshots = future.get();

            for(DocumentSnapshot snapshot :snapshots.getDocuments() ){

                ListingModel listings = snapshot.toObject(ListingModel.class);
                list.add(listings);
            }
        } catch (Exception e) {
          
                e.printStackTrace();
        }

            return list;
    }

     public ListingModel getByListingId(String listingId){

        try{
            ApiFuture<DocumentSnapshot> future = db.collection("Listings").document(listingId).get();
            DocumentSnapshot snapshot = future.get();
            if(snapshot.exists()){
                return snapshot.toObject(ListingModel.class);
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        return null;
    }

    public List<ListingModel> getByCategory(String category){

        List<ListingModel> list = new ArrayList<>();
        try{
            ApiFuture<QuerySnapshot> future = db.collection("Listings").whereEqualTo("category",category).get();

            QuerySnapshot snapshots = future.get();
            for(DocumentSnapshot snapshot : snapshots.getDocuments()){
                ListingModel listings = snapshot.toObject(ListingModel.class);
                list.add(listings);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }

     public List<ListingModel> getByListingType(String listingType){

        List<ListingModel> list = new ArrayList<>();
        try{
            ApiFuture<QuerySnapshot> future = db.collection("Listings").whereEqualTo("listingType",listingType).get();

            QuerySnapshot snapshots = future.get();
            for(DocumentSnapshot snapshot : snapshots.getDocuments()){
                ListingModel listings = snapshot.toObject(ListingModel.class);
                list.add(listings);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }

     public List<ListingModel> getByBidStatus(String bidStatus){

        List<ListingModel> list = new ArrayList<>();
        try{
            ApiFuture<QuerySnapshot> future = db.collection("Listings").whereEqualTo("bidStatus",bidStatus).get();

            QuerySnapshot snapshots = future.get();
            for(DocumentSnapshot snapshot : snapshots.getDocuments()){
                ListingModel listings = snapshot.toObject(ListingModel.class);
                list.add(listings);
            }

        }catch(Exception e){
            e.printStackTrace();
        }

        return list;
    }

}
