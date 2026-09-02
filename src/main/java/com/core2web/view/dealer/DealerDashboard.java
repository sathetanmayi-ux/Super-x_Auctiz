package com.core2web.view.dealer;

import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.controller.DealerController;
import com.core2web.controller.ListingsController;
import com.core2web.model.AuctionModel;
import com.core2web.model.DealerModel;
import com.core2web.model.ListingModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.layout.BorderPane;

/**
 * Dealer Dashboard
 *
 * UI is kept according to the existing dealer design.
 *
 * Backend data comes from:
 * DealerController
 * ListingsController
 * AuctionController
 */
public class DealerDashboard {

    private static final String DARK = "#18051F";

    private final DealerController dealerController =
            new DealerController();

    private final ListingsController listingsController =
            new ListingsController();

    private final AuctionController auctionController =
            new AuctionController();

    private final String dealerId;

    private DealerModel dealer;

    private List<ListingModel> listings =
            new ArrayList<>();

    private List<AuctionModel> auctions =
            new ArrayList<>();

    private GridPane statistics;

    private VBox activityList;


    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public DealerDashboard(String dealerId) {

        this.dealerId = dealerId;
    }


    // =====================================================
    // DASHBOARD SCENE
    // =====================================================

    public StackPane getDashboardScene() {

        StackPane root =
                new StackPane();

        root.setStyle(
                "-fx-background-color: " +
                DARK + ";"
        );


        VBox mainContent =
                new VBox(18);

        mainContent.setPadding(
                new Insets(25)
        );

        mainContent.setStyle(
                "-fx-background-color: " +
                DARK + ";"
        );


        // =================================================
        // REFRESH BUTTON
        // =================================================

        Button refresh =
                new Button("⟳  Refresh");

        refresh.setPrefHeight(44);

        refresh.setPadding(
                new Insets(
                        0,
                        20,
                        0,
                        20
                )
        );

        setRefreshNormalStyle(refresh);


        refresh.setOnMouseEntered(
                e -> {

                    refresh.setStyle(
                            "-fx-background-color: #9B62F0;" +
                            "-fx-text-fill: white;" +
                            "-fx-background-radius: 10;" +
                            "-fx-cursor: hand;" +
                            "-fx-font-weight: bold;" +
                            "-fx-font-size: 13px;"
                    );

                    refresh.setScaleX(1.03);
                    refresh.setScaleY(1.03);
                }
        );


        refresh.setOnMouseExited(
                e -> {

                    setRefreshNormalStyle(refresh);

                    refresh.setScaleX(1);
                    refresh.setScaleY(1);
                }
        );


        refresh.setOnAction(
                e -> loadDashboardData()
        );


        // =================================================
        // STATISTICS GRID
        // =================================================

        statistics =
                new GridPane();

        statistics.setHgap(14);
        statistics.setVgap(14);


        HBox header =
                createHeader(refresh);


        // =================================================
        // MAIN CONTENT
        // =================================================

        mainContent.getChildren().addAll(
                header,
                statistics,
                createRecentActivitySection()
        );


        ScrollPane scrollPane =
                new ScrollPane(mainContent);

        scrollPane.setFitToWidth(true);

        scrollPane.setFitToHeight(false);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setStyle(
                "-fx-background-color: " + DARK + ";" +
                "-fx-background: " + DARK + ";" +
                "-fx-border-color: transparent;"
        );


        // =================================================
        // CUSTOM SCROLLBAR
        // =================================================

        String scrollbarCss =
                ".scroll-pane > .viewport {" +
                "-fx-background-color: transparent;" +
                "}" +

                ".scroll-pane .scroll-bar:vertical {" +
                "-fx-background-color: transparent;" +
                "-fx-pref-width: 8px;" +
                "}" +

                ".scroll-pane .scroll-bar:vertical .track {" +
                "-fx-background-color: #211526;" +
                "-fx-background-radius: 4px;" +
                "}" +

                ".scroll-pane .scroll-bar:vertical .thumb {" +
                "-fx-background-color: #5B2D70;" +
                "-fx-background-radius: 4px;" +
                "}" +

                ".scroll-pane .scroll-bar:vertical .thumb:hover {" +
                "-fx-background-color: #8B4DE8;" +
                "}" +

                ".scroll-pane .scroll-bar:vertical " +
                ".increment-button, " +

                ".scroll-pane .scroll-bar:vertical " +
                ".decrement-button {" +
                "-fx-pref-height: 0px;" +
                "-fx-padding: 0px;" +
                "-fx-background-color: transparent;" +
                "}" +

                ".scroll-pane .scroll-bar:vertical " +
                ".increment-arrow, " +

                ".scroll-pane .scroll-bar:vertical " +
                ".decrement-arrow {" +
                "-fx-shape: \"\";" +
                "-fx-padding: 0px;" +
                "}";


        scrollPane.getStylesheets().add(
                "data:text/css," +
                scrollbarCss.replace(
                        " ",
                        "%20"
                )
        );


        root.getChildren().add(
                scrollPane
        );


        // =================================================
        // LOAD BACKEND DATA
        // =================================================

        loadDashboardData();


        return root;
    }


