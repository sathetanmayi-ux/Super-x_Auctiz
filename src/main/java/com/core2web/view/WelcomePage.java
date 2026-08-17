package com.core2web.view;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class WelcomePage {

        private Scene welcomeScene;

        public Scene getWelcomeScreen() {

                ImageView backgroundImage = new ImageView("\\assets\\images\\backgroundImage.png");
                backgroundImage.setPreserveRatio(false);
                backgroundImage.setSmooth(true);
                ImageView logo = new ImageView("\\assets\\images\\logoImage.png");

                logo.setFitWidth(250);
                logo.setFitHeight(250);
                logo.setPreserveRatio(true);
                logo.setSmooth(true);

                Label brandName = new Label("A U C T I Z");

                brandName.setStyle(
                                "-fx-text-fill: white;-fx-font-size: 48px;-fx-font-weight: bold;-fx-letter-spacing: 12px;");

                Label tagline = new Label("Bid Smart. ");
                Label winMore = new Label("Win More.");

                tagline.setStyle("-fx-text-fill: white;-fx-font-size: 20px;");
                winMore.setStyle("-fx-text-fill: #b44cff;-fx-font-size: 20px;");

                HBox taglineBox = new HBox(tagline, winMore);
                taglineBox.setAlignment(Pos.CENTER);

                VBox branding = new VBox(5, logo, brandName, taglineBox);
                branding.setAlignment(Pos.CENTER);

                VBox panel = new VBox(25);
                panel.setAlignment(Pos.CENTER);
                panel.setPadding(new Insets(35, 40, 35, 40));
                panel.setPrefWidth(650);
                panel.setPrefHeight(600);
                panel.setMaxWidth(650);
                panel.setMaxHeight(600);
                panel.setStyle(
                                "-fx-background-color: rgba(8, 5, 20, 0.88);-fx-background-radius: 25;-fx-border-color: #7c22c9;-fx-border-radius: 25;-fx-border-width: 1;");

                Label welcome = new Label("Welcome to Auctiz!");
                welcome.setStyle("-fx-text-fill: white;-fx-font-size: 34px;-fx-font-weight: bold;");

                Label chooseRole = new Label("Choose your role to continue");
                chooseRole.setStyle("-fx-text-fill: #cccccc;-fx-font-size: 18px;");

                HBox roleCards = new HBox(25);
                roleCards.setAlignment(Pos.CENTER);

                VBox buyerCard = createRoleCard("👤", "Buyer", "Explore, bid &\nwin amazing deals");
                VBox dealerCard = createRoleCard("🏪", "Dealer", "List vehicles, manage\nauctions & grow sales");

                roleCards.getChildren().addAll(buyerCard, dealerCard);

                Button continueButton = new Button("Continue");
                continueButton.setPrefWidth(560);
                continueButton.setPrefHeight(55);
                continueButton.setStyle(
                                "-fx-background-color: linear-gradient(to right, #6d16d9, #9c2cff);-fx-text-fill: white;-fx-font-size: 20px;-fx-font-weight: bold;-fx-background-radius: 12;-fx-cursor: hand");

                panel.getChildren().addAll(welcome, chooseRole, roleCards, continueButton);

                HBox mainContent = new HBox(200);
                mainContent.setAlignment(Pos.CENTER);
                mainContent.getChildren().addAll(branding, panel);

                StackPane root = new StackPane(backgroundImage, mainContent);
                Scene scene = new Scene(root, 1500, 800);
                welcomeScene = scene;

                backgroundImage.fitWidthProperty().bind(scene.widthProperty());
                backgroundImage.fitHeightProperty().bind(scene.heightProperty());

                return welcomeScene;
        }

        private VBox createRoleCard(String icon, String title, String description) {

                Label iconLabel = new Label(icon);
                iconLabel.setStyle("-fx-font-size: 40px;");

                Label titleLabel = new Label(title);
                titleLabel.setStyle("-fx-text-fill: white;-fx-font-size: 20px;-fx-font-weight: bold;");

                Label descriptionLabel = new Label(description);
                descriptionLabel.setStyle(
                                "-fx-text-fill: #bbbbbb;-fx-font-size: 14px;-fx-text-alignment: center;-fx-alignment: cente");

                StackPane arrowCircle = new StackPane();
                arrowCircle.setPrefSize(52, 52);
                arrowCircle.setStyle(
                                "-fx-background-color: transparent;-fx-border-color: #a855f7;-fx-border-width: 1.5;-fx-border-radius: 50;-fx-background-radius: 50;");

                Label arrow = new Label("→");
                arrow.setStyle("""
                                -fx-text-fill: #b85cff;
                                -fx-font-size: 22px;
                                -fx-font-weight: bold;
                                """);

                arrowCircle.getChildren().add(arrow);

                VBox card = new VBox(15, iconLabel, titleLabel, descriptionLabel, arrowCircle);
                card.setAlignment(Pos.CENTER);
                card.setPrefWidth(200);
                card.setPrefHeight(280);
                card.setPadding(new Insets(20));
                card.setStyle(
                                "-fx-background-color: rgba(10, 8, 25, 0.9);-fx-background-radius: 18;-fx-border-color: #3c3150;-fx-border-radius: 18;-fx-border-width: 1;-fx-cursor: hand;");

                return card;
        }
}
