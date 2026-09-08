package com.core2web.view;

import com.core2web.controller.LoginController;
import com.core2web.controller.UserController;
import com.core2web.model.UserModel;
import com.core2web.view.admin.AdminHomePage;
import com.core2web.view.buyer.BuyerHomePage;
import com.core2web.view.dealer.DealerHomePage;

import javafx.animation.PauseTransition;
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
import javafx.util.Duration;

public class Login {
        String role;
        private Scene loginScene;
        UserModel userModel;
        UserController userController = new UserController();
        LoginController loginController = new LoginController();
        AdminHomePage adminHomePage = new AdminHomePage();
        private Label loginSuccessLabel;

        public Scene getLoginScene(String role) {
                this.role = role;

                StackPane root = new StackPane();
                Image bgImage = new Image(
                                getClass().getResource("/assets/images/backgroundImage.png").toExternalForm());
                ImageView background = new ImageView(bgImage);
                background.setPreserveRatio(false);
                background.fitWidthProperty().bind(root.widthProperty());
                background.fitHeightProperty().bind(root.heightProperty());

                HBox mainBox = new HBox();
                mainBox.setAlignment(Pos.CENTER);
                mainBox.setSpacing(200);
                mainBox.setPadding(new Insets(30, 50, 30, 50));

                VBox leftSide = new VBox();
                leftSide.setAlignment(Pos.CENTER);
                leftSide.setSpacing(5);
                leftSide.setPrefWidth(600);
                leftSide.setMinWidth(500);
                leftSide.setMaxWidth(650);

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

                leftSide.getChildren().addAll(logo, brandName, taglineBox);

                VBox card = new VBox();
                card.setAlignment(Pos.TOP_LEFT);
                card.setSpacing(15);
                card.setPadding(new Insets(35));
                card.setMinWidth(470);
                card.setPrefWidth(470);
                card.setMaxWidth(470);
                card.setMinHeight(600);
                card.setPrefHeight(600);
                card.setMaxHeight(600);
                card.setStyle("-fx-background-color: rgba(8, 5, 20, 0.88);-fx-background-radius: 25;-fx-border-color: #7c22c9;-fx-border-radius: 25;-fx-border-width: 1;");

                Label title = new Label("Welcome Back!");
                title.setTextFill(Color.WHITE);
                title.setFont(Font.font("Montserrat", FontWeight.BOLD, 32));
                title.setMaxWidth(Double.MAX_VALUE);
                title.setAlignment(Pos.CENTER);

                Label subtitle = new Label("Login to your Auctiz account");
                subtitle.setTextFill(Color.web("#9AA9B8"));
                subtitle.setFont(Font.font("Montserrat", 14));
                subtitle.setMaxWidth(Double.MAX_VALUE);
                subtitle.setAlignment(Pos.CENTER);

                Label emailLabel = createLabel("Email");
                TextField emailField = new TextField();
                styleField(emailField);
                VBox loginVbox = new VBox(emailLabel, emailField);
               Label passwordLabel = createLabel("Password");


TextField visiblePasswordField = new TextField();
styleField(visiblePasswordField);
PasswordField passwordField = new PasswordField();
styleField(passwordField);
visiblePasswordField.setVisible(true);
visiblePasswordField.setManaged(true);
passwordField.setVisible(false);
passwordField.setManaged(false);
Label passwordToggle = new Label("Hide");
passwordToggle.setTextFill(Color.web("#A855F7"));
passwordToggle.setFont(
        Font.font("Montserrat", FontWeight.BOLD, 12)
);
passwordToggle.setStyle("-fx-cursor: hand;");
StackPane passwordContainer = new StackPane();
passwordContainer.getChildren().addAll(
        visiblePasswordField,
        passwordField
);
StackPane.setAlignment(
        passwordToggle,
        Pos.CENTER_RIGHT
);
StackPane.setMargin(
        passwordToggle,
        new Insets(0, 15, 0, 0)
);
passwordContainer.getChildren().add(
        passwordToggle
);
VBox passVBox = new VBox(
        passwordLabel,
        passwordContainer
);
passVBox.setSpacing(5);
passwordToggle.setOnMouseClicked(e -> {

    if (visiblePasswordField.isVisible()) {

        passwordField.setText(
                visiblePasswordField.getText()
        );

        visiblePasswordField.setVisible(false);
        visiblePasswordField.setManaged(false);

        passwordField.setVisible(true);
        passwordField.setManaged(true);

        passwordToggle.setText("Show");

    } else {


        visiblePasswordField.setText(
                passwordField.getText()
        );

        passwordField.setVisible(false);
        passwordField.setManaged(false);

        visiblePasswordField.setVisible(true);
        visiblePasswordField.setManaged(true);

        passwordToggle.setText("Hide");
    }
});

                Region optionSpace = new Region();
                VBox.setVgrow(optionSpace, Priority.ALWAYS);

                Button loginButton = new Button("Login");
                loginButton.setPrefHeight(52);
                loginButton.setMaxWidth(Double.MAX_VALUE);
                loginButton.setFont(Font.font("Montserrat", FontWeight.BOLD, 17));
                loginButton.setStyle("-fx-background-color: #7C2CF2;" + "-fx-background-radius: 8;"
                                + "-fx-text-fill: white;");
                loginButton.setOnMouseEntered(e -> {
                        loginButton.setStyle("-fx-background-color:#8D38FF;" + "-fx-background-radius:9;"
                                        + "-fx-text-fill:white;" + "-fx-font-weight:bold;" + "-fx-cursor:hand;");
                });
                loginButton.setOnMouseExited(e -> {

                        loginButton.setStyle("-fx-background-color: #7C2CF2;" + "-fx-background-radius: 8;"
                                        + "-fx-text-fill: white;");
                });

                HBox registerBox = new HBox(5);
                registerBox.setAlignment(Pos.CENTER);

                Label account = new Label("Don't have an account?");
                account.setTextFill(Color.WHITE);

                Label register = new Label("Register");
                register.setTextFill(Color.web("#A855F7"));
                register.setFont(Font.font("Montserrat", FontWeight.BOLD, 14));
                register.setStyle("-fx-cursor: hand;");
                register.setOnMouseClicked(e -> {

                        if (role.equals("Dealer")) {
                                DealerRegistration dealerRegistration = new DealerRegistration();
                                SplashScreen.splashStage.setScene(dealerRegistration.getDealerRegistrationScene());
                        } else if (role.equals("Buyer")) {
                                BuyerRegistration buyerRegistration = new BuyerRegistration();
                                SplashScreen.splashStage.setScene(buyerRegistration.getBuyerRegistrationScene());
                        } else {
                                WelcomePage welcomePage = new WelcomePage();
                                SplashScreen.splashStage.setScene(welcomePage.getWelcomeScreen());
                        }

                });

                registerBox.getChildren().addAll(account, register);

                loginButton.setOnAction(e -> {

                        String email = emailField.getText();

                       String password = visiblePasswordField.isVisible()? visiblePasswordField.getText() : passwordField.getText();

                        if (!email.isEmpty() && !password.isEmpty()) {

                               if (email.equals("sathetanmayi@gmail.com")
        && password.equals("Tanmayi@123")) {

   

    goToAdminPage();

  

} else {
    userModel = loginController.signIn(email, password);

    if (userModel != null) {

        if (userModel.getRole().equals("Buyer")) {

           

          goToBuyerPage();

           

        } else if (userModel.getRole().equals("Dealer")) {

           

           goToDealerPage();

            
        }
    }
}
                        } else {
                                showWarning("Required Fields are Empty.");
                        }
                      

                });

                Region loginspace = new Region();

                card.getChildren().addAll(title, subtitle, loginVbox, passVBox, loginspace, loginButton, registerBox);
                loginSuccessLabel = new Label();

                loginSuccessLabel.setVisible(false);
                loginSuccessLabel.setManaged(false);

                loginSuccessLabel.setStyle(
                                "-fx-text-fill:#22C55E;" +
                                                "-fx-font-size:11px;" +
                                                "-fx-font-weight:600;");
                VBox loginLayout = new VBox(
                                10,
                                card,
                                loginSuccessLabel);

                loginLayout.setAlignment(
                                Pos.CENTER);
                HBox.setHgrow(leftSide, Priority.ALWAYS);
                HBox.setHgrow(card, Priority.NEVER);

                mainBox.getChildren().addAll(leftSide, loginLayout);
                root.getChildren().addAll(background, mainBox);
                Scene scene = new Scene(root, 1366, 768);
                loginScene = scene;
                return loginScene;
        }

