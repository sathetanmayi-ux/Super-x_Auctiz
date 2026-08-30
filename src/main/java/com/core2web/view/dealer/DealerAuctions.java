package com.core2web.view.dealer;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.controller.ImageUploadController;
import com.core2web.model.AuctionModel;

import javafx.animation.ScaleTransition;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.StageStyle;
import javafx.stage.Window;
import javafx.util.Duration;

public class DealerAuctions {

    // Modern Dark Palette
    private static final String BG_MAIN = "#0B0D17";
    private static final String CARD_BG = "#121624";
    private static final String CARD_BORDER = "#1E2438";
    private static final String FIELD_BG = "#0D101C";
    private static final String FIELD_BORDER = "#252C44";
    private static final String ACCENT_PURPLE = "#6366F1";
    private static final String TEXT_PRIMARY = "#F8FAFC";
    private static final String TEXT_MUTED = "#94A3B8";
    private static final String TEXT_DIM = "#64748B";

    // Complete Dark Theme Stylesheet for Forms, Scrollbars, and Popups
    private static final String FORM_AND_SCROLL_STYLE = 
        "data:text/css," +
        ".scroll-pane {" +
        "    -fx-background-color: transparent;" +
        "    -fx-background: transparent;" +
        "}" +
        ".scroll-pane > .viewport {" +
        "    -fx-background-color: transparent;" +
        "}" +
        ".scroll-bar:vertical, .scroll-bar:horizontal {" +
        "    -fx-background-color: transparent;" +
        "    -fx-background-insets: 0;" +
        "    -fx-padding: 0 4 0 4;" +
        "}" +
        ".scroll-bar:vertical {" +
        "    -fx-pref-width: 10px;" +
        "}" +
        ".scroll-bar:horizontal {" +
        "    -fx-pref-height: 10px;" +
        "}" +
        ".scroll-bar .track {" +
        "    -fx-background-color: transparent;" +
        "    -fx-background-radius: 8;" +
        "}" +
        ".scroll-bar .thumb {" +
        "    -fx-background-color: #262D42;" +
        "    -fx-background-radius: 8;" +
        "    -fx-background-insets: 0;" +
        "}" +
        ".scroll-bar .thumb:hover {" +
        "    -fx-background-color: #6366F1;" +
        "}" +
        ".scroll-bar .increment-button, .scroll-bar .decrement-button {" +
        "    -fx-background-color: transparent;" +
        "    -fx-padding: 0;" +
        "    -fx-shape: ' ';" +
        "}" +
        /* ComboBox and Popup Styling */
        ".combo-box {" +
        "    -fx-background-color: " + FIELD_BG + ";" +
        "    -fx-border-color: " + FIELD_BORDER + ";" +
        "    -fx-border-radius: 10;" +
        "    -fx-background-radius: 10;" +
        "}" +
        ".combo-box:focused {" +
        "    -fx-border-color: #6366F1;" +
        "}" +
        ".combo-box .list-cell {" +
        "    -fx-text-fill: #FFFFFF;" +
        "    -fx-font-size: 13px;" +
        "    -fx-padding: 6 12 6 12;" +
        "}" +
        ".combo-box .arrow {" +
        "    -fx-background-color: #94A3B8;" +
        "}" +
        ".combo-box-popup .list-view {" +
        "    -fx-background-color: #121624;" +
        "    -fx-background-radius: 12;" +
        "    -fx-border-color: #262D42;" +
        "    -fx-border-radius: 12;" +
        "    -fx-padding: 4;" +
        "    -fx-effect: dropshadow(gaussian, rgba(0,0,0,0.6), 14, 0, 0, 6);" +
        "}" +
        ".combo-box-popup .list-cell {" +
        "    -fx-background-color: transparent;" +
        "    -fx-text-fill: #E2E8F0;" +
        "    -fx-padding: 8 12 8 12;" +
        "    -fx-background-radius: 6;" +
        "}" +
        ".combo-box-popup .list-cell:filled:hover {" +
        "    -fx-background-color: #262142;" +
        "    -fx-text-fill: #818CF8;" +
        "}" +
        ".combo-box-popup .list-cell:filled:selected {" +
        "    -fx-background-color: #4F46E5;" +
        "    -fx-text-fill: #FFFFFF;" +
        "}";

    private final String dealerId;
    private final AuctionController auctionController = new AuctionController();
    private final ImageUploadController imageUploadController = new ImageUploadController();
    private final FlowPane cardsContainer = new FlowPane();
    private StackPane rootPane;

    public DealerAuctions(String dealerId) {
        this.dealerId = dealerId;
    }

