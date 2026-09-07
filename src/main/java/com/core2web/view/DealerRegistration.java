package com.core2web.view;

import java.time.LocalDateTime;

import com.core2web.controller.DealerController;
import com.core2web.controller.LoginController;
import com.core2web.controller.UserController;
import com.core2web.model.DealerModel;
import com.core2web.model.UserModel;
import com.core2web.view.dealer.DealerHomePage;
import com.core2web.view.SplashScreen;
import com.core2web.view.buyer.BuyerHomePage;

import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.PasswordField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Duration;

public class DealerRegistration {
        private static final String FIELD_BG = "#0D101C";
        private static final String FIELD_BORDER = "#252C44";
        private Scene registrationScene;
        private LoginController loginController = new LoginController();
        private UserController userController = new UserController();
        private DealerHomePage dealerHomePage;
        private Label registerSuccessLabel;

        public DealerRegistration() {

        }

        public Scene getDealerRegistrationScene() {

                StackPane root = new StackPane();
                root.setStyle("-fx-background-color:#03030B;");

                ImageView background = new ImageView("\\assets\\images\\backgroundImage.png");

                background.fitWidthProperty().bind(root.widthProperty());
                background.fitHeightProperty().bind(root.heightProperty());
                background.setPreserveRatio(false);

                root.getChildren().add(background);

                HBox mainLayout = new HBox();
                mainLayout.setAlignment(Pos.CENTER);
                mainLayout.setSpacing(150);

                VBox branding = createBranding();

                branding.setPrefWidth(
                                500);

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
                mainLayout.getChildren().addAll(
                                branding,
                                RegisterCard);

                root.getChildren().add(
                                mainLayout);

                registrationScene = new Scene(
                                root,
                                1366,
                                768);

                return registrationScene;
        }

        private VBox createBranding() {

                VBox branding = new VBox();

                branding.setAlignment(
                                Pos.CENTER);

                branding.setSpacing(5);

                ImageView logo = new ImageView(
                                "\\assets\\images\\logoImage.png");

                logo.setFitWidth(250);
                logo.setFitHeight(250);

                logo.setPreserveRatio(true);
                logo.setSmooth(true);

                Label auctiz = new Label(
                                "A U C T I Z");

                auctiz.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-size:48px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-letter-spacing:12px;");

                Label tagline = new Label(
                                "Sell Smart. ");

                Label winMore = new Label(
                                "Reach More.");

                tagline.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-size:20px;");

                winMore.setStyle(
                                "-fx-text-fill:#b44cff;" +
                                                "-fx-font-size:20px;");

                HBox taglineBox = new HBox(
                                tagline,
                                winMore);

                taglineBox.setAlignment(
                                Pos.CENTER);

                branding.getChildren().addAll(
                                logo,
                                auctiz,
                                taglineBox);

                return branding;
        }

        private VBox createRegistrationCard() {

                VBox card = new VBox(10);

                Label title = new Label(
                                "Dealer Registration");

                title.setTextFill(
                                Color.WHITE);

                title.setFont(
                                Font.font(
                                                "Montserrat",
                                                FontWeight.BOLD,
                                                28));

                title.setMaxWidth(
                                Double.MAX_VALUE);

                title.setAlignment(
                                Pos.CENTER);

                Label subtitle = new Label(
                                "Create your dealer storefront");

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

                TextField businessName = createTextField();

                TextField ownerName = createTextField();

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

                ComboBox<String> businessType = new ComboBox<>();

                businessType.getItems().addAll(
                                "Individual",
                                "Dealership",
                                "Company",
                                "Retailer",
                                "Wholesaler");

                businessType.setPromptText(
                                "Select Business Type");

                styleCombo(
                                businessType);

                TextField gstNumber = createTextField();

                TextField email = createTextField();

                TextField phone = createTextField();

                TextField address = createTextField();

                TextField city = createTextField();

                TextField state = createTextField();

                TextField pincode = createTextField();
                Label already = new Label("Already have an account?");
                already.setTextFill(Color.WHITE);
                already.setFont(Font.font("Montserrat", 14));

                Label login = new Label("Login");
                login.setFont(Font.font("Montserrat", FontWeight.BOLD, 14));
                login.setStyle("-fx-text-fill:#A855F7;-fx-cursor: hand;");
                login.setOnMouseClicked(e -> {
                        Login loginPage = new Login();
                        SplashScreen.splashStage.setScene(loginPage.getLoginScene("Dealer"));
                });
                HBox loginBox = new HBox();

                loginBox.setAlignment(Pos.CENTER);
                loginBox.setSpacing(5);
                loginBox.getChildren().addAll(already, login);
                Button register = new Button(
                                "Create Dealer Storefront");

                register.setMaxWidth(
                                Double.MAX_VALUE);

                register.setPrefHeight(
                                52);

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
                                e -> registerDealer(
                                                businessName,
                                                ownerName,
                                                businessType,
                                                gstNumber,
                                                email,
                                                passwordField,
                                                phone,
                                                address,
                                                city,
                                                state,
                                                pincode));

