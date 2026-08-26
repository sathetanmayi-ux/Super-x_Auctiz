package com.core2web.dao;

import java.util.ArrayList;
import java.util.List;

import com.core2web.config.FireBaseAuth;
import com.core2web.model.UserModel;
import com.google.api.core.ApiFuture;
import com.google.cloud.firestore.DocumentSnapshot;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QuerySnapshot;

public class UserDao {
    private Firestore db = FireBaseAuth.getFireStore();
    public boolean addUser(UserModel user){
        
        try {
            
            db.collection("Users").document(user.getEmail()).create(user);
            return true;

        } catch (Exception e) {
        
            e.printStackTrace();
            
        }

        return false;
    }

    public boolean deleteUser(String email){
        try {
            
            db.collection("Users").document(email).delete().get();
            return true;

        } catch (Exception e) {
        
            e.printStackTrace();
            
        }
        return false;
    }

     public List<UserModel> getAllUsers(){

        List<UserModel> list = new ArrayList<>();

        try {
            ApiFuture<QuerySnapshot> future = db.collection("Users").get();

            QuerySnapshot snapshot = future.get();

            for(DocumentSnapshot doc :snapshot.getDocuments() ){

                UserModel user = doc.toObject(UserModel.class);
                list.add(user);
            }
        } catch (Exception e) {
          
                e.printStackTrace();
        }

            return list;
    }

    public UserModel getUser(String email){

        try{
            ApiFuture<DocumentSnapshot> future = db.collection("Users").document(email).get();
            DocumentSnapshot snapshot = future.get();
            if(snapshot.exists()){
                return snapshot.toObject(UserModel.class);
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        return null;
    }
    public boolean getUserEmail(String email){

        try{
            ApiFuture<DocumentSnapshot> future = db.collection("Users").document(email).get();
            DocumentSnapshot snapshot = future.get();
            if(snapshot.exists()){
                return true;
            }
        }catch(Exception e){
            e.printStackTrace();
        }

        return false;
    }
   
    public List<String> getEmails(){
     List<String> userIds = new ArrayList<>();

    try {
        ApiFuture<QuerySnapshot> future =
                db.collection("Users").get();

        QuerySnapshot snapshot = future.get();

        for (DocumentSnapshot doc : snapshot.getDocuments()) {

            UserModel user = doc.toObject(UserModel.class);

            userIds.add(user.getEmail());
        }

    } catch (Exception e) {
        e.printStackTrace();
    }

    return userIds;
    }

    

 
   

            
  


}
