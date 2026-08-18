package com.project.view;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.stage.Stage;

public class Register extends Application {

        @Override
        public void start(Stage stage) {

                // =====================================================
                // ROOT
                // =====================================================

                StackPane root = new StackPane();

                root.setStyle(
                                "-fx-background-color:#03030B;");

                // =====================================================
                // BACKGROUND IMAGE
                // =====================================================

                Image bgImage = new Image(
                                getClass()
                                                .getResource(
                                                                "/assets/images/background.png")
                                                .toExternalForm());

                ImageView background = new ImageView(bgImage);

                background.fitWidthProperty()
                                .bind(root.widthProperty());

                background.fitHeightProperty()
                                .bind(root.heightProperty());

                background.setPreserveRatio(false);

                root.getChildren().add(background);

                // =====================================================
                // MAIN CONTENT
                // =====================================================

                HBox mainLayout = new HBox();

                mainLayout.setAlignment(
                                Pos.CENTER);

                mainLayout.setFillHeight(true);

                /*
                 * LEFT SIDE = BRANDING
                 * RIGHT SIDE = REGISTER
                 */

                // =====================================================
                // LEFT BRANDING
                // =====================================================

                VBox branding = createBranding();

                branding.setPrefWidth(600);

                branding.setMinWidth(500);

                branding.setMaxWidth(650);

                // =====================================================
                // RIGHT REGISTER CARD
                // =====================================================

                VBox registerCard = createRegisterCard();

                registerCard.setPrefWidth(500);

                registerCard.setMinWidth(450);

                registerCard.setMaxWidth(500);

                // =====================================================
                // SPACING
                // =====================================================

                mainLayout.setSpacing(30);

                mainLayout.getChildren().addAll(
                                branding,
                                registerCard);

                // =====================================================
                // ADD MAIN LAYOUT
                // =====================================================

                root.getChildren().add(
                                mainLayout);

                // =====================================================
                // SCENE
                // =====================================================

                Scene scene = new Scene(
                                root,
                                1366,
                                768);

                // =====================================================
                // STAGE
                // =====================================================

                stage.setTitle(
                                "AUCTIZ - Register");

                stage.setScene(scene);

                stage.setResizable(false);

                stage.show();
        }

        // =========================================================
        // BRANDING
        // =========================================================

        private VBox createBranding() {

                VBox branding = new VBox();

                branding.setAlignment(
                                Pos.CENTER);

                branding.setSpacing(0);

                // =====================================================
                // LOGO
                // =====================================================

                Image logoImage = new Image(
                                getClass()
                                                .getResource(
                                                                "/assets/images/logo3.png")
                                                .toExternalForm());

                ImageView logo = new ImageView(
                                logoImage);

                logo.setFitWidth(180);

                logo.setFitHeight(180);

                logo.setPreserveRatio(true);

                // =====================================================
                // AUCTIZ TEXT
                // =====================================================

                Label auctiz = new Label(
                                "AUCTIZ");

                auctiz.setTextFill(
                                Color.WHITE);

                auctiz.setFont(
                                Font.font(
                                                "Arial",
                                                FontWeight.NORMAL,
                                                62));

                // =====================================================
                // TAGLINE
                // =====================================================

                HBox tagline = new HBox();

                tagline.setAlignment(
                                Pos.CENTER);

                tagline.setSpacing(7);

                Label bidSmart = new Label(
                                "Bid Smart.");

                bidSmart.setTextFill(
                                Color.WHITE);

                bidSmart.setFont(
                                Font.font(
                                                "Arial",
                                                24));

                Label winMore = new Label(
                                "Win more.");

                winMore.setTextFill(
                                Color.web(
                                                "#A855F7"));

                winMore.setFont(
                                Font.font(
                                                "Arial",
                                                24));

                tagline.getChildren().addAll(
                                bidSmart,
                                winMore);

                // =====================================================
                // ADD
                // =====================================================

                branding.getChildren().addAll(
                                logo,
                                auctiz,
                                tagline);

                return branding;
        }

        // =========================================================
        // REGISTER CARD
        // =========================================================