    public StackPane getAuctionScene() {
        rootPane = new StackPane();
        rootPane.setStyle("-fx-background-color: " + BG_MAIN + ";");

        VBox main = new VBox(28);
        main.setPadding(new Insets(36, 44, 36, 44));

        // Header Titles
        Label title = new Label("Manage Auctions");
        title.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 28px; -fx-font-weight: 800;");

        Label subtitle = new Label("Monitor live bids, schedule new listings, and manage your inventory");
        subtitle.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 13.5px;");

        VBox heading = new VBox(6, title, subtitle);

        // Header Buttons
        Button refresh = createHeaderSecondaryButton("↻  Refresh");
        Button add = createHeaderPrimaryButton("+  Create Auction");

        refresh.setOnAction(e -> loadAuctions());
        add.setOnAction(e -> openAuctionDialog(null, true));

        HBox topActions = new HBox(12, refresh, add);
        topActions.setAlignment(Pos.CENTER_RIGHT);

        HBox top = new HBox(20, heading, topActions);
        top.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(heading, Priority.ALWAYS);

        // Card Grid Container
        cardsContainer.setHgap(28);
        cardsContainer.setVgap(28);
        cardsContainer.setPadding(new Insets(16, 20, 36, 20));
        cardsContainer.setAlignment(Pos.TOP_LEFT);

        ScrollPane cardScroll = new ScrollPane(cardsContainer);
        cardScroll.setFitToWidth(true);
        cardScroll.getStylesheets().add(FORM_AND_SCROLL_STYLE);
        VBox.setVgrow(cardScroll, Priority.ALWAYS);

        main.getChildren().addAll(top, cardScroll);

        ScrollPane outer = new ScrollPane(main);
        outer.setFitToWidth(true);
        outer.setFitToHeight(true);
        outer.getStylesheets().add(FORM_AND_SCROLL_STYLE);

        rootPane.getChildren().add(outer);
        loadAuctions();

        return rootPane;
    }

    private void loadAuctions() {
        cardsContainer.getChildren().clear();
        List<AuctionModel> auctions = auctionController.getByDealerId(dealerId);

        if (auctions == null) {
            auctions = new ArrayList<>();
        }

        if (auctions.isEmpty()) {
            VBox emptyBox = new VBox(14);
            emptyBox.setAlignment(Pos.CENTER);
            emptyBox.setPadding(new Insets(100, 0, 0, 0));

            Label empty = new Label("No auctions found");
            empty.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 19px; -fx-font-weight: bold;");

            Label subEmpty = new Label("Click '+ Create Auction' above to launch your first auction listing.");
            subEmpty.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 13px;");

            emptyBox.getChildren().addAll(empty, subEmpty);
            cardsContainer.getChildren().add(emptyBox);
            return;
        }

        for (AuctionModel auction : auctions) {
            cardsContainer.getChildren().add(createAuctionCard(auction));
        }
    }

