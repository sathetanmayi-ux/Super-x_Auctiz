package com.core2web.view;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;


public class LoginPage {
    private Scene loginScene;

    public Scene showLoginPage() {

        Label loginTitle = new Label("Welcome Back!");

        loginTitle.setStyle("-fx-text-fill: white;-fx-font-size: 32px;-fx-font-weight: bold;");


        Label subtitle = new Label("Login to your Auctiz account");

        subtitle.setStyle("-fx-text-fill: #aaaaaa;-fx-font-size: 15px;");


        VBox loginContent = new VBox(10,loginTitle,subtitle);

        loginContent.setAlignment(Pos.CENTER);


        StackPane loginRoot = new StackPane(loginContent);

        loginRoot.setStyle(" -fx-background-color: #05030d;");


        Scene scene = new Scene(loginRoot, 1200, 700);
        loginScene=scene;

        return loginScene;
    }

    
}