        private VBox createRegisterCard() {

                VBox card = new VBox();

                card.setPrefWidth(500);

                card.setMinWidth(450);

                card.setMaxWidth(500);

                card.setPrefHeight(720);

                card.setMinHeight(700);

                card.setMaxHeight(720);

                card.setPadding(
                                new Insets(
                                                28,
                                                35,
                                                25,
                                                35));

                card.setSpacing(7);

                card.setAlignment(
                                Pos.TOP_CENTER);

                // =====================================================
                // CARD STYLE
                // =====================================================

                card.setStyle(

                                "-fx-background-color:rgba(5,16,29,0.97);" +

                                                "-fx-background-radius:20;" +

                                                "-fx-border-color:#304052;" +

                                                "-fx-border-width:1;" +

                                                "-fx-border-radius:20;"

                );

                // =====================================================
                // TITLE
                // =====================================================

                Label title = new Label(
                                "Create Account");

                title.setTextFill(
                                Color.WHITE);

                title.setFont(
                                Font.font(
                                                "Arial",
                                                FontWeight.BOLD,
                                                30));

                // =====================================================
                // SUBTITLE
                // =====================================================

                Label subtitle = new Label(
                                "Join Auctiz today");

                subtitle.setTextFill(
                                Color.web(
                                                "#AAB6C4"));

                subtitle.setFont(
                                Font.font(
                                                "Arial",
                                                15));

                // =====================================================
                // ROLE BUTTONS
                // =====================================================

                ToggleGroup roleGroup = new ToggleGroup();

                ToggleButton buyer = new ToggleButton(
                                "Buyer");

                ToggleButton dealer = new ToggleButton(
                                "Dealer / Agent");

                buyer.setToggleGroup(
                                roleGroup);

                dealer.setToggleGroup(
                                roleGroup);

                buyer.setSelected(true);

                buyer.setPrefWidth(235);

                buyer.setPrefHeight(52);

                dealer.setPrefWidth(235);

                dealer.setPrefHeight(52);

                buyer.setStyle(
                                selectedRoleStyle());

                dealer.setStyle(
                                normalRoleStyle());

                buyer.setOnAction(
                                e -> {

                                        buyer.setStyle(
                                                        selectedRoleStyle());

                                        dealer.setStyle(
                                                        normalRoleStyle());
                                });

                dealer.setOnAction(
                                e -> {

                                        dealer.setStyle(
                                                        selectedRoleStyle());

                                        buyer.setStyle(
                                                        normalRoleStyle());
                                });

                HBox roleBox = new HBox();

                roleBox.setAlignment(
                                Pos.CENTER);

                roleBox.setSpacing(5);

                roleBox.getChildren().addAll(
                                buyer,
                                dealer);

                // =====================================================
                // USER ID
                // =====================================================

                Label userIdLabel = createLabel(
                                "User ID");

                TextField userId = createTextField(
                                "Enter your user ID");

                // =====================================================
                // FULL NAME
                // =====================================================

                Label fullNameLabel = createLabel(
                                "Full Name");

                TextField fullName = createTextField(
                                "Enter your full name");

                // =====================================================
                // EMAIL
                // =====================================================

                Label emailLabel = createLabel(
                                "Email");

                TextField email = createTextField(
                                "Enter your email");

                // =====================================================
                // PHONE NO
                // =====================================================

                Label phoneLabel = createLabel(
                                "Phone No");

                TextField phone = createTextField(
                                "Enter your phone number");

                // =====================================================
                // PASSWORD
                // =====================================================

                Label passwordLabel = createLabel(
                                "Password");

                PasswordField password = createPasswordField(
                                "Create a password");

                // =====================================================
                // CONFIRM PASSWORD
                // =====================================================

                Label confirmPasswordLabel = createLabel(
                                "Confirm Password");

                PasswordField confirmPassword = createPasswordField(
                                "Confirm your password");

                // =====================================================
                // TERMS
                // =====================================================

                CheckBox terms = new CheckBox();

                terms.setPrefWidth(20);

                terms.setPrefHeight(20);

                Label termsText = new Label(
                                "I agree to the Terms & Conditions");

                termsText.setTextFill(
                                Color.WHITE);

                termsText.setFont(
                                Font.font(
                                                "Arial",
                                                14));

                HBox termsBox = new HBox();

                termsBox.setAlignment(
                                Pos.CENTER_LEFT);

                termsBox.setSpacing(8);

                termsBox.getChildren().addAll(
                                terms,
                                termsText);

                // =====================================================
                // REGISTER BUTTON
                // =====================================================

                Button register = new Button(
                                "Register");

                register.setPrefWidth(450);

                register.setMinWidth(450);

                register.setMaxWidth(450);

                register.setPrefHeight(55);

                register.setStyle(
                                registerStyle());

                register.setOnMouseEntered(
                                e -> {

                                        register.setStyle(

                                                        "-fx-background-color:#8D38FF;" +

                                                                        "-fx-background-radius:9;" +

                                                                        "-fx-text-fill:white;" +

                                                                        "-fx-font-size:18px;" +

                                                                        "-fx-font-weight:bold;" +

                                                                        "-fx-cursor:hand;");
                                });

                register.setOnMouseExited(
                                e -> {

                                        register.setStyle(
                                                        registerStyle());
                                });

                // =====================================================
                // LOGIN
                // =====================================================

                Label already = new Label(
                                "Already have an account?");

                already.setTextFill(
                                Color.WHITE);

                already.setFont(
                                Font.font(
                                                "Arial",
                                                14));

                Hyperlink login = new Hyperlink(
                                "Login");

                login.setTextFill(
                                Color.web(
                                                "#A855F7"));

                login.setFont(
                                Font.font(
                                                "Arial",
                                                FontWeight.BOLD,
                                                14));

                HBox loginBox = new HBox();

                loginBox.setAlignment(
                                Pos.CENTER);

                loginBox.setSpacing(5);

                loginBox.getChildren().addAll(
                                already,
                                login);

                // =====================================================
                // REGISTER ACTION
                // =====================================================

                register.setOnAction(
                                e -> {

                                        String id = userId.getText();

                                        String name = fullName.getText();

                                        String mail = email.getText();

                                        String phoneNo = phone.getText();

                                        String pass = password.getText();

                                        String confirm = confirmPassword.getText();

                                        if (id.isEmpty()
                                                        ||
                                                        name.isEmpty()
                                                        ||
                                                        mail.isEmpty()
                                                        ||
                                                        phoneNo.isEmpty()
                                                        ||
                                                        pass.isEmpty()
                                                        ||
                                                        confirm.isEmpty()) {

                                                System.out.println(
                                                                "Please fill all fields.");

                                                return;
                                        }
                                        if (!pass.equals(confirm)) {

                                                System.out.println(
                                                                "Passwords do not match.");

                                                return;
                                        }

                                        if (!terms.isSelected()) {

                                                System.out.println(
                                                                "Please accept Terms & Conditions.");

                                                return;
                                        }

                                        if (buyer.isSelected()) {

                                                System.out.println(
                                                                "Role: Buyer");

                                        } else {

                                                System.out.println(
                                                                "Role: Dealer / Agent");
                                        }

                                        System.out.println(
                                                        "Registration Successful!");
                                });

                // =====================================================
                // ADD EVERYTHING
                // =====================================================

                card.getChildren().addAll(

                                title,

                                subtitle,

                                roleBox,

                                userIdLabel,

                                userId,

                                fullNameLabel,

                                fullName,

                                emailLabel,

                                email,

                                phoneLabel,

                                phone,

                                passwordLabel,

                                password,

                                confirmPasswordLabel,

                                confirmPassword,

                                termsBox,

                                register,

                                loginBox);

                return card;
        }

