package com.core2web.view.buyer;

import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.controller.BuyerController;
import com.core2web.model.AuctionModel;
import com.core2web.model.BuyerModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class BuyerWatchlist {

    private static final String BG = "#3A0750";
    private static final String CARD = "#191522";
    private static final String BORDER = "#7136A0";
    private static final String WHITE = "#F4F1F6";
    private static final String MUTED = "#B8AEC0";
    private static final String LIGHT_PURPLE = "#A56BFF";
    private static final String SIDEBAR_CARD = "#21182A";

    private final String buyerId;

    private final BuyerController buyerController =
            new BuyerController();

    private final AuctionController auctionController =
            new AuctionController();

    private GridPane cardsGrid;
    private Label countLabel;
    private HBox infoBox;

    public BuyerWatchlist(String buyerId) {
        this.buyerId = buyerId;
    }

    public VBox getContent() {

        StackPane sideBarStackPane =
                createSidebar();

        HBox topBar =
                createTopBar();

        VBox content =
                new VBox(18);

        content.setPadding(
                new Insets(30, 30, 28, 30)
        );

        content.setStyle(
                "-fx-background-color: " +
                        BG + ";"
        );

        HBox header =
                createHeader();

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

        cardsGrid.getColumnConstraints()
                .addAll(
                        c1,
                        c2,
                        c3,
                        c4
                );

        infoBox =
                createInfoBox();

        content.getChildren().addAll(
                header,
                cardsGrid,
                infoBox
        );

        refreshWatchlist();

        ScrollPane scrollPane =
                new ScrollPane(content);

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scrollPane.setStyle(
                "-fx-background-color: " +
                        BG + ";" +
                "-fx-background: " +
                        BG + ";" +
                "-fx-border-color: transparent;"
        );

        VBox mainContent =
                new VBox();

        mainContent.setStyle(
                "-fx-background-color: " +
                        BG + ";"
        );

        VBox.setVgrow(
                scrollPane,
                Priority.ALWAYS
        );

        mainContent.getChildren().addAll(
                topBar,
                scrollPane
        );

        HBox root =
                new HBox();

        root.setStyle(
                "-fx-background-color: " +
                        BG + ";"
        );

        HBox.setHgrow(
                mainContent,
                Priority.ALWAYS
        );

        root.getChildren().addAll(
                sideBarStackPane,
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

    private void refreshWatchlist() {

        cardsGrid.getChildren().clear();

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

        List<AuctionModel> auctions =
                new ArrayList<>();

        for (String auctionId :
                watchlistIds) {

            if (auctionId == null ||
                    auctionId.isBlank()) {

                continue;
            }

            AuctionModel auction =
                    auctionController.getAuction(
                            auctionId
                    );

            if (auction != null) {
                auctions.add(auction);
            }
        }

        countLabel.setText(
                auctions.size() +
                        "\nitems"
        );

        if (auctions.isEmpty()) {

            showEmptyState(
                    "Your watchlist is empty"
            );

            return;
        }

        infoBox.setVisible(true);
        infoBox.setManaged(true);

        for (int i = 0;
                i < auctions.size();
                i++) {

            AuctionModel auction =
                    auctions.get(i);

            int column =
                    i % 4;

            int row =
                    i / 4;

            cardsGrid.add(
                    createWatchlistCard(
                            auction
                    ),
                    column,
                    row
            );
        }
    }

    private void showEmptyState(
            String message) {

        infoBox.setVisible(false);
        infoBox.setManaged(false);

        VBox emptyBox =
                new VBox(12);

        emptyBox.setAlignment(
                Pos.CENTER
        );

        emptyBox.setPadding(
                new Insets(100, 0, 100, 0)
        );

        Label heart =
                new Label("♡");

        heart.setStyle(
                "-fx-text-fill: " +
                        LIGHT_PURPLE + ";" +
                "-fx-font-size: 65px;"
        );

        Label emptyTitle =
                new Label(
                        message
                );

        emptyTitle.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 24px;" +
                "-fx-font-weight: bold;"
        );

        Label emptyText =
                new Label(
                        "Like items from Auctions and they will appear here."
                );

        emptyText.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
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

    private HBox createTopBar() {

        HBox topBar =
                new HBox();

        topBar.setPrefHeight(75);
        topBar.setMinHeight(75);
        topBar.setMaxHeight(75);

        topBar.setAlignment(
                Pos.CENTER_LEFT
        );

        topBar.setPadding(
                new Insets(0, 30, 0, 20)
        );

        topBar.setStyle("""
                -fx-background-color: linear-gradient(
                    to bottom,
                    #2D1E36 0%,
                    #18051F 55%,
                    #02060E 100%
                );
                -fx-border-color: #3A0750;
                -fx-border-width: 0 0 1 0;
                """);

        Label title =
                new Label(
                        "Buyer Portal"
                );

        title.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 22px;" +
                "-fx-font-weight: bold;"
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Circle onlineDot =
                new Circle(
                        4,
                        Color.web("#58D89B")
                );

        Label online =
                new Label("Online");

        online.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 14px;"
        );

        HBox onlineBox =
                new HBox(
                        7,
                        onlineDot,
                        online
                );

        onlineBox.setAlignment(
                Pos.CENTER
        );

        topBar.getChildren().addAll(
                title,
                spacer,
                onlineBox
        );

        return topBar;
    }

    private HBox createHeader() {

        VBox left =
                new VBox(6);

        Label title =
                new Label("Watchlist");

        title.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 32px;" +
                "-fx-font-weight: bold;"
        );

        Label subtitle =
                new Label(
                        "Items you're keeping an eye on"
                );

        subtitle.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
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
                        WHITE + ";" +
                "-fx-font-size: 16px;"
        );

        HBox filterBox =
                new HBox();

        filterBox.setAlignment(
                Pos.CENTER_LEFT
        );

        filterBox.setPrefSize(
                215,
                68
        );

        filterBox.setPadding(
                new Insets(0, 18, 0, 18)
        );

        filterBox.setStyle(
                "-fx-background-color: #211425;" +
                "-fx-border-color: " +
                        BORDER + ";" +
                "-fx-border-radius: 17;" +
                "-fx-background-radius: 17;"
        );

        Label filterText =
                new Label(
                        "Ending soon"
                );

        filterText.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 15px;"
        );

        Region filterSpacer =
                new Region();

        HBox.setHgrow(
                filterSpacer,
                Priority.ALWAYS
        );

        Label arrow =
                new Label("⌄");

        arrow.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 17px;"
        );

        filterBox.getChildren().addAll(
                filterText,
                filterSpacer,
                arrow
        );

        HBox header =
                new HBox(
                        18,
                        left,
                        spacer,
                        countLabel,
                        filterBox
                );

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        return header;
    }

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
                        BORDER + ";" +
                "-fx-border-radius: 14;" +
                "-fx-background-radius: 14;"
        );

        Label heart =
                new Label("♡");

        heart.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 18px;"
        );

        Label text =
                new Label(
                        "Tap the heart icon on any card to remove it from your watchlist."
                );

        text.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 14px;"
        );

        box.getChildren().addAll(
                heart,
                text
        );

        return box;
    }

    private VBox createWatchlistCard(
            AuctionModel auction) {

        VBox card =
                new VBox();

        card.setPrefHeight(360);

        card.setMaxWidth(
                Double.MAX_VALUE
        );

        card.setStyle(
                "-fx-background-color: " +
                        CARD + ";" +
                "-fx-border-color: " +
                        BORDER + ";" +
                "-fx-border-width: 1.2;" +
                "-fx-border-radius: 20;" +
                "-fx-background-radius: 20;"
        );

        StackPane imageSection =
                new StackPane();

        imageSection.setPrefHeight(180);
        imageSection.setMinHeight(180);
        imageSection.setMaxHeight(180);

        imageSection.setStyle(
                "-fx-background-color: #281D2C;" +
                "-fx-background-radius: 19 19 0 0;"
        );

        boolean imageLoaded =
                loadImage(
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

            fallback.setWrapText(true);
            fallback.setMaxWidth(180);
            fallback.setAlignment(
                    Pos.CENTER
            );

            fallback.setStyle(
                    "-fx-text-fill: #A56BFF;" +
                    "-fx-font-size: 17px;" +
                    "-fx-font-weight: bold;"
            );

            imageSection.getChildren().add(
                    fallback
            );
        }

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

        Button heart =
                new Button("♥");

        heart.setPrefSize(
                48,
                48
        );

        heart.setStyle(
                "-fx-background-color: linear-gradient(" +
                        "to bottom right, #8F56D8, #54269D);" +
                "-fx-background-radius: 50%;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 19px;"
        );

        heart.setOnAction(
                e ->
                        removeFromWatchlist(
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

        imageSection.getChildren().addAll(
                statusLabel,
                heart
        );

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

        titleLabel.setWrapText(true);

        titleLabel.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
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
                        WHITE + ";" +
                "-fx-font-size: 13px;"
        );

        Region line =
                new Region();

        line.setPrefHeight(1);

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
                        WHITE + ";" +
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
                        WHITE + ";" +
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

        actionButton.setPrefHeight(42);
        actionButton.setPrefWidth(100);

        actionButton.setStyle(
                "-fx-background-color: linear-gradient(" +
                        "to right, #6C2AA9, #8D49D2);" +
                "-fx-background-radius: 11;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;"
        );

        actionButton.setOnAction(
                e -> {

                    if (
                            "Live".equalsIgnoreCase(
                                    auction.getStatus()
                            )
                    ) {

                        actionButton.setText(
                                "Bid Now"
                        );

                    } else {

                        actionButton.setText(
                                "Notify"
                        );
                    }
                }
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
                                        CARD + ";" +
                                "-fx-border-color: " +
                                        BORDER + ";" +
                                "-fx-border-width: 1.2;" +
                                "-fx-border-radius: 20;" +
                                "-fx-background-radius: 20;"
                        )
        );

        return card;
    }

    private boolean loadImage(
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
                    new ImageView(image);

            imageView.setFitWidth(210);
            imageView.setFitHeight(155);
            imageView.setPreserveRatio(true);
            imageView.setSmooth(true);

            imageSection.getChildren().add(
                    imageView
            );

            return true;

        } catch (Exception e) {

            return false;
        }
    }

    private void removeFromWatchlist(
            String auctionId) {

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
                        auctionId
                );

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

        String location = "";

        if (!city.isBlank() &&
                !state.isBlank()) {

            location =
                    city + ", " + state;

        } else if (!city.isBlank()) {

            location = city;

        } else {

            location = state;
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

    private String getBidLabel(
            AuctionModel auction) {

        if ("Live".equalsIgnoreCase(
                auction.getStatus())) {

            return "CURRENT BID";
        }

        return "STARTING PRICE";
    }

    private String getBidValue(
            AuctionModel auction) {

        String current =
                safe(
                        auction.getCurrentBid()
                );

        if (!current.isBlank()) {

            return "₹" + current;
        }

        String starting =
                safe(
                        auction.getStartingPrice()
                );

        if (!starting.isBlank()) {

            return "₹" + starting;
        }

        return "₹0";
    }

    private String getButtonText(
            AuctionModel auction) {

        if ("Live".equalsIgnoreCase(
                auction.getStatus())) {

            return "Bid Now";
        }

        if ("Scheduled".equalsIgnoreCase(
                auction.getStatus())) {

            return "Notify";
        }

        return "View";
    }

    private String getStatusColor(
            String status) {

        if ("Live".equalsIgnoreCase(
                status)) {

            return "#7136A0";
        }

        if ("Scheduled".equalsIgnoreCase(
                status)) {

            return "#8A641C";
        }

        if ("Completed".equalsIgnoreCase(
                status)) {

            return "#365C49";
        }

        if ("Cancelled".equalsIgnoreCase(
                status)) {

            return "#71343D";
        }

        return "#7136A0";
    }

    private StackPane createSidebar() {

        VBox sidebar =
                new VBox(12);

        sidebar.setPrefWidth(248);
        sidebar.setMinWidth(248);

        sidebar.setPadding(
                new Insets(
                        24,
                        10,
                        12,
                        8
                )
        );

        StackPane sideBarStackPane =
                new StackPane(sidebar);

        sideBarStackPane.setPrefWidth(248);
        sideBarStackPane.setMinWidth(248);

        sideBarStackPane.setStyle("""
                -fx-background-color: linear-gradient(
                    to bottom,
                    #02060E 0%,
                    #18051F 45%,
                    #2D1E36 100%
                );
                -fx-border-color: #3A0750;
                -fx-border-width: 0 1 0 0;
                """);

        Label diamond =
                new Label("◆");

        diamond.setStyle(
                "-fx-text-fill: #A56BFF;" +
                "-fx-font-size: 24px;"
        );

        Label logo =
                new Label("AUCTIZ");

        logo.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 25px;" +
                "-fx-font-weight: bold;"
        );

        HBox logoBox =
                new HBox(
                        10,
                        diamond,
                        logo
                );

        logoBox.setAlignment(
                Pos.CENTER_LEFT
        );

        logoBox.setPadding(
                new Insets(
                        0,
                        12,
                        32,
                        12
                )
        );

        HBox dashboard =
                createMenuItem(
                        "⌂",
                        "Dashboard",
                        false
                );

        HBox auctions =
                createMenuItem(
                        "⚒",
                        "Auctions",
                        false
                );

        HBox watchlist =
                createMenuItem(
                        "☆",
                        "Watchlist",
                        true
                );

        HBox wallet =
                createMenuItem(
                        "₹",
                        "Wallet",
                        false
                );

        HBox profile =
                createMenuItem(
                        "♙",
                        "Profile",
                        false
                );

        HBox settings =
                createMenuItem(
                        "⚙",
                        "Settings",
                        false
                );

        sidebar.getChildren().addAll(
                logoBox,
                dashboard,
                auctions,
                watchlist,
                wallet,
                profile,
                settings
        );

        Region spacer =
                new Region();

        VBox.setVgrow(
                spacer,
                Priority.ALWAYS
        );

        BuyerModel buyer =
                buyerController.getBuyerById(
                        buyerId
                );

        String name =
                buyer == null
                        ? "Buyer"
                        : safe(
                                buyer.getFullName()
                        );

        String initial =
                name.isBlank()
                        ? "B"
                        : name.substring(
                                0,
                                1
                        ).toUpperCase();

        VBox userBox =
                new VBox(9);

        userBox.setPadding(
                new Insets(
                        16,
                        20,
                        16,
                        20
                )
        );

        userBox.setStyle(
                "-fx-background-color: " +
                        SIDEBAR_CARD +
                        ";" +
                "-fx-border-color: " +
                        BORDER +
                        ";" +
                "-fx-border-radius: 18;" +
                "-fx-background-radius: 18;"
        );

        Circle avatarCircle =
                new Circle(
                        25,
                        Color.web("#7136A0")
                );

        Label avatarLetter =
                new Label(initial);

        avatarLetter.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;"
        );

        StackPane avatar =
                new StackPane(
                        avatarCircle,
                        avatarLetter
                );

        Label userName =
                new Label(name);

        userName.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 16px;" +
                "-fx-font-weight: bold;"
        );

        Label role =
                new Label(
                        "Buyer Account"
                );

        role.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 13px;"
        );

        VBox userDetails =
                new VBox(
                        4,
                        userName,
                        role
                );

        HBox userTop =
                new HBox(
                        12,
                        avatar,
                        userDetails
                );

        userTop.setAlignment(
                Pos.CENTER_LEFT
        );

        HBox onlineBox =
                new HBox(6);

        Circle dot =
                new Circle(
                        3,
                        Color.web("#58D89B")
                );

        Label online =
                new Label("Online");

        online.setStyle(
                "-fx-text-fill: #58D89B;" +
                "-fx-font-size: 13px;"
        );

        onlineBox.getChildren().addAll(
                dot,
                online
        );

        userBox.getChildren().addAll(
                userTop,
                onlineBox
        );

        Label logout =
                new Label(
                        "↪  Logout"
                );

        logout.setPadding(
                new Insets(
                        12,
                        20,
                        10,
                        20
                )
        );

        logout.setStyle(
                "-fx-text-fill: #F2A1B5;" +
                "-fx-font-size: 16px;" +
                "-fx-font-weight: bold;"
        );

        sidebar.getChildren().addAll(
                spacer,
                userBox,
                logout
        );

        return sideBarStackPane;
    }

    private HBox createMenuItem(
            String icon,
            String text,
            boolean active) {

        Label iconLabel =
                new Label(icon);

        iconLabel.setPrefWidth(28);

        iconLabel.setStyle(
                "-fx-text-fill: " +
                        (active
                                ? WHITE
                                : MUTED) +
                        ";" +
                "-fx-font-size: 17px;"
        );

        Label textLabel =
                new Label(text);

        textLabel.setStyle(
                "-fx-text-fill: " +
                        (active
                                ? WHITE
                                : MUTED) +
                        ";" +
                "-fx-font-size: 17px;" +
                (
                        active
                                ? "-fx-font-weight: bold;"
                                : ""
                )
        );

        HBox item =
                new HBox(
                        12,
                        iconLabel,
                        textLabel
                );

        item.setAlignment(
                Pos.CENTER_LEFT
        );

        item.setPrefHeight(54);

        item.setMaxWidth(
                Double.MAX_VALUE
        );

        item.setPadding(
                new Insets(
                        0,
                        18,
                        0,
                        18
                )
        );

        if (active) {

            item.setStyle(
                    "-fx-background-color: linear-gradient(" +
                            "to right, #6E2A9E, #8B329B);" +
                    "-fx-background-radius: 17;"
            );

        } else {

            item.setStyle(
                    "-fx-background-color: transparent;"
            );

            item.setOnMouseEntered(
                    e ->
                            item.setStyle(
                                    "-fx-background-color: #211425;" +
                                    "-fx-background-radius: 17;"
                            )
            );

            item.setOnMouseExited(
                    e ->
                            item.setStyle(
                                    "-fx-background-color: transparent;"
                            )
            );
        }

        return item;
    }

    private String safe(
            String value) {

        return value == null
                ? ""
                : value;
    }
}