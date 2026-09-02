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

    // =====================================================
    // COLORS
    // =====================================================

    private static final String BG_MAIN = "#18051F";
    private static final String CARD_BG = "#1A0B2E";
    private static final String CARD_BORDER = "#1E2438";

    private static final String FIELD_BG = "#0D101C";
    private static final String FIELD_BORDER = "#252C44";

    private static final String ACCENT_PURPLE = "#6366F1";

    private static final String TEXT_PRIMARY = "#F8FAFC";
    private static final String TEXT_MUTED = "#94A3B8";
    private static final String TEXT_DIM = "#64748B";

    // =====================================================
    // SCROLL CSS
    // =====================================================

    private static final String SCROLL_STYLE =
            "data:text/css," +

            ".scroll-pane {" +
            " -fx-background-color: transparent;" +
            " -fx-background: transparent;" +
            "}" +

            ".scroll-pane > .viewport {" +
            " -fx-background-color: transparent;" +
            "}" +

            ".scroll-bar:vertical, .scroll-bar:horizontal {" +
            " -fx-background-color: transparent;" +
            " -fx-padding: 0 4 0 4;" +
            "}" +

            ".scroll-bar:vertical {" +
            " -fx-pref-width: 10px;" +
            "}" +

            ".scroll-bar .track {" +
            " -fx-background-color: transparent;" +
            "}" +

            ".scroll-bar .thumb {" +
            " -fx-background-color: #262D42;" +
            " -fx-background-radius: 8;" +
            "}" +

            ".scroll-bar .thumb:hover {" +
            " -fx-background-color: #6366F1;" +
            "}" +

            ".scroll-bar .increment-button, " +
            ".scroll-bar .decrement-button {" +
            " -fx-background-color: transparent;" +
            " -fx-padding: 0;" +
            "}";

    // =====================================================
    // CONTROLLERS
    // =====================================================

    private final String dealerId;

    private final AuctionController auctionController =
            new AuctionController();

    private final ImageUploadController imageUploadController =
            new ImageUploadController();

    private final FlowPane cardsContainer =
            new FlowPane();

    private StackPane rootPane;

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public DealerAuctions(
            String dealerId) {

        this.dealerId =
                dealerId;
    }

    // =====================================================
    // MAIN SCENE
    // =====================================================

    public StackPane getAuctionScene() {

        rootPane =
                new StackPane();

        rootPane.setStyle(
                "-fx-background-color: " +
                BG_MAIN +
                ";"
        );

        VBox main =
                new VBox(
                        28
                );

        main.setPadding(
                new Insets(
                        36,
                        44,
                        36,
                        44
                )
        );

        // =================================================
        // HEADER
        // =================================================

        Label title =
                new Label(
                        "Manage Auctions"
                );

        title.setStyle(
                "-fx-text-fill: " +
                TEXT_PRIMARY +
                ";" +
                "-fx-font-size: 28px;" +
                "-fx-font-weight: 800;"
        );

        Label subtitle =
                new Label(
                        "Create, schedule, and manage your asset auctions"
                );

        subtitle.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 13.5px;"
        );

        VBox heading =
                new VBox(
                        6,
                        title,
                        subtitle
                );

        Button refresh =
                createSecondaryButton(
                        "↻  Refresh"
                );

        Button create =
                createPrimaryButton(
                        "+  Create Auction"
                );

        refresh.setOnAction(
                e -> loadAuctions()
        );

        create.setOnAction(
                e -> openAuctionDialog(
                        null,
                        true
                )
        );

        HBox actions =
                new HBox(
                        12,
                        refresh,
                        create
                );

        actions.setAlignment(
                Pos.CENTER_RIGHT
        );

        HBox top =
                new HBox(
                        20,
                        heading,
                        actions
                );

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        HBox.setHgrow(
                heading,
                Priority.ALWAYS
        );

        // =================================================
        // CARDS
        // =================================================

        cardsContainer.setHgap(
                28
        );

        cardsContainer.setVgap(
                28
        );

        cardsContainer.setPadding(
                new Insets(
                        16,
                        20,
                        36,
                        20
                )
        );

        cardsContainer.setAlignment(
                Pos.TOP_LEFT
        );

        ScrollPane cardScroll =
                new ScrollPane(
                        cardsContainer
                );

        cardScroll.setFitToWidth(
                true
        );

        cardScroll.getStylesheets()
                .add(
                        SCROLL_STYLE
                );

        VBox.setVgrow(
                cardScroll,
                Priority.ALWAYS
        );

        main.getChildren().addAll(
                top,
                cardScroll
        );

        ScrollPane outer =
                new ScrollPane(
                        main
                );

        outer.setFitToWidth(
                true
        );

        outer.setFitToHeight(
                true
        );

        outer.getStylesheets()
                .add(
                        SCROLL_STYLE
                );

        rootPane.getChildren()
                .add(
                        outer
                );

        loadAuctions();

        return rootPane;
    }

    // =====================================================
    // LOAD AUCTIONS
    // =====================================================

    private void loadAuctions() {

        cardsContainer
                .getChildren()
                .clear();

        List<AuctionModel> auctions =
                auctionController.getByDealerId(
                        dealerId
                );

        if (auctions == null) {

            auctions =
                    new ArrayList<>();
        }

        if (auctions.isEmpty()) {

            createEmptyState();

            return;
        }

        for (AuctionModel auction :
                auctions) {

            if (auction != null) {

                cardsContainer
                        .getChildren()
                        .add(
                                createAuctionCard(
                                        auction
                                )
                        );
            }
        }
    }

    // =====================================================
    // EMPTY STATE
    // =====================================================

    private void createEmptyState() {

        VBox box =
                new VBox(
                        14
                );

        box.setAlignment(
                Pos.CENTER
        );

        box.setPadding(
                new Insets(
                        110,
                        40,
                        100,
                        40
                )
        );

        Label icon =
                new Label(
                        "⚒"
                );

        icon.setStyle(
                "-fx-text-fill: #8B5CF6;" +
                "-fx-font-size: 42px;"
        );

        Label title =
                new Label(
                        "No auctions yet"
                );

        title.setStyle(
                "-fx-text-fill: " +
                TEXT_PRIMARY +
                ";" +
                "-fx-font-size: 19px;" +
                "-fx-font-weight: bold;"
        );

        Label subtitle =
                new Label(
                        "Create your first auction to start accepting bids."
                );

        subtitle.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 13px;"
        );

        Button create =
                createPrimaryButton(
                        "+  Create Auction"
                );

        create.setOnAction(
                e -> openAuctionDialog(
                        null,
                        true
                )
        );

        box.getChildren().addAll(
                icon,
                title,
                subtitle,
                create
        );

        cardsContainer
                .getChildren()
                .add(
                        box
                );
    }

    // =====================================================
    // AUCTION CARD
    // =====================================================

    private VBox createAuctionCard(
            AuctionModel auction) {

        VBox card =
                new VBox(
                        14
                );

        card.setPrefWidth(
                300
        );

        // Different glow for each auction category
        String glowColor =
                getCardGlowColor(
                        auction.getCategory()
                );

        card.setMaxWidth(
                300
        );

        card.setPadding(
                new Insets(
                        14
                )
        );

        String normal =
                "-fx-background-color: " +
                CARD_BG +
                ";" +
                "-fx-background-radius: 16;" +
                "-fx-border-color: " +
                CARD_BORDER +
                ";" +
                "-fx-border-radius: 16;" +
                "-fx-border-width: 1.5px;";

        String hover =
                "-fx-background-color: #170F26;" +
                "-fx-background-radius: 16;" +
                "-fx-border-color: " +
                glowColor +
                ";" +
                "-fx-border-radius: 16;" +
                "-fx-border-width: 1.5px;";

        card.setStyle(
                normal
        );

        DropShadow normalShadow =
                new DropShadow(
                        10,
                        Color.web(
                                "#000000",
                                0.40
                        )
                );

        normalShadow.setOffsetY(
                4
        );

        DropShadow hoverShadow =
                new DropShadow(
                        28,
                        Color.web(
                                glowColor,
                                0.65
                        )
                );

        hoverShadow.setOffsetY(
                4
        );

        card.setEffect(
                normalShadow
        );

        ScaleTransition transition =
                new ScaleTransition(
                        Duration.millis(
                                140
                        ),
                        card
                );

        card.setOnMouseEntered(
                e -> {

                    transition.stop();

                    transition.setToX(
                            1.02
                    );

                    transition.setToY(
                            1.02
                    );

                    transition.play();

                    card.setStyle(
                            hover
                    );

                    card.setEffect(
                            hoverShadow
                    );
                }
        );

        card.setOnMouseExited(
                e -> {

                    transition.stop();

                    transition.setToX(
                            1
                    );

                    transition.setToY(
                            1
                    );

                    transition.play();

                    card.setStyle(
                            normal
                    );

                    card.setEffect(
                            normalShadow
                    );
                }
        );

        // =================================================
        // IMAGE
        // =================================================

        StackPane image =
                createImagePreview(
                        auction
                );

        HBox badge =
                new HBox(
                        createStatusBadge(
                                auction.getStatus()
                        )
                );

        badge.setAlignment(
                Pos.TOP_RIGHT
        );

        badge.setPadding(
                new Insets(
                        8
                )
        );

        image.getChildren()
                .add(
                        badge
                );

        // =================================================
        // TITLE
        // =================================================

        Label asset =
                new Label(
                        safe(
                                auction.getAssetName()
                        )
                );

        asset.setStyle(
                "-fx-text-fill: " +
                TEXT_PRIMARY +
                ";" +
                "-fx-font-size: 16px;" +
                "-fx-font-weight: 700;"
        );

        Label category =
                createCategoryBadge(
                        safe(
                                auction.getCategory()
                        )
                );

        HBox titleRow =
                new HBox(
                        8,
                        asset,
                        category
                );

        titleRow.setAlignment(
                Pos.CENTER_LEFT
        );

        HBox.setHgrow(
                asset,
                Priority.ALWAYS
        );

        // =================================================
        // ID
        // =================================================

        Label id =
                new Label(
                        "ID: #" +
                        safe(
                                auction.getAuctionId()
                        )
                );

        id.setStyle(
                "-fx-text-fill: " +
                TEXT_DIM +
                ";" +
                "-fx-font-size: 11px;"
        );

        // =================================================
        // PRICE BOX
        // =================================================

        VBox priceBox =
                new VBox(
                        4
                );

        priceBox.setPadding(
                new Insets(
                        10,
                        12,
                        10,
                        12
                )
        );

        priceBox.setStyle(
                "-fx-background-color: #0A0D18;" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: #192033;" +
                "-fx-border-radius: 10;"
        );

        HBox currentRow =
                new HBox();

        Label current =
                new Label(
                        "Current Bid"
                );

        current.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 11px;"
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label bidCount =
                new Label(
                        auction.getBidCount() +
                        " bids"
                );

        bidCount.setStyle(
                "-fx-text-fill: #A78BFA;" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;"
        );

        currentRow.getChildren().addAll(
                current,
                spacer,
                bidCount
        );

        Label currentValue =
                new Label(
                        "₹" +
                        safe(
                                auction.getCurrentBid()
                        )
                );

        if (safe(
                auction.getCurrentBid()
        ).isBlank()) {

            currentValue.setText(
                    "₹" +
                    safe(
                            auction.getStartingPrice()
                    )
            );
        }

        currentValue.setStyle(
                "-fx-text-fill: #38BDF8;" +
                "-fx-font-size: 18px;" +
                "-fx-font-weight: 800;"
        );

        Label starting =
                new Label(
                        "Starting at ₹" +
                        safe(
                                auction.getStartingPrice()
                        )
                );

        starting.setStyle(
                "-fx-text-fill: " +
                TEXT_DIM +
                ";" +
                "-fx-font-size: 11px;"
        );

        priceBox.getChildren().addAll(
                currentRow,
                currentValue,
                starting
        );

        // =================================================
        // SCHEDULE
        // =================================================

        Label schedule =
                new Label(
                        "🕒  " +
                        safe(
                                auction.getStartTime()
                        ) +
                        "  →  " +
                        safe(
                                auction.getEndTime()
                        )
                );

        schedule.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 10.5px;"
        );

        // =================================================
        // VERIFICATION
        // =================================================

        Label verification =
                new Label(
                        "Verification: " +
                        safe(
                                auction.getVerificationStatus()
                        )
                );

        verification.setStyle(
                "-fx-text-fill: " +
                getVerificationColor(
                        auction.getVerificationStatus()
                ) +
                ";" +
                "-fx-font-size: 10.5px;" +
                "-fx-font-weight: bold;"
        );

        // =================================================
        // ACTIONS
        // =================================================

        Button edit =
                createCardButton(
                        "Edit",
                        "#1E2438",
                        "#CBD5E1"
                );

        Button status =
                createCardButton(
                        getStatusAction(
                                auction
                        ),
                        "#1E2438",
                        "#CBD5E1"
                );

        Button delete =
                createCardButton(
                        "Delete",
                        "#361822",
                        "#F87171"
                );

        HBox.setHgrow(
                edit,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                status,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                delete,
                Priority.ALWAYS
        );

        edit.setMaxWidth(
                Double.MAX_VALUE
        );

        status.setMaxWidth(
                Double.MAX_VALUE
        );

        delete.setMaxWidth(
                Double.MAX_VALUE
        );

        edit.setOnAction(
                e -> openAuctionDialog(
                        auction,
                        false
                )
        );

        status.setOnAction(
                e -> changeAuctionStatus(
                        auction
                )
        );

        delete.setOnAction(
                e -> deleteAuction(
                        auction
                )
        );

        HBox actions =
                new HBox(
                        8,
                        edit,
                        status,
                        delete
                );

        actions.setAlignment(
                Pos.CENTER
        );

        card.getChildren().addAll(
                image,
                titleRow,
                id,
                priceBox,
                schedule,
                verification,
                actions
        );

        return card;
    }

    // =====================================================
    // IMAGE
    // =====================================================

    private StackPane createImagePreview(
            AuctionModel auction) {

        StackPane container =
                new StackPane();

        container.setPrefHeight(
                160
        );

        container.setMaxHeight(
                160
        );

        container.setPrefWidth(
                272
        );

        container.setStyle(
                "-fx-background-color: " +
                FIELD_BG +
                ";" +
                "-fx-background-radius: 10;"
        );

        Rectangle clip =
                new Rectangle(
                        272,
                        160
                );

        clip.setArcWidth(
                16
        );

        clip.setArcHeight(
                16
        );

        container.setClip(
                clip
        );

        List<String> images =
                auction.getImageUrls();

        if (images != null &&
                !images.isEmpty()) {

            String url =
                    images.get(0);

            if (url != null &&
                    !url.isBlank()) {

                try {

                    Image image =
                            new Image(
                                    url,
                                    272,
                                    160,
                                    true,
                                    true,
                                    true
                            );

                    ImageView view =
                            new ImageView(
                                    image
                            );

                    view.setFitWidth(
                            272
                    );

                    view.setFitHeight(
                            160
                    );

                    view.setPreserveRatio(
                            true
                    );

                    container
                            .getChildren()
                            .add(
                                    view
                            );

                    return container;

                } catch (Exception ignored) {
                }
            }
        }

        Label noImage =
                new Label(
                        "📷  No Image Preview"
                );

        noImage.setStyle(
                "-fx-text-fill: " +
                TEXT_DIM +
                ";" +
                "-fx-font-size: 12px;"
        );

        container
                .getChildren()
                .add(
                        noImage
                );

        return container;
    }

    // =====================================================
    // STATUS BADGE
    // =====================================================

    private Label createStatusBadge(
            String status) {

        String value =
                safe(status);

        if (value.isBlank()) {
            value = "Pending";
        }

        Label badge =
                new Label(
                        value.toUpperCase()
                );

        badge.setPadding(
                new Insets(
                        4,
                        10,
                        4,
                        10
                )
        );

        String bg =
                "#1E293B";

        String fg =
                "#CBD5E1";

        if ("Live".equalsIgnoreCase(value)) {

            bg = "#064E3B";
            fg = "#34D399";

        } else if ("Scheduled".equalsIgnoreCase(value)) {

            bg = "#312E81";
            fg = "#A5B4FC";

        } else if ("Completed".equalsIgnoreCase(value)) {

            bg = "#172554";
            fg = "#60A5FA";

        } else if ("Cancelled".equalsIgnoreCase(value)) {

            bg = "#3F1724";
            fg = "#FB7185";
        }

        badge.setStyle(
                "-fx-background-color: " +
                bg +
                ";" +
                "-fx-text-fill: " +
                fg +
                ";" +
                "-fx-font-size: 9.5px;" +
                "-fx-font-weight: 800;" +
                "-fx-background-radius: 20;"
        );

        return badge;
    }

    // =====================================================
    // CATEGORY
    // =====================================================

    private Label createCategoryBadge(
            String category) {

        Label badge =
                new Label(
                        category.isBlank()
                                ? "General"
                                : category
                );

        badge.setPadding(
                new Insets(
                        3,
                        8,
                        3,
                        8
                )
        );

        badge.setStyle(
                "-fx-background-color: #1A2033;" +
                "-fx-text-fill: #94A3B8;" +
                "-fx-font-size: 10.5px;" +
                "-fx-font-weight: 600;" +
                "-fx-background-radius: 6;"
        );

        return badge;
    }

    // =====================================================
    // CREATE / EDIT AUCTION
    // =====================================================

    private void openAuctionDialog(
            AuctionModel existing,
            boolean addMode) {

        VBox form =
                createAuctionForm(
                        existing
                );

        Button cancel =
                createSecondaryButton(
                        "Cancel"
                );

        Button save =
                createPrimaryButton(
                        addMode
                                ? "Create Auction"
                                : "Save Changes"
                );

        HBox buttons =
                new HBox(
                        12,
                        cancel,
                        save
                );

        buttons.setAlignment(
                Pos.CENTER_RIGHT
        );

        buttons.setPadding(
                new Insets(
                        20,
                        0,
                        0,
                        0
                )
        );

        form.getChildren()
                .add(
                        buttons
                );

        Stage stage =
                new Stage();

        stage.initModality(
                Modality.APPLICATION_MODAL
        );

        centerStageOnParent(
                stage
        );

        stage.setTitle(
                addMode
                        ? "Create Auction"
                        : "Update Auction"
        );

        ScrollPane scroll =
                new ScrollPane(
                        form
                );

        scroll.setFitToWidth(
                true
        );

        scroll.getStylesheets()
                .add(
                        SCROLL_STYLE
                );

        Scene scene =
                new Scene(
                        scroll,
                        520,
                        740
                );

        scene.getStylesheets()
                .add(
                        SCROLL_STYLE
                );

        stage.setScene(
                scene
        );

        cancel.setOnAction(
                e -> stage.close()
        );

        save.setOnAction(
                e -> {

                    TextField asset =
                            (TextField)
                            form.getProperties()
                                    .get("asset");

                    ComboBox<String> category =
                            (ComboBox<String>)
                            form.getProperties()
                                    .get("category");

                    TextArea description =
                            (TextArea)
                            form.getProperties()
                                    .get("description");

                    TextField price =
                            (TextField)
                            form.getProperties()
                                    .get("price");

                    TextField city =
                            (TextField)
                            form.getProperties()
                                    .get("city");

                    TextField state =
                            (TextField)
                            form.getProperties()
                                    .get("state");

                    TextField start =
                            (TextField)
                            form.getProperties()
                                    .get("start");

                    TextField end =
                            (TextField)
                            form.getProperties()
                                    .get("end");

                    ComboBox<String> type =
                            (ComboBox<String>)
                            form.getProperties()
                                    .get("type");

                    List<File> images =
                            (List<File>)
                            form.getProperties()
                                    .get("images");

                    if (asset.getText()
                            .trim()
                            .isBlank() ||

                        category.getValue() == null ||

                        price.getText()
                                .trim()
                                .isBlank() ||

                        start.getText()
                                .trim()
                                .isBlank() ||

                        end.getText()
                                .trim()
                                .isBlank()) {

                        showModernAlert(
                                "Missing Fields",
                                "Please fill all required fields.",
                                "warning"
                        );

                        return;
                    }

                    List<String> imageUrls =
                            new ArrayList<>();

                    if (images != null &&
                            !images.isEmpty()) {

                        imageUrls =
                                uploadImagesToCloudinary(
                                        images
                                );

                        if (imageUrls == null) {
                            return;
                        }
                    }

                    if (addMode) {

                        /*
                         * IMPORTANT:
                         *
                         * Your AuctionController currently
                         * accepts 12 parameters here.
                         *
                         * There is NO extra "Pending"
                         * parameter.
                         */

                        boolean success =
                                auctionController.addAuction(

                                        dealerId,

                                        type.getValue(),

                                        asset.getText()
                                                .trim(),

                                        category.getValue(),

                                        description.getText()
                                                .trim(),

                                        price.getText()
                                                .trim(),

                                        start.getText()
                                                .trim(),

                                        end.getText()
                                                .trim(),

                                        city.getText()
                                                .trim(),

                                        state.getText()
                                                .trim(),

                                        imageUrls
                                );

                        if (success) {

                            stage.close();

                            loadAuctions();

                            showModernAlert(
                                    "Success",
                                    "Auction created successfully.",
                                    "success"
                            );

                        } else {

                            showModernAlert(
                                    "Error",
                                    "Unable to create auction.",
                                    "error"
                            );
                        }

                    } else {

                        existing.setAssetName(
                                asset.getText()
                                        .trim()
                        );

                        existing.setCategory(
                                category.getValue()
                        );

                        existing.setDescription(
                                description.getText()
                                        .trim()
                        );

                        existing.setStartingPrice(
                                price.getText()
                                        .trim()
                        );

                        existing.setStartTime(
                                start.getText()
                                        .trim()
                        );

                        existing.setEndTime(
                                end.getText()
                                        .trim()
                        );

                        existing.setAuctionType(
                                type.getValue()
                        );

                        existing.setCity(
                                city.getText()
                                        .trim()
                        );

                        existing.setState(
                                state.getText()
                                        .trim()
                        );

                        if (!imageUrls.isEmpty()) {

                            List<String> updated =
                                    new ArrayList<>();

                            if (existing.getImageUrls()
                                    != null) {

                                updated.addAll(
                                        existing.getImageUrls()
                                );
                            }

                            updated.addAll(
                                    imageUrls
                            );

                            existing.setImageUrls(
                                    updated
                            );
                        }

                        boolean success =
                                auctionController
                                        .updateAuction(
                                                existing
                                        );

                        if (success) {

                            stage.close();

                            loadAuctions();

                            showModernAlert(
                                    "Success",
                                    "Auction updated successfully.",
                                    "success"
                            );

                        } else {

                            showModernAlert(
                                    "Error",
                                    "Unable to update auction.",
                                    "error"
                            );
                        }
                    }
                }
        );

        stage.showAndWait();
    }

    // =====================================================
    // AUCTION FORM
    // =====================================================

    private VBox createAuctionForm(
            AuctionModel auction) {

        TextField asset =
                createField(
                        auction == null
                                ? ""
                                : auction.getAssetName()
                );

        asset.setPromptText(
                "e.g. BMW X5"
        );

        ComboBox<String> category =
                new ComboBox<>();

        category.getItems().addAll(
                "Electronics",
                "Vehicle",
                "Watches",
                "Jewellery"
        );

        if (auction != null) {

            category.setValue(
                    auction.getCategory()
            );
        }

        category.setPromptText(
                "Select a category"
        );

        styleCombo(
                category
        );

        TextArea description =
                new TextArea(
                        auction == null
                                ? ""
                                : safe(
                                        auction.getDescription()
                                )
                );

        description.setPrefHeight(
                90
        );

        description.setWrapText(
                true
        );

        description.setPromptText(
                "Enter asset details and specifications..."
        );

        description.setStyle(
                "-fx-control-inner-background: " +
                FIELD_BG +
                ";" +
                "-fx-text-fill: " +
                TEXT_PRIMARY +
                ";" +
                "-fx-prompt-text-fill: #475569;" +
                "-fx-border-color: " +
                FIELD_BORDER +
                ";" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-font-size: 13px;"
        );

        TextField price =
                createField(
                        auction == null
                                ? ""
                                : auction.getStartingPrice()
                );

        price.setPromptText(
                "e.g. 50000"
        );

        TextField city =
                createField(
                        auction == null
                                ? ""
                                : auction.getCity()
                );

        city.setPromptText(
                "e.g. Mumbai"
        );

        TextField state =
                createField(
                        auction == null
                                ? ""
                                : auction.getState()
                );

        state.setPromptText(
                "e.g. Maharashtra"
        );

        TextField start =
                createField(
                        auction == null
                                ? ""
                                : auction.getStartTime()
                );

        start.setPromptText(
                "e.g. 2026-08-30T10:00:00"
        );

        TextField end =
                createField(
                        auction == null
                                ? ""
                                : auction.getEndTime()
                );

        end.setPromptText(
                "e.g. 2026-08-30T17:00:00"
        );

        ComboBox<String> type =
                new ComboBox<>();

        type.getItems().addAll(
                "Open Auction",
                "Timed Auction"
        );

        type.setValue(
                auction != null
                        ? auction.getAuctionType()
                        : "Timed Auction"
        );

        styleCombo(
                type
        );

        VBox form =
                new VBox(
                        16
                );

        form.setPadding(
                new Insets(
                        28
                )
        );

        form.setStyle(
                "-fx-background-color: " +
                BG_MAIN +
                ";"
        );

        form.getChildren().addAll(

                createFieldWithLabel(
                        "Asset Name *",
                        asset
                ),

                createComboWithLabel(
                        "Category *",
                        category
                ),

                createTextAreaWithLabel(
                        "Description",
                        description
                ),

                createFieldWithLabel(
                        "Starting Price (₹) *",
                        price
                ),

                createComboWithLabel(
                        "Auction Type",
                        type
                ),

                createFieldWithLabel(
                        "Start Time *",
                        start
                ),

                createFieldWithLabel(
                        "End Time *",
                        end
                ),

                createImageSelector(
                        form,
                        auction
                ),

                createFieldWithLabel(
                        "City",
                        city
                ),

                createFieldWithLabel(
                        "State",
                        state
                )
        );

        form.getProperties().put(
                "asset",
                asset
        );

        form.getProperties().put(
                "category",
                category
        );

        form.getProperties().put(
                "description",
                description
        );

        form.getProperties().put(
                "price",
                price
        );

        form.getProperties().put(
                "type",
                type
        );

        form.getProperties().put(
                "start",
                start
        );

        form.getProperties().put(
                "end",
                end
        );

        form.getProperties().put(
                "city",
                city
        );

        form.getProperties().put(
                "state",
                state
        );

        form.getProperties().put(
                "images",
                new ArrayList<File>()
        );

        return form;
    }

    // =====================================================
    // IMAGE SELECTOR
    // =====================================================

    private VBox createImageSelector(
            VBox form,
            AuctionModel auction) {

        Label label =
                new Label(
                        "Product Media"
                );

        label.setStyle(
                "-fx-text-fill: " +
                TEXT_PRIMARY +
                ";" +
                "-fx-font-weight: 700;" +
                "-fx-font-size: 12.5px;"
        );

        Button upload =
                createSecondaryButton(
                        "📁 Choose Images..."
                );

        Label selected =
                new Label(
                        "No new files selected"
                );

        selected.setStyle(
                "-fx-text-fill: " +
                TEXT_DIM +
                ";" +
                "-fx-font-size: 11.5px;"
        );

        if (auction != null &&
                auction.getImageUrls() != null &&
                !auction.getImageUrls().isEmpty()) {

            selected.setText(
                    auction.getImageUrls().size() +
                    " existing image(s)"
            );

            selected.setStyle(
                    "-fx-text-fill: #34D399;" +
                    "-fx-font-size: 11.5px;"
            );
        }

        upload.setOnAction(
                e -> {

                    FileChooser chooser =
                            new FileChooser();

                    chooser.setTitle(
                            "Select Auction Images"
                    );

                    chooser.getExtensionFilters()
                            .add(
                                    new FileChooser.ExtensionFilter(
                                            "Image Files",
                                            "*.png",
                                            "*.jpg",
                                            "*.jpeg",
                                            "*.webp"
                                    )
                            );

                    List<File> files =
                            chooser.showOpenMultipleDialog(
                                    upload.getScene()
                                            .getWindow()
                            );

                    if (files != null &&
                            !files.isEmpty()) {

                        form.getProperties().put(
                                "images",
                                files
                        );

                        selected.setText(
                                files.size() +
                                " new file(s) selected"
                        );

                        selected.setStyle(
                                "-fx-text-fill: #818CF8;" +
                                "-fx-font-size: 11.5px;"
                        );
                    }
                }
        );

        HBox row =
                new HBox(
                        12,
                        upload,
                        selected
                );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        return new VBox(
                6,
                label,
                row
        );
    }

    // =====================================================
    // IMAGE UPLOAD
    // =====================================================

    private List<String> uploadImagesToCloudinary(
            List<File> files) {

        List<String> urls =
                new ArrayList<>();

        for (File file : files) {

            String url =
                    imageUploadController.imageUpload(
                            file
                    );

            if (url == null ||
                    url.isBlank()) {

                showModernAlert(
                        "Upload Error",
                        "Unable to upload image: " +
                        file.getName(),
                        "error"
                );

                return null;
            }

            urls.add(
                    url
            );
        }

        return urls;
    }

    // =====================================================
    // STATUS ACTION
    // =====================================================

    private String getStatusAction(
            AuctionModel auction) {

        String status =
                safe(
                        auction.getStatus()
                );

        if ("Cancelled".equalsIgnoreCase(status)) {
            return "Activate";
        }

        if ("Completed".equalsIgnoreCase(status)) {
            return "View";
        }

        if ("Live".equalsIgnoreCase(status)) {
            return "Cancel";
        }

        return "Set Live";
    }

    // =====================================================
    // CHANGE STATUS
    // =====================================================

    private void changeAuctionStatus(
            AuctionModel auction) {

        String current =
                safe(
                        auction.getStatus()
                );

        if ("Completed".equalsIgnoreCase(
                current
        )) {

            showModernAlert(
                    "Auction Completed",
                    "A completed auction cannot be activated again.",
                    "warning"
            );

            return;
        }

        if ("Live".equalsIgnoreCase(
                current
        )) {

            boolean success =
                    auctionController.updateStatus(
                            auction.getAuctionId(),
                            "Cancelled"
                    );

            if (success) {

                loadAuctions();

                showModernAlert(
                        "Auction Cancelled",
                        "The auction has been cancelled.",
                        "success"
                );

            } else {

                showModernAlert(
                        "Error",
                        "Unable to cancel auction.",
                        "error"
                );
            }

            return;
        }

        if ("Cancelled".equalsIgnoreCase(
                current
        )) {

            showModernAlert(
                    "Cancelled Auction",
                    "Create a new auction instead of reactivating a cancelled one.",
                    "warning"
            );

            return;
        }

        if (!"Approved".equalsIgnoreCase(
                auction.getVerificationStatus()
        )) {

            showModernAlert(
                    "Not Approved",
                    "The auction must be approved by admin before it can go live.",
                    "warning"
            );

            return;
        }

        boolean success =
                auctionController.updateStatus(
                        auction.getAuctionId(),
                        "Live"
                );

        if (success) {

            loadAuctions();

            showModernAlert(
                    "Status Updated",
                    "Auction is now Live.",
                    "success"
            );

        } else {

            showModernAlert(
                    "Error",
                    "Unable to change auction status.",
                    "error"
            );
        }
    }

    // =====================================================
    // DELETE AUCTION
    // =====================================================

    private void deleteAuction(
            AuctionModel auction) {

        Stage dialog =
                new Stage();

        dialog.initModality(
                Modality.APPLICATION_MODAL
        );

        dialog.initStyle(
                StageStyle.TRANSPARENT
        );

        centerStageOnParent(
                dialog
        );

        VBox card =
                new VBox(
                        18
                );

        card.setAlignment(
                Pos.CENTER
        );

        card.setPadding(
                new Insets(
                        32,
                        28,
                        32,
                        28
                )
        );

        card.setPrefWidth(
                360
        );

        card.setStyle(
                "-fx-background-color: #0E1322;" +
                "-fx-background-radius: 20;" +
                "-fx-border-color: #1E273E;" +
                "-fx-border-radius: 20;" +
                "-fx-border-width: 1.5px;"
        );

        DropShadow shadow =
                new DropShadow(
                        35,
                        Color.web(
                                "#000000",
                                0.70
                        )
                );

        card.setEffect(
                shadow
        );

        StackPane icon =
                new StackPane();

        Circle circle =
                new Circle(
                        32,
                        Color.web(
                                "#1A121F"
                        )
                );

        circle.setStroke(
                Color.web(
                        "#E11D48"
                )
        );

        circle.setStrokeWidth(
                2.5
        );

        Label trash =
                new Label(
                        "🗑"
                );

        trash.setStyle(
                "-fx-font-size: 24px;"
        );

        icon.getChildren().addAll(
                circle,
                trash
        );

        Label title =
                new Label(
                        "Delete " +
                        safe(
                                auction.getAssetName()
                        ) +
                        "?"
                );

        title.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 19px;" +
                "-fx-font-weight: 800;"
        );

        Label message =
                new Label(
                        "This auction and its bid information will be permanently deleted."
                );

        message.setWrapText(
                true
        );

        message.setAlignment(
                Pos.CENTER
        );

        message.setStyle(
                "-fx-text-fill: #94A3B8;" +
                "-fx-font-size: 13px;" +
                "-fx-text-alignment: center;"
        );

        Button cancel =
                createSecondaryButton(
                        "Cancel"
                );

        Button delete =
                new Button(
                        "Delete"
                );

        delete.setStyle(
                "-fx-background-color: #E11D48;" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 12;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: 700;" +
                "-fx-cursor: hand;"
        );

        cancel.setPrefWidth(
                130
        );

        delete.setPrefWidth(
                130
        );

        cancel.setOnAction(
                e -> dialog.close()
        );

        delete.setOnAction(
                e -> {

                    dialog.close();

                    Task<Boolean> task =
                            new Task<>() {

                                @Override
                                protected Boolean call() {

                                    return auctionController
                                            .deleteAuction(
                                                    auction.getAuctionId()
                                            );
                                }
                            };

                    task.setOnSucceeded(
                            e2 -> {

                                if (task.getValue()) {

                                    Platform.runLater(
                                            () -> {

                                                loadAuctions();

                                                showModernAlert(
                                                        "Success",
                                                        "Auction deleted successfully.",
                                                        "success"
                                                );
                                            }
                                    );

                                } else {

                                    Platform.runLater(
                                            () ->
                                            showModernAlert(
                                                    "Error",
                                                    "Unable to delete auction.",
                                                    "error"
                                            )
                                    );
                                }
                            }
                    );

                    task.setOnFailed(
                            e2 ->
                            Platform.runLater(
                                    () ->
                                    showModernAlert(
                                            "Error",
                                            "An unexpected error occurred.",
                                            "error"
                                    )
                            )
                    );

                    Thread thread =
                            new Thread(
                                    task
                            );

                    thread.setDaemon(
                            true
                    );

                    thread.start();
                }
        );

        HBox buttons =
                new HBox(
                        14,
                        cancel,
                        delete
                );

        buttons.setAlignment(
                Pos.CENTER
        );

        card.getChildren().addAll(
                icon,
                title,
                message,
                buttons
        );

        Scene scene =
                new Scene(
                        card
                );

        scene.setFill(
                Color.TRANSPARENT
        );

        dialog.setScene(
                scene
        );

        dialog.showAndWait();
    }

    // =====================================================
    // BUTTONS
    // =====================================================

    private Button createPrimaryButton(
            String text) {

        Button button =
                new Button(
                        text
                );

        button.setPrefHeight(
                38
        );

        button.setPadding(
                new Insets(
                        0,
                        20,
                        0,
                        20
                )
        );

        String normal =
                "-fx-background-color: " +
                ACCENT_PURPLE +
                ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 10;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: 700;" +
                "-fx-cursor: hand;";

        String hover =
                "-fx-background-color: #4F46E5;" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 10;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: 700;" +
                "-fx-cursor: hand;";

        button.setStyle(
                normal
        );

        button.setOnMouseEntered(
                e -> button.setStyle(
                        hover
                )
        );

        button.setOnMouseExited(
                e -> button.setStyle(
                        normal
                )
        );

        return button;
    }

    private Button createSecondaryButton(
            String text) {

        Button button =
                new Button(
                        text
                );

        button.setPrefHeight(
                38
        );

        button.setPadding(
                new Insets(
                        0,
                        16,
                        0,
                        16
                )
        );

        String normal =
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
                "-fx-text-fill: white;" +
                "-fx-border-color: #38466B;" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-font-size: 12.5px;" +
                "-fx-font-weight: 600;" +
                "-fx-cursor: hand;";

        button.setStyle(
                normal
        );

        button.setOnMouseEntered(
                e -> button.setStyle(
                        hover
                )
        );

        button.setOnMouseExited(
                e -> button.setStyle(
                        normal
                )
        );

        return button;
    }

    private Button createCardButton(
            String text,
            String bg,
            String textColor) {

        Button button =
                new Button(
                        text
                );

        button.setPrefHeight(
                34
        );

        String normal =
                "-fx-background-color: " +
                bg +
                ";" +
                "-fx-text-fill: " +
                textColor +
                ";" +
                "-fx-background-radius: 8;" +
                "-fx-font-size: 11.5px;" +
                "-fx-font-weight: 700;" +
                "-fx-cursor: hand;";

        String hover =
                "-fx-background-color: derive(" +
                bg +
                ",25%);" +
                "-fx-text-fill: " +
                textColor +
                ";" +
                "-fx-background-radius: 8;" +
                "-fx-font-size: 11.5px;" +
                "-fx-font-weight: 700;" +
                "-fx-cursor: hand;";

        button.setStyle(
                normal
        );

        button.setOnMouseEntered(
                e -> button.setStyle(
                        hover
                )
        );

        button.setOnMouseExited(
                e -> button.setStyle(
                        normal
                )
        );

        return button;
    }

    // =====================================================
    // FORM HELPERS
    // =====================================================

    private TextField createField(
            String value) {

        TextField field =
                new TextField(
                        safe(value)
                );

        field.setPrefHeight(
                40
        );

        applyFieldStyle(
                field,
                false
        );

        field.focusedProperty()
                .addListener(
                        (obs, oldValue, newValue) ->
                        applyFieldStyle(
                                field,
                                newValue
                        )
                );

        return field;
    }

    private void applyFieldStyle(
            TextField field,
            boolean focused) {

        field.setStyle(
                "-fx-background-color: " +
                FIELD_BG +
                ";" +
                "-fx-text-fill: " +
                TEXT_PRIMARY +
                ";" +
                "-fx-prompt-text-fill: #475569;" +
                "-fx-border-color: " +
                (
                        focused
                                ? "#6366F1"
                                : FIELD_BORDER
                ) +
                ";" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-font-size: 13px;"
        );
    }

    private void styleCombo(
            ComboBox<String> combo) {

        combo.setPrefHeight(
                40
        );

        combo.setMaxWidth(
                Double.MAX_VALUE
        );

        combo.setStyle(
                "-fx-background-color: " +
                FIELD_BG +
                ";" +
                "-fx-border-color: " +
                FIELD_BORDER +
                ";" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;"
        );
    }

    private VBox createFieldWithLabel(
            String text,
            TextField field) {

        Label label =
                new Label(
                        text
                );

        label.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: 700;"
        );

        return new VBox(
                6,
                label,
                field
        );
    }

    private VBox createComboWithLabel(
            String text,
            ComboBox<String> combo) {

        Label label =
                new Label(
                        text
                );

        label.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: 700;"
        );

        return new VBox(
                6,
                label,
                combo
        );
    }

    private VBox createTextAreaWithLabel(
            String text,
            TextArea area) {

        Label label =
                new Label(
                        text
                );

        label.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: 700;"
        );

        return new VBox(
                6,
                label,
                area
        );
    }

    // =====================================================
    // ALERT
    // =====================================================

    private void showModernAlert(
            String title,
            String message,
            String type) {

        Stage dialog =
                new Stage();

        dialog.initModality(
                Modality.APPLICATION_MODAL
        );

        dialog.initStyle(
                StageStyle.TRANSPARENT
        );

        centerStageOnParent(
                dialog
        );

        VBox card =
                new VBox(
                        16
                );

        card.setAlignment(
                Pos.CENTER
        );

        card.setPadding(
                new Insets(
                        28,
                        24,
                        28,
                        24
                )
        );

        card.setPrefWidth(
                330
        );

        card.setStyle(
                "-fx-background-color: #121524;" +
                "-fx-background-radius: 18;" +
                "-fx-border-color: #262D42;" +
                "-fx-border-radius: 18;" +
                "-fx-border-width: 1.5px;"
        );

        DropShadow shadow =
                new DropShadow(
                        30,
                        Color.web(
                                "#000000",
                                0.65
                        )
                );

        card.setEffect(
                shadow
        );

        String circleColor =
                "#102820";

        String strokeColor =
                "#10B981";

        String symbol =
                "✓";

        if ("error".equalsIgnoreCase(
                type
        )) {

            circleColor =
                    "#2A1218";

            strokeColor =
                    "#EF4444";

            symbol =
                    "✕";

        } else if ("warning".equalsIgnoreCase(
                type
        )) {

            circleColor =
                    "#2A2412";

            strokeColor =
                    "#F59E0B";

            symbol =
                    "!";
        }

        StackPane icon =
                new StackPane();

        Circle circle =
                new Circle(
                        28,
                        Color.web(
                                circleColor
                        )
                );

        circle.setStroke(
                Color.web(
                        strokeColor
                )
        );

        circle.setStrokeWidth(
                2
        );

        Label symbolLabel =
                new Label(
                        symbol
                );

        symbolLabel.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-font-weight: 800;" +
                "-fx-text-fill: " +
                strokeColor +
                ";"
        );

        icon.getChildren().addAll(
                circle,
                symbolLabel
        );

        Label titleLabel =
                new Label(
                        title
                );

        titleLabel.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 18px;" +
                "-fx-font-weight: 800;"
        );

        Label messageLabel =
                new Label(
                        message
                );

        messageLabel.setWrapText(
                true
        );

        messageLabel.setAlignment(
                Pos.CENTER
        );

        messageLabel.setStyle(
                "-fx-text-fill: #94A3B8;" +
                "-fx-font-size: 12.5px;" +
                "-fx-text-alignment: center;"
        );

        Button continueButton =
                createPrimaryButton(
                        "Continue"
                );

        continueButton.setPrefWidth(
                160
        );

        continueButton.setOnAction(
                e -> dialog.close()
        );

        card.getChildren().addAll(
                icon,
                titleLabel,
                messageLabel,
                continueButton
        );

        Scene scene =
                new Scene(
                        card
                );

        scene.setFill(
                Color.TRANSPARENT
        );

        dialog.setScene(
                scene
        );

        dialog.showAndWait();
    }

    // =====================================================
    // CENTER
    // =====================================================

    private void centerStageOnParent(
            Stage stage) {

        if (rootPane != null &&
                rootPane.getScene() != null &&
                rootPane.getScene().getWindow() != null) {

            Window parent =
                    rootPane.getScene()
                            .getWindow();

            stage.initOwner(
                    parent
            );

            stage.setOnShown(
                    e -> {

                        stage.setX(
                                parent.getX() +
                                (
                                        parent.getWidth() -
                                        stage.getWidth()
                                ) / 2
                        );

                        stage.setY(
                                parent.getY() +
                                (
                                        parent.getHeight() -
                                        stage.getHeight()
                                ) / 2
                        );
                    }
            );

        } else {

            stage.centerOnScreen();
        }
    }

    // =====================================================
    // HELPERS
    // =====================================================

    private String getCardGlowColor(
            String category) {

        if (category == null) {
            return "#8B5CF6";
        }

        if ("Electronics".equalsIgnoreCase(category)) {
            return "#38BDF8";       // Cyan / blue
        }

        if ("Vehicle".equalsIgnoreCase(category)) {
            return "#F59E0B";       // Amber / orange
        }

        if ("Watches".equalsIgnoreCase(category)) {
            return "#A78BFA";       // Violet
        }

        if ("Jewellery".equalsIgnoreCase(category)) {
            return "#F472B6";       // Pink
        }

        return "#8B5CF6";           // Default purple
    }

    private String getVerificationColor(
            String status) {

        if ("Approved".equalsIgnoreCase(status)) {
            return "#34D399";
        }

        if ("Rejected".equalsIgnoreCase(status)) {
            return "#F87171";
        }

        return "#FBBF24";
    }

    private String safe(
            String value) {

        return value == null
                ? ""
                : value;
    }
}