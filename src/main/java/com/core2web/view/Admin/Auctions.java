package com.core2web.view.admin;

import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.model.AuctionModel;

import javafx.animation.ScaleTransition;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class Auctions {

    private final String DARK = "#18051F";
    private final String CARD_BG = "#21102C";
    private final String FIELD = "#0D101C";
    private final String CARD_BORDER = "#4A2B58";

    private final String TEXT_PRIMARY = "#F8FAFC";
    private final String TEXT_MUTED = "#94A3B8";
    private final String TEXT_DIM = "#64748B";

    private final AuctionController auctionController =
            new AuctionController();

    private List<AuctionModel> allAuctions =
            new ArrayList<>();

    private List<AuctionModel> filteredAuctions =
            new ArrayList<>();

    private TextField searchField;

    private ComboBox<String> verificationFilter;

    private ComboBox<String> categoryFilter;

    private ComboBox<String> statusFilter;

    private GridPane cardsGrid;

    private AuctionModel selectedAuction;

    public BorderPane getAuctionScene() {

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" +
                DARK +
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

        main.getChildren().addAll(
                createTopBar(),
                createFilterBar()
        );
       
        cardsGrid =
                new GridPane();

        cardsGrid.setHgap(
                28
        );
         cardsGrid.setAlignment(Pos.CENTER);
        cardsGrid.setVgap(
                28
        );

        cardsGrid.setPadding(
                new Insets(
                        10
                )
        );

        ColumnConstraints c1 =
                new ColumnConstraints();

        c1.setPercentWidth(
                25
        );

        ColumnConstraints c2 =
                new ColumnConstraints();

        c2.setPercentWidth(
                25
        );

        ColumnConstraints c3 =
                new ColumnConstraints();

        c3.setPercentWidth(
                25
        );

        ColumnConstraints c4 =
                new ColumnConstraints();

        c4.setPercentWidth(
                25
        );

        cardsGrid.getColumnConstraints()
                .addAll(
                        c1,
                        c2,
                        c3,
                        c4
                );

        VBox cardContainer =
                new VBox(
                        cardsGrid
                );

        cardContainer.setPadding(
                new Insets(
                        10
                )
        );

        cardContainer.setStyle(
                "-fx-background-color:" +
                CARD_BG +
                ";" +
                "-fx-border-color:" +
                CARD_BORDER +
                ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;"
        );

        main.getChildren().add(
                cardContainer
        );

        ScrollPane scroll =
                new ScrollPane(
                        main
                );

        scroll.setFitToWidth(
                true
        );

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setStyle(
                "-fx-background-color:" +
                DARK +
                ";" +
                "-fx-background:" +
                DARK +
                ";" +
                "-fx-border-color:transparent;"
        );

        root.setCenter(
                scroll
        );

        loadAuctions();

        return root;
    }

    private HBox createTopBar() {

        Label title =
                new Label(
                        "Auctions"
                );

        title.setStyle(
                "-fx-text-fill:" +
                TEXT_PRIMARY +
                ";" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle =
                new Label(
                        "Review and approve dealer auctions"
                );

        subtitle.setStyle(
                "-fx-text-fill:" +
                TEXT_MUTED +
                ";" +
                "-fx-font-size:13.5px;"
        );

        VBox heading =
                new VBox(
                        3,
                        title,
                        subtitle
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button accept =
                button(
                        "✓ Accept",
                        "#205C3B"
                );

        Button reject =
                button(
                        "✕ Reject",
                        "#bd1b1b"
                );

        Button delete =
                button(
                        "Delete",
                        "#bd1b1b"
                );

        Button refresh =
                button(
                        "↻ Refresh",
                        "#242033"
                );

        accept.setOnAction(
                e -> acceptSelected()
        );

        reject.setOnAction(
                e -> rejectSelected()
        );

        delete.setOnAction(
                e -> deleteSelected()
        );

        refresh.setOnAction(
                e -> loadAuctions()
        );

        HBox bar =
                new HBox(
                        10,
                        heading,
                        spacer,
                        accept,
                        reject,
                        delete,
                        refresh
                );

        bar.setAlignment(
                Pos.CENTER_LEFT
        );

        return bar;
    }

    private HBox createFilterBar() {

        searchField =
                new TextField();

        searchField.setPromptText(
                "Search auction, asset, dealer, city..."
        );

        styleField(
                searchField
        );

        searchField.setPrefHeight(
                42
        );

        HBox.setHgrow(
                searchField,
                Priority.ALWAYS
        );

        verificationFilter =
                combo(
                        "All Verification"
                );

        verificationFilter.getItems().addAll(
                "Pending",
                "Approved",
                "Rejected"
        );

        categoryFilter =
                combo(
                        "All Categories"
                );

        categoryFilter.getItems().addAll(
                "Housing",
                "Electronics",
                "Vehicle",
                "Land"
        );

        statusFilter =
                combo(
                        "All Status"
                );

        statusFilter.getItems().addAll(
                "Scheduled",
                "Live",
                "Completed",
                "Cancelled"
        );

        searchField.textProperty()
                .addListener(
                        (o, a, b) ->
                                applyFilters()
                );

        verificationFilter.valueProperty()
                .addListener(
                        (o, a, b) ->
                                applyFilters()
                );

        categoryFilter.valueProperty()
                .addListener(
                        (o, a, b) ->
                                applyFilters()
                );

        statusFilter.valueProperty()
                .addListener(
                        (o, a, b) ->
                                applyFilters()
                );

        return new HBox(
                10,
                searchField,
                verificationFilter,
                categoryFilter,
                statusFilter
        );
    }

    private ComboBox<String> combo(
            String first) {

        ComboBox<String> combo =
                new ComboBox<>();

        combo.getItems().add(
                first
        );

        combo.setValue(
                first
        );

        combo.setPrefWidth(
                170
        );

        combo.setPrefHeight(
                42
        );

        combo.setStyle(
                "-fx-background-color:" +
                FIELD +
                ";" +
                "-fx-border-color:" +
                CARD_BORDER +
                ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:13px;"
        );

        combo.setButtonCell(new javafx.scene.control.ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item);
                setTextFill(Color.WHITE);
                setStyle("-fx-background-color:" + FIELD + ";-fx-text-fill:white;-fx-font-size:13px;");
            }
        });

        combo.setCellFactory(listView -> new javafx.scene.control.ListCell<String>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item);
                setTextFill(Color.WHITE);
                setStyle("-fx-background-color:" + FIELD + ";-fx-text-fill:white;-fx-font-size:13px;");
            }
        });

        return combo;
    }

    private void loadAuctions() {

        List<AuctionModel> result =
                auctionController
                        .getAllAuctions();

        allAuctions =
                result == null
                        ? new ArrayList<>()
                        : result;

        selectedAuction = null;

        applyFilters();
    }

    private void applyFilters() {

        String search =
                safe(
                        searchField == null
                                ? ""
                                : searchField.getText()
                ).toLowerCase();

        String verification =
                verificationFilter == null
                        ? "All Verification"
                        : verificationFilter.getValue();

        String category =
                categoryFilter == null
                        ? "All Categories"
                        : categoryFilter.getValue();

        String status =
                statusFilter == null
                        ? "All Status"
                        : statusFilter.getValue();

        filteredAuctions =
                new ArrayList<>();

        for (AuctionModel auction :
                allAuctions) {

            if (!matchesSearch(
                    auction,
                    search
            )) {

                continue;
            }

            if (!"All Verification".equals(
                    verification
            )) {

                if (!verification.equalsIgnoreCase(
                        safe(
                                auction.getVerificationStatus()
                        )
                )) {

                    continue;
                }
            }

            if (!"All Categories".equals(
                    category
            )) {

                if (!category.equalsIgnoreCase(
                        safe(
                                auction.getCategory()
                        )
                )) {

                    continue;
                }
            }

            if (!"All Status".equals(
                    status
            )) {

                if (!status.equalsIgnoreCase(
                        safe(
                                auction.getStatus()
                        )
                )) {

                    continue;
                }
            }

            filteredAuctions.add(
                    auction
            );
        }

        refreshCards();
    }

    private void refreshCards() {

        if (cardsGrid == null) {
            return;
        }

        cardsGrid.getChildren().clear();

        if (filteredAuctions.isEmpty()) {

            VBox empty =
                    new VBox(
                            12
                    );

            empty.setAlignment(
                    Pos.CENTER
            );

            empty.setPadding(
                    new Insets(
                            80
                    )
            );

            Label icon =
                    new Label(
                            "⌂"
                    );

            icon.setStyle(
                    "-fx-text-fill:#8B5CF6;" +
                    "-fx-font-size:48px;"
            );

            Label title =
                    new Label(
                            "No auctions found"
                    );

            title.setStyle(
                    "-fx-text-fill:" +
                    TEXT_PRIMARY +
                    ";" +
                    "-fx-font-size:20px;" +
                    "-fx-font-weight:bold;"
            );

            empty.getChildren().addAll(
                    icon,
                    title
            );

            cardsGrid.add(
                    empty,
                    0,
                    0,
                    4,
                    1
            );

            return;
        }

        for (
                int i = 0;
                i < filteredAuctions.size();
                i++
        ) {

            AuctionModel auction =
                    filteredAuctions.get(i);

            int column =
                    i % 4;

            int row =
                    i / 4;

          VBox card =
        createAuctionCard(
                auction
        );

GridPane.setHalignment(
        card,
        javafx.geometry.HPos.CENTER
);

cardsGrid.add(
        card,
        column,
        row
);
        }
    }

