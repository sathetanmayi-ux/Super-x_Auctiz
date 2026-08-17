package com.core2web;

import com.core2web.view.SplashScreen;
import com.core2web.view.Buyer.BuyerActivity;
import com.core2web.view.Buyer.BuyerDashboard;
import com.core2web.view.Buyer.BuyerExplore;

import javafx.application.Application;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
        Application.launch(SplashScreen.class,args);
    }
}