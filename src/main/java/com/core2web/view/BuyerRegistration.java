package com.core2web.view;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.BuyerController;
import com.core2web.controller.LoginController;
import com.core2web.controller.UserController;
import com.core2web.model.BuyerModel;
import com.core2web.view.buyer.BuyerHomePage;

import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

public class BuyerRegistration {

        private Scene registrationScene;
        private LoginController loginController = new LoginController();
        private BuyerHomePage buyerHomePage;
        private UserController userController = new UserController();
        private Label registerSuccessLabel;

        private final String PURPLE = "#7C2CF2";
        private final String LIGHT_PURPLE = "#A855F7";

        public BuyerRegistration() {

        }

        public Scene getBuyerRegistrationScene() {

                StackPane root = new StackPane();
                root.setStyle("-fx-background-color:#03030B;");

                ImageView background = new ImageView("\\assets\\images\\backgroundImage.png");
                background.fitWidthProperty().bind(root.widthProperty());
                background.fitHeightProperty().bind(root.heightProperty());
                background.setPreserveRatio(false);
                root.getChildren().add(background);

                HBox mainLayout = new HBox();
                mainLayout.setAlignment(Pos.CENTER);
                mainLayout.setSpacing(180);

                VBox branding = createBranding();
                branding.setPrefWidth(500);

                VBox card = createRegistrationCard();
                card.setMinHeight(650);
                card.setPrefHeight(650);
                card.setMaxHeight(650);
                registerSuccessLabel = new Label();
                registerSuccessLabel.setVisible(false);
                registerSuccessLabel.setManaged(false);
                registerSuccessLabel.setStyle(
                                "-fx-text-fill:#22C55E;" +
                                                "-fx-font-size:11px;" +
                                                "-fx-font-weight:600;");
                VBox RegisterCard = new VBox(10,
                                card, registerSuccessLabel);
                mainLayout.getChildren().addAll(branding, RegisterCard);
                root.getChildren().add(mainLayout);

                registrationScene = new Scene(root, 1366, 768);

                return registrationScene;
        }

        private VBox createBranding() {

                VBox branding = new VBox();
                branding.setAlignment(Pos.CENTER);
                branding.setSpacing(5);

                ImageView logo = new ImageView("\\assets\\images\\logoImage.png");
                logo.setFitWidth(250);
                logo.setFitHeight(250);
                logo.setPreserveRatio(true);
                logo.setSmooth(true);

                Label auctiz = new Label("A U C T I Z");
                auctiz.setStyle("-fx-text-fill:white;" + "-fx-font-size:48px;" + "-fx-font-weight:bold;"
                                + "-fx-letter-spacing:12px;");

                Label tagline = new Label("Bid Smart. ");
                Label winMore = new Label("Win More.");
                tagline.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-size:20px;");

                winMore.setStyle(
                                "-fx-text-fill:#b44cff;" +
                                                "-fx-font-size:20px;");

                HBox taglineBox = new HBox(tagline, winMore);
                taglineBox.setAlignment(Pos.CENTER);

                branding.getChildren().addAll(
                                logo, auctiz, taglineBox);

                return branding;
        }

        private VBox createRegistrationCard() {

                VBox card = new VBox(10);

                Label title = new Label("Buyer Profile");

                title.setTextFill(
                                Color.WHITE);

                title.setFont(
                                Font.font(
                                                "Montserrat",
                                                FontWeight.BOLD,
                                                30));

                title.setMaxWidth(
                                Double.MAX_VALUE);

                title.setAlignment(
                                Pos.CENTER);

                Label subtitle = new Label(
                                "Complete your buyer profile");

                subtitle.setTextFill(
                                Color.web("#AAA6B8"));

                subtitle.setFont(
                                Font.font(
                                                "Montserrat",
                                                13));

                subtitle.setMaxWidth(
                                Double.MAX_VALUE);

                subtitle.setAlignment(
                                Pos.CENTER);
                TextField fullName = createTextField();
                TextField email = createTextField();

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
                                Font.font("Montserrat", FontWeight.BOLD, 12));
                passwordToggle.setStyle("-fx-cursor: hand;");

                StackPane passwordContainer = new StackPane();

                passwordContainer.getChildren().addAll(
                                visiblePasswordField,
                                passwordField);

                StackPane.setAlignment(
                                passwordToggle,
                                Pos.CENTER_RIGHT);

                StackPane.setMargin(
                                passwordToggle,
                                new Insets(0, 15, 0, 0));

                passwordContainer.getChildren().add(
                                passwordToggle);
                                 visiblePasswordField.textProperty().addListener(
                                (obs, oldValue, newValue) -> {
                                        if (visiblePasswordField.isVisible()) {
                                                passwordField.setText(newValue);
                                        }
                                });
                passwordField.textProperty().addListener(
                                (obs, oldValue, newValue) -> {
                                        if (passwordField.isVisible()) {
                                                visiblePasswordField.setText(newValue);
                                        }
                                });