        // =========================================================
        // LABEL
        // =========================================================

        private Label createLabel(
                        String text) {

                Label label = new Label(
                                text);

                label.setTextFill(
                                Color.WHITE);

                label.setFont(
                                Font.font(
                                                "Arial",
                                                FontWeight.BOLD,
                                                15));

                return label;
        }

        // =========================================================
        // TEXT FIELD
        // =========================================================

        private TextField createTextField(
                        String prompt) {

                TextField field = new TextField();

                field.setPromptText(
                                prompt);

                field.setPrefWidth(450);

                field.setMinWidth(450);

                field.setMaxWidth(450);

                field.setPrefHeight(52);

                styleField(
                                field);

                return field;
        }

        // =========================================================
        // PASSWORD FIELD
        // =========================================================

        private PasswordField createPasswordField(
                        String prompt) {

                PasswordField field = new PasswordField();

                field.setPromptText(
                                prompt);

                field.setPrefWidth(450);

                field.setMinWidth(450);

                field.setMaxWidth(450);

                field.setPrefHeight(52);

                styleField(
                                field);

                return field;
        }

        // =========================================================
        // FIELD STYLE
        // =========================================================

        private void styleField(
                        TextField field) {

                field.setStyle(

                                "-fx-background-color:#09131F;" +

                                                "-fx-background-radius:8;" +

                                                "-fx-border-color:#263747;" +

                                                "-fx-border-width:1;" +

                                                "-fx-border-radius:8;" +

                                                "-fx-text-fill:white;" +

                                                "-fx-prompt-text-fill:#78899C;" +

                                                "-fx-font-size:14px;" +

                                                "-fx-padding:0 16px;");
        }

        // =========================================================
        // SELECTED ROLE
        // =========================================================

        private String selectedRoleStyle() {

                return

                "-fx-background-color:#7428E8;" +

                                "-fx-background-radius:8;" +

                                "-fx-border-color:#7428E8;" +

                                "-fx-border-radius:8;" +

                                "-fx-text-fill:white;" +

                                "-fx-font-size:16px;" +

                                "-fx-font-weight:bold;" +

                                "-fx-cursor:hand;";
        }

        // =========================================================
        // NORMAL ROLE
        // =========================================================

        private String normalRoleStyle() {

                return

                "-fx-background-color:#09131F;" +

                                "-fx-background-radius:8;" +

                                "-fx-border-color:#263747;" +

                                "-fx-border-radius:8;" +

                                "-fx-text-fill:white;" +

                                "-fx-font-size:16px;" +

                                "-fx-cursor:hand;";
        }

        // =========================================================
        // REGISTER BUTTON
        // =========================================================

        private String registerStyle() {

                return

                "-fx-background-color:#7428E8;" +

                                "-fx-background-radius:9;" +

                                "-fx-text-fill:white;" +

                                "-fx-font-size:18px;" +

                                "-fx-font-weight:bold;" +

                                "-fx-cursor:hand;";
        }

        // =========================================================
        // MAIN
        // =========================================================

}