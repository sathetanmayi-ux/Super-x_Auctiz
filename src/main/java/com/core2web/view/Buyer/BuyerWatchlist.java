package com.core2web.view.buyer;

import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.controller.BuyerController;
import com.core2web.controller.ListingsController;
import com.core2web.model.AuctionModel;
import com.core2web.model.BuyerModel;
import com.core2web.model.ListingModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;


public class BuyerWatchlist {

    // =========================================================
    // COLORS
    // =========================================================

    private static final String BG =
            "#18051F";

    private static final String CARD =
            "#191522";

    private static final String BORDER =
            "#7136A0";

    private static final String WHITE =
            "#F4F1F6";

    private static final String MUTED =
            "#B8AEC0";

    private static final String LIGHT_PURPLE =
            "#A56BFF";

    private static final String SIDEBAR_CARD =
            "#21182A";


    // =========================================================
    // WATCHLIST PREFIXES
    // =========================================================

    private static final String AUCTION_PREFIX =
            "AUCTION:";

    private static final String LISTING_PREFIX =
            "LISTING:";


    // =========================================================
    // DATA
    // =========================================================

    private final String buyerId;

    public Runnable callback;


    private final BuyerController buyerController =
            new BuyerController();


    private final AuctionController auctionController =
            new AuctionController();


    private final ListingsController listingsController =
            new ListingsController();


    // =========================================================
    // UI
    // =========================================================

    private GridPane cardsGrid;

    private Label countLabel;

    private HBox infoBox;


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public BuyerWatchlist(
            String buyerId) {

        this.buyerId = buyerId;
    }


    // =========================================================
    // CONTENT
    // =========================================================

    public VBox getContent() {

        VBox content =
                new VBox(18);

        content.setPadding(
                new Insets(
                        30,
                        30,
                        28,
                        30
                )
        );

        content.setStyle(
                "-fx-background-color: " +
                        BG +
                        ";"
        );


        // -----------------------------------------------------
        // HEADER
        // -----------------------------------------------------

        HBox header =
                createHeader();


        // -----------------------------------------------------
        // GRID
        // -----------------------------------------------------

        cardsGrid =
                new GridPane();

        cardsGrid.setHgap(18);

        cardsGrid.setVgap(18);


        ColumnConstraints c1 =
                new ColumnConstraints();

        c1.setPercentWidth(25);


        ColumnConstraints c2 =
                new ColumnConstraints();

        c2.setPercentWidth(25);


        ColumnConstraints c3 =
                new ColumnConstraints();

        c3.setPercentWidth(25);


        ColumnConstraints c4 =
                new ColumnConstraints();

        c4.setPercentWidth(25);


        cardsGrid
                .getColumnConstraints()
                .addAll(
                        c1,
                        c2,
                        c3,
                        c4
                );


        // -----------------------------------------------------
        // INFO BOX
        // -----------------------------------------------------

        infoBox =
                createInfoBox();


        content.getChildren().addAll(
                header,
                cardsGrid,
                infoBox
        );


        // -----------------------------------------------------
        // LOAD WATCHLIST
        // -----------------------------------------------------

        refreshWatchlist();


        // -----------------------------------------------------
        // SCROLL
        // -----------------------------------------------------

        ScrollPane scrollPane =
                new ScrollPane(
                        content
                );

        scrollPane.setFitToWidth(
                true
        );

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scrollPane.setStyle(
                "-fx-background-color: " +
                        BG +
                        ";" +
                "-fx-background: " +
                        BG +
                        ";" +
                "-fx-border-color: transparent;"
        );


        VBox mainContent =
                new VBox();

        mainContent.setStyle(
                "-fx-background-color: " +
                        BG +
                        ";"
        );

        VBox.setVgrow(
                scrollPane,
                Priority.ALWAYS
        );


        mainContent.getChildren().add(
                scrollPane
        );


        HBox root =
                new HBox();

        root.setStyle(
                "-fx-background-color: " +
                        BG +
                        ";"
        );

        HBox.setHgrow(
                mainContent,
                Priority.ALWAYS
        );


        root.getChildren().add(
                mainContent
        );


        VBox wrapper =
                new VBox(root);

        VBox.setVgrow(
                root,
                Priority.ALWAYS
        );


        return wrapper;
    }


