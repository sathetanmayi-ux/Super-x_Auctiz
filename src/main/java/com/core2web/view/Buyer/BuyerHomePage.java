package com.core2web.view.Buyer;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import com.core2web.controller.AuctionController;
import com.core2web.controller.BuyerController;
import com.core2web.controller.ListingsController;
import com.core2web.model.AuctionModel;
import com.core2web.model.BuyerModel;
import com.core2web.model.ListingModel;
import com.core2web.model.UserModel;
import com.core2web.view.SplashScreen;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

public class BuyerHomePage {

    // =========================================================
    // COLORS
    // =========================================================

    private static final String BG = "#18051F";
    private static final String DARK = "#0A0D18";
    private static final String CARD = "#111524";
    private static final String BORDER = "#292338";

    private static final String PURPLE = "#7020D5";
    private static final String PURPLE_LIGHT = "#C084FC";

    private static final String WHITE = "#FFFFFF";
    private static final String MUTED = "#AAA6B8";

    private static final String GREEN = "#5EE08C";
    private static final String RED = "#FF6478";


    // =========================================================
    // USER
    // =========================================================

    private final UserModel user;

    private final BuyerModel buyerModel;


    // =========================================================
    // CONTROLLERS
    // =========================================================

    private final BuyerController buyerController =
            new BuyerController();

    private final AuctionController auctionController =
            new AuctionController();

    private final ListingsController listingsController =
            new ListingsController();


    // =========================================================
    // UI COMPONENTS
    // =========================================================

    private final TextField searchField =
            new TextField();

    private final FlowPane auctionContainer =
            new FlowPane();

    private final FlowPane listingContainer =
            new FlowPane();


    // =========================================================
    // DATA
    // =========================================================

    private List<AuctionModel> allAuctions =
            new ArrayList<>();

    private List<ListingModel> allListings =
            new ArrayList<>();


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public BuyerHomePage(UserModel user) {

        this.user = user;

        buyerModel =
                buyerController.getBuyerByEmail(
                        user.getEmail()
                );
    }


    // =========================================================
    // MAIN SCENE
    // =========================================================

    public Scene getScene() {

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" +
                BG +
                ";"
        );


        // TOP BAR

        root.setTop(
                createTopBar()
        );


        // CONTENT

        VBox content =
                createContent();


        // SCROLL

        ScrollPane scroll =
                new ScrollPane(
                        content
                );

        scroll.setFitToWidth(true);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setStyle(
                "-fx-background-color:" +
                BG +
                ";" +
                "-fx-background:" +
                BG +
                ";" +
                "-fx-border-color:transparent;"
        );

        scroll.setPadding(
                new Insets(
                        20,
                        0,
                        0,
                        0
                )
        );


        root.setCenter(scroll);


        // LOAD DATA

        loadData();


