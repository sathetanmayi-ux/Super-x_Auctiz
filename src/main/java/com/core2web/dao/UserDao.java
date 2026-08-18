package com.core2web.dao;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.UserModel;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;

public class UserDao {
    private Firestore db = FireBaseAuth.getFireStore();
    public boolean addUser(UserModel user){
        
        try {
            
            db.collection("User").document(user.getEmail()).create(user);
            return true;

        } catch (Exception e) {
        
            e.printStackTrace();
            
        }

        return false;
    }

    public UserModel getUser(String email){

        try{
            ApiFuture<DocumentSnapshot> future = db.collection("User").document(email).get();
            DocumentSnapshot snapshot = future.get();
            if(snapshot.exists()){
                return snapshot.toObject(UserModel.class);
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        return null;
    }

}