    // =====================================================
    // REFRESH BUTTON STYLE
    // =====================================================

    private void setRefreshNormalStyle(
            Button refresh) {

        refresh.setStyle(
                "-fx-background-color: #8B4DE8;" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 13px;"
        );
    }


    // =====================================================
    // HEADER
    // =====================================================

    private HBox createHeader(
            Button refresh) {

        Label title =
                new Label(
                        "Dealer Dashboard"
                );

        title.setStyle(
                "-fx-text-fill: #F4F1F7;" +
                "-fx-font-size: 25px;" +
                "-fx-font-weight: bold;"
        );


        String name =
                "Dealer";


        if (dealer != null &&
                dealer.getBusinessName() != null &&
                !dealer.getBusinessName().isBlank()) {

            name =
                    dealer.getBusinessName();
        }


        Label subtitle =
                new Label(
                        "Welcome back, " +
                        name +
                        " 👋"
                );

        subtitle.setStyle(
                "-fx-text-fill: #B8AEBF;" +
                "-fx-font-size: 13px;"
        );


        VBox heading =
                new VBox(
                        5,
                        title,
                        subtitle
                );


        HBox.setHgrow(
                heading,
                Priority.ALWAYS
        );


        HBox header =
                new HBox(
                        15,
                        heading,
                        refresh
                );

        header.setAlignment(
                Pos.CENTER_LEFT
        );


        return header;
    }


    // =====================================================
    // LOAD DASHBOARD DATA
    // =====================================================

    private void loadDashboardData() {

        // -----------------------------------------------
        // LOAD DEALER
        // -----------------------------------------------

        if (dealerId == null ||
                dealerId.isBlank()) {

            dealer = null;

        } else {

            dealer =
                    dealerController.getDealer(
                            dealerId
                    );
        }


        // -----------------------------------------------
        // LOAD LISTINGS
        // -----------------------------------------------

        if (dealerId == null ||
                dealerId.isBlank()) {

            listings =
                    new ArrayList<>();

        } else {

            listings =
                    listingsController.getByDealerId(
                            dealerId
                    );
        }


        if (listings == null) {

            listings =
                    new ArrayList<>();
        }


        // -----------------------------------------------
        // LOAD AUCTIONS
        // -----------------------------------------------

        if (dealerId == null ||
                dealerId.isBlank()) {

            auctions =
                    new ArrayList<>();

        } else {

            auctions =
                    auctionController.getByDealerId(
                            dealerId
                    );
        }


        if (auctions == null) {

            auctions =
                    new ArrayList<>();
        }


        // -----------------------------------------------
        // SYNCHRONIZE AUCTION STATUS
        // -----------------------------------------------

        synchronizeAuctionStatuses();


        // -----------------------------------------------
        // RELOAD AUCTIONS
        //
        // Important:
        // synchronizeStatus() updates Firestore.
        // Therefore reload the objects so dashboard
        // uses the latest status.
        // -----------------------------------------------

        if (dealerId != null &&
                !dealerId.isBlank()) {

            auctions =
                    auctionController.getByDealerId(
                            dealerId
                    );
        }


        if (auctions == null) {

            auctions =
                    new ArrayList<>();
        }


        // -----------------------------------------------
        // UPDATE UI
        // -----------------------------------------------

        updateDashboard();
    }


