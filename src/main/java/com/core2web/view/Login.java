package com;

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

public class Login extends Application {

    @Override
    public void start(Stage stage) {

        
        StackPane root = new StackPane();

       
        Image bgImage = new Image(
                getClass()
                        .getResource("/assets/images/background.png")
                        .toExternalForm()
        );

        ImageView background = new ImageView(bgImage);

        background.setPreserveRatio(false);

        background.fitWidthProperty().bind(
                root.widthProperty()
        );

        background.fitHeightProperty().bind(
                root.heightProperty()
        );

       
        HBox mainBox = new HBox();

        mainBox.setAlignment(Pos.CENTER);
        mainBox.setSpacing(100);

        mainBox.setPadding(
                new Insets(30, 50, 30, 50)
        );

        
        VBox leftSide = new VBox();

        leftSide.setAlignment(Pos.CENTER);
        leftSide.setSpacing(5);

        leftSide.setPrefWidth(650);

        // === LOGO ===

        Image logoImage = new Image(
                getClass()
                        .getResource("/assets/images/logo3.png")
                        .toExternalForm()
        );

        ImageView logo = new ImageView(logoImage);

        logo.setFitWidth(150);
        logo.setFitHeight(150);
        logo.setPreserveRatio(true);
        logo.setSmooth(true);

        //  AUCTIZ

        Label brandName = new Label("AUCTIZ");

        brandName.setTextFill(Color.WHITE);

        brandName.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        58
                )
        );

        // TAGLINE 

        HBox tagline = new HBox();

        tagline.setAlignment(Pos.CENTER);

        Label bidSmart =
                new Label("Bid Smart. ");

        bidSmart.setTextFill(Color.WHITE);

        bidSmart.setFont(
                Font.font("Arial", 22)
        );

        Label winMore =
                new Label("Win more.");

        winMore.setTextFill(
                Color.web("#A855F7")
        );

        winMore.setFont(
                Font.font("Arial", 22)
        );

        tagline.getChildren().addAll(
                bidSmart,
                winMore
        );

        leftSide.getChildren().addAll(
                logo,
                brandName,
                tagline
        );

        
        // RIGHT SIDE
        

        VBox card = new VBox();

        card.setAlignment(Pos.TOP_LEFT);

        card.setSpacing(12);

        card.setPadding(
                new Insets(35)
        );

        card.setPrefWidth(470);
        card.setMaxWidth(470);

        card.setPrefHeight(600);

        card.setStyle(
                "-fx-background-color: rgba(5,17,29,0.96);" +
                "-fx-border-color: #304255;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 20;" +
                "-fx-background-radius: 20;"
        );

        
        // TITLE
       

        Label title =
                new Label("Welcome Back!");

        title.setTextFill(Color.WHITE);

        title.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        32
                )
        );

        title.setMaxWidth(Double.MAX_VALUE);
        title.setAlignment(Pos.CENTER);

        // =====================================================
        // SUBTITLE
        // =====================================================

        Label subtitle =
                new Label(
                        "Login to your Auctiz account"
                );

        subtitle.setTextFill(
                Color.web("#9AA9B8")
        );

        subtitle.setFont(
                Font.font("Arial", 14)
        );

        subtitle.setMaxWidth(Double.MAX_VALUE);
        subtitle.setAlignment(Pos.CENTER);
        // EMAIL
        

        Label emailLabel =
                createLabel("Email");

        TextField emailField =
                new TextField();

        emailField.setPromptText(
                "Enter your email"
        );

        styleField(emailField);

        
        // PASSWORD
       

        Label passwordLabel =
                createLabel("Password");

        PasswordField passwordField =
                new PasswordField();

        passwordField.setPromptText(
                "Enter your password"
        );

        styleField(passwordField);


        // OPTIONS
        

        HBox options = new HBox();

        options.setAlignment(Pos.CENTER_LEFT);

        CheckBox remember =
                new CheckBox("Remember me");

        remember.setTextFill(Color.WHITE);

        Label forgot =
                new Label("Forgot Password?");

        forgot.setTextFill(
                Color.web("#A855F7")
        );

        forgot.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        13
                )
        );

        Region optionSpace =
                new Region();

        HBox.setHgrow(
                optionSpace,
                Priority.ALWAYS
        );

        options.getChildren().addAll(
                remember,
                optionSpace,
                forgot
        );

        // =====================================================
        // LOGIN BUTTON
        // =====================================================

        Button loginButton =
                new Button("Login");

        loginButton.setPrefHeight(52);

        loginButton.setMaxWidth(
                Double.MAX_VALUE
        );

        loginButton.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        17
                )
        );

        loginButton.setStyle(
                "-fx-background-color: #7C2CF2;" +
                "-fx-background-radius: 8;" +
                "-fx-text-fill: white;"
        );

       
        // CONTINUE WITH
        

        Label continueLabel =
                new Label("or continue with");

        continueLabel.setTextFill(
                Color.web("#9AA9B8")
        );

        continueLabel.setMaxWidth(
                Double.MAX_VALUE
        );

        continueLabel.setAlignment(
                Pos.CENTER
        );

        
        // SOCIAL BUTTONS


        HBox socialBox = new HBox(10);

        socialBox.setAlignment(Pos.CENTER);

        Button google =
                new Button("G   Google");

        Button facebook =
                new Button("f   Facebook");

        google.setPrefHeight(45);
        facebook.setPrefHeight(45);

        google.setMaxWidth(
                Double.MAX_VALUE
        );

        facebook.setMaxWidth(
                Double.MAX_VALUE
        );

        HBox.setHgrow(
                google,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                facebook,
                Priority.ALWAYS
        );

        String socialStyle =
                "-fx-background-color: transparent;" +
                "-fx-border-color: #26384A;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-text-fill: white;";

        google.setStyle(socialStyle);
        facebook.setStyle(socialStyle);

        socialBox.getChildren().addAll(
                google,
                facebook
        );

        
        // REGISTER
       

        HBox registerBox =
                new HBox(5);

        registerBox.setAlignment(
                Pos.CENTER
        );

        Label account =
                new Label(
                        "Don't have an account?"
                );

        account.setTextFill(
                Color.WHITE
        );

        Label register =
                new Label("Register");

        register.setTextFill(
                Color.web("#A855F7")
        );

        register.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        14
                )
        );

        register.setStyle(
                "-fx-cursor: hand;"
        );

        registerBox.getChildren().addAll(
                account,
                register
        );

        
        // LOGIN ACTION
        
        loginButton.setOnAction(e -> {

            String email =
                    emailField.getText().trim();

            String password =
                    passwordField.getText();

            if (email.isEmpty()) {

                System.out.println(
                        "Enter email"
                );

                return;
            }

            if (password.isEmpty()) {

                System.out.println(
                        "Enter password"
                );

                return;
            }

            System.out.println(
                    "Login successful"
            );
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

                registerBox
        );

        
        HBox.setHgrow(
                leftSide,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                card,
                Priority.NEVER
        );

        mainBox.getChildren().addAll(
                leftSide,
                card
        );

        

        root.getChildren().addAll(
                background,
                mainBox
        );



        Scene scene =
                new Scene(
                        root,
                        1366,
                        768
                );

        stage.setTitle(
                "Auctiz - Login"
        );

        stage.setScene(scene);

        stage.setMinWidth(1100);
        stage.setMinHeight(650);

        // Full screen-size window
        stage.setMaximized(true);

        stage.show();
    }

    
    private Label createLabel(
            String text
    ) {

        Label label =
                new Label(text);

        label.setTextFill(
                Color.WHITE
        );

        label.setFont(
                Font.font(
                        "Arial",
                        FontWeight.BOLD,
                        15
                )
        );

        return label;
    }

    
    private void styleField(
            TextField field
    ) {

        field.setPrefHeight(52);

        field.setMaxWidth(
                Double.MAX_VALUE
        );

        field.setFont(
                Font.font(
                        "Arial",
                        14
                )
        );

        field.setStyle(
                "-fx-background-color: #07131F;" +
                "-fx-text-fill: white;" +
                "-fx-prompt-text-fill: #718096;" +
                "-fx-border-color: #26384A;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 0 15 0 15;"
        );
    }
}