    private VBox createAuctionCard(AuctionModel auction) {
        VBox card = new VBox(14);
        card.setPrefWidth(300);
        card.setMaxWidth(300);
        card.setPadding(new Insets(14));

        String baseCardStyle =
            "-fx-background-color: " + CARD_BG + ";" +
            "-fx-background-radius: 16;" +
            "-fx-border-color: " + CARD_BORDER + ";" +
            "-fx-border-radius: 16;" +
            "-fx-border-width: 1.5px;";

        String hoverCardStyle =
            "-fx-background-color: #170F26;" +
            "-fx-background-radius: 16;" +
            "-fx-border-color: #8B5CF6;" +
            "-fx-border-radius: 16;" +
            "-fx-border-width: 1.5px;";

        card.setStyle(baseCardStyle);

        DropShadow normalShadow = new DropShadow(10, Color.web("#000000", 0.40));
        normalShadow.setOffsetY(4);

        DropShadow darkPurpleGlow = new DropShadow(22, Color.web("#8B5CF6", 0.50));
        darkPurpleGlow.setOffsetY(4);

        card.setEffect(normalShadow);

        ScaleTransition scaleTransition = new ScaleTransition(Duration.millis(140), card);

        card.setOnMouseEntered(e -> {
            scaleTransition.stop();
            scaleTransition.setToX(1.02);
            scaleTransition.setToY(1.02);
            scaleTransition.play();

            card.setStyle(hoverCardStyle);
            card.setEffect(darkPurpleGlow);
        });

        card.setOnMouseExited(e -> {
            scaleTransition.stop();
            scaleTransition.setToX(1.0);
            scaleTransition.setToY(1.0);
            scaleTransition.play();

            card.setStyle(baseCardStyle);
            card.setEffect(normalShadow);
        });

        StackPane image = createImagePreview(auction);
        HBox badgeOverlay = new HBox(createStatusBadge(auction.getStatus()));
        badgeOverlay.setPadding(new Insets(8));
        badgeOverlay.setAlignment(Pos.TOP_RIGHT);
        image.getChildren().add(badgeOverlay);

        Label asset = new Label(safe(auction.getAssetName()));
        asset.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 16px; -fx-font-weight: 700;");

        Label category = createCategoryBadge(safe(auction.getCategory()));

        HBox titleRow = new HBox(8, asset, category);
        titleRow.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(asset, Priority.ALWAYS);

        Label auctionId = new Label("ID: #" + safe(auction.getAuctionId()));
        auctionId.setStyle("-fx-text-fill: " + TEXT_DIM + "; -fx-font-size: 11px;");

        VBox priceContainer = new VBox(4);
        priceContainer.setPadding(new Insets(10, 12, 10, 12));
        priceContainer.setStyle(
            "-fx-background-color: #0A0D18;" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: #192033;" +
            "-fx-border-radius: 10;"
        );

        HBox currentBidRow = new HBox();
        Label currentBidLbl = new Label("Current Bid");
        currentBidLbl.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 11px;");

        Label bids = new Label(auction.getBidCount() + " bids");
        bids.setStyle("-fx-text-fill: #A78BFA; -fx-font-size: 11px; -fx-font-weight: bold;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        currentBidRow.getChildren().addAll(currentBidLbl, spacer, bids);

        Label currentVal = new Label("₹" + safe(auction.getCurrentBid()));
        currentVal.setStyle("-fx-text-fill: #38BDF8; -fx-font-size: 18px; -fx-font-weight: 800;");

        Label startingVal = new Label("Starting at ₹" + safe(auction.getStartingPrice()));
        startingVal.setStyle("-fx-text-fill: " + TEXT_DIM + "; -fx-font-size: 11px;");

        priceContainer.getChildren().addAll(currentBidRow, currentVal, startingVal);

        Label schedule = new Label("🕒 " + safe(auction.getStartTime()) + " → " + safe(auction.getEndTime()));
        schedule.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 10.5px;");

        Button update = createCardActionButton("Edit", "#1E2438", "#CBD5E1");
        Button toggle = createCardActionButton("Toggle", "#1E2438", "#CBD5E1");
        Button delete = createCardActionButton("Delete", "#361822", "#F87171");

        HBox.setHgrow(update, Priority.ALWAYS);
        HBox.setHgrow(toggle, Priority.ALWAYS);
        HBox.setHgrow(delete, Priority.ALWAYS);
        update.setMaxWidth(Double.MAX_VALUE);
        toggle.setMaxWidth(Double.MAX_VALUE);
        delete.setMaxWidth(Double.MAX_VALUE);

        update.setOnAction(e -> openAuctionDialog(auction, false));
        delete.setOnAction(e -> deleteAuction(auction));
        toggle.setOnAction(e -> toggleAuction(auction));

        HBox actions = new HBox(8, update, toggle, delete);
        actions.setAlignment(Pos.CENTER);
        actions.setPadding(new Insets(2, 0, 0, 0));

        card.getChildren().addAll(
            image,
            titleRow,
            auctionId,
            priceContainer,
            schedule,
            actions
        );

        return card;
    }

    private StackPane createImagePreview(AuctionModel auction) {
        StackPane container = new StackPane();
        container.setPrefHeight(160);
        container.setMaxHeight(160);
        container.setPrefWidth(272);
        container.setStyle("-fx-background-color: " + FIELD_BG + "; -fx-background-radius: 10;");

        Rectangle clip = new Rectangle(272, 160);
        clip.setArcWidth(16);
        clip.setArcHeight(16);
        container.setClip(clip);

        List<String> images = auction.getImageUrls();
        if (images != null && !images.isEmpty()) {
            String imageUrl = images.get(0);
            if (imageUrl != null && !imageUrl.isBlank()) {
                try {
                    Image image = new Image(imageUrl, 272, 160, true, true, true);
                    ImageView view = new ImageView(image);
                    view.setFitWidth(272);
                    view.setFitHeight(160);
                    view.setPreserveRatio(true);
                    container.getChildren().add(view);
                    return container;
                } catch (Exception ignored) {}
            }
        }

        Label noImage = new Label("📷 No Image Preview");
        noImage.setStyle("-fx-text-fill: " + TEXT_DIM + "; -fx-font-size: 12px;");
        container.getChildren().add(noImage);
        return container;
    }

    private Label createStatusBadge(String status) {
        String safeStatus = (status == null || status.isBlank()) ? "Pending" : status;
        Label badge = new Label(safeStatus.toUpperCase());
        badge.setPadding(new Insets(4, 10, 4, 10));

        String bg = "#1E293B";
        String fg = "#CBD5E1";

        if ("Live".equalsIgnoreCase(safeStatus)) {
            bg = "#064E3B";
            fg = "#34D399";
        } else if ("Paused".equalsIgnoreCase(safeStatus)) {
            bg = "#451A03";
            fg = "#FBBF24";
        } else if ("Scheduled".equalsIgnoreCase(safeStatus)) {
            bg = "#312E81";
            fg = "#A5B4FC";
        }

        badge.setStyle(
            "-fx-background-color: " + bg + ";" +
            "-fx-text-fill: " + fg + ";" +
            "-fx-font-size: 9.5px;" +
            "-fx-font-weight: 800;" +
            "-fx-background-radius: 20;"
        );
        return badge;
    }

    private Label createCategoryBadge(String cat) {
        Label badge = new Label(cat.isBlank() ? "General" : cat);
        badge.setPadding(new Insets(3, 8, 3, 8));
        badge.setStyle(
            "-fx-background-color: #1A2033;" +
            "-fx-text-fill: #94A3B8;" +
            "-fx-font-size: 10.5px;" +
            "-fx-font-weight: 600;" +
            "-fx-background-radius: 6;"
        );
        return badge;
    }

    private Button createHeaderPrimaryButton(String text) {
        Button btn = new Button(text);
        btn.setPrefHeight(38);
        btn.setPadding(new Insets(0, 20, 0, 20));

        String base = 
            "-fx-background-color: " + ACCENT_PURPLE + ";" +
            "-fx-text-fill: #FFFFFF;" +
            "-fx-background-radius: 10;" +
            "-fx-font-size: 13px;" +
            "-fx-font-weight: 700;" +
            "-fx-cursor: hand;";

        String hover = 
            "-fx-background-color: #4F46E5;" +
            "-fx-text-fill: #FFFFFF;" +
            "-fx-background-radius: 10;" +
            "-fx-font-size: 13px;" +
            "-fx-font-weight: 700;" +
            "-fx-cursor: hand;";

        btn.setStyle(base);
        btn.setOnMouseEntered(e -> btn.setStyle(hover));
        btn.setOnMouseExited(e -> btn.setStyle(base));
        return btn;
    }

    private Button createHeaderSecondaryButton(String text) {
        Button btn = new Button(text);
        btn.setPrefHeight(38);
        btn.setPadding(new Insets(0, 16, 0, 16));

        String base = 
            "-fx-background-color: #151A29;" +
            "-fx-text-fill: #E2E8F0;" +
            "-fx-border-color: #27314C;" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;" +
            "-fx-font-size: 12.5px;" +
            "-fx-font-weight: 600;" +
            "-fx-cursor: hand;";

        String hover = 
            "-fx-background-color: #1D243A;" +
            "-fx-text-fill: #FFFFFF;" +
            "-fx-border-color: #38466B;" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;" +
            "-fx-font-size: 12.5px;" +
            "-fx-font-weight: 600;" +
            "-fx-cursor: hand;";

        btn.setStyle(base);
        btn.setOnMouseEntered(e -> btn.setStyle(hover));
        btn.setOnMouseExited(e -> btn.setStyle(base));
        return btn;
    }

    private Button createCardActionButton(String text, String bg, String textFill) {
        Button btn = new Button(text);
        btn.setPrefHeight(34);

        String base = 
            "-fx-background-color: " + bg + ";" +
            "-fx-text-fill: " + textFill + ";" +
            "-fx-background-radius: 8;" +
            "-fx-font-size: 11.5px;" +
            "-fx-font-weight: 700;" +
            "-fx-cursor: hand;";

        String hover = 
            "-fx-background-color: derive(" + bg + ", 25%);" +
            "-fx-text-fill: " + textFill + ";" +
            "-fx-background-radius: 8;" +
            "-fx-font-size: 11.5px;" +
            "-fx-font-weight: 700;" +
            "-fx-cursor: hand;";

        btn.setStyle(base);
        btn.setOnMouseEntered(e -> btn.setStyle(hover));
        btn.setOnMouseExited(e -> btn.setStyle(base));
        return btn;
    }

    private void openAuctionDialog(AuctionModel existing, boolean addMode) {
        VBox form = createAuctionForm(existing);

        Button save = createHeaderPrimaryButton(addMode ? "Create Auction" : "Save Changes");
        Button cancel = createHeaderSecondaryButton("Cancel");

        HBox buttons = new HBox(12, cancel, save);
        buttons.setAlignment(Pos.CENTER_RIGHT);
        buttons.setPadding(new Insets(20, 0, 0, 0));

        form.getChildren().add(buttons);

        Stage stage = new Stage();
        stage.initModality(Modality.APPLICATION_MODAL);
        centerStageOnParent(stage);

        stage.setTitle(addMode ? "Create Auction" : "Update Auction");

        ScrollPane scroll = new ScrollPane(form);
        scroll.setFitToWidth(true);
        scroll.getStylesheets().add(FORM_AND_SCROLL_STYLE);
        scroll.setStyle("-fx-background-color: " + BG_MAIN + "; -fx-background: " + BG_MAIN + ";");

        Scene scene = new Scene(scroll, 520, 740);
        scene.getStylesheets().add(FORM_AND_SCROLL_STYLE);
        stage.setScene(scene);

        cancel.setOnAction(e -> stage.close());

        save.setOnAction(e -> {
            TextField asset = (TextField) form.getProperties().get("asset");
            ComboBox<String> category = (ComboBox<String>) form.getProperties().get("category");
            TextArea description = (TextArea) form.getProperties().get("description");
            TextField price = (TextField) form.getProperties().get("price");
            TextField city = (TextField) form.getProperties().get("city");
            TextField state = (TextField) form.getProperties().get("state");
            TextField start = (TextField) form.getProperties().get("start");
            TextField end = (TextField) form.getProperties().get("end");
            ComboBox<String> type = (ComboBox<String>) form.getProperties().get("type");
            List<File> images = (List<File>) form.getProperties().get("images");

            if (asset.getText().trim().isBlank() || category.getValue() == null
                    || price.getText().trim().isBlank() || start.getText().trim().isBlank()
                    || end.getText().trim().isBlank()) {
                showModernAlert("Missing Fields", "Please fill all required (*) fields.", "warning");
                return;
            }

            List<String> imageUrls = new ArrayList<>();
            if (images != null && !images.isEmpty()) {
                imageUrls = uploadImagesToCloudinary(images);
                if (imageUrls == null) return;
            }

            if (addMode) {
                boolean success = auctionController.addAuction(
                        dealerId, type.getValue(), asset.getText().trim(),
                        category.getValue(), description.getText().trim(),
                        price.getText().trim(), start.getText().trim(),
                        end.getText().trim(), city.getText().trim(),
                        state.getText().trim(), imageUrls, "Pending"
                );

                if (success) {
                    stage.close();
                    loadAuctions();
                    showModernAlert("Success", "Auction created successfully.", "success");
                } else {
                    showModernAlert("Error", "Unable to create auction.", "error");
                }
            } else {
                existing.setAssetName(asset.getText().trim());
                existing.setCategory(category.getValue());
                existing.setDescription(description.getText().trim());
                existing.setStartingPrice(price.getText().trim());
                existing.setStartTime(start.getText().trim());
                existing.setEndTime(end.getText().trim());
                existing.setAuctionType(type.getValue());
                existing.setCity(city.getText().trim());
                existing.setState(state.getText().trim());

                if (!imageUrls.isEmpty()) {
                    List<String> updatedImages = new ArrayList<>();
                    if (existing.getImageUrls() != null) {
                        updatedImages.addAll(existing.getImageUrls());
                    }
                    updatedImages.addAll(imageUrls);
                    existing.setImageUrls(updatedImages);
                }

                boolean success = auctionController.updateAuction(existing);
                if (success) {
                    stage.close();
                    loadAuctions();
                    showModernAlert("Success", "Auction updated successfully.", "success");
                } else {
                    showModernAlert("Error", "Unable to update auction.", "error");
                }
            }
        });

        stage.show();
    }

    private VBox createAuctionForm(AuctionModel auction) {
        TextField asset = createField(auction == null ? "" : auction.getAssetName());
        
        ComboBox<String> category = new ComboBox<>();
        category.getItems().addAll("Electronics", "Vehicle", "Watches", "Jewellery");
        if (auction != null) category.setValue(auction.getCategory());
        category.setPromptText("Select a category");
        styleCombo(category);

        TextArea description = new TextArea(auction == null ? "" : safe(auction.getDescription()));
        description.setPrefHeight(90);
        description.setWrapText(true);
        description.setPromptText("Enter asset details and specifications...");
        description.setStyle(
            "-fx-control-inner-background: " + FIELD_BG + ";" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";" +
            "-fx-prompt-text-fill: #475569;" +
            "-fx-border-color: " + FIELD_BORDER + ";" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;" +
            "-fx-font-size: 13px;"
        );

        TextField price = createField(auction == null ? "" : auction.getStartingPrice());
        price.setPromptText("e.g. 50000");

        TextField city = createField(auction == null ? "" : auction.getCity());
        city.setPromptText("e.g. Mumbai");

        TextField state = createField(auction == null ? "" : auction.getState());
        state.setPromptText("e.g. Maharashtra");

        TextField start = createField(auction == null ? "" : auction.getStartTime());
        start.setPromptText("e.g. 10:00 AM");

        TextField end = createField(auction == null ? "" : auction.getEndTime());
        end.setPromptText("e.g. 05:00 PM");

        ComboBox<String> type = new ComboBox<>();
        type.getItems().addAll("Open Auction", "Timed Auction");
        type.setValue(auction != null ? auction.getAuctionType() : "Timed Auction");
        styleCombo(type);

        VBox form = new VBox(16);
        form.setPadding(new Insets(28));
        form.setStyle("-fx-background-color: " + BG_MAIN + ";");

        form.getChildren().addAll(
            createFieldWithLabel("Asset Name *", asset),
            createComboWithLabel("Category *", category),
            createTextAreaWithLabel("Description", description),
            createFieldWithLabel("Starting Price (₹) *", price),
            createComboWithLabel("Auction Type", type),
            createFieldWithLabel("Start Time *", start),
            createFieldWithLabel("End Time *", end),
            createImageSelector(form, auction),
            createFieldWithLabel("City", city),
            createFieldWithLabel("State", state)
        );

        form.getProperties().put("asset", asset);
        form.getProperties().put("category", category);
        form.getProperties().put("description", description);
        form.getProperties().put("price", price);
        form.getProperties().put("type", type);
        form.getProperties().put("start", start);
        form.getProperties().put("end", end);
        form.getProperties().put("city", city);
        form.getProperties().put("state", state);
        form.getProperties().put("images", new ArrayList<File>());

        return form;
    }

    private VBox createImageSelector(VBox form, AuctionModel auction) {
        Label label = new Label("Product Media");
        label.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-weight: 700; -fx-font-size: 12.5px;");

        Button upload = createHeaderSecondaryButton("📁 Choose Images...");
        upload.setPrefHeight(36);

        Label selected = new Label("No new files selected");
        selected.setStyle("-fx-text-fill: " + TEXT_DIM + "; -fx-font-size: 11.5px;");

        if (auction != null && auction.getImageUrls() != null && !auction.getImageUrls().isEmpty()) {
            selected.setText(auction.getImageUrls().size() + " existing image(s)");
            selected.setStyle("-fx-text-fill: #34D399; -fx-font-size: 11.5px;");
        }

        upload.setOnAction(e -> {
            FileChooser chooser = new FileChooser();
            chooser.setTitle("Select Auction Images");
            chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.webp")
            );
            List<File> files = chooser.showOpenMultipleDialog(upload.getScene().getWindow());
            if (files != null && !files.isEmpty()) {
                form.getProperties().put("images", files);
                selected.setText(files.size() + " new file(s) selected");
                selected.setStyle("-fx-text-fill: #818CF8; -fx-font-size: 11.5px;");
            }
        });

        HBox selectorRow = new HBox(12, upload, selected);
        selectorRow.setAlignment(Pos.CENTER_LEFT);

        return new VBox(6, label, selectorRow);
    }