    // =====================================================
    // SYNCHRONIZE AUCTIONS
    // =====================================================

    private void synchronizeAuctionStatuses() {

        if (auctions == null ||
                auctions.isEmpty()) {

            return;
        }


        for (AuctionModel auction :
                auctions) {

            if (auction == null) {
                continue;
            }


            String auctionId =
                    auction.getAuctionId();


            if (auctionId == null ||
                    auctionId.isBlank()) {

                continue;
            }


            try {

                auctionController
                        .synchronizeStatus(
                                auctionId
                        );

            } catch (Exception e) {

                System.out.println(
                        "Unable to synchronize auction: "
                        + auctionId
                );

                e.printStackTrace();
            }
        }
    }


    // =====================================================
    // UPDATE DASHBOARD
    // =====================================================

    private void updateDashboard() {

        if (statistics == null) {
            return;
        }


        statistics
                .getChildren()
                .clear();


        // =================================================
        // LISTING STATISTICS
        // =================================================

        int totalListings =
                listings.size();


        int activeListings =
                countListingStatus(
                        "Active"
                );


        // =================================================
        // AUCTION STATISTICS
        // =================================================

        int liveAuctions =
                countAuctionStatus(
                        "Live"
                );


        int completedAuctions =
                countAuctionStatus(
                        "Completed"
                );


        // =================================================
        // OTHER STATISTICS
        // =================================================

        int totalBids =
                countTotalBids();


        int totalViews =
                countTotalViews();


        int totalSales =
                completedAuctions;


        // =================================================
        // DEALER RATING
        // =================================================

        String rating =
                "0.0";


        if (dealer != null) {

            rating =
                    String.format(
                            "%.1f",
                            dealer.getRating()
                    );
        }


        // =================================================
        // FIRST ROW
        // =================================================

        statistics.add(
                createStatCard(
                        "Total Inventory",
                        String.valueOf(
                                totalListings
                        ),
                        "Total listed items",
                        "▣",
                        "#A86BE8",
                        "#5A317D"
                ),
                0,
                0
        );


        statistics.add(
                createStatCard(
                        "Active Listings",
                        String.valueOf(
                                activeListings
                        ),
                        "Currently active",
                        "📋",
                        "#64D69A",
                        "#356C52"
                ),
                1,
                0
        );


        statistics.add(
                createStatCard(
                        "Live Auctions",
                        String.valueOf(
                                liveAuctions
                        ),
                        "Currently running",
                        "⚒",
                        "#F5A13A",
                        "#714719"
                ),
                2,
                0
        );


        statistics.add(
                createStatCard(
                        "Sold Items",
                        String.valueOf(
                                totalSales
                        ),
                        "Completed auctions",
                        "♜",
                        "#64A7E8",
                        "#31567C"
                ),
                3,
                0
        );


        // =================================================
        // SECOND ROW
        // =================================================

        statistics.add(
                createStatCard(
                        "Total Bids",
                        String.valueOf(
                                totalBids
                        ),
                        "Across all auctions",
                        "♟",
                        "#EF6CA7",
                        "#74334F"
                ),
                0,
                1
        );


        statistics.add(
                createStatCard(
                        "Total Views",
                        String.valueOf(
                                totalViews
                        ),
                        "Total engagement",
                        "⊙",
                        "#B083ED",
                        "#573B78"
                ),
                1,
                1
        );


        statistics.add(
                createStatCard(
                        "Dealer Rating",
                        rating,
                        "Customer rating",
                        "★",
                        "#F6BE55",
                        "#73572A"
                ),
                2,
                1
        );


        statistics.add(
                createStatCard(
                        "Completed Sales",
                        String.valueOf(
                                totalSales
                        ),
                        "Successful sales",
                        "₹",
                        "#62D6D3",
                        "#326D6C"
                ),
                3,
                1
        );


        // =================================================
        // RECENT ACTIVITY
        // =================================================

        updateRecentActivity();
    }


