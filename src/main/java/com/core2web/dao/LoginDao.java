package com.core2web.dao;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import org.json.JSONObject;

import com.core2web.controller.UserController;
import com.core2web.interfaces.LoginOperations;
import com.core2web.model.UserModel;

public class LoginDao implements LoginOperations{
    private String API_KEY="AIzaSyCzGNCDemKVNRk9XwM__PSRVzOsX8lUmQs";
    UserController userController = new UserController();

    public boolean signUp(String email,String password){

         JSONObject payload = new JSONObject().put("email",email).put("password",password);

        try {
            HttpClient client = HttpClient.newHttpClient();
            URI uri = URI.create("https://identitytoolkit.googleapis.com/v1/accounts:signUp?key="+API_KEY);

            HttpRequest request = HttpRequest.newBuilder().uri(uri)
                                                                    .header("Content-type", "application/json")
                                                                    .POST(HttpRequest.BodyPublishers
                                                                        .ofString(payload.toString()))
                                                                        .build();
            System.out.println(request);
            HttpResponse<String> response = client.send(request,HttpResponse.BodyHandlers.ofString());
            System.out.println(response);
            System.out.println(response.statusCode());
            System.out.println(response.body());
            if (response.statusCode()==200) {
                
                return true;
            } else {
                return false;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return false; 
    }

      public UserModel signIn(String email,String password){

        JSONObject payload = new JSONObject().put("email",email).put("password",password);

        try {
            HttpClient client = HttpClient.newHttpClient();
            URI uri = URI.create("https://identitytoolkit.googleapis.com/v1/accounts:signInWithPassword?key="+API_KEY);

            HttpRequest request = HttpRequest.newBuilder().uri(uri).header("Content-type", "application/json")
            .POST(HttpRequest.BodyPublishers.ofString(payload.toString())).build();
            System.out.println(request);
            HttpResponse<String> response = client.send(request,HttpResponse.BodyHandlers.ofString());
            System.out.println(response);
            System.out.println(response.statusCode());
            System.out.println(response.body());
            if (response.statusCode()==200) {
                return userController.getUser(email);
            } else {
                return null;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }



        return null;
    }
}
