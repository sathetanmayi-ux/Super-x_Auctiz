package com.core2web.view.dealer;

import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.controller.DealerController;
import com.core2web.controller.ListingsController;
import com.core2web.model.AuctionModel;
import com.core2web.model.DealerModel;
import com.core2web.model.ListingModel;
import com.core2web.view.SplashScreen;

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
import javafx.stage.Stage;
import javafx.scene.layout.BorderPane;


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


    
    public DealerDashboard(String dealerId) {

        this.dealerId = dealerId;
    }


    public StackPane getDashboardScene() {
    StackPane root = new StackPane();
    root.setStyle("-fx-background-color: " + DARK + ";");

    VBox mainContent = new VBox(22);
    mainContent.setPadding(new Insets(26, 30, 30, 30));
    mainContent.setStyle("-fx-background-color: " + DARK + ";");

    Button refresh = new Button("⟳  Refresh");
    refresh.setPrefHeight(42);
    refresh.setPadding(new Insets(0, 20, 0, 20));
    setRefreshNormalStyle(refresh);

    refresh.setOnMouseEntered(e -> {
        refresh.setStyle(
            "-fx-background-color: #A86BE8;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 10;" +
            "-fx-cursor: hand;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 13px;"
        );
        refresh.setScaleX(1.03);
        refresh.setScaleY(1.03);
    });

    refresh.setOnMouseExited(e -> {
        setRefreshNormalStyle(refresh);
        refresh.setScaleX(1);
        refresh.setScaleY(1);
    });

    refresh.setOnAction(e -> loadDashboardData());

    statistics = new GridPane();
    statistics.setHgap(16);
    statistics.setVgap(16);

    HBox header = createHeader(refresh);

    VBox hero = createDealerHero();

    mainContent.getChildren().addAll(
        header,
        hero,
        statistics,
        createRecentActivitySection()
    );

    ScrollPane scrollPane = new ScrollPane(mainContent);
    scrollPane.setFitToWidth(true);
    scrollPane.setFitToHeight(false);
    scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
    scrollPane.setStyle(
        "-fx-background-color: " + DARK + ";" +
        "-fx-background: " + DARK + ";" +
        "-fx-border-color: transparent;"
    );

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
        "-fx-background-color: #6F3A86;" +
        "-fx-background-radius: 4px;" +
        "}" +
        ".scroll-pane .scroll-bar:vertical .thumb:hover {" +
        "-fx-background-color: #A86BE8;" +
        "}" +
        ".scroll-pane .scroll-bar:vertical .increment-button, " +
        ".scroll-pane .scroll-bar:vertical .decrement-button {" +
        "-fx-pref-height: 0px;" +
        "-fx-padding: 0px;" +
        "-fx-background-color: transparent;" +
        "}" +
        ".scroll-pane .scroll-bar:vertical .increment-arrow, " +
        ".scroll-pane .scroll-bar:vertical .decrement-arrow {" +
        "-fx-shape: \"\";" +
        "-fx-padding: 0px;" +
        "}";

    scrollPane.getStylesheets().add(
        "data:text/css," + scrollbarCss.replace(" ", "%20")
    );

    root.getChildren().add(scrollPane);

    loadDashboardData();

    return root;
}


   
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


   
    private HBox createHeader(Button refresh) {
    Label title = new Label("Dealer Dashboard");
    title.setStyle(
        "-fx-text-fill: #FFFFFF;" +
        "-fx-font-size: 27px;" +
        "-fx-font-weight: bold;"
    );

    String name = "Dealer";

    if (dealer != null &&
        dealer.getBusinessName() != null &&
        !dealer.getBusinessName().isBlank()) {
        name = dealer.getBusinessName();
    }

    Label subtitle = new Label(
        "Manage your inventory, auctions and sales from one place"
    );
    subtitle.setStyle(
        "-fx-text-fill: #AFA5B9;" +
        "-fx-font-size: 13px;"
    );

    VBox heading = new VBox(5, title, subtitle);
    HBox.setHgrow(heading, Priority.ALWAYS);


    VBox right = new VBox(7, refresh);
    right.setAlignment(Pos.CENTER_RIGHT);

    HBox result = new HBox(20, heading, right);
    result.setAlignment(Pos.CENTER_LEFT);
    result.setPadding(new Insets(4, 2, 4, 2));

    return result;
}


