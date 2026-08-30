package com.core2web.view.dealer;

import com.core2web.controller.DealerController;
import com.core2web.model.DealerModel;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

import java.io.File;

public class DealerProfile {

    private final String dealerId;
    private final DealerController dealerController = new DealerController();
    private DealerModel dealer;
    private VBox content;
    private ImageView mainAvatarView;
    private String selectedImagePath = null;

    public DealerProfile(String dealerId) {
        this.dealerId = dealerId;
    }

    public BorderPane getProfileScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: #0E0517;");

        content = new VBox(25);
        content.setPadding(new Insets(30, 45, 35, 45));
        content.setMaxWidth(1100);

        ScrollPane scrollPane = new ScrollPane(content);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        root.setCenter(scrollPane);
        loadProfile();

        return root;
    }

    private void loadProfile() {
        dealer = dealerController.getDealer(dealerId);
        if (dealer == null) {
            showError("Dealer profile not found.");
            return;
        }
        displayProfileDashboard();
    }

    // ==========================================
    // 1. MAIN DASHBOARD VIEW
    // ==========================================
    private void displayProfileDashboard() {
        content.getChildren().clear();

        // Header
        VBox headerBox = new VBox(6);
        Label title = new Label("Dealer Profile");
        title.setStyle("-fx-text-fill: #FFFFFF; -fx-font-size: 26px; -fx-font-weight: 800;");

        Label subTitle = new Label("View and manage your dealership profile credentials and information.");
        subTitle.setStyle("-fx-text-fill: #8E8A9F; -fx-font-size: 13px;");

        headerBox.getChildren().addAll(title, subTitle);

        // Main Layout Container
        HBox mainContainer = new HBox(25);
        mainContainer.setAlignment(Pos.TOP_LEFT);

        // Left Avatar Card
        VBox leftCard = createDashboardAvatarCard();
        leftCard.setPrefWidth(280);

        // Right Info Card
        VBox rightCard = new VBox(20);
        rightCard.setPadding(new Insets(25));
        rightCard.setStyle(
            "-fx-background-color: #160A26;" +
            "-fx-background-radius: 14;" +
            "-fx-border-color: #281442;" +
            "-fx-border-radius: 14;"
        );
        HBox.setHgrow(rightCard, Priority.ALWAYS);

        GridPane grid = new GridPane();
        grid.setHgap(20);
        grid.setVgap(18);

        grid.add(createReadonlyBox("Business Name", dealer.getBusinessName()), 0, 0);
        grid.add(createReadonlyBox("Owner Name", dealer.getOwnerName()), 1, 0);
        grid.add(createReadonlyBox("Business Type", dealer.getBusinessType()), 0, 1);
        grid.add(createReadonlyBox("GST Number", dealer.getGstNumber()), 1, 1);
        grid.add(createReadonlyBox("Email Address", dealer.getEmail()), 0, 2);
        grid.add(createReadonlyBox("Phone Number", dealer.getPhone()), 1, 2);
        grid.add(createReadonlyBox("Street Address", dealer.getAddress()), 0, 3);
        grid.add(createReadonlyBox("City", dealer.getCity()), 1, 3);
        grid.add(createReadonlyBox("State", dealer.getState()), 0, 4);
        grid.add(createReadonlyBox("Pincode", dealer.getPincode()), 1, 4);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);
        grid.getColumnConstraints().addAll(col1, col2);

        // Edit Profile Button (Opens Modal)
        Button editBtn = new Button("Edit Profile");
        editBtn.setPrefHeight(40);
        editBtn.setPadding(new Insets(0, 26, 0, 26));
        editBtn.setStyle(
            "-fx-background-color: linear-gradient(to right, #7928CA, #9333EA);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 13px;"
        );
        editBtn.setOnAction(e -> openEditProfileModal());

        HBox actions = new HBox(editBtn);
        actions.setAlignment(Pos.CENTER_RIGHT);
        actions.setPadding(new Insets(10, 0, 0, 0));

        rightCard.getChildren().addAll(grid, actions);
        mainContainer.getChildren().addAll(leftCard, rightCard);
        content.getChildren().addAll(headerBox, mainContainer);
    }

    // ==========================================
    // 2. EDIT PROFILE MODAL (Appears on top)
    // ==========================================
    private void openEditProfileModal() {
        Stage editStage = new Stage();
        editStage.initModality(Modality.APPLICATION_MODAL);
        editStage.initStyle(StageStyle.TRANSPARENT);

        if (content.getScene() != null && content.getScene().getWindow() != null) {
            editStage.initOwner(content.getScene().getWindow());
        }

        VBox modalRoot = new VBox(20);
        modalRoot.setPadding(new Insets(30, 35, 30, 35));
        modalRoot.setPrefWidth(680);
        modalRoot.setStyle(
            "-fx-background-color: #150A24;" +
            "-fx-background-radius: 16;" +
            "-fx-border-color: #351C56;" +
            "-fx-border-width: 1.5;" +
            "-fx-border-radius: 16;"
        );

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.rgb(0, 0, 0, 0.75));
        shadow.setRadius(30);
        shadow.setOffsetY(10);
        modalRoot.setEffect(shadow);

        // Modal Header
        HBox topBar = new HBox();
        topBar.setAlignment(Pos.CENTER_LEFT);

        VBox titleBox = new VBox(4);
        Label modalTitle = new Label("Edit Dealership Profile");
        modalTitle.setStyle("-fx-text-fill: #FFFFFF; -fx-font-size: 20px; -fx-font-weight: bold;");
        Label modalSub = new Label("Update your business identity and regional contact details.");
        modalSub.setStyle("-fx-text-fill: #8E8A9F; -fx-font-size: 12px;");
        titleBox.getChildren().addAll(modalTitle, modalSub);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button closeIconBtn = new Button("✕");
        closeIconBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #8E8A9F; -fx-font-size: 14px; -fx-cursor: hand;");
        closeIconBtn.setOnAction(e -> editStage.close());

        topBar.getChildren().addAll(titleBox, spacer, closeIconBtn);

        // Edit Profile Photo Section
        HBox photoSection = new HBox(15);
        photoSection.setAlignment(Pos.CENTER_LEFT);
        photoSection.setPadding(new Insets(10, 0, 10, 0));

        ImageView modalAvatar = new ImageView();
        modalAvatar.setFitWidth(60);
        modalAvatar.setFitHeight(60);
        modalAvatar.setPreserveRatio(false);
        modalAvatar.setClip(new Circle(30, 30, 30));

        if (selectedImagePath != null && new File(selectedImagePath).exists()) {
            modalAvatar.setImage(new Image(new File(selectedImagePath).toURI().toString()));
        }

        StackPane modalAvatarBox = new StackPane(modalAvatar);
        modalAvatarBox.setStyle("-fx-border-color: #7928CA; -fx-border-radius: 30; -fx-border-width: 2; -fx-background-color: #26133E; -fx-background-radius: 30;");
        modalAvatarBox.setPrefSize(60, 60);

        Button changePicBtn = new Button("Change Photo");
        changePicBtn.setStyle(
            "-fx-background-color: #26133E;" +
            "-fx-text-fill: #D8B4FE;" +
            "-fx-border-color: #581C87;" +
            "-fx-border-radius: 6;" +
            "-fx-background-radius: 6;" +
            "-fx-font-size: 12px;" +
            "-fx-cursor: hand;"
        );

        changePicBtn.setOnAction(e -> {
            FileChooser fileChooser = new FileChooser();
            fileChooser.setTitle("Select Profile Image");
            fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg")
            );
            File file = fileChooser.showOpenDialog(editStage);
            if (file != null) {
                selectedImagePath = file.getAbsolutePath();
                modalAvatar.setImage(new Image(file.toURI().toString()));
            }
        });

        photoSection.getChildren().addAll(modalAvatarBox, changePicBtn);

        // Form Fields
        GridPane grid = new GridPane();
        grid.setHgap(16);
        grid.setVgap(14);

        TextField businessName = createInputField(dealer.getBusinessName());
        TextField ownerName = createInputField(dealer.getOwnerName());
        TextField businessType = createInputField(dealer.getBusinessType());
        TextField gst = createInputField(dealer.getGstNumber());
        TextField email = createInputField(dealer.getEmail());
        TextField phone = createInputField(dealer.getPhone());
        TextField address = createInputField(dealer.getAddress());
        TextField city = createInputField(dealer.getCity());
        TextField state = createInputField(dealer.getState());
        TextField pincode = createInputField(dealer.getPincode());

        email.setDisable(true);
        email.setOpacity(0.55);

        grid.add(createInputBox("Business Name", businessName), 0, 0);
        grid.add(createInputBox("Owner Name", ownerName), 1, 0);
        grid.add(createInputBox("Business Type", businessType), 0, 1);
        grid.add(createInputBox("GST Number", gst), 1, 1);
        grid.add(createInputBox("Email Address (Locked)", email), 0, 2);
        grid.add(createInputBox("Phone Number", phone), 1, 2);
        grid.add(createInputBox("Street Address", address), 0, 3);
        grid.add(createInputBox("City", city), 1, 3);
        grid.add(createInputBox("State", state), 0, 4);
        grid.add(createInputBox("Pincode", pincode), 1, 4);

        ColumnConstraints col1 = new ColumnConstraints();
        col1.setPercentWidth(50);
        ColumnConstraints col2 = new ColumnConstraints();
        col2.setPercentWidth(50);
        grid.getColumnConstraints().addAll(col1, col2);

        // Action Buttons
        Button cancelBtn = new Button("Cancel");
        cancelBtn.setPrefHeight(38);
        cancelBtn.setPadding(new Insets(0, 18, 0, 18));
        cancelBtn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #B3A8C6;" +
            "-fx-border-color: #382454;" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-font-size: 12px;"
        );
        cancelBtn.setOnAction(e -> editStage.close());

        Button saveBtn = new Button("Save Changes");
        saveBtn.setPrefHeight(38);
        saveBtn.setPadding(new Insets(0, 24, 0, 24));
        saveBtn.setStyle(
            "-fx-background-color: linear-gradient(to right, #7928CA, #9333EA);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 12px;"
        );

        saveBtn.setOnAction(e -> {
            dealer.setBusinessName(businessName.getText());
            dealer.setOwnerName(ownerName.getText());
            dealer.setBusinessType(businessType.getText());
            dealer.setGstNumber(gst.getText());
            dealer.setPhone(phone.getText());
            dealer.setAddress(address.getText());
            dealer.setCity(city.getText());
            dealer.setState(state.getText());
            dealer.setPincode(pincode.getText());
            dealer.setUpdatedAt(String.valueOf(System.currentTimeMillis()));

            if (dealerController.updateDealer(dealer)) {
                editStage.close();
                displayProfileDashboard();
                showInfo("Profile updated successfully.");
            } else {
                showError("Unable to update profile.");
            }
        });

        HBox buttonBar = new HBox(12, cancelBtn, saveBtn);
        buttonBar.setAlignment(Pos.CENTER_RIGHT);
        buttonBar.setPadding(new Insets(10, 0, 0, 0));

        modalRoot.getChildren().addAll(topBar, photoSection, new Separator(), grid, buttonBar);

        Scene modalScene = new Scene(modalRoot);
        modalScene.setFill(Color.TRANSPARENT);
        editStage.setScene(modalScene);

        // Center on parent window
        editStage.setOnShown(e -> {
            if (editStage.getOwner() != null) {
                double centerX = editStage.getOwner().getX() + (editStage.getOwner().getWidth() / 2.0) - (editStage.getWidth() / 2.0);
                double centerY = editStage.getOwner().getY() + (editStage.getOwner().getHeight() / 2.0) - (editStage.getHeight() / 2.0);
                editStage.setX(centerX);
                editStage.setY(centerY);
            } else {
                editStage.centerOnScreen();
            }
        });

        editStage.showAndWait();
    }

    // ==========================================
    // UI Helpers & Component Factories
    // ==========================================
    private VBox createDashboardAvatarCard() {
        VBox card = new VBox(16);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(25));
        card.setStyle(
            "-fx-background-color: #1A0B2E;" +
            "-fx-background-radius: 14;" +
            "-fx-border-color: #2D1B4E;" +
            "-fx-border-radius: 14;"
        );

        mainAvatarView = new ImageView();
        mainAvatarView.setFitWidth(110);
        mainAvatarView.setFitHeight(110);
        mainAvatarView.setPreserveRatio(false);

        Circle clip = new Circle(55, 55, 55);
        mainAvatarView.setClip(clip);

        if (selectedImagePath != null && new File(selectedImagePath).exists()) {
            mainAvatarView.setImage(new Image(new File(selectedImagePath).toURI().toString()));
        }

        StackPane avatarContainer = new StackPane(mainAvatarView);
        avatarContainer.setStyle(
            "-fx-border-color: #7928CA;" +
            "-fx-border-radius: 60;" +
            "-fx-border-width: 2;" +
            "-fx-background-color: #26133E;" +
            "-fx-background-radius: 60;"
        );
        avatarContainer.setPrefSize(110, 110);
        avatarContainer.setMaxSize(110, 110);

        String status = dealer.getVerificationStatus() != null ? dealer.getVerificationStatus() : "Pending";
        Label statusBadge = new Label(status.toUpperCase());
        statusBadge.setPadding(new Insets(5, 14, 5, 14));
        statusBadge.setStyle(
            "-fx-background-color: " + ("VERIFIED".equalsIgnoreCase(status) ? "#064E3B;" : "#78350F;") +
            "-fx-text-fill: " + ("VERIFIED".equalsIgnoreCase(status) ? "#34D399;" : "#FBBF24;") +
            "-fx-background-radius: 20;" +
            "-fx-font-size: 11px;" +
            "-fx-font-weight: bold;"
        );

        card.getChildren().addAll(avatarContainer, new Separator(), statusBadge);
        return card;
    }

    private VBox createReadonlyBox(String labelText, String valueText) {
        Label label = new Label(labelText);
        label.setStyle("-fx-text-fill: #8E8A9F; -fx-font-size: 11px; -fx-font-weight: 600;");

        Label value = new Label(valueText == null || valueText.trim().isEmpty() ? "—" : valueText);
        value.setWrapText(true);
        value.setStyle(
            "-fx-text-fill: #FFFFFF;" +
            "-fx-font-size: 13px;" +
            "-fx-font-weight: 500;" +
            "-fx-background-color: #0E0517;" +
            "-fx-padding: 10 14 10 14;" +
            "-fx-background-radius: 8;" +
            "-fx-border-color: #231138;" +
            "-fx-border-radius: 8;"
        );
        value.setMaxWidth(Double.MAX_VALUE);

        return new VBox(5, label, value);
    }

    private VBox createInputBox(String labelText, TextField field) {
        Label label = new Label(labelText);
        label.setStyle("-fx-text-fill: #B3A8C6; -fx-font-size: 12px; -fx-font-weight: 600;");
        VBox box = new VBox(6, label, field);
        HBox.setHgrow(field, Priority.ALWAYS);
        return box;
    }

    private TextField createInputField(String value) {
        TextField field = new TextField(value == null ? "" : value);
        field.setPrefHeight(38);
        field.setMaxWidth(Double.MAX_VALUE);
        field.setStyle(
            "-fx-background-color: #0B0414;" +
            "-fx-text-fill: #E9ECEF;" +
            "-fx-border-color: #2E1B46;" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 0 12 0 12;"
        );

        field.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                field.setStyle(
                    "-fx-background-color: #0B0414;" +
                    "-fx-text-fill: #FFFFFF;" +
                    "-fx-border-color: #8B5CF6;" +
                    "-fx-border-radius: 8;" +
                    "-fx-background-radius: 8;" +
                    "-fx-padding: 0 12 0 12;"
                );
            } else {
                field.setStyle(
                    "-fx-background-color: #0B0414;" +
                    "-fx-text-fill: #E9ECEF;" +
                    "-fx-border-color: #2E1B46;" +
                    "-fx-border-radius: 8;" +
                    "-fx-background-radius: 8;" +
                    "-fx-padding: 0 12 0 12;"
                );
            }
        });

        return field;
    }

    private void showInfo(String message) {
        showCustomDialog("Success", message, "#10B981", "✔");
    }

    private void showError(String message) {
        showCustomDialog("Error", message, "#EF4444", "✖");
    }

    private void showCustomDialog(String title, String message, String accentColor, String iconSymbol) {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.initStyle(StageStyle.TRANSPARENT);

        if (content.getScene() != null && content.getScene().getWindow() != null) {
            dialog.initOwner(content.getScene().getWindow());
        }

        VBox root = new VBox(18);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(24, 28, 24, 28));
        root.setPrefWidth(360);
        root.setStyle(
            "-fx-background-color: #160A26;" +
            "-fx-background-radius: 16;" +
            "-fx-border-color: #2D1B4E;" +
            "-fx-border-width: 1.5;" +
            "-fx-border-radius: 16;"
        );

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.rgb(0, 0, 0, 0.7));
        shadow.setRadius(24);
        shadow.setOffsetY(8);
        root.setEffect(shadow);

        StackPane iconBadge = new StackPane();
        Circle circle = new Circle(24);
        circle.setFill(Color.web(accentColor, 0.15));
        circle.setStroke(Color.web(accentColor));
        circle.setStrokeWidth(1.5);

        Label iconText = new Label(iconSymbol);
        iconText.setStyle("-fx-text-fill: " + accentColor + "; -fx-font-size: 18px; -fx-font-weight: bold;");
        iconBadge.getChildren().addAll(circle, iconText);

        VBox textContainer = new VBox(6);
        textContainer.setAlignment(Pos.CENTER);

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-text-fill: #FFFFFF; -fx-font-size: 16px; -fx-font-weight: bold;");

        Label msgLabel = new Label(message);
        msgLabel.setWrapText(true);
        msgLabel.setAlignment(Pos.CENTER);
        msgLabel.setStyle("-fx-text-fill: #A79BB7; -fx-font-size: 13px; -fx-text-alignment: center;");

        textContainer.getChildren().addAll(titleLabel, msgLabel);

        Button actionBtn = new Button("Continue");
        actionBtn.setPrefWidth(120);
        actionBtn.setPrefHeight(34);
        actionBtn.setStyle(
            "-fx-background-color: linear-gradient(to right, #7928CA, #9333EA);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 12px;"
        );
        actionBtn.setOnAction(e -> dialog.close());

        root.getChildren().addAll(iconBadge, textContainer, actionBtn);

        Scene scene = new Scene(root);
        scene.setFill(Color.TRANSPARENT);
        dialog.setScene(scene);

        dialog.setOnShown(e -> {
            if (dialog.getOwner() != null) {
                double centerX = dialog.getOwner().getX() + (dialog.getOwner().getWidth() / 2.0) - (dialog.getWidth() / 2.0);
                double centerY = dialog.getOwner().getY() + (dialog.getOwner().getHeight() / 2.0) - (dialog.getHeight() / 2.0);
                dialog.setX(centerX);
                dialog.setY(centerY);
            } else {
                dialog.centerOnScreen();
            }
        });

        dialog.showAndWait();
    }
}