    private List<String> uploadImagesToCloudinary(List<File> files) {
        List<String> urls = new ArrayList<>();
        for (File file : files) {
            String url = imageUploadController.imageUpload(file);
            if (url == null || url.isBlank()) {
                showModernAlert("Error", "Unable to upload image: " + file.getName(), "error");
                return null;
            }
            urls.add(url);
        }
        return urls;
    }

    // Modal Confirmation Dialog for Auction Deletion (Centered)
    private void deleteAuction(AuctionModel auction) {
        Stage dialogStage = new Stage();
        dialogStage.initModality(Modality.APPLICATION_MODAL);
        dialogStage.initStyle(StageStyle.TRANSPARENT);
        centerStageOnParent(dialogStage);

        VBox dialogCard = new VBox(18);
        dialogCard.setAlignment(Pos.CENTER);
        dialogCard.setPadding(new Insets(32, 28, 32, 28));
        dialogCard.setPrefWidth(360);
        dialogCard.setStyle(
            "-fx-background-color: #0E1322;" +
            "-fx-background-radius: 20;" +
            "-fx-border-color: #1E273E;" +
            "-fx-border-radius: 20;" +
            "-fx-border-width: 1.5px;"
        );

        DropShadow shadow = new DropShadow(35, Color.web("#000000", 0.70));
        dialogCard.setEffect(shadow);

        // Red Outlined Trash Icon Badge
        StackPane iconStack = new StackPane();
        Circle circleBg = new Circle(32, Color.web("#1A121F"));
        circleBg.setStroke(Color.web("#E11D48"));
        circleBg.setStrokeWidth(2.5);

        Label iconLbl = new Label("🗑");
        iconLbl.setStyle("-fx-font-size: 24px; -fx-text-fill: #E11D48;");
        iconStack.getChildren().addAll(circleBg, iconLbl);

        // Title & Subtext
        Label titleLbl = new Label("Delete " + safe(auction.getAssetName()) + "?");
        titleLbl.setStyle("-fx-text-fill: #FFFFFF; -fx-font-size: 19px; -fx-font-weight: 800;");

        Label descLbl = new Label("This auction and its bid history will be permanently\ndeleted.");
        descLbl.setWrapText(true);
        descLbl.setAlignment(Pos.CENTER);
        descLbl.setStyle("-fx-text-fill: #94A3B8; -fx-font-size: 13px; -fx-text-alignment: center; -fx-line-spacing: 2px;");

        // Cancel Button
        Button cancelBtn = new Button("Cancel");
        cancelBtn.setPrefHeight(42);
        cancelBtn.setPrefWidth(130);
        String cancelBase = 
            "-fx-background-color: #161D30;" +
            "-fx-text-fill: #CBD5E1;" +
            "-fx-border-color: #273352;" +
            "-fx-border-radius: 12;" +
            "-fx-background-radius: 12;" +
            "-fx-font-size: 13px;" +
            "-fx-font-weight: 700;" +
            "-fx-cursor: hand;";
        String cancelHover = 
            "-fx-background-color: #1F2842;" +
            "-fx-text-fill: #FFFFFF;" +
            "-fx-border-color: #38466E;" +
            "-fx-border-radius: 12;" +
            "-fx-background-radius: 12;" +
            "-fx-font-size: 13px;" +
            "-fx-font-weight: 700;" +
            "-fx-cursor: hand;";
        cancelBtn.setStyle(cancelBase);
        cancelBtn.setOnMouseEntered(e -> cancelBtn.setStyle(cancelHover));
        cancelBtn.setOnMouseExited(e -> cancelBtn.setStyle(cancelBase));
        cancelBtn.setOnAction(e -> dialogStage.close());

        // Solid Red Delete Button
        Button deleteBtn = new Button("Delete");
        deleteBtn.setPrefHeight(42);
        deleteBtn.setPrefWidth(130);
        String deleteBase = 
            "-fx-background-color: #E11D48;" +
            "-fx-text-fill: #FFFFFF;" +
            "-fx-background-radius: 12;" +
            "-fx-font-size: 13px;" +
            "-fx-font-weight: 700;" +
            "-fx-cursor: hand;";
        String deleteHover = 
            "-fx-background-color: #BE123C;" +
            "-fx-text-fill: #FFFFFF;" +
            "-fx-background-radius: 12;" +
            "-fx-font-size: 13px;" +
            "-fx-font-weight: 700;" +
            "-fx-cursor: hand;";
        deleteBtn.setStyle(deleteBase);
        deleteBtn.setOnMouseEntered(e -> deleteBtn.setStyle(deleteHover));
        deleteBtn.setOnMouseExited(e -> deleteBtn.setStyle(deleteBase));

        // Asynchronous Deletion to prevent UI freezing
        deleteBtn.setOnAction(e -> {
            dialogStage.close();

            Task<Boolean> deleteTask = new Task<>() {
                @Override
                protected Boolean call() {
                    return auctionController.deleteAuction(auction.getAuctionId());
                }
            };

            deleteTask.setOnSucceeded(event -> {
                boolean success = deleteTask.getValue();
                if (success) {
                    loadAuctions();
                    Platform.runLater(() -> showModernAlert("Success", "Auction deleted successfully.", "success"));
                } else {
                    Platform.runLater(() -> showModernAlert("Error", "Unable to delete auction.", "error"));
                }
            });

            deleteTask.setOnFailed(event -> {
                Platform.runLater(() -> showModernAlert("Error", "An unexpected error occurred while deleting.", "error"));
            });

            Thread thread = new Thread(deleteTask);
            thread.setDaemon(true);
            thread.start();
        });

        HBox btnBox = new HBox(14, cancelBtn, deleteBtn);
        btnBox.setAlignment(Pos.CENTER);
        btnBox.setPadding(new Insets(10, 0, 0, 0));

        dialogCard.getChildren().addAll(iconStack, titleLbl, descLbl, btnBox);

        Scene scene = new Scene(dialogCard);
        scene.setFill(Color.TRANSPARENT);
        dialogStage.setScene(scene);
        dialogStage.showAndWait();
    }