                card.getChildren().addAll(

                                title,
                                subtitle,

                                labeled(
                                                "Business Name *",
                                                businessName),

                                labeled(
                                                "Owner Name *",
                                                ownerName),

                                labeledCombo(
                                                "Business Type *",
                                                businessType),

                                labeled(
                                                "GST Number",
                                                gstNumber),

                                labeled(
                                                "Email *",
                                                email),
                               labeled("Password *", passwordContainer),

                                labeled(
                                                "Phone *",
                                                phone),

                                labeled(
                                                "Address *",
                                                address),

                                labeled(
                                                "City *",
                                                city),

                                labeled(
                                                "State *",
                                                state),

                                labeled(
                                                "Pincode *",
                                                pincode),
                                loginBox,

                                register);

                ScrollPane scroll = new ScrollPane(card);
                scroll.setPadding(new Insets(20));
                scroll.setFitToWidth(true);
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

        private void registerDealer(
                        TextField businessName,
                        TextField ownerName,
                        ComboBox<String> businessType,
                        TextField gstNumber,
                        TextField mail,
                        PasswordField password,
                        TextField phone,
                        TextField address,
                        TextField city,
                        TextField state,
                        TextField pincode) {

                if (mail == null) {

                        showWarning(
                                        "User authentication information is missing.");

                        return;
                }

                if (businessName.getText()
                                .trim()
                                .isBlank()
                                ||
                                ownerName.getText()
                                                .trim()
                                                .isBlank()
                                ||
                                businessType.getValue() == null
                                ||
                                mail.getText()
                                                .trim()
                                                .isBlank()
                                ||
                                phone.getText()
                                                .trim()
                                                .isBlank()
                                ||
                                address.getText()
                                                .trim()
                                                .isBlank()
                                ||
                                city.getText()
                                                .trim()
                                                .isBlank()
                                ||
                                state.getText()
                                                .trim()
                                                .isBlank()
                                ||
                                pincode.getText()
                                                .trim()
                                                .isBlank()
                                || password.getText().trim().isBlank()) {

                        showWarning(
                                        "Please fill all required fields.");

                        return;
                }
                String now = LocalDateTime.now()
                                .toString();
                boolean isSignup = loginController.signUp(mail.getText(), password.getText());
                if (isSignup) {
                        userController.addUser(mail.getText(), "Dealer", "Active");
                        DealerController controller = new DealerController();
                        boolean success = controller.addDealer("DEALER-" +
                                        System.currentTimeMillis(), businessName.getText().trim(),
                                        ownerName.getText().trim(),
                                        businessType.getValue(), gstNumber.getText().trim(), mail.getText().trim(),
                                        phone.getText().trim(), address.getText().trim(), city.getText().trim(),
                                        state.getText().trim(), pincode.getText().trim(), "Pending", 0, 0, now, now);

                        if (success) {

                                showInfo(
                                                "Dealer storefront created successfully.\n" +
                                                                "Your profile is now pending verification.");
                                PauseTransition pause = new PauseTransition(Duration.seconds(1));
                                pause.setOnFinished(e -> {
                                        dealerHomePage = new DealerHomePage(userController.getUser(mail.getText()));
                                        SplashScreen.splashStage.setScene(dealerHomePage.getDealerScene());
                                });
                                pause.play();

                        } else {

                                showError(
                                                "Unable to create dealer storefront.");
                        }
                }
        }