    // =========================================================
    // REFRESH WATCHLIST
    // =========================================================

    private void refreshWatchlist() {

        cardsGrid
                .getChildren()
                .clear();


        BuyerModel buyer =
                buyerController.getBuyerById(
                        buyerId
                );


        if (buyer == null) {

            showEmptyState(
                    "Unable to load your watchlist."
            );

            return;
        }


        List<String> watchlistIds =
                buyer.getWatchlistIds();


        if (watchlistIds == null) {

            watchlistIds =
                    new ArrayList<>();
        }


        List<WatchlistItem> items =
                new ArrayList<>();


        // =====================================================
        // READ WATCHLIST
        // =====================================================

        for (String watchlistId :
                watchlistIds) {


            if (watchlistId == null ||
                    watchlistId.isBlank()) {

                continue;
            }


            // -------------------------------------------------
            // AUCTION
            // -------------------------------------------------

            if (watchlistId.startsWith(
                    AUCTION_PREFIX
            )) {

                String auctionId =
                        watchlistId.substring(
                                AUCTION_PREFIX.length()
                        );


                if (auctionId.isBlank()) {
                    continue;
                }


                AuctionModel auction =
                        auctionController.getAuction(
                                auctionId
                        );


                if (auction != null) {

                    items.add(
                            WatchlistItem.auction(
                                    auction
                            )
                    );
                }
            }


            // -------------------------------------------------
            // LISTING
            // -------------------------------------------------

            else if (
                    watchlistId.startsWith(
                            LISTING_PREFIX
                    )
            ) {

                String listingId =
                        watchlistId.substring(
                                LISTING_PREFIX.length()
                        );


                if (listingId.isBlank()) {
                    continue;
                }


                ListingModel listing =
                        listingsController.getByListingId(
                                listingId
                        );


                if (listing != null) {

                    items.add(
                            WatchlistItem.listing(
                                    listing
                            )
                    );
                }
            }


            // -------------------------------------------------
            // BACKWARD COMPATIBILITY
            // -------------------------------------------------
            /*
             * If you already have old watchlist entries
             * containing plain auction IDs, this will still
             * load them as auctions.
             */

            else {

                AuctionModel auction =
                        auctionController.getAuction(
                                watchlistId
                        );


                if (auction != null) {

                    items.add(
                            WatchlistItem.auction(
                                    auction
                            )
                    );
                }
            }
        }


        // =====================================================
        // COUNT
        // =====================================================

        countLabel.setText(
                items.size() +
                        "\nitems"
        );


        // =====================================================
        // EMPTY
        // =====================================================

        if (items.isEmpty()) {

            showEmptyState(
                    "Your watchlist is empty"
            );

            return;
        }


        // =====================================================
        // INFO BOX
        // =====================================================

        infoBox.setVisible(
                true
        );

        infoBox.setManaged(
                true
        );


        // =====================================================
        // CREATE CARDS
        // =====================================================

        for (int i = 0;
                i < items.size();
                i++) {


            WatchlistItem item =
                    items.get(i);


            int column =
                    i % 4;


            int row =
                    i / 4;


            VBox card =
                    item.isAuction()
                            ? createWatchlistCard(
                                    item.getAuction()
                            )
                            : createListingCard(
                                    item.getListing()
                            );


            cardsGrid.add(
                    card,
                    column,
                    row
            );
        }
    }


    // =========================================================
    // EMPTY STATE
    // =========================================================

