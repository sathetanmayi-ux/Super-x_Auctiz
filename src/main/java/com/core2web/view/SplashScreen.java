package com.core2web.view;

import com.core2web.payment.RazorpayCallbackServer;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class SplashScreen extends Application {

    public static Stage splashStage;

    @Override
    public void start(Stage stage) {

        splashStage = stage;
        RazorpayCallbackServer.start();
        ImageView background = new ImageView("\\assets\\images\\backgroundImage.png");

        background.setPreserveRatio(false);
        background.setSmooth(true);

        ImageView logo = new ImageView("\\assets\\images\\logoImage.png");

        logo.setFitWidth(350);
        logo.setFitHeight(350);
        logo.setPreserveRatio(true);
        logo.setSmooth(true);

        Label logoText = new Label("A U C T I Z");

        logoText.setStyle("-fx-text-fill: white;-fx-font-size: 48px;-fx-font-weight: bold;-fx-letter-spacing: 12px;");

        Label tagline = new Label("Bid Smart. ");
        Label winMore = new Label("Win More.");

        winMore.setStyle("-fx-text-fill: #b44cff;-fx-font-size: 20px;");
        tagline.setStyle("-fx-text-fill: #dddddd;-fx-font-size: 20px;");
        HBox taglineBox = new HBox(tagline, winMore);
        taglineBox.setAlignment(Pos.CENTER);

        Label loadingText = new Label("Loading Auctiz");

        loadingText.setStyle("-fx-text-fill: #bbbbbb;-fx-font-size: 15px;");

        HBox dots = new HBox(8);

        dots.setAlignment(Pos.CENTER);

        Label[] loadingDots = new Label[5];

        for (int i = 0; i < 5; i++) {

            Label dot = new Label("●");

            dot.setStyle("-fx-text-fill: #555555;-fx-font-size: 14px;");

            loadingDots[i] = dot;

            dots.getChildren().add(dot);
        }

        Timeline animation = new Timeline();

        for (int i = 0; i < loadingDots.length; i++) {

            Label dot = loadingDots[i];

            KeyFrame start = new KeyFrame(Duration.millis(i * 200),
                    new KeyValue(dot.styleProperty(), "-fx-text-fill: #ffffff;-fx-font-size: 18px;"));

            KeyFrame end = new KeyFrame(Duration.millis(i * 200 + 400),
                    new KeyValue(dot.styleProperty(), "-fx-text-fill: #555555;-fx-font-size: 14px;"));

            animation.getKeyFrames().add(start);
            animation.getKeyFrames().add(end);
        }

        animation.setCycleCount(Timeline.INDEFINITE);
        animation.play();

        VBox content = new VBox(15, logo, logoText, taglineBox, loadingText, dots);

        content.setAlignment(Pos.CENTER);

        StackPane root = new StackPane(background, content);

        Scene scene = new Scene(root,  1500,
                                800);

        background.fitWidthProperty().bind(scene.widthProperty());

        background.fitHeightProperty().bind(scene.heightProperty());
        stage.getIcons().add(new Image(getClass().getResource("/assets/images/logoImage.png").toExternalForm()));
        stage.setWidth(1500);
        stage.setHeight(800);
        stage.setScene(scene);
        stage.setTitle("Auctiz");
        stage.show();

        FadeTransition fade = new FadeTransition(Duration.seconds(1.2), content);

        fade.setFromValue(0);
        fade.setToValue(1);

        fade.play();

        Timeline splashTimer = new Timeline(new KeyFrame(Duration.seconds(4), e -> {

            animation.stop();
           
            WelcomePage welcomePage = new WelcomePage();
            splashStage.setScene(welcomePage.getWelcomeScreen());
        }));
        splashTimer.play();
    }

}