        private VBox labeled(
                        String title,
                        TextField field) {

                Label label = createLabel(title);

                return new VBox(

                                label,
                                field);
        }
        private VBox labeled(
        String title,
        StackPane fieldContainer) {

    Label label = createLabel(title);

    return new VBox(
            label,
            fieldContainer
    );
}

        private VBox labeledCombo(
                        String title,
                        ComboBox<String> combo) {

                Label label = createLabel(title);

                return new VBox(
                                4,
                                label,
                                combo);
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
                                                13));

                return label;
        }

        private TextField createTextField() {

                TextField field = new TextField();

                styleField(
                                field);

                return field;
        }

        private void styleField(
                        TextField field) {

                field.setPrefHeight(45);

                field.setMaxWidth(
                                Double.MAX_VALUE);

                field.setFont(
                                Font.font(
                                                "Montserrat",
                                                13));

                field.setStyle(
                                "-fx-background-color:transparent;" +
                                                "-fx-text-fill:white;" +
                                                "-fx-prompt-text-fill:#777384;" +
                                                "-fx-border-color:#7c22c9;" +
                                                "-fx-border-width:1;" +
                                                "-fx-border-radius:8;" +
                                                "-fx-background-radius:8;" +
                                                "-fx-padding:0 15 0 15;");
        }

        private void styleCombo(
                        ComboBox<String> combo) {

                combo.setPrefHeight(45);

                combo.setMaxWidth(
                                Double.MAX_VALUE);

                combo.setStyle(
                                "-fx-background-color: " +
                                                FIELD_BG +
                                                ";" +
                                                "-fx-border-color: " +
                                                FIELD_BORDER +
                                                ";" +
                                                "-fx-border-radius: 10;" +
                                                "-fx-background-radius: 10;");

                combo.setButtonCell(
                                new ListCell<String>() {

                                        @Override
                                        protected void updateItem(
                                                        String item,
                                                        boolean empty) {

                                                super.updateItem(
                                                                item,
                                                                empty);

                                                if (empty ||
                                                                item == null) {

                                                        setText(null);

                                                } else {

                                                        setText(item);

                                                        setStyle(
                                                                        "-fx-text-fill: #FFFFFF;" +
                                                                                        "-fx-font-size: 13px;" +
                                                                                        "-fx-font-weight: bold;");
                                                }
                                        }
                                });

                combo.setCellFactory(
                                lv -> new ListCell<String>() {

                                        @Override
                                        protected void updateItem(
                                                        String item,
                                                        boolean empty) {

                                                super.updateItem(
                                                                item,
                                                                empty);

                                                if (empty ||
                                                                item == null) {

                                                        setText(null);

                                                        setStyle(
                                                                        "-fx-background-color: #21092B;");

                                                } else {

                                                        setText(item);

                                                        setStyle(
                                                                        "-fx-background-color: #21092B;" +
                                                                                        "-fx-text-fill: #FFFFFF;" +
                                                                                        "-fx-font-size: 13px;" +
                                                                                        "-fx-padding: 8 12;");
                                                }
                                        }
                                });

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

                Alert alert = new Alert(
                                Alert.AlertType.WARNING);

                alert.setHeaderText(null);
                alert.setContentText(message);
                alert.showAndWait();
        }

        private void showError(
                        String message) {

                Alert alert = new Alert(
                                Alert.AlertType.ERROR);

                alert.setHeaderText(null);
                alert.setContentText(message);
                alert.showAndWait();
        }
}