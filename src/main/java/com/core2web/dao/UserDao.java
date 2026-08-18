package com.core2web.dao;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.UserModel;
import com.google.cloud.firestore.Firestore;

public class UserDao {
    private Firestore db = FireBaseAuth.getFireStore();
    public void addUser(UserModel user){
        
        try {
            db.collection("User").document(user.getUid()).set(user);
        
        } catch (Exception e) {
        
            e.printStackTrace();
        
        }

    }
}