                passwordToggle.setOnMouseClicked(e -> {

                        if (visiblePasswordField.isVisible()) {

                                passwordField.setText(
                                                visiblePasswordField.getText());

                                visiblePasswordField.setVisible(false);
                                visiblePasswordField.setManaged(false);

                                passwordField.setVisible(true);
                                passwordField.setManaged(true);

                                passwordToggle.setText("Show");

                        } else {

                                visiblePasswordField.setText(
                                                passwordField.getText());

                                passwordField.setVisible(false);
                                passwordField.setManaged(false);

                                visiblePasswordField.setVisible(true);
                                visiblePasswordField.setManaged(true);

                                passwordToggle.setText("Hide");
                        }
                });
               
                TextField phone = createTextField();
                TextField address = createTextField();

                TextField city = createTextField();

                TextField state = createTextField();

                TextField pincode = createTextField();

                VBox categories = createCategorySelector();
                Label already = new Label("Already have an account?");
                already.setTextFill(Color.WHITE);
                already.setFont(Font.font("Montserrat", 14));

                Label login = new Label("Login");
                login.setFont(Font.font("Montserrat", FontWeight.BOLD, 14));
                login.setStyle("-fx-text-fill:#A855F7;-fx-cursor: hand;");

                login.setOnMouseClicked(e -> {
                        Login loginPage = new Login();
                        SplashScreen.splashStage.setScene(loginPage.getLoginScene("Buyer"));
                });
                HBox loginBox = new HBox();

                loginBox.setAlignment(Pos.CENTER);
                loginBox.setSpacing(5);
                loginBox.getChildren().addAll(already, login);

                Button register = new Button(
                                "Create Buyer Profile");

                register.setMaxWidth(
                                Double.MAX_VALUE);

                register.setPrefHeight(55);

                register.setFont(
                                Font.font(
                                                "Montserrat",
                                                FontWeight.BOLD,
                                                16));

                register.setStyle(
                                registerStyle());

                register.setOnMouseEntered(
                                e -> register.setStyle(
                                                "-fx-background-color:#8D38FF;" +
                                                                "-fx-background-radius:9;" +
                                                                "-fx-text-fill:white;" +
                                                                "-fx-font-weight:bold;" +
                                                                "-fx-cursor:hand;"));

                register.setOnMouseExited(
                                e -> register.setStyle(
                                                registerStyle()));

                register.setOnAction(
                                e -> registerBuyer(
                                                fullName,
                                                phone,
                                                email,
                                                passwordField,
                                                address,
                                                city,
                                                state,
                                                pincode,
                                                categories));
                VBox vb1 = new VBox(createLabel("Full Name"), fullName);
                VBox vb2 = new VBox(createLabel("Email"), email);
                VBox vb8 = new VBox(createLabel("Password"), passwordContainer);
                vb8.setSpacing(5);
                VBox vb3 = new VBox(createLabel("Phone Number"), phone);
                VBox vb4 = new VBox(createLabel("Address"), address);
                VBox vb5 = new VBox(createLabel(
                                "City"),
                                city);
                VBox vb6 = new VBox(createLabel(
                                "State"),
                                state);
                VBox vb7 = new VBox(createLabel(
                                "Pincode"));

                card.getChildren().addAll(
                                title,
                                subtitle,
                                vb1, vb2, vb8, vb3, vb4, vb5, vb6, vb7,
                                pincode,

                                categories, loginBox,

                                register

                );

                ScrollPane scroll = new ScrollPane(card);

                scroll.setFitToWidth(true);
                scroll.setPadding(new Insets(20));
                scroll.setStyle(
                                "-fx-background-color:transparent;" +
                                                "-fx-background:transparent;" +
                                                "-fx-border-color:transparent;");

                VBox wrapper = new VBox(scroll);

                wrapper.setPrefWidth(470);
                wrapper.setPadding(new Insets(10));

                wrapper.setStyle("-fx-background-color:rgba(8,5,20,0.88);" +
                                "-fx-background-radius:25;" +
                                "-fx-border-color:#7c22c9;" +
                                "-fx-border-radius:25;" +
                                "-fx-border-width:1;");

