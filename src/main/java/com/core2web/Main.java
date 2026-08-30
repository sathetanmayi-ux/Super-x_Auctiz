package com.core2web;

import com.core2web.view.SplashScreen;
import com.core2web.view.HammerAnimation;

import com.core2web.view.Buyer.BuyerDashboard;


import javafx.application.Application;

public class Main {

    public static void main(String[] args) {
       try {
            Class.forName("com.core2web.config.FireBaseAuth");
        } catch (Exception e) {
            e.printStackTrace();
        }
        Application.launch(SplashScreen.class,args);

        Application.launch(SplashScreen.class,args);
    }
}