    private void showEmptyState(
            String message) {

        infoBox.setVisible(
                false
        );

        infoBox.setManaged(
                false
        );


        VBox emptyBox =
                new VBox(12);

        emptyBox.setAlignment(
                Pos.CENTER
        );

        emptyBox.setPadding(
                new Insets(
                        100,
                        0,
                        100,
                        0
                )
        );


        Label heart =
                new Label("♡");

        heart.setStyle(
                "-fx-text-fill: " +
                        LIGHT_PURPLE +
                        ";" +
                "-fx-font-size: 65px;"
        );


        Label emptyTitle =
                new Label(
                        message
                );

        emptyTitle.setStyle(
                "-fx-text-fill: " +
                        WHITE +
                        ";" +
                "-fx-font-size: 24px;" +
                "-fx-font-weight: bold;"
        );


        Label emptyText =
                new Label(
                        "Like items from Auctions or Listings " +
                        "and they will appear here."
        );

        emptyText.setStyle(
                "-fx-text-fill: " +
                        MUTED +
                        ";" +
                "-fx-font-size: 15px;"
        );


        emptyBox.getChildren().addAll(
                heart,
                emptyTitle,
                emptyText
        );


        cardsGrid.add(
                emptyBox,
                0,
                0,
                4,
                1
        );
    }


    // =========================================================
    // HEADER
    // =========================================================

    private HBox createHeader() {

        VBox left =
                new VBox(6);


        Label title =
                new Label(
                        "Watchlist"
                );

        title.setStyle(
                "-fx-text-fill: " +
                        WHITE +
                        ";" +
                "-fx-font-size: 32px;" +
                "-fx-font-weight: bold;"
        );


        Label subtitle =
                new Label(
                        "Items you're keeping an eye on"
                );

        subtitle.setStyle(
                "-fx-text-fill: " +
                        WHITE +
                        ";" +
                "-fx-font-size: 16px;"
        );


        left.getChildren().addAll(
                title,
                subtitle
        );


        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );


        countLabel =
                new Label();

        countLabel.setAlignment(
                Pos.CENTER
        );

        countLabel.setPrefSize(
                100,
                74
        );

        countLabel.setStyle(
                "-fx-background-color: #35274A;" +
                "-fx-background-radius: 18;" +
                "-fx-text-fill: " +
                        WHITE +
                        ";" +
                "-fx-font-size: 16px;"
        );


        Button homePageButton =
                createProfileSquircleButton();


        homePageButton.setOnAction(
                e -> {

                    if (callback != null) {

                        callback.run();
                    }
                }
        );


        HBox header =
                new HBox(
                        18,
                        left,
                        spacer,
                        countLabel,
                        homePageButton
                );


        header.setAlignment(
                Pos.CENTER_LEFT
        );