    // =====================================================
    // RECENT ACTIVITY SECTION
    // =====================================================

    private VBox createRecentActivitySection() {

        Label title =
                new Label(
                        "Recent Activity"
                );

        title.setStyle(
                "-fx-text-fill: #F4F1F7;" +
                "-fx-font-size: 19px;" +
                "-fx-font-weight: bold;"
        );


        Button viewAll =
                new Button(
                        "View All  →"
                );

        viewAll.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-text-fill: #B77BFF;" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;" +
                "-fx-cursor: hand;" +
                "-fx-padding: 6 10 6 10;"
        );


        viewAll.setOnMouseEntered(
                e -> viewAll.setStyle(
                        "-fx-background-color: #2B1B34;" +
                        "-fx-text-fill: #D2AFFF;" +
                        "-fx-background-radius: 7;" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;" +
                        "-fx-padding: 6 10 6 10;"
                )
        );


        viewAll.setOnMouseExited(
                e -> viewAll.setStyle(
                        "-fx-background-color: transparent;" +
                        "-fx-text-fill: #B77BFF;" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;" +
                        "-fx-padding: 6 10 6 10;"
                )
        );


        viewAll.setOnAction(
                e -> showAllActivities()
        );


        HBox header =
                new HBox();

        header.setAlignment(
                Pos.CENTER_LEFT
        );