    private void toggleAuction(AuctionModel auction) {
        String current = safe(auction.getStatus());
        String newStatus = "Live".equalsIgnoreCase(current) ? "Paused" : "Live";

        boolean success = auctionController.updateStatus(auction.getAuctionId(), newStatus);
        if (success) {
            loadAuctions();
            showModernAlert("Status Updated", "Auction status set to " + newStatus + ".", "success");
        } else {
            showModernAlert("Error", "Unable to change auction status.", "error");
        }
    }

    // Modern Success/Alert Modal Window (Centered)
    private void showModernAlert(String title, String message, String type) {
        Stage dialogStage = new Stage();
        dialogStage.initModality(Modality.APPLICATION_MODAL);
        dialogStage.initStyle(StageStyle.TRANSPARENT);
        centerStageOnParent(dialogStage);

        VBox dialogCard = new VBox(16);
        dialogCard.setAlignment(Pos.CENTER);
        dialogCard.setPadding(new Insets(28, 24, 28, 24));
        dialogCard.setPrefWidth(330);
        dialogCard.setStyle(
            "-fx-background-color: #121524;" +
            "-fx-background-radius: 18;" +
            "-fx-border-color: #262D42;" +
            "-fx-border-radius: 18;" +
            "-fx-border-width: 1.5px;"
        );

        DropShadow shadow = new DropShadow(30, Color.web("#000000", 0.65));
        dialogCard.setEffect(shadow);

        StackPane iconStack = new StackPane();
        String circleColor = "#102820";
        String strokeColor = "#10B981";
        String symbol = "✓";

        if ("error".equalsIgnoreCase(type)) {
            circleColor = "#2A1218";
            strokeColor = "#EF4444";
            symbol = "✕";
        } else if ("warning".equalsIgnoreCase(type)) {
            circleColor = "#2A2412";
            strokeColor = "#F59E0B";
            symbol = "!";
        }

        Circle circleBg = new Circle(28, Color.web(circleColor));
        circleBg.setStroke(Color.web(strokeColor));
        circleBg.setStrokeWidth(2);

        Label iconLbl = new Label(symbol);
        iconLbl.setStyle("-fx-font-size: 20px; -fx-font-weight: 800; -fx-text-fill: " + strokeColor + ";");
        iconStack.getChildren().addAll(circleBg, iconLbl);

        Label titleLbl = new Label(title);
        titleLbl.setStyle("-fx-text-fill: #FFFFFF; -fx-font-size: 18px; -fx-font-weight: 800;");

        Label descLbl = new Label(message);
        descLbl.setWrapText(true);
        descLbl.setAlignment(Pos.CENTER);
        descLbl.setStyle("-fx-text-fill: #94A3B8; -fx-font-size: 12.5px; -fx-text-alignment: center;");

        Button continueBtn = new Button("Continue");
        continueBtn.setPrefHeight(38);
        continueBtn.setPrefWidth(160);
        continueBtn.setStyle(
            "-fx-background-color: #7C3AED;" +
            "-fx-text-fill: #FFFFFF;" +
            "-fx-background-radius: 10;" +
            "-fx-font-size: 13px;" +
            "-fx-font-weight: 700;" +
            "-fx-cursor: hand;"
        );
        continueBtn.setOnMouseEntered(e -> continueBtn.setStyle("-fx-background-color: #6D28D9; -fx-text-fill: #FFFFFF; -fx-background-radius: 10; -fx-font-size: 13px; -fx-font-weight: 700; -fx-cursor: hand;"));
        continueBtn.setOnMouseExited(e -> continueBtn.setStyle("-fx-background-color: #7C3AED; -fx-text-fill: #FFFFFF; -fx-background-radius: 10; -fx-font-size: 13px; -fx-font-weight: 700; -fx-cursor: hand;"));

        continueBtn.setOnAction(e -> dialogStage.close());

        dialogCard.getChildren().addAll(iconStack, titleLbl, descLbl, continueBtn);

        Scene scene = new Scene(dialogCard);
        scene.setFill(Color.TRANSPARENT);
        dialogStage.setScene(scene);
        dialogStage.showAndWait();
    }