        return header;
    }


    // =========================================================
    // HOUSE / HOME BUTTON
    // =========================================================

    private Button createProfileSquircleButton() {

        Button btn =
                new Button();


        btn.setPrefSize(
                48,
                48
        );

        btn.setMinSize(
                48,
                48
        );

        btn.setMaxSize(
                48,
                48
        );


        btn.setCursor(
                Cursor.HAND
        );


        btn.setStyle(
                "-fx-background-color: #21092B;" +
                "-fx-border-color: #532070;" +
                "-fx-border-width: 1.5;" +
                "-fx-border-radius: 16;" +
                "-fx-background-radius: 16;" +
                "-fx-alignment: center;"
        );


        // =====================================================
        // HOUSE FIGURE
        // =====================================================

        VBox houseFigure =
                new VBox(1);

        houseFigure.setAlignment(
                Pos.CENTER
        );


        Polygon roof =
                new Polygon(
                        0, 10,
                        12, 0,
                        24, 10
                );

        roof.setFill(
                Color.web("#E9D5FF")
        );


        Rectangle houseBody =
                new Rectangle(
                        20,
                        15
                );

        houseBody.setArcWidth(
                2
        );

        houseBody.setArcHeight(
                2
        );

        houseBody.setFill(
                Color.web("#E9D5FF")
        );


        Rectangle door =
                new Rectangle(
                        5,
                        9
                );

        door.setFill(
                Color.web("#FFFFFF")
        );


        StackPane houseBodyPane =
                new StackPane();


        houseBodyPane.getChildren().addAll(
                houseBody,
                door
        );


        StackPane.setAlignment(
                door,
                Pos.BOTTOM_CENTER
        );


        houseFigure.getChildren().addAll(
                roof,
                houseBodyPane
        );


        btn.setGraphic(
                houseFigure
        );


        return btn;
    }


    // =========================================================
    // INFO BOX
    // =========================================================

    private HBox createInfoBox() {

        HBox box =
                new HBox(10);


        box.setAlignment(
                Pos.CENTER_LEFT
        );


        box.setPadding(
                new Insets(
                        14,
                        20,
                        14,
                        20
                )
        );


        box.setStyle(
                "-fx-background-color: #211A29;" +
                "-fx-border-color: " +
                        BORDER +
                        ";" +
                "-fx-border-radius: 14;" +
                "-fx-background-radius: 14;"
        );


        Label heart =
                new Label("♡");


        heart.setStyle(
                "-fx-text-fill: " +
                        WHITE +
                        ";" +
                "-fx-font-size: 18px;"
        );


        Label text =
                new Label(
                        "Tap the heart icon on any card " +
                        "to remove it from your watchlist."
        );


        text.setStyle(
                "-fx-text-fill: " +
                        WHITE +
                        ";" +
                "-fx-font-size: 14px;"
        );


        box.getChildren().addAll(
                heart,
                text
        );


        return box;
    }


    // =========================================================
    // AUCTION CARD
    // =========================================================

    private VBox createWatchlistCard(
            AuctionModel auction) {

        VBox card =
                new VBox();


        card.setPrefHeight(
                360
        );


        card.setMaxWidth(
                Double.MAX_VALUE
        );


        card.setStyle(
                "-fx-background-color: " +
                        CARD +
                        ";" +
                "-fx-border-color: " +
                        BORDER +
                        ";" +
                "-fx-border-width: 1.2;" +
                "-fx-border-radius: 20;" +
                "-fx-background-radius: 20;"
        );


        // =====================================================
        // IMAGE SECTION
        // =====================================================

        StackPane imageSection =
                new StackPane();


        imageSection.setPrefHeight(
                180
        );

        imageSection.setMinHeight(
                180
        );

        imageSection.setMaxHeight(
                180
        );


        imageSection.setStyle(
                "-fx-background-color: #281D2C;" +
                "-fx-background-radius: 19 19 0 0;"
        );


        boolean imageLoaded =
                loadAuctionImage(
                        imageSection,
                        auction
                );


        if (!imageLoaded) {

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
                    180
            );


            fallback.setAlignment(
                    Pos.CENTER
            );


            fallback.setStyle(
                    "-fx-text-fill: #A56BFF;" +
                    "-fx-font-size: 17px;" +
                    "-fx-font-weight: bold;"
            );


            imageSection
                    .getChildren()
                    .add(
                            fallback
                    );
        }


        // =====================================================
        // STATUS
        // =====================================================

        Label statusLabel =
                new Label(
                        safe(
                                auction.getStatus()
                        )
                );


        statusLabel.setPadding(
                new Insets(
                        9,
                        15,
                        9,
                        15
                )
        );


        statusLabel.setStyle(
                "-fx-background-color: " +
                        getStatusColor(
                                auction.getStatus()
                        ) +
                        ";" +
                "-fx-background-radius: 10;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;"
        );


        StackPane.setAlignment(
                statusLabel,
                Pos.TOP_LEFT
        );


        StackPane.setMargin(
                statusLabel,
                new Insets(
                        12,
                        0,
                        0,
                        14
                )
        );


        // =====================================================
        // HEART
        // =====================================================

     Button heart =
        new Button("♥");

heart.setPrefSize(
        30,
        30
);

heart.setMinSize(
        30,
        30
);

heart.setMaxSize(
        30,
        30
);

heart.setCursor(
        Cursor.HAND
);

heart.setStyle(
        "-fx-background-color: #EF4444;" +
        "-fx-text-fill: white;" +
        "-fx-font-size: 13px;" +
        "-fx-background-radius: 15;"
);