private VBox createDealerHero() {
    Label eyebrow = new Label("DEALER CENTER");
    eyebrow.setStyle(
        "-fx-text-fill: #B77BFF;" +
        "-fx-font-size: 11px;" +
        "-fx-font-weight: bold;"
    );

    Label title = new Label("Sell smarter. Bid better. Grow faster.");
    title.setWrapText(true);
    title.setStyle(
        "-fx-text-fill: white;" +
        "-fx-font-size: 25px;" +
        "-fx-font-weight: bold;"
    );

    Label description = new Label(
        "Keep track of your products, auctions and performance with a clear view of your business."
    );
    description.setWrapText(true);
    description.setStyle(
        "-fx-text-fill: #B8AEBF;" +
        "-fx-font-size: 13px;"
    );

    Label badge1 = new Label("✓  Inventory");
    Label badge2 = new Label("⚒  Auctions");
    Label badge3 = new Label("★  Performance");

    String badgeStyle =
        "-fx-background-color: #26162F;" +
        "-fx-text-fill: #E8D9F4;" +
        "-fx-background-radius: 20;" +
        "-fx-border-color: #4C2A5C;" +
        "-fx-border-radius: 20;" +
        "-fx-padding: 7 12 7 12;" +
        "-fx-font-size: 11px;" +
        "-fx-font-weight: bold;";

    badge1.setStyle(badgeStyle);
    badge2.setStyle(badgeStyle);
    badge3.setStyle(badgeStyle);

    HBox badges = new HBox(9, badge1, badge2, badge3);

    VBox text = new VBox(9, eyebrow, title, description, badges);
    text.setMaxWidth(760);

    StackPane glow = new StackPane();
    glow.setPrefSize(120, 100);
    glow.setMinSize(120, 100);
    glow.setMaxSize(120, 100);
    glow.setStyle(
        "-fx-background-color: #2B123B;" +
        "-fx-background-radius: 60;" +
        "-fx-border-color: #703B91;" +
        "-fx-border-width: 1;" +
        "-fx-border-radius: 60;"
    );

    Label hammer = new Label("⚒");
    hammer.setStyle(
        "-fx-text-fill: #C38AFF;" +
        "-fx-font-size: 50px;" +
        "-fx-font-weight: bold;"
    );
    glow.getChildren().add(hammer);
    Region spacer = new Region();
    HBox heroRow = new HBox(25, text,spacer, glow);
    heroRow.setAlignment(Pos.CENTER_LEFT);
    heroRow.setPadding(new Insets(24, 26, 24, 26));

    VBox result = new VBox(heroRow);
    result.setStyle(
        "-fx-background-color: #21102C;" +
        "-fx-background-radius: 18;" +
        "-fx-border-color: #63367A;" +
        "-fx-border-width: 1;" +
        "-fx-border-radius: 18;"
    );

    DropShadow shadow = new DropShadow();
    shadow.setRadius(18);
    shadow.setOffsetY(5);
    shadow.setColor(Color.rgb(0, 0, 0, 0.25));
    result.setEffect(shadow);

    return result;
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


    
    private VBox createRecentActivitySection() {
    Label title = new Label("Recent Activity");
    title.setStyle(
        "-fx-text-fill: #FFFFFF;" +
        "-fx-font-size: 19px;" +
        "-fx-font-weight: bold;"
    );

    Button viewAll = new Button("View All  →");
    viewAll.setStyle(
        "-fx-background-color: transparent;" +
        "-fx-text-fill: #B77BFF;" +
        "-fx-font-size: 12px;" +
        "-fx-font-weight: bold;" +
        "-fx-cursor: hand;" +
        "-fx-padding: 6 10 6 10;"
    );

    viewAll.setOnAction(e -> showAllActivities());

    HBox header = new HBox();
    header.setAlignment(Pos.CENTER_LEFT);

    Region spacer = new Region();
    HBox.setHgrow(spacer, Priority.ALWAYS);
    header.getChildren().addAll(title, spacer, viewAll);

    activityList = new VBox(7);

    VBox result = new VBox(15, header, activityList);
    result.setPadding(new Insets(21, 22, 21, 22));
    result.setMinHeight(190);
    result.setStyle(
        "-fx-background-color: #211126;" +
        "-fx-background-radius: 15;" +
        "-fx-border-color: #4A2B58;" +
        "-fx-border-width: 1;" +
        "-fx-border-radius: 15;"
    );

    return result;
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


        Stage stage =
               SplashScreen.splashStage;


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



       
    }


   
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

    Label iconLabel = new Label(icon);
    iconLabel.setStyle(
        "-fx-text-fill: " + accentColor + ";" +
        "-fx-font-size: 23px;" +
        "-fx-font-weight: bold;"
    );

    StackPane iconBox = new StackPane(iconLabel);
    iconBox.setMinSize(58, 58);
    iconBox.setPrefSize(58, 58);
    iconBox.setMaxSize(58, 58);
    iconBox.setStyle(
        "-fx-background-color: #291833;" +
        "-fx-background-radius: 14;" +
        "-fx-border-color: " + borderColor + ";" +
        "-fx-border-width: 1.2;" +
        "-fx-border-radius: 14;"
    );

    Label titleLabel = new Label(title);
    titleLabel.setStyle(
        "-fx-text-fill: #D7CFDE;" +
        "-fx-font-size: 12px;" +
        "-fx-font-weight: bold;"
    );

    Label valueLabel = new Label(value);
    valueLabel.setStyle(
        "-fx-text-fill: #FFFFFF;" +
        "-fx-font-size: 28px;" +
        "-fx-font-weight: bold;"
    );

    Label subtitleLabel = new Label(subtitle);
    subtitleLabel.setStyle(
        "-fx-text-fill: " + accentColor + ";" +
        "-fx-font-size: 10px;"
    );

    VBox textContent = new VBox(3, titleLabel, valueLabel, subtitleLabel);
    textContent.setAlignment(Pos.CENTER_LEFT);

    HBox content = new HBox(14, iconBox, textContent);
    content.setAlignment(Pos.CENTER_LEFT);

    VBox card = new VBox(content);
    card.setAlignment(Pos.CENTER_LEFT);
    card.setPadding(new Insets(17, 18, 17, 18));
    card.setMinHeight(112);
    card.setPrefHeight(112);
    card.setMaxHeight(112);

    String normalStyle =
        "-fx-background-color: #211126;" +
        "-fx-background-radius: 15;" +
        "-fx-border-color: #4A2B58;" +
        "-fx-border-width: 1;" +
        "-fx-border-radius: 15;" +
        "-fx-cursor: hand;";

    String hoverStyle =
        "-fx-background-color: #2B1635;" +
        "-fx-background-radius: 15;" +
        "-fx-border-color: " + accentColor + ";" +
        "-fx-border-width: 1.5;" +
        "-fx-border-radius: 15;" +
        "-fx-cursor: hand;";

    card.setStyle(normalStyle);

    DropShadow shadow = new DropShadow();
    shadow.setRadius(8);
    shadow.setOffsetY(2);
    shadow.setColor(Color.rgb(0, 0, 0, 0.22));
    card.setEffect(shadow);

    card.addEventHandler(MouseEvent.MOUSE_ENTERED, e -> {
        card.setTranslateY(-4);
        card.setScaleX(1.018);
        card.setScaleY(1.018);

        DropShadow hoverShadow = new DropShadow();
        hoverShadow.setRadius(22);
        hoverShadow.setOffsetY(7);
        hoverShadow.setColor(Color.rgb(139, 77, 232, 0.30));

        card.setEffect(hoverShadow);
        card.setStyle(hoverStyle);
    });

    card.addEventHandler(MouseEvent.MOUSE_EXITED, e -> {
        card.setTranslateY(0);
        card.setScaleX(1);
        card.setScaleY(1);
        card.setEffect(shadow);
        card.setStyle(normalStyle);
    });

    GridPane.setHgrow(card, Priority.ALWAYS);
    GridPane.setFillWidth(card, true);

    return card;
}
}