        private Label createLabel(String text) {

                Label label = new Label(text);
                label.setTextFill(Color.WHITE);
                label.setFont(Font.font("Montserrat", FontWeight.BOLD, 15));

                return label;
        }

        private void styleField(TextField field) {
                field.setPrefHeight(50);
                field.setMaxWidth(Double.MAX_VALUE);
                field.setFont(Font.font("Montserrat", 14));
                field.setStyle("-fx-background-color: transparent;-fx-text-fill: white;-fx-border-color: #7c22c9;-fx-border-width: 1;-fx-border-radius: 8;-fx-background-radius: 8;-fx-padding: 0 15 0 15;");
        }

        public void getbacktoLoginScreen() {

                SplashScreen.splashStage.setScene(loginScene);
        }

        private void goToAdminPage() {
                 showInfo("Logged in Successfully!");
                  PauseTransition pause = new PauseTransition(Duration.seconds(1));
                  pause.setOnFinished(e->{
                        SplashScreen.splashStage.setScene(adminHomePage.getadminScene());

                  });
                  pause.play();
                
        }

        private void goToDealerPage() {
                
                DealerHomePage dealer = new DealerHomePage(userModel);
                 showInfo("Logged in Successfully!");
                 PauseTransition pause = new PauseTransition(Duration.seconds(1));
                 pause.setOnFinished(e->{
                         SplashScreen.splashStage.setScene(dealer.getDealerScene());

                 });
                 pause.play();
               
        }

        private void goToBuyerPage() {
                
                BuyerHomePage buyerHomePage = new BuyerHomePage(userModel);
                 showInfo("Logged in Successfully!");
                PauseTransition pause = new PauseTransition(Duration.seconds(1));
                pause.setOnFinished(e->{
                        SplashScreen.splashStage.setScene(buyerHomePage.getScene());
                });
                pause.play();
        }

        private void showInfo(String message) {

                if (loginSuccessLabel == null) {
                        return;
                }

                loginSuccessLabel.setText(
                                "✓ " + message);

                loginSuccessLabel.setStyle(
                                "-fx-text-fill:#22C55E;" +
                                                "-fx-font-size:11px;" +
                                                "-fx-font-weight:600;");

                loginSuccessLabel.setVisible(true);
                loginSuccessLabel.setManaged(true);
        }

        private void showWarning(
                        String message) {

                javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                                javafx.scene.control.Alert.AlertType.WARNING);

                alert.setHeaderText(null);
                alert.setContentText(message);

        }
}