        header.getChildren().add(
                title
        );


        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );


        header.getChildren().add(
                spacer
        );


        header.getChildren().add(
                viewAll
        );


        activityList =
                new VBox(6);


        VBox section =
                new VBox(
                        16,
                        header,
                        activityList
                );

        section.setPadding(
                new Insets(
                        22,
                        22,
                        20,
                        22
                )
        );

        section.setMinHeight(
                190
        );

        section.setStyle(
                "-fx-background-color: #211526;" +
                "-fx-background-radius: 14;" +
                "-fx-border-color: #5B2D70;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 14;"
        );


        return section;
    }


    // =====================================================
    // UPDATE RECENT ACTIVITY
    // =====================================================

    private void updateRecentActivity() {

        if (activityList == null) {
            return;
        }


        activityList
                .getChildren()
                .clear();


        int liveAuctions =
                countAuctionStatus(
                        "Live"
                );


        int completedAuctions =
                countAuctionStatus(
                        "Completed"
                );


        int totalBids =
                countTotalBids();


        int totalListings =
                listings.size();


        // =================================================
        // BIDDING ACTIVITY
        // =================================================

        if (totalBids > 0) {

            activityList.getChildren().add(
                    createActivityRow(
                            "♟",
                            "#EF6CA7",
                            "Bidding activity",
                            totalBids +
                            " total bids received",
                            "Bids"
                    )
            );
        }


        // =================================================
        // LIVE AUCTIONS
        // =================================================

        if (liveAuctions > 0 &&
                activityList
                        .getChildren()
                        .size() < 3) {

            activityList.getChildren().add(
                    createActivityRow(
                            "⚒",
                            "#F5A13A",
                            "Live auctions",
                            liveAuctions +
                            " auction(s) currently running",
                            "Live"
                    )
            );
        }


        // =================================================
        // COMPLETED AUCTIONS
        // =================================================

        if (completedAuctions > 0 &&
                activityList
                        .getChildren()
                        .size() < 3) {

            activityList.getChildren().add(
                    createActivityRow(
                            "✓",
                            "#64D69A",
                            "Auction completed",
                            completedAuctions +
                            " successful auction(s)",
                            "Completed"
                    )
            );
        }


        // =================================================
        // INVENTORY
        // =================================================

        if (totalListings > 0 &&
                activityList
                        .getChildren()
                        .size() < 3) {

            activityList.getChildren().add(
                    createActivityRow(
                            "▣",
                            "#A86BE8",
                            "Inventory activity",
                            totalListings +
                            " listing(s) in inventory",
                            "Inventory"
                    )
            );
        }


        // =================================================
        // EMPTY STATE
        // =================================================

        if (activityList
                .getChildren()
                .isEmpty()) {

            Label empty =
                    new Label(
                            "No recent activity yet"
                    );

            empty.setStyle(
                    "-fx-text-fill: #9B94A2;" +
                    "-fx-font-size: 13px;" +
                    "-fx-padding: 15 0 15 0;"
            );


            activityList
                    .getChildren()
                    .add(
                            empty
                    );
        }
    }


    // =====================================================
    // ACTIVITY ROW
    // =====================================================

    private HBox createActivityRow(
            String icon,
            String accentColor,
            String title,
            String description,
            String status) {

        Label iconLabel =
                new Label(icon);

        iconLabel.setStyle(
                "-fx-text-fill: " +
                accentColor +
                ";" +
                "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;"
        );

        StackPane iconBox =
                new StackPane(iconLabel);

        iconBox.setMinSize(
                40,
                40
        );

        iconBox.setPrefSize(
                40,
                40
        );

        iconBox.setMaxSize(
                40,
                40
        );

        iconBox.setStyle(
                "-fx-background-color: #2A2130;" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: " +
                accentColor +
                ";" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 10;"
        );

        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill: #F1EDF3;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;"
        );

        Label descriptionLabel =
                new Label(description);

        descriptionLabel.setStyle(
                "-fx-text-fill: #AAA3B0;" +
                "-fx-font-size: 11px;"
        );

        VBox textBox =
                new VBox(
                        3,
                        titleLabel,
                        descriptionLabel
                );

        textBox.setAlignment(
                Pos.CENTER_LEFT
        );

        Label statusLabel =
                new Label(status);

        statusLabel.setStyle(
                "-fx-text-fill: " +
                accentColor +
                ";" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-color: #2A2130;" +
                "-fx-background-radius: 12;" +
                "-fx-padding: 5 9 5 9;"
        );

        HBox row =
                new HBox(
                        12,
                        iconBox,
                        textBox,
                        statusLabel
                );

        HBox.setHgrow(
                textBox,
                Priority.ALWAYS
        );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setMinHeight(
                62
        );

        row.setPrefHeight(
                62
        );

        row.setMaxHeight(
                62
        );

        row.setPadding(
                new Insets(
                        8,
                        10,
                        8,
                        10
                )
        );

        String normalStyle =
                "-fx-background-color: #261A2C;" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: #39263F;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 10;" +
                "-fx-cursor: hand;";

        String hoverStyle =
                "-fx-background-color: #30203A;" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: " +
                accentColor +
                ";" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 10;" +
                "-fx-cursor: hand;";

        row.setStyle(
                normalStyle
        );

        row.setOnMouseEntered(
                e -> {

                    row.setStyle(
                            hoverStyle
                    );

                    row.setTranslateX(
                            3
                    );
                }
        );

        row.setOnMouseExited(
                e -> {

                    row.setStyle(
                            normalStyle
                    );

                    row.setTranslateX(
                            0
                    );
                }
        );

        return row;
    }


    // =====================================================
    // VIEW ALL ACTIVITIES
    // =====================================================

    private void showAllActivities() {

        VBox content =
                new VBox(10);

        content.setPadding(
                new Insets(22)
        );

        content.setStyle(
                "-fx-background-color: #18051F;"
        );


        Label title =
                new Label(
                        "All Activity"
                );

        title.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 22px;" +
                "-fx-font-weight: bold;"
        );


        content.getChildren().add(
                title
        );


        int totalBids =
                countTotalBids();


        int liveAuctions =
                countAuctionStatus(
                        "Live"
                );


        int completedAuctions =
                countAuctionStatus(
                        "Completed"
                );


        int totalListings =
                listings.size();


        VBox allActivities =
                new VBox(6);


        if (totalBids > 0) {

            allActivities.getChildren().add(
                    createActivityRow(
                            "♟",
                            "#EF6CA7",
                            "Bidding activity",
                            totalBids +
                            " total bids received",
                            "Bids"
                    )
            );
        }


        if (liveAuctions > 0) {

            allActivities.getChildren().add(
                    createActivityRow(
                            "⚒",
                            "#F5A13A",
                            "Live auctions",
                            liveAuctions +
                            " auction(s) currently running",
                            "Live"
                    )
            );
        }


        if (completedAuctions > 0) {

            allActivities.getChildren().add(
                    createActivityRow(
                            "✓",
                            "#64D69A",
                            "Completed auctions",
                            completedAuctions +
                            " successful auction(s)",
                            "Completed"
                    )
            );
        }


        if (totalListings > 0) {

            allActivities.getChildren().add(
                    createActivityRow(
                            "▣",
                            "#A86BE8",
                            "Inventory",
                            totalListings +
                            " listing(s) currently available",
                            "Inventory"
                    )
            );
        }


        if (allActivities
                .getChildren()
                .isEmpty()) {

            Label empty =
                    new Label(
                            "No activity available yet"
                    );

            empty.setStyle(
                    "-fx-text-fill: #9B94A2;" +
                    "-fx-font-size: 13px;" +
                    "-fx-padding: 20 0 20 0;"
            );


            allActivities
                    .getChildren()
                    .add(
                            empty
                    );
        }


        content.getChildren().add(
                allActivities
        );


        Button close =
                new Button(
                        "Close"
                );

        close.setStyle(
                "-fx-background-color: #8B4DE8;" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8;" +
                "-fx-font-weight: bold;" +
                "-fx-cursor: hand;" +
                "-fx-padding: 8 20 8 20;"
        );


        HBox buttonBox =
                new HBox(
                        close
                );

        buttonBox.setAlignment(
                Pos.CENTER_RIGHT
        );


        content.getChildren().add(
                buttonBox
        );


        javafx.stage.Stage stage =
                new javafx.stage.Stage();


        stage.setTitle(
                "Recent Activity"
        );


        javafx.scene.Scene scene =
                new javafx.scene.Scene(
                        content,
                        540,
                        430
                );


        stage.setScene(
                scene
        );


        close.setOnAction(
                e -> stage.close()
        );


        stage.show();
    }


    // =====================================================
    // COUNT LISTING STATUS
    // =====================================================

    private int countListingStatus(
            String status) {

        int count = 0;


        if (listings == null) {
            return 0;
        }


        for (ListingModel listing :
                listings) {

            if (listing == null) {
                continue;
            }


            if (status != null &&
                    status.equalsIgnoreCase(
                            listing.getStatus()
                    )) {

                count++;
            }
        }


        return count;
    }


    // =====================================================
    // COUNT AUCTION STATUS
    // =====================================================

    private int countAuctionStatus(
            String status) {

        int count = 0;


        if (auctions == null) {
            return 0;
        }


        for (AuctionModel auction :
                auctions) {

            if (auction == null) {
                continue;
            }


            if (status != null &&
                    status.equalsIgnoreCase(
                            auction.getStatus()
                    )) {

                count++;
            }
        }


        return count;
    }


    // =====================================================
    // COUNT TOTAL BIDS
    // =====================================================

    private int countTotalBids() {

        int count = 0;


        if (auctions == null) {
            return 0;
        }


        for (AuctionModel auction :
                auctions) {

            if (auction != null) {

                count +=
                        auction.getBidCount();
            }
        }


        return count;
    }


    // =====================================================
    // COUNT TOTAL VIEWS
    // =====================================================

    private int countTotalViews() {

        int count = 0;


        if (listings == null) {
            return 0;
        }


        for (ListingModel listing :
                listings) {

            if (listing != null) {

                count +=
                        listing.getViewCount();
            }
        }


        return count;
    }


    // =====================================================
    // STATISTICS CARD
    // =====================================================

    private VBox createStatCard(
            String title,
            String value,
            String subtitle,
            String icon,
            String accentColor,
            String borderColor) {

        Label iconLabel =
                new Label(icon);

        iconLabel.setStyle(
                "-fx-text-fill: " +
                accentColor +
                ";" +
                "-fx-font-size: 25px;" +
                "-fx-font-weight: bold;"
        );


        StackPane iconBox =
                new StackPane(
                        iconLabel
                );

        iconBox.setMinSize(
                82,
                82
        );

        iconBox.setPrefSize(
                82,
                82
        );

        iconBox.setMaxSize(
                82,
                82
        );

        iconBox.setStyle(
                "-fx-background-color: #2A2130;" +
                "-fx-background-radius: 16;" +
                "-fx-border-color: " +
                borderColor +
                ";" +
                "-fx-border-width: 1.5;" +
                "-fx-border-radius: 16;"
        );


        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill: #E8E2EA;" +
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;"
        );


        Label valueLabel =
                new Label(value);

        valueLabel.setStyle(
                "-fx-text-fill: #F7F4F8;" +
                "-fx-font-size: 32px;" +
                "-fx-font-weight: bold;"
        );


        Label subtitleLabel =
                new Label(subtitle);

        subtitleLabel.setStyle(
                "-fx-text-fill: " +
                accentColor +
                ";" +
                "-fx-font-size: 11px;"
        );


        VBox textContent =
                new VBox(
                        7,
                        titleLabel,
                        valueLabel,
                        subtitleLabel
                );

        textContent.setAlignment(
                Pos.CENTER_LEFT
        );


        HBox content =
                new HBox(
                        18,
                        iconBox,
                        textContent
                );

        content.setAlignment(
                Pos.CENTER_LEFT
        );


        VBox card =
                new VBox(
                        content
                );

        card.setAlignment(
                Pos.CENTER_LEFT
        );


        card.setPadding(
                new Insets(
                        18,
                        20,
                        18,
                        20
                )
        );


        card.setMinHeight(
                144
        );

        card.setPrefHeight(
                144
        );


        card.setStyle(
                "-fx-background-color: #211526;" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: #5B2D70;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 12;" +
                "-fx-cursor: hand;"
        );


        HBox.setHgrow(
                textContent,
                Priority.ALWAYS
        );


        GridPane.setHgrow(
                card,
                Priority.ALWAYS
        );


        GridPane.setFillWidth(
                card,
                true
        );


        // =================================================
        // NORMAL SHADOW
        // =================================================

        DropShadow normalShadow =
                new DropShadow();

        normalShadow.setRadius(
                8
        );

        normalShadow.setOffsetY(
                2
        );

        normalShadow.setColor(
                Color.rgb(
                        0,
                        0,
                        0,
                        0.20
                )
        );


        card.setEffect(
                normalShadow
        );


        // =================================================
        // HOVER EFFECT
        // =================================================

        card.addEventHandler(
                MouseEvent.MOUSE_ENTERED,
                e -> {

                    card.setTranslateY(
                            -5
                    );

                    card.setScaleX(
                            1.015
                    );

                    card.setScaleY(
                            1.015
                    );


                    DropShadow hoverShadow =
                            new DropShadow();

                    hoverShadow.setRadius(
                            20
                    );

                    hoverShadow.setOffsetY(
                            8
                    );

                    hoverShadow.setColor(
                            Color.rgb(
                                    122,
                                    49,
                                    165,
                                    0.40
                            )
                    );


                    card.setEffect(
                            hoverShadow
                    );


                    card.setStyle(
                            "-fx-background-color: #291B30;" +
                            "-fx-background-radius: 12;" +
                            "-fx-border-color: " +
                            accentColor +
                            ";" +
                            "-fx-border-width: 1.5;" +
                            "-fx-border-radius: 12;" +
                            "-fx-cursor: hand;"
                    );
                }
        );


        card.addEventHandler(
                MouseEvent.MOUSE_EXITED,
                e -> {

                    card.setTranslateY(
                            0
                    );

                    card.setScaleX(
                            1
                    );

                    card.setScaleY(
                            1
                    );


                    card.setEffect(
                            normalShadow
                    );


                    card.setStyle(
                            "-fx-background-color: #211526;" +
                            "-fx-background-radius: 12;" +
                            "-fx-border-color: #5B2D70;" +
                            "-fx-border-width: 1;" +
                            "-fx-border-radius: 12;" +
                            "-fx-cursor: hand;"
                    );
                }
        );


        return card;
    }
}