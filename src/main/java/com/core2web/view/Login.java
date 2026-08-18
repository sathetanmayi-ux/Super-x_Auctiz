package com.core2web.view;

import com.core2web.controller.LoginController;
import com.core2web.model.UserModel;
import com.core2web.view.Admin.AdminHomePage;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Login {
        private String role;
        private Scene loginScene;
        LoginController loginController = new LoginController();
        AdminHomePage adminHomePage = new AdminHomePage();

        public Scene getLoginScene(String role) {
                this.role = role;

                StackPane root = new StackPane();

                Image bgImage = new Image(
                                getClass()
                                                .getResource("/assets/images/backgroundImage.png")
                                                .toExternalForm());

                ImageView background = new ImageView(bgImage);

                background.setPreserveRatio(false);

                background.fitWidthProperty().bind(
                                root.widthProperty());

                background.fitHeightProperty().bind(
                                root.heightProperty());

                HBox mainBox = new HBox();

                mainBox.setAlignment(Pos.CENTER);
                mainBox.setSpacing(200);

                mainBox.setPadding(
                                new Insets(30, 50, 30, 50));

                VBox leftSide = new VBox();

                leftSide.setAlignment(Pos.CENTER);
                leftSide.setSpacing(5);

                leftSide.setPrefWidth(650);

                // === LOGO ===

                ImageView logo = new ImageView("\\assets\\images\\logoImage.png");

                logo.setFitWidth(250);
                logo.setFitHeight(250);
                logo.setPreserveRatio(true);
                logo.setSmooth(true);

                // AUCTIZ

                Label brandName = new Label("A U C T I Z");

                brandName.setStyle(
                                "-fx-text-fill: white;-fx-font-size: 48px;-fx-font-weight: bold;-fx-letter-spacing: 12px;");

                // TAGLINE
                Label tagline = new Label("Bid Smart. ");
                Label winMore = new Label("Win More.");

                tagline.setStyle("-fx-text-fill: white;-fx-font-size: 20px;");
                winMore.setStyle("-fx-text-fill: #b44cff;-fx-font-size: 20px;");

                HBox taglineBox = new HBox(tagline, winMore);
                taglineBox.setAlignment(Pos.CENTER);

                leftSide.getChildren().addAll(
                                logo,
                                brandName,
                                taglineBox);

                // RIGHT SIDE

                VBox card = new VBox();

                card.setAlignment(Pos.TOP_LEFT);

                card.setSpacing(12);

                card.setPadding(
                                new Insets(35));

                card.setPrefWidth(470);
                card.setMaxWidth(470);

                card.setPrefHeight(600);

                card.setStyle(
                                "-fx-background-color: rgba(5,17,29,0.96);" +
                                                "-fx-border-color: #304255;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 20;" +
                                                "-fx-background-radius: 20;");

                // TITLE

                Label title = new Label("Welcome Back!");

                title.setTextFill(Color.WHITE);

                title.setFont(
                                Font.font(
                                                "Arial",
                                                FontWeight.BOLD,
                                                32));

                title.setMaxWidth(Double.MAX_VALUE);
                title.setAlignment(Pos.CENTER);

                // =====================================================
                // SUBTITLE
                // =====================================================

                Label subtitle = new Label(
                                "Login to your Auctiz account");

                subtitle.setTextFill(
                                Color.web("#9AA9B8"));

                subtitle.setFont(
                                Font.font("Arial", 14));

                subtitle.setMaxWidth(Double.MAX_VALUE);
                subtitle.setAlignment(Pos.CENTER);
                // EMAIL

                Label emailLabel = createLabel("Email");

                TextField emailField = new TextField();

                emailField.setPromptText(
                                "Enter your email");

                styleField(emailField);

                // PASSWORD

                Label passwordLabel = createLabel("Password");

                PasswordField passwordField = new PasswordField();

                passwordField.setPromptText(
                                "Enter your password");

                styleField(passwordField);

                // OPTIONS

                HBox options = new HBox();

                options.setAlignment(Pos.CENTER_LEFT);

                CheckBox remember = new CheckBox("Remember me");

                remember.setTextFill(Color.WHITE);

                Label forgot = new Label("Forgot Password?");

                forgot.setTextFill(
                                Color.web("#A855F7"));

                forgot.setFont(
                                Font.font(
                                                "Arial",
                                                FontWeight.BOLD,
                                                13));

                Region optionSpace = new Region();

                HBox.setHgrow(
                                optionSpace,
                                Priority.ALWAYS);

                options.getChildren().addAll(
                                remember,
                                optionSpace,
                                forgot);

                // =====================================================
                // LOGIN BUTTON
                // =====================================================

                Button loginButton = new Button("Login");

                loginButton.setPrefHeight(52);

                loginButton.setMaxWidth(
                                Double.MAX_VALUE);

                loginButton.setFont(
                                Font.font(
                                                "Arial",
                                                FontWeight.BOLD,
                                                17));

                loginButton.setStyle(
                                "-fx-background-color: #7C2CF2;" +
                                                "-fx-background-radius: 8;" +
                                                "-fx-text-fill: white;");

                // CONTINUE WITH

                Label continueLabel = new Label("or continue with");

                continueLabel.setTextFill(
                                Color.web("#9AA9B8"));

                continueLabel.setMaxWidth(
                                Double.MAX_VALUE);

                continueLabel.setAlignment(
                                Pos.CENTER);

                // SOCIAL BUTTONS

                HBox socialBox = new HBox(10);

                socialBox.setAlignment(Pos.CENTER);

                Button google = new Button("G   Google");

                Button facebook = new Button("f   Facebook");

                google.setPrefHeight(45);
                facebook.setPrefHeight(45);

                google.setMaxWidth(
                                Double.MAX_VALUE);

                facebook.setMaxWidth(
                                Double.MAX_VALUE);

                HBox.setHgrow(
                                google,
                                Priority.ALWAYS);

                HBox.setHgrow(
                                facebook,
                                Priority.ALWAYS);

                String socialStyle = "-fx-background-color: transparent;" +
                                "-fx-border-color: #26384A;" +
                                "-fx-border-radius: 8;" +
                                "-fx-background-radius: 8;" +
                                "-fx-text-fill: white;";

                google.setStyle(socialStyle);
                facebook.setStyle(socialStyle);

                socialBox.getChildren().addAll(
                                google,
                                facebook);

                // REGISTER

                HBox registerBox = new HBox(5);

                registerBox.setAlignment(
                                Pos.CENTER);

                Label account = new Label(
                                "Don't have an account?");

                account.setTextFill(
                                Color.WHITE);

                Label register = new Label("Register");

                register.setTextFill(
                                Color.web("#A855F7"));

                register.setFont(
                                Font.font(
                                                "Arial",
                                                FontWeight.BOLD,
                                                14));

                register.setStyle(
                                "-fx-cursor: hand;");

                register.setOnMouseClicked(e -> {

                        if (role == "Admin") {

                                System.out.print("Please Login as an Admin");

                        } else {
                                Register registerPage = new Register();
                                Runnable callBackAction = new Runnable() {

                                        public void run() {
                                                getbacktoLoginScreen();
                                        }
                                };

                                SplashScreen.splashStage.setScene(registerPage.getRegisterScene(callBackAction, role));
                        }
                });

                registerBox.getChildren().addAll(
                                account,
                                register);

                // LOGIN ACTION

                loginButton.setOnAction(e -> {

                        String email = emailField.getText();

                        String password = passwordField.getText();

                        if (email != null || password != null) {

                                UserModel userModel = loginController.signIn(email, password);
                                if (userModel.getRole() == "Admin") {
                                        SplashScreen.splashStage.setScene(adminHomePage.getadminScene());
                                }
                        }
                        emailField.clear();
                        passwordField.clear();

                });

                // ADD TO CARD

                card.getChildren().addAll(
                                title,
                                subtitle,

                                emailLabel,
                                emailField,

                                passwordLabel,
                                passwordField,

                                options,

                                loginButton,

                                continueLabel,

                                socialBox,

                                registerBox);

                HBox.setHgrow(
                                leftSide,
                                Priority.ALWAYS);

                HBox.setHgrow(
                                card,
                                Priority.NEVER);

                mainBox.getChildren().addAll(
                                leftSide,
                                card);

                root.getChildren().addAll(
                                background,
                                mainBox);

                Scene scene = new Scene(
                                root,
                                1366,
                                768);
                loginScene = scene;
                return loginScene;
        }

        private Label createLabel(
                        String text) {

                Label label = new Label(text);

                label.setTextFill(
                                Color.WHITE);

                label.setFont(
                                Font.font(
                                                "Arial",
                                                FontWeight.BOLD,
                                                15));

                return label;
        }

        private void styleField(
                        TextField field) {

                field.setPrefHeight(52);

                field.setMaxWidth(
                                Double.MAX_VALUE);

                field.setFont(
                                Font.font(
                                                "Arial",
                                                14));

                field.setStyle(
                                "-fx-background-color: #07131F;" +
                                                "-fx-text-fill: white;" +
                                                "-fx-prompt-text-fill: #718096;" +
                                                "-fx-border-color: #26384A;" +
                                                "-fx-border-width: 1;" +
                                                "-fx-border-radius: 8;" +
                                                "-fx-background-radius: 8;" +
                                                "-fx-padding: 0 15 0 15;");
        }

        public void getbacktoLoginScreen() {

                SplashScreen.splashStage.setScene(loginScene);
        }
}