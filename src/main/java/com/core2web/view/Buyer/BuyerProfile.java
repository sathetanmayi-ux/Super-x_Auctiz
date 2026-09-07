package com.core2web.view.buyer;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import com.core2web.controller.BidController;
import com.core2web.controller.BuyerController;
import com.core2web.controller.PaymentController;
import com.core2web.model.BidModel;
import com.core2web.model.BuyerModel;
import com.core2web.model.PaymentModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;

import javafx.scene.control.Button;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Window;

public class BuyerProfile {

  
    private static final String BG_COLOR = "#14041A";
    private static final String CARD_BG = "#1C0A28";
    private static final String CARD_SURFACE = "#250F35";
    private static final String BORDER_COLOR = "#3D1D5A";
    private static final String BORDER_HOVER = "#7928CA";
    
    private static final String PURPLE_GRADIENT = "linear-gradient(to right, #7928CA, #9F46FF)";
    private static final String PURPLE_GRADIENT_HOVER = "linear-gradient(to right, #8E3FFD, #B46BFF)";
    private static final String PURPLE_ACCENT = "#9F46FF";
    
    private static final String TEXT_PRIMARY = "#F8F6FC";
    private static final String TEXT_SECONDARY = "#A89CB9";
    private static final String TEXT_MUTED = "#736486";
    
    private static final String ACCENT_GREEN = "#10B981";
    private static final String BADGE_GREEN_BG = "rgba(16, 185, 129, 0.12)";
    private static final String BADGE_PURPLE_BG = "rgba(159, 70, 255, 0.12)";

    private final String buyerId;
    private final BuyerController buyerController = new BuyerController();
    private final BidController bidController = new BidController();
    private final PaymentController paymentController = new PaymentController();

    private VBox rootContainer;
    private ScrollPane scrollPane;

    public BuyerProfile(String buyerId) {
        this.buyerId = buyerId;
    }

    public VBox getContent() {
        rootContainer = new VBox(24);
        rootContainer.setPadding(new Insets(32));
        rootContainer.setStyle("-fx-background-color: " + BG_COLOR + ";");

        scrollPane = new ScrollPane(rootContainer);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle(
                "-fx-background-color: " + BG_COLOR + ";" +
                "-fx-background: " + BG_COLOR + ";" +
                "-fx-border-color: transparent;"
        );

        VBox wrapper = new VBox(scrollPane);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);
        wrapper.setStyle("-fx-background-color: " + BG_COLOR + ";");