heart.setOnAction(
        e -> removeFromWatchlist(
                AUCTION_PREFIX +
                        auction.getAuctionId()
        )
);

      

    StackPane.setAlignment(
        heart,
        Pos.TOP_RIGHT
);

StackPane.setMargin(
        heart,
        new Insets(
                12,
                14,
                0,
                0
        )
);


        imageSection
                .getChildren()
                .addAll(
                        statusLabel,
                        heart
                );


        // =====================================================
        // DETAILS
        // =====================================================

        VBox details =
                new VBox(9);


        details.setPadding(
                new Insets(
                        16,
                        16,
                        15,
                        16
                )
        );


        Label titleLabel =
                new Label(
                        safe(
                                auction.getAssetName()
                        )
                );


        titleLabel.setWrapText(
                true
        );


        titleLabel.setStyle(
                "-fx-text-fill: " +
                        WHITE +
                        ";" +
                "-fx-font-size: 18px;"
        );


        Label categoryLabel =
                new Label(
                        getCategoryLocation(
                                auction
                        )
                );


        categoryLabel.setStyle(
                "-fx-text-fill: " +
                        WHITE +
                        ";" +
                "-fx-font-size: 13px;"
        );


        Region line =
                new Region();


        line.setPrefHeight(
                1
        );


        line.setStyle(
                "-fx-background-color: #4B4551;"
        );


        Label bidTitle =
                new Label(
                        getBidLabel(
                                auction
                        )
                );


        bidTitle.setStyle(
                "-fx-text-fill: " +
                        WHITE +
                        ";" +
                "-fx-font-size: 10px;"
        );


        Label bidValue =
                new Label(
                        getBidValue(
                                auction
                        )
                );


        bidValue.setStyle(
                "-fx-text-fill: " +
                        WHITE +
                        ";" +
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );


        VBox bidBox =
                new VBox(
                        4,
                        bidTitle,
                        bidValue
                );


        Region spacer =
                new Region();


        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );


        Button actionButton =
                new Button(
                        getButtonText(
                                auction
                        )
                );


        actionButton.setPrefHeight(
                42
        );


        actionButton.setPrefWidth(
                100
        );


        actionButton.setStyle(
                "-fx-background-color: linear-gradient(" +
                        "to right, #6C2AA9, #8D49D2);" +
                "-fx-background-radius: 11;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;"
        );


        HBox bottom =
                new HBox(
                        10,
                        bidBox,
                        spacer,
                        actionButton
                );


        bottom.setAlignment(
                Pos.BOTTOM_LEFT
        );


        details.getChildren().addAll(
                titleLabel,
                categoryLabel,
                line,
                bottom
        );


        card.getChildren().addAll(
                imageSection,
                details
        );


        addCardHoverEffect(
                card
        );


        return card;
    }


    // =========================================================
    // LISTING CARD
    // =========================================================

    private VBox createListingCard(
            ListingModel listing) {

        VBox card =
                new VBox();


        card.setPrefHeight(
                360
        );


        card.setMaxWidth(
                Double.MAX_VALUE
        );


        card.setStyle(
                "-fx-background-color: " +
                        CARD +
                        ";" +
                "-fx-border-color: " +
                        BORDER +
                        ";" +
                "-fx-border-width: 1.2;" +
                "-fx-border-radius: 20;" +
                "-fx-background-radius: 20;"
        );


        // =====================================================
        // IMAGE
        // =====================================================

        StackPane imageSection =
                new StackPane();


        imageSection.setPrefHeight(
                180
        );

        imageSection.setMinHeight(
                180
        );

        imageSection.setMaxHeight(
                180
        );


        imageSection.setStyle(
                "-fx-background-color: #281D2C;" +
                "-fx-background-radius: 19 19 0 0;"
        );


        boolean imageLoaded =
                loadListingImage(
                        imageSection,
                        listing
                );


        if (!imageLoaded) {

            Label fallback =
                    new Label(
                            safe(
                                    listing.getAssetName()
                            )
                    );


            fallback.setWrapText(
                    true
            );


            fallback.setMaxWidth(
                    180
            );


            fallback.setAlignment(
                    Pos.CENTER
            );


            fallback.setStyle(
                    "-fx-text-fill: #A56BFF;" +
                    "-fx-font-size: 17px;" +
                    "-fx-font-weight: bold;"
            );


            imageSection
                    .getChildren()
                    .add(
                            fallback
                    );
        }


        // =====================================================
        // STATUS
        // =====================================================

        Label statusLabel =
                new Label(
                        "ACTIVE"
                );


        statusLabel.setPadding(
                new Insets(
                        9,
                        15,
                        9,
                        15
                )
        );


        statusLabel.setStyle(
                "-fx-background-color: #087F5B;" +
                "-fx-background-radius: 10;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;"
        );


        StackPane.setAlignment(
                statusLabel,
                Pos.TOP_LEFT
        );


        StackPane.setMargin(
                statusLabel,
                new Insets(
                        12,
                        0,
                        0,
                        14
                )
        );


        // =====================================================
        // HEART
        // =====================================================

     Button heart =
        new Button("♥");

heart.setPrefSize(
        30,
        30
);

heart.setMinSize(
        30,
        30
);

heart.setMaxSize(
        30,
        30
);

heart.setCursor(
        Cursor.HAND
);

heart.setStyle(
        "-fx-background-color: #EF4444;" +
        "-fx-text-fill: white;" +
        "-fx-font-size: 13px;" +
        "-fx-background-radius: 15;"
);

heart.setOnAction(
        e -> removeFromWatchlist(
                LISTING_PREFIX +
                        listing.getListingId()
        )
);


       StackPane.setAlignment(
        heart,
        Pos.TOP_RIGHT
);

StackPane.setMargin(
        heart,
        new Insets(
                12,
                14,
                0,
                0
        )
);


        imageSection
                .getChildren()
                .addAll(
                        statusLabel,
                        heart
                );


        // =====================================================
        // DETAILS
        // =====================================================

        VBox details =
                new VBox(9);


        details.setPadding(
                new Insets(
                        16,
                        16,
                        15,
                        16
                )
        );


        Label titleLabel =
                new Label(
                        safe(
                                listing.getAssetName()
                        )
                );


        titleLabel.setWrapText(
                true
        );


        titleLabel.setStyle(
                "-fx-text-fill: " +
                        WHITE +
                        ";" +
                "-fx-font-size: 18px;"
        );


        Label categoryLabel =
                new Label(
                        getListingCategoryLocation(
                                listing
                        )
                );


        categoryLabel.setStyle(
                "-fx-text-fill: " +
                        WHITE +
                        ";" +
                "-fx-font-size: 13px;"
        );


        Region line =
                new Region();


        line.setPrefHeight(
                1
        );


        line.setStyle(
                "-fx-background-color: #4B4551;"
        );


        Label priceTitle =
                new Label(
                        "PRICE"
                );


        priceTitle.setStyle(
                "-fx-text-fill: " +
                        WHITE +
                        ";" +
                "-fx-font-size: 10px;"
        );


        Label priceValue =
                new Label(
                        formatListingPrice(
                                listing
                        )
                );


        priceValue.setStyle(
                "-fx-text-fill: " +
                        WHITE +
                        ";" +
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );


        VBox priceBox =
                new VBox(
                        4,
                        priceTitle,
                        priceValue
                );


        Region spacer =
                new Region();


        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );


        Button viewButton =
                new Button(
                        "View"
                );


        viewButton.setPrefHeight(
                42
        );


        viewButton.setPrefWidth(
                100
        );


        viewButton.setStyle(
                "-fx-background-color: linear-gradient(" +
                        "to right, #6C2AA9, #8D49D2);" +
                "-fx-background-radius: 11;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;"
        );


        HBox bottom =
                new HBox(
                        10,
                        priceBox,
                        spacer,
                        viewButton
                );


        bottom.setAlignment(
                Pos.BOTTOM_LEFT
        );


        details.getChildren().addAll(
                titleLabel,
                categoryLabel,
                line,
                bottom
        );


        card.getChildren().addAll(
                imageSection,
                details
        );


        addCardHoverEffect(
                card
        );


        return card;
    }


    // =========================================================
    // REMOVE FROM WATCHLIST
    // =========================================================

    private void removeFromWatchlist(
            String watchlistId) {

        if (watchlistId == null ||
                watchlistId.isBlank()) {

            return;
        }


        BuyerModel buyer =
                buyerController.getBuyerById(
                        buyerId
                );


        if (buyer == null) {
            return;
        }


        List<String> watchlist =
                buyer.getWatchlistIds();


        if (watchlist == null) {
            return;
        }


        boolean removed =
                watchlist.remove(
                        watchlistId
                );


        if (!removed) {

            /*
             * Backward compatibility for old
             * plain auction IDs.
             */

            if (watchlistId.startsWith(
                    AUCTION_PREFIX
            )) {

                String auctionId =
                        watchlistId.substring(
                                AUCTION_PREFIX.length()
                        );


                removed =
                        watchlist.remove(
                                auctionId
                        );
            }
        }


        if (!removed) {
            return;
        }


        buyer.setWatchlistIds(
                watchlist
        );


        boolean updated =
                buyerController.updateBuyer(
                        buyer
                );


        if (updated) {

            refreshWatchlist();
        }
    }


    // =========================================================
    // AUCTION IMAGE
    // =========================================================

    private boolean loadAuctionImage(
            StackPane imageSection,
            AuctionModel auction) {

        List<String> urls =
                auction.getImageUrls();


        if (urls == null ||
                urls.isEmpty()) {

            return false;
        }


        String imageUrl =
                urls.get(0);


        if (imageUrl == null ||
                imageUrl.isBlank()) {

            return false;
        }


        try {

            Image image =
                    new Image(
                            imageUrl,
                            210,
                            155,
                            true,
                            true,
                            true
                    );


            if (image.isError()) {

                return false;
            }


            ImageView imageView =
                    new ImageView(
                            image
                    );


            imageView.setFitWidth(
                    210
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


            imageSection
                    .getChildren()
                    .add(
                            imageView
                    );


            return true;

        } catch (Exception e) {

            return false;
        }
    }


    // =========================================================
    // LISTING IMAGE
    // =========================================================

    private boolean loadListingImage(
            StackPane imageSection,
            ListingModel listing) {

        List<String> urls =
                listing.getImageUrls();


        if (urls == null ||
                urls.isEmpty()) {

            return false;
        }


        String imageUrl =
                urls.get(0);


        if (imageUrl == null ||
                imageUrl.isBlank()) {

            return false;
        }


        try {

            Image image =
                    new Image(
                            imageUrl,
                            210,
                            155,
                            true,
                            true,
                            true
                    );


            if (image.isError()) {

                return false;
            }


            ImageView imageView =
                    new ImageView(
                            image
                    );


            imageView.setFitWidth(
                    210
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


            imageSection
                    .getChildren()
                    .add(
                            imageView
                    );


            return true;

        } catch (Exception e) {

            return false;
        }
    }


    // =========================================================
    // CARD HOVER
    // =========================================================

    private void addCardHoverEffect(
            VBox card) {

        card.setOnMouseEntered(
                e ->
                        card.setStyle(
                                "-fx-background-color: #201928;" +
                                "-fx-border-color: #A05AE0;" +
                                "-fx-border-width: 1.5;" +
                                "-fx-border-radius: 20;" +
                                "-fx-background-radius: 20;" +
                                "-fx-effect: dropshadow(" +
                                "gaussian, rgba(141,73,210,0.32)," +
                                "16, 0, 0, 4);"
                        )
        );


        card.setOnMouseExited(
                e ->
                        card.setStyle(
                                "-fx-background-color: " +
                                        CARD +
                                        ";" +
                                "-fx-border-color: " +
                                        BORDER +
                                        ";" +
                                "-fx-border-width: 1.2;" +
                                "-fx-border-radius: 20;" +
                                "-fx-background-radius: 20;"
                        )
        );
    }


    // =========================================================
    // AUCTION CATEGORY + LOCATION
    // =========================================================

    private String getCategoryLocation(
            AuctionModel auction) {

        String category =
                safe(
                        auction.getCategory()
                );


        String city =
                safe(
                        auction.getCity()
                );


        String state =
                safe(
                        auction.getState()
                );


        String location =
                "";


        if (!city.isBlank() &&
                !state.isBlank()) {

            location =
                    city +
                    ", " +
                    state;

        } else if (!city.isBlank()) {

            location =
                    city;

        } else {

            location =
                    state;
        }


        if (!category.isBlank() &&
                !location.isBlank()) {

            return category +
                    " • " +
                    location;
        }


        if (!category.isBlank()) {

            return category;
        }


        return location;
    }


    // =========================================================
    // LISTING CATEGORY + LOCATION
    // =========================================================

    private String getListingCategoryLocation(
            ListingModel listing) {

        String category =
                safe(
                        listing.getCategory()
                );


        String city =
                safe(
                        listing.getCity()
                );


        String state =
                safe(
                        listing.getState()
                );


        String location =
                "";


        if (!city.isBlank() &&
                !state.isBlank()) {

            location =
                    city +
                    ", " +
                    state;

        } else if (!city.isBlank()) {

            location =
                    city;

        } else {

            location =
                    state;
        }


        if (!category.isBlank() &&
                !location.isBlank()) {

            return category +
                    " • " +
                    location;
        }


        if (!category.isBlank()) {

            return category;
        }


        return location;
    }


    // =========================================================
    // AUCTION BID LABEL
    // =========================================================

    private String getBidLabel(
            AuctionModel auction) {

        if ("Live".equalsIgnoreCase(
                auction.getStatus()
        )) {

            return "CURRENT BID";
        }


        return "STARTING PRICE";
    }


    // =========================================================
    // AUCTION BID VALUE
    // =========================================================

    private String getBidValue(
            AuctionModel auction) {

        String current =
                safe(
                        auction.getCurrentBid()
                );


        if (!current.isBlank()) {

            return "₹" +
                    current;
        }


        String starting =
                safe(
                        auction.getStartingPrice()
                );


        if (!starting.isBlank()) {

            return "₹" +
                    starting;
        }


        return "₹0";
    }


    // =========================================================
    // LISTING PRICE
    // =========================================================

    private String formatListingPrice(
            ListingModel listing) {

        String price =
                safe(
                        listing.getStartingPrice()
                );


        if (price.isBlank()) {

            return "₹0";
        }


        return "₹" +
                price;
    }


    // =========================================================
    // AUCTION BUTTON
    // =========================================================

    private String getButtonText(
            AuctionModel auction) {

        if ("Live".equalsIgnoreCase(
                auction.getStatus()
        )) {

            return "Bid Now";
        }


        if ("Scheduled".equalsIgnoreCase(
                auction.getStatus()
        )) {

            return "Notify";
        }


        return "View";
    }


    // =========================================================
    // STATUS COLOR
    // =========================================================

    private String getStatusColor(
            String status) {

        if ("Live".equalsIgnoreCase(
                status
        )) {

            return "#7136A0";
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


    // =========================================================
    // SAFE STRING
    // =========================================================

    private String safe(
            String value) {

        return value == null
                ? ""
                : value;
    }


    // =========================================================
    // WATCHLIST ITEM
    // =========================================================

    private static class WatchlistItem {

        private final AuctionModel auction;

        private final ListingModel listing;


        private WatchlistItem(
                AuctionModel auction,
                ListingModel listing) {

            this.auction = auction;

            this.listing = listing;
        }


        public static WatchlistItem auction(
                AuctionModel auction) {

            return new WatchlistItem(
                    auction,
                    null
            );
        }


        public static WatchlistItem listing(
                ListingModel listing) {

            return new WatchlistItem(
                    null,
                    listing
            );
        }


        public boolean isAuction() {

            return auction != null;
        }


        public AuctionModel getAuction() {

            return auction;
        }


        public ListingModel getListing() {

            return listing;
        }
    }
}