                return wrapper;
        }

        private VBox createCategorySelector() {

                Label label = createLabel(
                                "Preferred Categories");

                CheckBox housing = createCheckBox(
                                "Housing");

                CheckBox electronics = createCheckBox(
                                "Electronics");

                CheckBox vehicle = createCheckBox(
                                "Vehicle");

                CheckBox land = createCheckBox(
                                "Land");

                FlowPane categories = new FlowPane();

                categories.setHgap(15);
                categories.setVgap(8);

                categories.getChildren().addAll(
                                housing,
                                electronics,
                                vehicle,
                                land);

                VBox box = new VBox(
                                5,
                                label,
                                categories);

                box.setUserData(
                                List.of(
                                                housing,
                                                electronics,
                                                vehicle,
                                                land));

                return box;
        }

        @SuppressWarnings("unchecked")
        private void registerBuyer(
                        TextField fullname,
                        TextField phone,
                        TextField email,
                        PasswordField password,
                        TextField address,
                        TextField city,
                        TextField state,
                        TextField pincode,
                        VBox categoryBox) {

                if (email == null) {

                        showWarning(
                                        "User authentication information is missing.");

                        return;
                }

                if (fullname.getText().trim().isBlank() || email.getText().trim().isBlank()
                                || password.getText().trim().isBlank() || phone.getText().trim().isBlank() ||
                                address.getText().trim().isBlank() ||
                                city.getText().trim().isBlank() ||
                                state.getText().trim().isBlank() ||
                                pincode.getText().trim().isBlank()) {

                        showWarning(
                                        "Please fill all required fields.");

                        return;
                }

                List<CheckBox> boxes = (List<CheckBox>) categoryBox.getUserData();

                List<String> preferredCategories = new ArrayList<>();

                for (CheckBox box : boxes) {

                        if (box.isSelected()) {

                                preferredCategories.add(
                                                box.getText());
                        }
                }

                if (preferredCategories.isEmpty()) {

                        showWarning(
                                        "Select at least one preferred category.");

                        return;
                }

                String now = LocalDateTime.now()
                                .toString();

                boolean isSignup = loginController.signUp(email.getText(), password.getText());
                if (isSignup) {
                        userController.addUser(email.getText(), "Buyer", "Active");
                        BuyerController controller = new BuyerController();
                        boolean success = controller.addBuyer(fullname.getText().trim(), "BUYER-" +
                                        System.currentTimeMillis(), email.getText().trim(), phone.getText().trim(),
                                        "Active", address.getText().trim(), city.getText().trim(),
                                        state.getText().trim(), pincode.getText().trim(), preferredCategories,
                                        new ArrayList<>(), 0, now, now);

                        if (success) {

                                showInfo(
                                                "Buyer profile created successfully.");
                                PauseTransition pause = new PauseTransition(Duration.seconds(1));
                                pause.setOnFinished(e -> {
                                        buyerHomePage = new BuyerHomePage(userController.getUser(email.getText()));
                                        SplashScreen.splashStage.setScene(buyerHomePage.getScene());
                                });
                                pause.play();
                                clearFields(
                                                fullname, email, phone, password,
                                                address,
                                                city,
                                                state,
                                                pincode);

                        } else {

                                showError(
                                                "Unable to create buyer profile.");
                        }
                }
        }

        private void clearFields(
                        TextField... fields) {

                for (TextField field : fields) {

                        field.clear();
                }
        }

        private CheckBox createCheckBox(
                        String text) {

                CheckBox box = new CheckBox(text);

                box.setTextFill(
                                Color.WHITE);

                box.setFont(
                                Font.font(
                                                "Montserrat",
                                                13));

                return box;
        }

        private Label createLabel(
                        String text) {

                Label label = new Label(text);

                label.setTextFill(
                                Color.WHITE);

                label.setFont(
                                Font.font(
                                                "Montserrat",
                                                FontWeight.BOLD,
                                                14));

                return label;
        }

        private TextField createTextField() {

                TextField field = new TextField();

                styleField(field);

                return field;
        }

        private void styleField(
                        TextField field) {

                field.setPrefHeight(48);

                field.setMaxWidth(
                                Double.MAX_VALUE);

                field.setFont(
                                Font.font(
                                                "Montserrat",
                                                14));

                field.setStyle(
                                "-fx-background-color:transparent;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-border-color:#7c22c9;" +
                                                "-fx-border-width:1;" +
                                                "-fx-border-radius:8;" +
                                                "-fx-background-radius:8;" +
                                                "-fx-padding:0 15 0 15;");
        }

        private String registerStyle() {

                return "-fx-background-color:#7C2CF2;" +
                                "-fx-background-radius:8;" +
                                "-fx-text-fill:white;";
        }

        private void showInfo(
                        String message) {

                if (registerSuccessLabel == null) {
                        return;
                }

                registerSuccessLabel.setText(
                                "✓ " + message);

                registerSuccessLabel.setStyle(
                                "-fx-text-fill:#22C55E;" +
                                                "-fx-font-size:11px;" +
                                                "-fx-font-weight:600;");

                registerSuccessLabel.setVisible(true);
                registerSuccessLabel.setManaged(true);
        }

        private void showWarning(
                        String message) {

                javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                                javafx.scene.control.Alert.AlertType.WARNING);

                alert.setHeaderText(null);
                alert.setContentText(message);
                alert.showAndWait();
        }

        private void showError(
                        String message) {

                javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                                javafx.scene.control.Alert.AlertType.ERROR);

                alert.setHeaderText(null);
                alert.setContentText(message);
                alert.showAndWait();
        }
}