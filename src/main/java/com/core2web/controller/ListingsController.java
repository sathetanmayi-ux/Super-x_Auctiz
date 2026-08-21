package com.core2web.controller;

import java.util.List;

import com.core2web.dao.ListingDao;
import com.core2web.model.ListingModel;

public class ListingsController {
    ListingDao listingdao = new ListingDao();


    public boolean addListing(){

        ListingModel list = new ListingModel();
        return listingdao.addListing(list);

    }

    public List<ListingModel> getAllListings(){
        
        return listingdao.getAllListings();
    }

    public ListingModel getByListingId(String listingId){

        return listingdao.getByListingId(listingId);
    }

    public List<ListingModel> getByListingType(String listingType){

       return listingdao.getByListingType(listingType);
    }

    public List<ListingModel> getByBidStatus(String bidStatus){

        return listingdao.getByBidStatus(bidStatus);
    }


}