        return new Scene(
                root,
                1366,
                768
        );
    }


    // =========================================================
    // TOP BAR
    // =========================================================

    private HBox createTopBar() {

        HBox top =
                new HBox();

        top.setPrefHeight(70);

        top.setPadding(
                new Insets(
                        0,
                        25,
                        0,
                        25
                )
        );

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        top.setStyle(
                "-fx-background-color:" +
                "linear-gradient(" +
                "to bottom," +
                "#2D1E36 0%," +
                "#18051F 55%," +
                "#02060E 100%);" +

                "-fx-border-color:" +
                BORDER +
                ";" +

                "-fx-border-width:0 0 1 0;"
        );


        // LOGO

        Label logo =
                new Label(
                        "◢ AUCTIZ"
                );

        logo.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:22px;" +
                "-fx-font-weight:bold;"
        );

        HBox.setMargin(
                logo,
                new Insets(
                        0,
                        30,
                        0,
                        0
                )
        );


        // HOME

        Label home =
                new Label(
                        "Home"
                );

        home.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;"
        );


        // SPACER

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );


        // WISHLIST

        Button wishlist =
                topButton(
                        "♡"
                );

        wishlist.setOnAction(
                e -> openWishlist()
        );


        // PROFILE

        Button profile =
                topButton(
                        "👤"
                );

        profile.setOnAction(
                e -> openProfile()
        );


        top.getChildren().addAll(
                logo,
                home,
                spacer,
                wishlist,
                profile
        );


        return top;
    }


    // =========================================================
    // TOP BUTTON
    // =========================================================

    private Button topButton(
            String text) {

        Button button =
                new Button(
                        text
                );

        button.setPrefSize(
                44,
                42
        );

        button.setStyle(
                "-fx-background-color:#131728;" +
                "-fx-border-color:#343A58;" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:18px;" +
                "-fx-cursor:hand;"
        );

        HBox.setMargin(
                button,
                new Insets(
                        0,
                        6,
                        0,
                        6
                )
        );


        return button;
    }


    // =========================================================
    // WISHLIST
    // =========================================================

    private void openWishlist() {

        BuyerWatchlist buyerWatchlist =
                new BuyerWatchlist(
                        buyerModel.getBuyerId()
                );


        BorderPane borderPane =
                new BorderPane();


        Runnable callback =
                () -> SplashScreen
                        .splashStage
                        .setScene(
                                getScene()
                        );


        buyerWatchlist.callback =
                callback;


        borderPane.setCenter(
                buyerWatchlist.getContent()
        );


        Scene scene =
                new Scene(
                        borderPane
                );


        SplashScreen
                .splashStage
                .setScene(scene);
    }


    // =========================================================
    // PROFILE
    // =========================================================

    private void openProfile() {

        BuyerDashboard dashboard =
                new BuyerDashboard(
                        buyerModel.getBuyerId()
                );


        SplashScreen
                .splashStage
                .setScene(
                        dashboard.getScene()
                );
    }


    // =========================================================
    // CONTENT
    // =========================================================

    private VBox createContent() {

        VBox content =
                new VBox(
                        25
                );

        content.setPadding(
                new Insets(
                        30,
                        45,
                        40,
                        45
                )
        );

        content.setStyle(
                "-fx-background-color:" +
                BG +
                ";"
        );


        // WELCOME

        VBox welcome =
                new VBox(
                        7
                );


        Label title =
                new Label(
                        "Welcome to AUCTIZ"
                );

        title.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:30px;" +
                "-fx-font-weight:bold;"
        );


        Label subtitle =
                new Label(
                        "Find assets, explore listings and participate in live auctions."
                );

        subtitle.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:14px;"
        );


        welcome.getChildren().addAll(
                title,
                subtitle
        );


        // SEARCH

        HBox searchBox =
                createSearchBox();


        // AUCTIONS

        Label auctionTitle =
                sectionTitle(
                        "AUCTIONS"
                );


        auctionContainer.setHgap(
                18
        );

        auctionContainer.setVgap(
                18
        );

        auctionContainer.setPrefWrapLength(
                1200
        );


        // LISTINGS

        Label listingTitle =
                sectionTitle(
                        "LATEST LISTINGS"
                );


        listingContainer.setHgap(
                18
        );

        listingContainer.setVgap(
                18
        );

        listingContainer.setPrefWrapLength(
                1200
        );


        content.getChildren().addAll(
                welcome,
                searchBox,
                auctionTitle,
                auctionContainer,
                listingTitle,
                listingContainer
        );


        return content;
    }


    // =========================================================
    // SEARCH BOX
    // =========================================================

    private HBox createSearchBox() {

        HBox box =
                new HBox(
                        10
                );

        box.setAlignment(
                Pos.CENTER_LEFT
        );


        searchField.setPromptText(
                "Search auctions and listings..."
        );

        searchField.setPrefHeight(
                48
        );

        searchField.setStyle(
                "-fx-background-color:#0A0D18;" +
                "-fx-border-color:#3B3150;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-text-fill:white;" +
                "-fx-prompt-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:14px;" +
                "-fx-padding:0 15px;"
        );


        HBox.setHgrow(
                searchField,
                Priority.ALWAYS
        );


        Button search =
                new Button(
                        "Search"
                );

        search.setPrefHeight(
                48
        );

        search.setPrefWidth(
                110
        );

        search.setStyle(
                "-fx-background-color:" +
                PURPLE +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:10;" +
                "-fx-cursor:hand;"
        );


        search.setOnAction(
                e -> performSearch()
        );

        searchField.setOnAction(
                e -> performSearch()
        );


        box.getChildren().addAll(
                searchField,
                search
        );


        return box;
    }


    // =========================================================
    // SECTION TITLE
    // =========================================================

    private Label sectionTitle(
            String text) {

        Label label =
                new Label(
                        text
                );

        label.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:17px;" +
                "-fx-font-weight:bold;"
        );


        return label;
    }


    // =========================================================
    // LOAD DATA
    // =========================================================

    private void loadData() {

        // -----------------------------------------------------
        // AUCTIONS
        // -----------------------------------------------------

        allAuctions =
                new ArrayList<>();


        List<AuctionModel> auctions =
                auctionController
                        .getAllAuctions();


        if (auctions != null) {

            for (AuctionModel auction :
                    auctions) {

                if (auction == null) {
                    continue;
                }


                // ONLY APPROVED AUCTIONS

                if (!"Approved".equalsIgnoreCase(
                        auction.getVerificationStatus())) {

                    continue;
                }


                // UPDATE SCHEDULED -> LIVE -> COMPLETED

                auctionController
                        .synchronizeStatus(
                                auction.getAuctionId()
                        );


                AuctionModel updated =
                        auctionController.getAuction(
                                auction.getAuctionId()
                        );


                if (updated == null) {
                    continue;
                }


                // ONLY UPCOMING AND LIVE

                if ("Scheduled".equalsIgnoreCase(
                        updated.getStatus())
                        ||
                        "Live".equalsIgnoreCase(
                                updated.getStatus())) {

                    allAuctions.add(
                            updated
                    );
                }
            }
        }


        // -----------------------------------------------------
        // LISTINGS
        // -----------------------------------------------------

        allListings =
                new ArrayList<>();


        List<ListingModel> listings =
                listingsController
                        .getByStatus(
                                "Active"
                        );


        if (listings != null) {

            for (ListingModel listing :
                    listings) {

                if (listing == null) {
                    continue;
                }


                // ONLY APPROVED LISTINGS

                if (!"Approved".equalsIgnoreCase(
                        listing.getVerificationStatus())) {

                    continue;
                }


                allListings.add(
                        listing
                );
            }
        }


        // -----------------------------------------------------
        // DISPLAY
        // -----------------------------------------------------

        displayAuctions(
                allAuctions
        );

        displayListings(
                allListings
        );
    }


    // =========================================================
    // SEARCH
    // =========================================================

    private void performSearch() {

        String search =
                searchField
                        .getText()
                        .trim()
                        .toLowerCase(
                                Locale.ROOT
                        );


        if (search.isEmpty()) {

            displayAuctions(
                    allAuctions
            );

            displayListings(
                    allListings
            );

            return;
        }


        List<AuctionModel> auctions =
                allAuctions
                        .stream()
                        .filter(
                                a ->
                                        matchesAuction(
                                                a,
                                                search
                                        )
                        )
                        .collect(
                                Collectors.toList()
                        );


        List<ListingModel> listings =
                allListings
                        .stream()
                        .filter(
                                l ->
                                        matchesListing(
                                                l,
                                                search
                                        )
                        )
                        .collect(
                                Collectors.toList()
                        );


        displayAuctions(
                auctions
        );

        displayListings(
                listings
        );
    }


    // =========================================================
    // MATCH AUCTION
    // =========================================================

    private boolean matchesAuction(
            AuctionModel auction,
            String search) {

        return contains(
                auction.getAssetName(),
                search
        )
        ||
        contains(
                auction.getCategory(),
                search
        )
        ||
        contains(
                auction.getCity(),
                search
        )
        ||
        contains(
                auction.getState(),
                search
        );
    }


    // =========================================================
    // MATCH LISTING
    // =========================================================

    private boolean matchesListing(
            ListingModel listing,
            String search) {

        return contains(
                listing.getAssetName(),
                search
        )
        ||
        contains(
                listing.getCategory(),
                search
        )
        ||
        contains(
                listing.getCity(),
                search
        )
        ||
        contains(
                listing.getState(),
                search
        );
    }


    // =========================================================
    // CONTAINS
    // =========================================================

    private boolean contains(
            String value,
            String search) {

        return value != null
                &&
                value.toLowerCase(
                        Locale.ROOT
                ).contains(
                        search
                );
    }


    // =========================================================
    // DISPLAY AUCTIONS
    // =========================================================

    private void displayAuctions(
            List<AuctionModel> auctions) {

        auctionContainer
                .getChildren()
                .clear();


        if (auctions == null ||
                auctions.isEmpty()) {

            auctionContainer
                    .getChildren()
                    .add(
                            emptyMessage(
                                    "No upcoming or live auctions found."
                            )
                    );

            return;
        }


        for (AuctionModel auction :
                auctions) {

            auctionContainer
                    .getChildren()
                    .add(
                            createAuctionCard(
                                    auction
                            )
                    );
        }
    }


    // =========================================================
    // DISPLAY LISTINGS
    // =========================================================

    private void displayListings(
            List<ListingModel> listings) {

        listingContainer
                .getChildren()
                .clear();


        if (listings == null ||
                listings.isEmpty()) {

            listingContainer
                    .getChildren()
                    .add(
                            emptyMessage(
                                    "No active listings found."
                            )
                    );

            return;
        }


        for (ListingModel listing :
                listings) {

            listingContainer
                    .getChildren()
                    .add(
                            createListingCard(
                                    listing
                            )
                    );
        }
    }


    // =========================================================
    // AUCTION CARD
    // =========================================================

    private VBox createAuctionCard(
            AuctionModel auction) {

        VBox card =
                new VBox();


        card.setPrefWidth(
                285
        );

        card.setMaxWidth(
                285
        );


        card.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:13;" +
                "-fx-background-radius:13;" +
                "-fx-cursor:hand;"
        );


        // IMAGE

        StackPane image =
                createImage(
                        auction.getImageUrls(),
                        285,
                        160
                );


        // STATUS

        boolean isLive =
                "Live".equalsIgnoreCase(
                        auction.getStatus()
                );


        Label statusLabel =
                new Label(
                        isLive
                                ? "● LIVE"
                                : "● UPCOMING"
                );


        if (isLive) {

            statusLabel.setStyle(
                    "-fx-background-color:#31111A;" +
                    "-fx-text-fill:" +
                    RED +
                    ";" +
                    "-fx-font-size:10px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:6;" +
                    "-fx-padding:5 9 5 9;"
            );

        } else {

            statusLabel.setStyle(
                    "-fx-background-color:#2D2140;" +
                    "-fx-text-fill:" +
                    PURPLE_LIGHT +
                    ";" +
                    "-fx-font-size:10px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:6;" +
                    "-fx-padding:5 9 5 9;"
            );
        }


        StackPane.setAlignment(
                statusLabel,
                Pos.TOP_LEFT
        );

        StackPane.setMargin(
                statusLabel,
                new Insets(
                        10
                )
        );


        image.getChildren()
                .add(
                        statusLabel
                );


        // DETAILS

        VBox details =
                new VBox(
                        8
                );

        details.setPadding(
                new Insets(
                        15
                )
        );


        Label name =
                cardTitle(
                        auction.getAssetName()
                );


        Label category =
                smallLabel(
                        auction.getCategory()
                );


        Label location =
                smallLabel(
                        location(
                                auction.getCity(),
                                auction.getState()
                        )
                );


        // PRICE

        String displayedPrice =
                isLive
                        ? safe(
                                auction.getCurrentBid(),
                                auction.getStartingPrice()
                        )
                        : safe(
                                auction.getStartingPrice(),
                                "0"
                        );


        Label price =
                new Label(
                        "₹ " +
                        displayedPrice
                );


        price.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;"
        );


        Label priceTitle =
                smallLabel(
                        isLive
                                ? "Current Bid"
                                : "Starting Price"
                );


        // VIEW BUTTON

        Button view =
                new Button(
                        "View Auction →"
                );


        view.setStyle(
                "-fx-background-color:" +
                PURPLE +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:7;" +
                "-fx-cursor:hand;"
        );


        view.setOnAction(
                e -> {

                    // Prevent card click
                    e.consume();

                    openAuction(
                            auction
                    );
                }
        );


        // BOTTOM

        HBox bottom =
                new HBox();


        bottom.setAlignment(
                Pos.CENTER_LEFT
        );


        VBox priceInfo =
                new VBox(
                        priceTitle,
                        price
                );


        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );


        bottom.getChildren().addAll(
                priceInfo,
                spacer,
                view
        );


        details.getChildren().addAll(
                name,
                category,
                location,
                bottom
        );


        card.getChildren().addAll(
                image,
                details
        );


        // ENTIRE CARD CLICKABLE

        card.setOnMouseClicked(
                e -> openAuction(
                        auction
                )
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


        card.setPrefWidth(
                285
        );

        card.setMaxWidth(
                285
        );


        card.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:13;" +
                "-fx-background-radius:13;" +
                "-fx-cursor:hand;"
        );


        // IMAGE

        StackPane image =
                createImage(
                        listing.getImageUrls(),
                        285,
                        160
                );


        // ACTIVE LABEL

        Label active =
                new Label(
                        "ACTIVE"
                );


        active.setStyle(
                "-fx-background-color:#123629;" +
                "-fx-text-fill:" +
                GREEN +
                ";" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:6;" +
                "-fx-padding:5 9 5 9;"
        );


        StackPane.setAlignment(
                active,
                Pos.TOP_LEFT
        );

        StackPane.setMargin(
                active,
                new Insets(
                        10
                )
        );


        image.getChildren()
                .add(
                        active
                );


        // DETAILS

        VBox details =
                new VBox(
                        8
                );

        details.setPadding(
                new Insets(
                        15
                )
        );


        Label name =
                cardTitle(
                        listing.getAssetName()
                );


        Label category =
                smallLabel(
                        listing.getCategory()
                );


        Label location =
                smallLabel(
                        location(
                                listing.getCity(),
                                listing.getState()
                        )
                );


        Label price =
                new Label(
                        "₹ " +
                        safe(
                                listing.getStartingPrice(),
                                "0"
                        )
                );


        price.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;"
        );


        // VIEW BUTTON

        Button view =
                new Button(
                        "View Listing →"
                );


        view.setStyle(
                "-fx-background-color:#25153A;" +
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;" +
                "-fx-border-color:#4A2B69;" +
                "-fx-border-radius:7;" +
                "-fx-background-radius:7;" +
                "-fx-cursor:hand;"
        );


        view.setOnAction(
                e -> {

                    e.consume();

                    openListing(
                            listing.getListingId()
                    );
                }
        );


        // BOTTOM

        HBox bottom =
                new HBox();


        bottom.setAlignment(
                Pos.CENTER_LEFT
        );


        VBox priceInfo =
                new VBox(
                        smallLabel(
                                "Starting Price"
                        ),
                        price
                );


        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );


        bottom.getChildren().addAll(
                priceInfo,
                spacer,
                view
        );


        details.getChildren().addAll(
                name,
                category,
                location,
                bottom
        );


        card.getChildren().addAll(
                image,
                details
        );


        // ENTIRE CARD CLICKABLE

        card.setOnMouseClicked(
                e -> openListing(
                        listing.getListingId()
                )
        );


        addCardHoverEffect(
                card
        );


        return card;
    }


    // =========================================================
    // IMAGE
    // =========================================================

    private StackPane createImage(
            List<String> urls,
            double width,
            double height) {

        StackPane container =
                new StackPane();


        container.setPrefSize(
                width,
                height
        );


        container.setStyle(
                "-fx-background-color:#0A0D18;"
        );


        if (urls != null &&
                !urls.isEmpty() &&
                urls.get(0) != null &&
                !urls.get(0).isBlank()) {

            try {

                Image image =
                        new Image(
                                urls.get(0),
                                width,
                                height,
                                false,
                                true,
                                true
                        );


                ImageView imageView =
                        new ImageView(
                                image
                        );


                imageView.setFitWidth(
                        width
                );

                imageView.setFitHeight(
                        height
                );

                imageView.setPreserveRatio(
                        false
                );


                Rectangle clip =
                        new Rectangle(
                                width,
                                height
                        );


                clip.setArcWidth(
                        26
                );

                clip.setArcHeight(
                        26
                );


                imageView.setClip(
                        clip
                );


                container.getChildren()
                        .add(
                                imageView
                        );


                return container;

            } catch (Exception e) {

                System.out.println(
                        "Unable to load image: " +
                        e.getMessage()
                );
            }
        }


        Label placeholder =
                new Label(
                        "▣"
                );


        placeholder.setStyle(
                "-fx-text-fill:#4A4160;" +
                "-fx-font-size:42px;"
        );


        container.getChildren()
                .add(
                        placeholder
                );


        return container;
    }


    // =========================================================
    // CARD HOVER
    // =========================================================

    private void addCardHoverEffect(
            VBox card) {

        card.setOnMouseEntered(
                e -> card.setStyle(
                        "-fx-background-color:#171B2B;" +
                        "-fx-border-color:" +
                        PURPLE +
                        ";" +
                        "-fx-border-radius:13;" +
                        "-fx-background-radius:13;" +
                        "-fx-cursor:hand;"
                )
        );


        card.setOnMouseExited(
                e -> card.setStyle(
                        "-fx-background-color:" +
                        CARD +
                        ";" +
                        "-fx-border-color:" +
                        BORDER +
                        ";" +
                        "-fx-border-radius:13;" +
                        "-fx-background-radius:13;" +
                        "-fx-cursor:hand;"
                )
        );
    }


    // =========================================================
    // OPEN AUCTION DETAILS
    // =========================================================

    private void openAuction(
            AuctionModel auction) {

        if (auction == null) {
            return;
        }


        AuctionDetails details =
                new AuctionDetails(
                        auction.getAuctionId(),
                        buyerModel.getBuyerId(),user
                );


        Scene scene =
                details.getScene();


        if (scene != null) {

            SplashScreen
                    .splashStage
                    .setScene(
                            scene
                    );
        }
    }


    // =========================================================
    // OPEN LISTING DETAILS
    // =========================================================

    private void openListing(
            String listingId) {

        if (listingId == null ||
                listingId.isBlank()) {

            return;
        }


        ListingDetails details =
                new ListingDetails(
                        listingId,
                        buyerModel.getBuyerId(),
                        user
                );


        Scene scene =
                details.getScene();


        if (scene != null) {

            SplashScreen
                    .splashStage
                    .setScene(
                            scene
                    );
        }
    }


    // =========================================================
    // CARD TITLE
    // =========================================================

    private Label cardTitle(
            String text) {

        Label label =
                new Label(
                        safe(
                                text,
                                "Asset"
                        )
                );


        label.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;"
        );


        return label;
    }


    // =========================================================
    // SMALL LABEL
    // =========================================================

    private Label smallLabel(
            String text) {

        Label label =
                new Label(
                        safe(
                                text,
                                "-"
                        )
                );


        label.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:11px;"
        );


        return label;
    }


    // =========================================================
    // EMPTY MESSAGE
    // =========================================================

    private Label emptyMessage(
            String text) {

        Label label =
                new Label(
                        text
                );


        label.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:13px;"
        );


        return label;
    }


    // =========================================================
    // LOCATION
    // =========================================================

    private String location(
            String city,
            String state) {

        if (city == null ||
                city.isBlank()) {

            return safe(
                    state,
                    "Location unavailable"
            );
        }


        if (state == null ||
                state.isBlank()) {

            return city;
        }


        return city +
                ", " +
                state;
    }


    // =========================================================
    // SAFE STRING
    // =========================================================

    private String safe(
            String value,
            String fallback) {

        return value == null ||
                value.isBlank()
                ? fallback
                : value;
    }
}