        loadProfileData();
        return wrapper;
    }

    private void loadProfileData() {
        rootContainer.getChildren().clear();

        BuyerModel buyer = buyerController.getBuyerById(buyerId);

        if (buyer == null) {
            VBox error = new VBox(10);
            error.setAlignment(Pos.CENTER);
            error.setPadding(new Insets(60));
            error.setStyle("-fx-background-color: " + CARD_BG + "; -fx-background-radius: 16;");

            Label message = new Label("Unable to load profile data.");
            message.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 16px; -fx-font-weight: bold;");
            
            Label sub = new Label("Please verify your connection or try again later.");
            sub.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 12px;");

            error.getChildren().addAll(message, sub);
            rootContainer.getChildren().add(error);
            return;
        }

        List<BidModel> bids = bidController.getBuyerBids(buyerId);
        List<PaymentModel> payments = paymentController.getByBuyerId(buyerId);

        rootContainer.getChildren().addAll(
                createHeader(buyer),
                createProfileCard(buyer),
                createInformationSection(buyer),
                createStatisticsSection(buyer, bids),
                createActivitySection(bids, payments)
        );
    }

    private HBox createHeader(BuyerModel buyer) {
        HBox header = new HBox(16);
        header.setAlignment(Pos.CENTER_LEFT);

        VBox titles = new VBox(2);
        Label title = new Label("Account Profile");
        title.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 26px; -fx-font-weight: 800;");

        Label subtitle = new Label("Manage your personal preferences and auction records");
        subtitle.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 12px;");
        titles.getChildren().addAll(title, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button editBtn = new Button("✎  Edit Profile");
        editBtn.setPrefHeight(36);
        editBtn.setStyle(
                "-fx-background-color: " + PURPLE_GRADIENT + ";" +
                "-fx-text-fill: " + TEXT_PRIMARY + ";" +
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 9 18;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        );
        editBtn.setEffect(new DropShadow(10, Color.web("#7928CA44")));
        editBtn.setOnMouseEntered(e -> editBtn.setStyle("-fx-background-color: " + PURPLE_GRADIENT_HOVER + "; -fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 9 18; -fx-background-radius: 10; -fx-cursor: hand;"));
        editBtn.setOnMouseExited(e -> editBtn.setStyle("-fx-background-color: " + PURPLE_GRADIENT + "; -fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 12px; -fx-font-weight: bold; -fx-padding: 9 18; -fx-background-radius: 10; -fx-cursor: hand;"));
        editBtn.setOnAction(e -> openEditProfileDialog(buyer));

        header.getChildren().addAll(titles, spacer, editBtn);
        return header;
    }

    private VBox createProfileCard(BuyerModel buyer) {
        VBox card = new VBox(18);
        card.setPadding(new Insets(24));
        card.setStyle(
                "-fx-background-color: " + CARD_BG + ";" +
                "-fx-border-color: " + BORDER_COLOR + ";" +
                "-fx-border-radius: 16;" +
                "-fx-background-radius: 16;"
        );
        card.setEffect(new DropShadow(20, Color.web("#00000033")));

        HBox top = new HBox(20);
        top.setAlignment(Pos.CENTER_LEFT);

        Node avatarNode = createAvatarNode(buyer);

        VBox details = new VBox(6);
        Label name = new Label(safe(buyer.getFullName()));
        name.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 22px; -fx-font-weight: 800;");

        Label email = new Label(safe(buyer.getEmail()));
        email.setStyle("-fx-text-fill: " + TEXT_SECONDARY + "; -fx-font-size: 12px;");

        HBox badges = new HBox(8);
        badges.setAlignment(Pos.CENTER_LEFT);

        Label verified = new Label("✓ Verified Account");
        verified.setStyle(
                "-fx-background-color: " + BADGE_GREEN_BG + ";" +
                "-fx-text-fill: " + ACCENT_GREEN + ";" +
                "-fx-border-color: rgba(16, 185, 129, 0.3);" +
                "-fx-border-radius: 6;" +
                "-fx-background-radius: 6;" +
                "-fx-padding: 4 10;" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;"
        );

        Label account = new Label("Buyer");
        account.setStyle(
                "-fx-background-color: " + BADGE_PURPLE_BG + ";" +
                "-fx-text-fill: " + PURPLE_ACCENT + ";" +
                "-fx-border-color: rgba(159, 70, 255, 0.3);" +
                "-fx-border-radius: 6;" +
                "-fx-background-radius: 6;" +
                "-fx-padding: 4 10;" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;"
        );

        Label idBadge = new Label("ID: " + safe(buyer.getBuyerId()));
        idBadge.setStyle(
                "-fx-background-color: " + CARD_SURFACE + ";" +
                "-fx-text-fill: " + TEXT_MUTED + ";" +
                "-fx-background-radius: 6;" +
                "-fx-padding: 4 10;" +
                "-fx-font-size: 11px;"
        );

        badges.getChildren().addAll(verified, account, idBadge);
        details.getChildren().addAll(name, email, badges);
        top.getChildren().addAll(avatarNode, details);

        HBox bottom = new HBox();
        bottom.setAlignment(Pos.CENTER_LEFT);
        bottom.setStyle("-fx-border-color: " + BORDER_COLOR + " transparent transparent transparent; -fx-padding: 12 0 0 0;");

        Label member = new Label("Member since " + formatDate(buyer.getCreatedAt()));
        member.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 11px;");
        bottom.getChildren().add(member);

        card.getChildren().addAll(top, bottom);
        return card;
    }

    private Node createAvatarNode(BuyerModel buyer) {
        StackPane avatarStack = new StackPane();
        avatarStack.setMinSize(72, 72);
        avatarStack.setMaxSize(72, 72);
        avatarStack.setCursor(javafx.scene.Cursor.HAND);

        String photoUrl = buyer.getProfileImage();
        if (photoUrl != null && !photoUrl.isBlank()) {
            try {
                Image img = new Image(photoUrl, 72, 72, true, true);
                ImageView imageView = new ImageView(img);
                imageView.setFitWidth(72);
                imageView.setFitHeight(72);
                imageView.setClip(new Circle(36, 36, 36));
                avatarStack.getChildren().add(imageView);
            } catch (Exception e) {
                avatarStack.getChildren().add(createFallbackAvatarLabel(buyer.getFullName()));
            }
        } else {
            avatarStack.getChildren().add(createFallbackAvatarLabel(buyer.getFullName()));
        }

        Label uploadIcon = new Label("📷");
        uploadIcon.setStyle(
                "-fx-background-color: rgba(20, 4, 26, 0.85);" +
                "-fx-text-fill: " + TEXT_PRIMARY + ";" +
                "-fx-font-size: 10px;" +
                "-fx-background-radius: 50%;" +
                "-fx-padding: 5;" +
                "-fx-border-color: " + BORDER_COLOR + ";" +
                "-fx-border-radius: 50%;"
        );
        StackPane.setAlignment(uploadIcon, Pos.BOTTOM_RIGHT);
        avatarStack.getChildren().add(uploadIcon);

        avatarStack.setOnMouseClicked(e -> handleImageUpload(buyer));
        return avatarStack;
    }

    private Label createFallbackAvatarLabel(String fullName) {
        Label avatar = new Label(getInitial(fullName));
        avatar.setMinSize(72, 72);
        avatar.setMaxSize(72, 72);
        avatar.setAlignment(Pos.CENTER);
        avatar.setStyle(
                "-fx-background-color: " + PURPLE_GRADIENT + ";" +
                "-fx-background-radius: 50%;" +
                "-fx-text-fill: " + TEXT_PRIMARY + ";" +
                "-fx-font-size: 24px;" +
                "-fx-font-weight: 800;"
        );
        return avatar;
    }

   private void handleImageUpload(
        BuyerModel buyer) {

    FileChooser fileChooser =
            new FileChooser();

    fileChooser.setTitle(
            "Select Profile Picture"
    );

    fileChooser.getExtensionFilters()
            .add(
                    new FileChooser.ExtensionFilter(
                            "Image Files",
                            "*.png",
                            "*.jpg",
                            "*.jpeg",
                            "*.webp"
                    )
            );

    Window ownerWindow =
            rootContainer.getScene()
                    .getWindow();

    File selectedFile =
            fileChooser.showOpenDialog(
                    ownerWindow
            );

    if (selectedFile == null) {
        return;
    }

    String imageUri =
            selectedFile.toURI()
                    .toString();

    buyer.setProfileImage(
            imageUri
    );

    buyerController.updateBuyer(
            buyer
    );

    loadProfileData();
}
   private void openEditProfileDialog(BuyerModel buyer) {

    Dialog<Void> dialog = new Dialog<>();
    dialog.setTitle("Edit Personal Information");
    dialog.setHeaderText(null);
    dialog.initModality(Modality.APPLICATION_MODAL);

    VBox layout = new VBox(18);
    layout.setPadding(new Insets(28));
    layout.setStyle(
            "-fx-background-color: " + CARD_BG + ";" +
            "-fx-border-color: " + BORDER_COLOR + ";" +
            "-fx-border-width: 1.5;" +
            "-fx-background-radius: 18;" +
            "-fx-border-radius: 18;"
    );

    layout.setEffect(new DropShadow(30, Color.web("#00000088")));

   
    VBox headerBox = new VBox(3);

    Label heading = new Label("Edit Personal Information");
    heading.setStyle(
            "-fx-text-fill: " + TEXT_PRIMARY + ";" +
            "-fx-font-size: 18px;" +
            "-fx-font-weight: 800;"
    );

    Label subHeading = new Label(
            "Update your public profile and contact preferences"
    );

    subHeading.setStyle(
            "-fx-text-fill: " + TEXT_MUTED + ";" +
            "-fx-font-size: 11px;"
    );

    headerBox.getChildren().addAll(
            heading,
            subHeading
    );

  
    TextField nameField =
            createStyledTextField(buyer.getFullName());

    TextField phoneField =
            createStyledTextField(buyer.getPhone());

    TextField cityField =
            createStyledTextField(buyer.getCity());

    TextField stateField =
            createStyledTextField(buyer.getState());

    VBox form = new VBox(12);

    form.getChildren().addAll(
            createFormField("FULL NAME", nameField),
            createFormField("PHONE NUMBER", phoneField),
            createFormField("CITY", cityField),
            createFormField("STATE", stateField)
    );

   
    HBox buttons = new HBox(12);
    buttons.setAlignment(Pos.CENTER_RIGHT);
    buttons.setPadding(new Insets(10, 0, 0, 0));

    Button cancelBtn = new Button("Cancel");

    cancelBtn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: " + TEXT_SECONDARY + ";" +
            "-fx-font-size: 12px;" +
            "-fx-padding: 8 16;" +
            "-fx-cursor: hand;"
    );

    cancelBtn.setOnAction(e -> {
        Window window = dialog.getDialogPane()
                                .getScene()
                                .getWindow();
                            if(window != null) {        
                                window.hide();
                            }

    });

    Button saveBtn = new Button("Save Changes");

    saveBtn.setStyle(
            "-fx-background-color: " + PURPLE_GRADIENT + ";" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 8 20;" +
            "-fx-cursor: hand;"
    );

    saveBtn.setEffect(
            new DropShadow(10, Color.web("#7928CA33"))
    );

    saveBtn.setOnAction(e -> {

        buyer.setFullName(
                nameField.getText().trim()
        );

        buyer.setPhone(
                phoneField.getText().trim()
        );

        buyer.setCity(
                cityField.getText().trim()
        );

        buyer.setState(
                stateField.getText().trim()
        );

        buyerController.updateBuyer(buyer);

       Window window = dialog.getDialogPane()
                                .getScene()
                                .getWindow();
                            if(window != null) {        
                                window.hide();
                            }

        loadProfileData();
    });

    buttons.getChildren().addAll(
            cancelBtn,
            saveBtn
    );

 
    layout.getChildren().addAll(
            headerBox,
            form,
            buttons
    );

    DialogPane dialogPane = new DialogPane();

    dialogPane.setContent(layout);

    dialogPane.setPrefWidth(400);
    dialogPane.setPrefHeight(470);
    dialogPane.getButtonTypes().clear();

   
    dialogPane.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-padding: 0;"
    );

    dialog.setDialogPane(dialogPane);

  
    dialog.showAndWait();
}

    private VBox createFormField(String label, TextField field) {
        VBox box = new VBox(5);
        Label lbl = new Label(label);
        lbl.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 10px; -fx-font-weight: bold; -fx-letter-spacing: 0.5px;");
        box.getChildren().addAll(lbl, field);
        return box;
    }

    private TextField createStyledTextField(String value) {
        TextField field = new TextField(safe(value));
        String defaultStyle = 
                "-fx-background-color: " + CARD_SURFACE + ";" +
                "-fx-text-fill: " + TEXT_PRIMARY + ";" +
                "-fx-border-color: " + BORDER_COLOR + ";" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 9 12;" +
                "-fx-font-size: 12px;";

        String focusStyle = 
                "-fx-background-color: " + CARD_SURFACE + ";" +
                "-fx-text-fill: " + TEXT_PRIMARY + ";" +
                "-fx-border-color: " + BORDER_HOVER + ";" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 9 12;" +
                "-fx-font-size: 12px;";

        field.setStyle(defaultStyle);
        field.focusedProperty().addListener((obs, oldVal, newVal) -> field.setStyle(newVal ? focusStyle : defaultStyle));
        return field;
    }

    private VBox createInformationSection(BuyerModel buyer) {
        VBox section = new VBox(14);

        Label title = new Label("Personal & Account Information");
        title.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 17px; -fx-font-weight: 700;");

        GridPane grid = new GridPane();
        grid.setHgap(18);
        grid.setVgap(18);

        VBox personal = createInformationCard(
                "Personal Details",
                new String[][]{
                        {"FULL NAME", safe(buyer.getFullName())},
                        {"EMAIL ADDRESS", safe(buyer.getEmail())},
                        {"PHONE NUMBER", safe(buyer.getPhone())},
                        {"LOCATION", getLocation(buyer)}
                }
        );

        VBox account = createInformationCard(
                "Account Details",
                new String[][]{
                        {"AUCTIZ ID", safe(buyer.getBuyerId())},
                        {"ROLE", "Registered Buyer"},
                        {"STATUS", safe(buyer.getStatus())},
                        {"MEMBER SINCE", formatDate(buyer.getCreatedAt())}
                }
        );

        grid.add(personal, 0, 0);
        grid.add(account, 1, 0);
        GridPane.setHgrow(personal, Priority.ALWAYS);
        GridPane.setHgrow(account, Priority.ALWAYS);

        section.getChildren().addAll(title, grid);
        return section;
    }

    private VBox createInformationCard(String title, String[][] values) {
        VBox card = new VBox(14);
        card.setPadding(new Insets(20));
        card.setStyle(
                "-fx-background-color: " + CARD_BG + ";" +
                "-fx-border-color: " + BORDER_COLOR + ";" +
                "-fx-border-radius: 14;" +
                "-fx-background-radius: 14;"
        );

        Label heading = new Label(title);
        heading.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 14px; -fx-font-weight: 700;");
        card.getChildren().add(heading);

        for (String[] value : values) {
            VBox row = new VBox(2);
            Label key = new Label(value[0]);
            key.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 9px; -fx-font-weight: bold;");

            Label val = new Label(value[1]);
            val.setWrapText(true);
            val.setStyle("-fx-text-fill: " + TEXT_SECONDARY + "; -fx-font-size: 12px;");

            row.getChildren().addAll(key, val);
            card.getChildren().add(row);
        }

        return card;
    }

    private VBox createStatisticsSection(BuyerModel buyer, List<BidModel> bids) {
        VBox section = new VBox(14);

        Label title = new Label("Auction Overview");
        title.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 17px; -fx-font-weight: 700;");

        HBox cards = new HBox(14);
        int participated = bids == null ? 0 : countUniqueAuctions(bids);
        int won = buyer.getTotalPurchases();
        int active = bids == null ? 0 : bids.size();
        int watchlist = buyer.getWatchlistIds() == null ? 0 : buyer.getWatchlistIds().size();

        cards.getChildren().addAll(
                stat("🔨", "Participated", String.valueOf(participated)),
                stat("🏆", "Auctions Won", String.valueOf(won)),
                stat("⚡", "Active Bids", String.valueOf(active)),
                stat("♡", "Watchlist", String.valueOf(watchlist))
        );

        section.getChildren().addAll(title, cards);
        return section;
    }

    private VBox stat(String icon, String title, String value) {
        VBox card = new VBox(8);
        card.setPrefWidth(190);
        card.setPadding(new Insets(18));
        card.setStyle(
                "-fx-background-color: " + CARD_BG + ";" +
                "-fx-border-color: " + BORDER_COLOR + ";" +
                "-fx-border-radius: 14;" +
                "-fx-background-radius: 14;"
        );
        HBox.setHgrow(card, Priority.ALWAYS);

        HBox topRow = new HBox(8);
        topRow.setAlignment(Pos.CENTER_LEFT);

        Label iconLabel = new Label(icon);
        iconLabel.setStyle("-fx-text-fill: " + PURPLE_ACCENT + "; -fx-font-size: 16px;");

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 11px; -fx-font-weight: bold;");

        topRow.getChildren().addAll(iconLabel, titleLabel);

        Label valueLabel = new Label(value);
        valueLabel.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 24px; -fx-font-weight: 800;");

        card.getChildren().addAll(topRow, valueLabel);
        return card;
    }

    private VBox createActivitySection(List<BidModel> bids, List<PaymentModel> payments) {
        VBox section = new VBox(14);

        Label title = new Label("Recent Activity");
        title.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 17px; -fx-font-weight: 700;");

        VBox activity = new VBox(8);
        List<HBox> rows = new ArrayList<>();

        if (payments != null) {
            for (PaymentModel p : payments) {
                if (rows.size() >= 5) break;
                rows.add(activityRow(getPaymentTitle(p), formatDateTime(p.getCreatedAt()), p.getStatus()));
            }
        }

        if (bids != null) {
            for (BidModel b : bids) {
                if (rows.size() >= 5) break;
                rows.add(activityRow("Bid placed on " + safe(b.getAuctionId()), formatDateTime(b.getBidTime()), "₹" + b.getBidAmount()));
            }
        }

        if (rows.isEmpty()) {
            Label empty = new Label("No recent transaction or bidding activity.");
            empty.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 12px;");
            activity.getChildren().add(empty);
        } else {
            activity.getChildren().addAll(rows);
        }

        section.getChildren().addAll(title, activity);
        return section;
    }

    private HBox activityRow(String title, String date, String status) {
        HBox row = new HBox(14);
        row.setPadding(new Insets(12, 16, 12, 16));
        row.setAlignment(Pos.CENTER_LEFT);
        row.setStyle(
                "-fx-background-color: " + CARD_BG + ";" +
                "-fx-border-color: " + BORDER_COLOR + ";" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;"
        );

        Label icon = new Label("•");
        icon.setStyle("-fx-text-fill: " + PURPLE_ACCENT + "; -fx-font-size: 20px;");

        VBox details = new VBox(2);
        Label name = new Label(title);
        name.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 12px; -fx-font-weight: 600;");

        Label time = new Label(date);
        time.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 10px;");

        details.getChildren().addAll(name, time);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label state = new Label(safe(status));
        state.setStyle(
                "-fx-background-color: " + BADGE_GREEN_BG + ";" +
                "-fx-text-fill: " + ACCENT_GREEN + ";" +
                "-fx-padding: 3 8;" +
                "-fx-background-radius: 6;" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;"
        );

        row.getChildren().addAll(icon, details, spacer, state);
        return row;
    }

    private int countUniqueAuctions(List<BidModel> bids) {
        Set<String> auctions = new HashSet<>();
        for (BidModel bid : bids) {
            if (bid != null && bid.getAuctionId() != null) {
                auctions.add(bid.getAuctionId());
            }
        }
        return auctions.size();
    }

    private String getPaymentTitle(PaymentModel payment) {
        if (payment == null || payment.getPaymentType() == null) return "Payment";
        if ("WALLET_RECHARGE".equalsIgnoreCase(payment.getPaymentType())) return "Wallet Recharge";
        if ("AUCTION_PAYMENT".equalsIgnoreCase(payment.getPaymentType())) return "Auction Settlement";
        return "Payment";
    }

    private String getLocation(BuyerModel buyer) {
        String city = safe(buyer.getCity()).trim();
        String state = safe(buyer.getState()).trim();

        if (!city.isBlank() && !state.isBlank()) return city + ", " + state;
        return !city.isBlank() ? city : state;
    }

    private String getInitial(String name) {
        if (name == null || name.isBlank()) return "?";
        return name.trim().substring(0, 1).toUpperCase();
    }

    private String formatDate(String value) {
        if (value == null || value.isBlank()) return "N/A";
        try {
            LocalDateTime date = LocalDateTime.parse(value.replace(" ", "T"));
            return date.format(DateTimeFormatter.ofPattern("MMMM yyyy"));
        } catch (Exception e) {
            return value;
        }
    }

    private String formatDateTime(String value) {
        if (value == null || value.isBlank()) return "";
        try {
            LocalDateTime date = LocalDateTime.parse(value.replace(" ", "T"));
            return date.format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"));
        } catch (Exception e) {
            return value;
        }
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}