    // Window Centering Helper
    private void centerStageOnParent(Stage stage) {
        if (rootPane != null && rootPane.getScene() != null && rootPane.getScene().getWindow() != null) {
            Window parentWindow = rootPane.getScene().getWindow();
            stage.initOwner(parentWindow);
            stage.setOnShown(e -> {
                stage.setX(parentWindow.getX() + (parentWindow.getWidth() - stage.getWidth()) / 2);
                stage.setY(parentWindow.getY() + (parentWindow.getHeight() - stage.getHeight()) / 2);
            });
        } else {
            stage.centerOnScreen();
        }
    }

    private VBox createFieldWithLabel(String text, TextField field) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 12px; -fx-font-weight: 700;");
        return new VBox(6, label, field);
    }

    private VBox createComboWithLabel(String text, ComboBox<String> combo) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 12px; -fx-font-weight: 700;");
        return new VBox(6, label, combo);
    }

    private VBox createTextAreaWithLabel(String text, TextArea area) {
        Label label = new Label(text);
        label.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 12px; -fx-font-weight: 700;");
        return new VBox(6, label, area);
    }

    private TextField createField(String value) {
        TextField field = new TextField(safe(value));
        field.setPrefHeight(40);
        field.setStyle(
            "-fx-background-color: " + FIELD_BG + ";" +
            "-fx-text-fill: " + TEXT_PRIMARY + ";" +
            "-fx-prompt-text-fill: #475569;" +
            "-fx-border-color: " + FIELD_BORDER + ";" +
            "-fx-border-radius: 10;" +
            "-fx-background-radius: 10;" +
            "-fx-font-size: 13px;"
        );
        field.focusedProperty().addListener((obs, oldVal, newVal) -> {
            if (newVal) {
                field.setStyle(
                    "-fx-background-color: " + FIELD_BG + ";" +
                    "-fx-text-fill: " + TEXT_PRIMARY + ";" +
                    "-fx-prompt-text-fill: #475569;" +
                    "-fx-border-color: #6366F1;" +
                    "-fx-border-radius: 10;" +
                    "-fx-background-radius: 10;" +
                    "-fx-font-size: 13px;"
                );
            } else {
                field.setStyle(
                    "-fx-background-color: " + FIELD_BG + ";" +
                    "-fx-text-fill: " + TEXT_PRIMARY + ";" +
                    "-fx-prompt-text-fill: #475569;" +
                    "-fx-border-color: " + FIELD_BORDER + ";" +
                    "-fx-border-radius: 10;" +
                    "-fx-background-radius: 10;" +
                    "-fx-font-size: 13px;"
                );
            }
        });
        return field;
    }

    private void styleCombo(ComboBox<String> combo) {
        combo.setPrefHeight(40);
        combo.setMaxWidth(Double.MAX_VALUE);
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}