private VBox createAuctionCard(
        AuctionModel auction) {

    VBox card =
            new VBox(
                    14
            );

    card.setPrefWidth(
            300
    );

    card.setMaxWidth(
            300
    );

    card.setAlignment(
            Pos.TOP_CENTER
    );

    String glowColor = getCategoryGlowColor(auction.getCategory());

    String normal =
            "-fx-background-color:" +
            CARD_BG +
            ";" +
            "-fx-background-radius:16;" +
            "-fx-border-color:" +
            CARD_BORDER +
            ";" +
            "-fx-border-radius:16;" +
            "-fx-border-width:1.5px;";

    String hover =
            "-fx-background-color:#21102C;" +
            "-fx-background-radius:16;" +
            "-fx-border-color:" +
            glowColor +
            ";" +
            "-fx-border-radius:16;" +
            "-fx-border-width:1.5px;";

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
                    22,
                    Color.web(
                            glowColor,
                            0.50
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

                if (isSelected(
                        auction
                )) {
                    return;
                }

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

                if (isSelected(
                        auction
                )) {
                    return;
                }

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

    StackPane image =
            createImagePreview(
                    auction
            );

    image.setMaxWidth(
            Double.MAX_VALUE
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

    Label asset =
            new Label(
                    safe(
                            auction.getAssetName()
                    )
            );

    asset.setWrapText(
            true
    );

    asset.setMaxWidth(
            Double.MAX_VALUE
    );

    asset.setStyle(
            "-fx-text-fill:" +
            TEXT_PRIMARY +
            ";" +
            "-fx-font-size:16px;" +
            "-fx-font-weight:700;"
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

    titleRow.setMaxWidth(
            Double.MAX_VALUE
    );

    HBox.setHgrow(
            asset,
            Priority.ALWAYS
    );

    Label id =
            new Label(
                    "ID: #" +
                    safe(
                            auction.getAuctionId()
                    )
            );

    id.setMaxWidth(
            Double.MAX_VALUE
    );

    id.setStyle(
            "-fx-text-fill:" +
            TEXT_DIM +
            ";" +
            "-fx-font-size:11px;"
    );

    VBox priceBox =
            new VBox(
                    4
            );

    priceBox.setMaxWidth(
            Double.MAX_VALUE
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
            "-fx-background-color:#261A2C;" +
                "-fx-background-radius:10;" +
                "-fx-border-color:#39263F;" +
                "-fx-border-radius:10;"
    );

    HBox currentRow =
            new HBox();

    Label current =
            new Label(
                    "Current Bid"
            );

    current.setStyle(
            "-fx-text-fill:" +
            TEXT_MUTED +
            ";" +
            "-fx-font-size:11px;"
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
            "-fx-text-fill:#A78BFA;" +
            "-fx-font-size:11px;" +
            "-fx-font-weight:bold;"
    );

    currentRow.getChildren().addAll(
            current,
            spacer,
            bidCount
    );

    String currentBid =
            safe(
                    auction.getCurrentBid()
            );

    if (currentBid.isBlank()) {

        currentBid =
                safe(
                        auction.getStartingPrice()
                );
    }

    Label currentValue =
            new Label(
                    "₹" +
                    currentBid
            );

    currentValue.setStyle(
            "-fx-text-fill:#38BDF8;" +
            "-fx-font-size:18px;" +
            "-fx-font-weight:800;"
    );

    Label starting =
            new Label(
                    "Starting at ₹" +
                    safe(
                            auction.getStartingPrice()
                    )
            );

    starting.setStyle(
            "-fx-text-fill:" +
            TEXT_DIM +
            ";" +
            "-fx-font-size:11px;"
    );

    priceBox.getChildren().addAll(
            currentRow,
            currentValue,
            starting
    );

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

    schedule.setWrapText(
            true
    );

    schedule.setMaxWidth(
            Double.MAX_VALUE
    );

    schedule.setStyle(
            "-fx-text-fill:" +
            TEXT_MUTED +
            ";" +
            "-fx-font-size:10.5px;"
    );

    Label verification =
            new Label(
                    "Verification: " +
                    safe(
                            auction.getVerificationStatus()
                    )
            );

    verification.setMaxWidth(
            Double.MAX_VALUE
    );

    verification.setStyle(
            "-fx-text-fill:" +
            getVerificationColor(
                    auction.getVerificationStatus()
            ) +
            ";" +
            "-fx-font-size:10.5px;" +
            "-fx-font-weight:bold;"
    );

    VBox content =
            new VBox(
                    12
            );

    content.setAlignment(
            Pos.CENTER_LEFT
    );

    content.setPadding(
            new Insets(
                    0,
                    18,
                    14,
                    18
            )
    );

    content.setMaxWidth(
            Double.MAX_VALUE
    );

    content.getChildren().addAll(
            titleRow,
            id,
            priceBox,
            schedule,
            verification
    );

    card.getChildren().addAll(
            image,
            content
    );

    card.setOnMouseClicked(
            e -> {

                if (selectedAuction != null &&
                        selectedAuction.getAuctionId()
                                .equals(
                                        auction.getAuctionId()
                                )) {

                    selectedAuction = null;

                    card.setStyle(
                            normal
                    );

                    card.setEffect(
                            normalShadow
                    );

                } else {

                    selectedAuction =
                            auction;

                    selectCard(
                            card,
                            auction
                    );
                }
            }
    );

    if (isSelected(
            auction
    )) {

        selectCard(
                card,
                auction
        );
    }

    return card;
}

    private void selectCard(
            VBox card,
            AuctionModel auction) {

        String glowColor = getCategoryGlowColor(
                auction == null ? "" : auction.getCategory()
        );

        card.setStyle(
                "-fx-background-color:#21102C;" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" + glowColor + ";" +
                "-fx-border-radius:16;" +
                "-fx-border-width:2.5px;"
        );

        DropShadow selectedShadow =
                new DropShadow(
                        24,
                        Color.web(
                                glowColor,
                                0.65
                        )
                );

        selectedShadow.setOffsetY(
                5
        );

        card.setEffect(
                selectedShadow
        );
    }

    private boolean isSelected(
            AuctionModel auction) {

        return selectedAuction != null &&
                auction != null &&
                selectedAuction.getAuctionId()
                        .equals(
                                auction.getAuctionId()
                        );
    }

    private StackPane createImagePreview(
            AuctionModel auction) {

        StackPane container =
                new StackPane();

        container.setPrefHeight(
                170
        );

        container.setMinHeight(
                170
        );

        container.setMaxHeight(
                170
        );

        container.setStyle(
                "-fx-background-color:#111524;" +
                "-fx-background-radius:12;"
        );

        List<String> images =
                auction.getImageUrls();

        if (images != null &&
                !images.isEmpty() &&
                images.get(0) != null &&
                !images.get(0).isBlank()) {

            try {

                Image img =
                        new Image(
                                images.get(0),
                                270,
                                155,
                                true,
                                true,
                                true
                        );

                if (!img.isError()) {

                    ImageView imageView =
                            new ImageView(
                                    img
                            );

                    imageView.setFitWidth(
                            270
                    );

                    imageView.setFitHeight(
                            155
                    );

                    imageView.setPreserveRatio(
                            true
                    );

                    imageView.setSmooth(
                            true
                    );

                    container.getChildren()
                            .add(
                                    imageView
                            );

                    return container;
                }

            } catch (Exception ignored) {
            }
        }

        Label fallback =
                new Label(
                        safe(
                                auction.getAssetName()
                        )
                );

        fallback.setWrapText(
                true
        );

        fallback.setMaxWidth(
                240
        );

        fallback.setAlignment(
                Pos.CENTER
        );

        fallback.setStyle(
                "-fx-text-fill:#A56BFF;" +
                "-fx-font-size:17px;" +
                "-fx-font-weight:bold;"
        );

        container.getChildren()
                .add(
                        fallback
                );

        return container;
    }

    private Label createStatusBadge(
            String status) {

        Label label =
                new Label(
                        safe(status)
                );

        label.setPadding(
                new Insets(
                        7,
                        11,
                        7,
                        11
                )
        );

        label.setStyle(
                "-fx-background-color:" +
                getStatusColor(
                        status
                ) +
                ";" +
                "-fx-background-radius:9;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;"
        );

        return label;
    }

    private Label createCategoryBadge(
            String category) {

        Label label =
                new Label(
                        category
                );

        label.setPadding(
                new Insets(
                        5,
                        8,
                        5,
                        8
                )
        );

        label.setStyle(
                "-fx-background-color:#1A2033;" +
                "-fx-border-color:#2A3350;" +
                "-fx-border-radius:7;" +
                "-fx-background-radius:7;" +
                "-fx-text-fill:#94A3B8;" +
                "-fx-font-size:10.5px;" +
                "-fx-font-weight:600;"
        );

        return label;
    }


    private String getCategoryGlowColor(String category) {
        if ("Housing".equalsIgnoreCase(safe(category))) {
            return "#38BDF8"; // blue
        }
        if ("Electronics".equalsIgnoreCase(safe(category))) {
            return "#22D3EE"; // cyan
        }
        if ("Vehicle".equalsIgnoreCase(safe(category))) {
            return "#F59E0B"; // orange
        }
        if ("Land".equalsIgnoreCase(safe(category))) {
            return "#34D399"; // green
        }
        return "#A78BFA"; // default
    }

    private String getStatusColor(
            String status) {

        if ("Live".equalsIgnoreCase(
                status
        )) {

            return "#205C3B";
        }

        if ("Scheduled".equalsIgnoreCase(
                status
        )) {

            return "#8A641C";
        }

        if ("Completed".equalsIgnoreCase(
                status
        )) {

            return "#365C49";
        }

        if ("Cancelled".equalsIgnoreCase(
                status
        )) {

            return "#71343D";
        }

        return "#7136A0";
    }

    private String getVerificationColor(
            String verification) {

        if ("Approved".equalsIgnoreCase(
                verification
        )) {

            return "#35D978";
        }

        if ("Pending".equalsIgnoreCase(
                verification
        )) {

            return "#F2B51D";
        }

        if ("Rejected".equalsIgnoreCase(
                verification
        )) {

            return "#FF4B68";
        }

        return TEXT_MUTED;
    }

    private boolean matchesSearch(
            AuctionModel auction,
            String search) {

        if (search.isBlank()) {
            return true;
        }

        return contains(
                        auction.getAuctionId(),
                        search
                )
                || contains(
                        auction.getAssetName(),
                        search
                )
                || contains(
                        auction.getCategory(),
                        search
                )
                || contains(
                        auction.getDealerId(),
                        search
                )
                || contains(
                        auction.getCity(),
                        search
                )
                || contains(
                        auction.getState(),
                        search
                );
    }

    private boolean contains(
            String value,
            String search) {

        return value != null &&
                value.toLowerCase()
                        .contains(search);
    }

    private void acceptSelected() {

        if (selectedAuction == null) {

            show(
                    "Select Auction",
                    "Select an auction first."
            );

            return;
        }

        if ("Approved".equalsIgnoreCase(
                safe(
                        selectedAuction
                                .getVerificationStatus()
                )
        )) {

            show(
                    "Already Approved",
                    "This auction is already approved."
            );

            return;
        }

        boolean success =
                auctionController
                        .updateVerificationStatus(
                                selectedAuction.getAuctionId(),
                                "Approved"
                        );

        if (success) {

            selectedAuction = null;

            loadAuctions();

            show(
                    "Auction Approved",
                    "The auction has been approved successfully."
            );

        } else {

            show(
                    "Failed",
                    "Could not approve the auction."
            );
        }
    }

    private void rejectSelected() {

        if (selectedAuction == null) {

            show(
                    "Select Auction",
                    "Select an auction first."
            );

            return;
        }

        if ("Rejected".equalsIgnoreCase(
                safe(
                        selectedAuction
                                .getVerificationStatus()
                )
        )) {

            show(
                    "Already Rejected",
                    "This auction is already rejected."
            );

            return;
        }

        AuctionModel auction =
                selectedAuction;

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Reject Auction"
        );

        alert.setHeaderText(
                "Reject " +
                safe(
                        auction.getAssetName()
                ) +
                "?"
        );

        alert.setContentText(
                "The auction will be marked as rejected."
        );

        alert.showAndWait()
                .ifPresent(
                        result -> {

                            if (result ==
                                    ButtonType.OK) {

                                boolean success =
                                        auctionController
                                                .updateVerificationStatus(
                                                        auction.getAuctionId(),
                                                        "Rejected"
                                                );

                                if (success) {

                                    selectedAuction =
                                            null;

                                    loadAuctions();

                                    show(
                                            "Auction Rejected",
                                            "The auction has been rejected."
                                    );

                                } else {

                                    show(
                                            "Failed",
                                            "Could not reject the auction."
                                    );
                                }
                            }
                        }
                );
    }

    private void deleteSelected() {

        if (selectedAuction == null) {

            show(
                    "Select Auction",
                    "Select an auction first."
            );

            return;
        }

        AuctionModel auction =
                selectedAuction;

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Delete Auction"
        );

        alert.setHeaderText(
                "Delete " +
                safe(
                        auction.getAssetName()
                ) +
                "?"
        );

        alert.setContentText(
                "This action cannot be undone."
        );

        alert.showAndWait()
                .ifPresent(
                        result -> {

                            if (result ==
                                    ButtonType.OK) {

                                boolean success =
                                        auctionController
                                                .deleteAuction(
                                                        auction.getAuctionId()
                                                );

                                if (success) {

                                    selectedAuction =
                                            null;

                                    loadAuctions();

                                    show(
                                            "Success",
                                            "Auction deleted successfully."
                                    );

                                } else {

                                    show(
                                            "Failed",
                                            "Could not delete auction."
                                    );
                                }
                            }
                        }
                );
    }

    private void styleField(
            TextField field) {

        field.setStyle(
                "-fx-background-color:" +
                FIELD +
                ";" +
                "-fx-text-fill:#F8FAFC;" +
                "-fx-prompt-text-fill:#94A3B8;" +
                "-fx-border-color:" +
                CARD_BORDER +
                ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-font-size:13px;"
        );
    }

    private Button button(
            String text,
            String background) {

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
                "-fx-background-color:" +
                background +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:10;" +
                "-fx-font-size:12.5px;" +
                "-fx-font-weight:600;" +
                "-fx-cursor:hand;";

        String hover =
                "-fx-background-color:derive(" +
                background +
                ",25%);" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:10;" +
                "-fx-font-size:12.5px;" +
                "-fx-font-weight:700;" +
                "-fx-cursor:hand;";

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

    private String safe(
            String value) {

        return value == null
                ? ""
                : value;
    }

    private void show(
            String title,
            String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                title
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }
}