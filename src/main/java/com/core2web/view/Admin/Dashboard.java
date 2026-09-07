package com.core2web.view.admin;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.controller.DealerController;
import com.core2web.controller.ListingsController;
import com.core2web.controller.UserController;
import com.core2web.model.AuctionModel;
import com.core2web.model.DealerModel;
import com.core2web.model.ListingModel;
import com.core2web.model.UserModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class Dashboard {

    private final String DARK = "#18051F";
    private final String CARD = "#21102C";
    private final String BORDER = "#4A2B58";
    private final String GREY = "#AAA6B8";
    private final String WHITE = "#FFFFFF";
    private final String PURPLE = "#B77BFF";

    private final UserController userController =
            new UserController();

    private final DealerController dealerController =
            new DealerController();

    private final ListingsController listingsController =
            new ListingsController();

    private final AuctionController auctionController =
            new AuctionController();

    private List<UserModel> users =
            new ArrayList<>();

    private List<DealerModel> dealers =
            new ArrayList<>();

    private List<ListingModel> listings =
            new ArrayList<>();

    private List<AuctionModel> auctions =
            new ArrayList<>();

    private GridPane statistics;

    private VBox recentActivity;

    private HBox middleSection;

    public StackPane getadminDashBoardScene() {

        StackPane root =
                new StackPane();

        root.setStyle(
                "-fx-background-color:" +
                DARK +
                ";"
        );

        BorderPane page =
                new BorderPane();

        page.setStyle(
                "-fx-background-color:" +
                DARK +
                ";"
        );

        VBox content =
                new VBox(
                        22
                );

        content.setPadding(
                new Insets(26, 30, 30, 30)
        );

        content.getChildren().addAll(
                createDashboardHeader(),
                createStatistics(),
                createMiddleSection(),
                createRecentActivity()
        );

        ScrollPane scroll =
                new ScrollPane(
                        content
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

        page.setCenter(
                scroll
        );

        root.getChildren().add(
                page
        );

        loadDashboardData();

        updateDashboard();

        return root;
    }

    private HBox createDashboardHeader() {

        Label title =
                new Label(
                        "Dashboard"
                );

        title.setStyle(
                "-fx-text-fill:#FFFFFF;" +
                "-fx-font-size:27px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle =
                new Label(
                        "Overview of your auction platform"
                );

        subtitle.setStyle(
                "-fx-text-fill:#AFA5B9;" +
                "-fx-font-size:13px;"
        );

        VBox text =
                new VBox(
                        5,
                        title,
                        subtitle
                );

        Label adminName =
                new Label(
                        "Admin Center  👋"
                );

        adminName.setStyle(
                "-fx-text-fill:#EDE8F1;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
        );

        Button refresh =
                new Button("⟳  Refresh");

        refresh.setPrefHeight(42);
        refresh.setPadding(new Insets(0, 20, 0, 20));
        refresh.setStyle(
                "-fx-background-color:#8B4DE8;" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:10;" +
                "-fx-cursor:hand;" +
                "-fx-font-weight:bold;" +
                "-fx-font-size:13px;"
        );

        refresh.setOnMouseEntered(e -> {
            refresh.setStyle(
                    "-fx-background-color:#A86BE8;" +
                    "-fx-text-fill:white;" +
                    "-fx-background-radius:10;" +
                    "-fx-cursor:hand;" +
                    "-fx-font-weight:bold;" +
                    "-fx-font-size:13px;"
            );
            refresh.setScaleX(1.03);
            refresh.setScaleY(1.03);
        });

        refresh.setOnMouseExited(e -> {
            refresh.setStyle(
                    "-fx-background-color:#8B4DE8;" +
                    "-fx-text-fill:white;" +
                    "-fx-background-radius:10;" +
                    "-fx-cursor:hand;" +
                    "-fx-font-weight:bold;" +
                    "-fx-font-size:13px;"
            );
            refresh.setScaleX(1);
            refresh.setScaleY(1);
        });

        refresh.setOnAction(e -> refreshDashboard());

        VBox right =
                new VBox(
                        7,
                        adminName,
                        refresh
                );

        right.setAlignment(Pos.CENTER_RIGHT);

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        HBox header =
                new HBox(
                        20,
                        text,
                        spacer,
                        right
                );

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        header.setPadding(
                new Insets(4, 2, 4, 2)
        );

        return header;
    }

    public void refreshDashboard() {
        loadDashboardData();
        updateDashboard();
    }

    private GridPane createStatistics() {

        statistics =
                new GridPane();

        statistics.setHgap(
                16
        );

        statistics.setVgap(
                16
        );

        for (
                int i = 0;
                i < 6;
                i++
        ) {

            VBox card =
                    createStatCard(
                            "—",
                            "Loading...",
                            "..."
                    );

            statistics.add(
                    card,
                    i % 3,
                    i / 3
            );

            GridPane.setHgrow(
                    card,
                    Priority.ALWAYS
            );
        }

        return statistics;
    }

    private VBox createStatCard(
            String value,
            String title,
            String description) {

        String accentColor = getCardAccent(title);
        String borderColor = getCardBorder(title);
        String icon = getCardIcon(title);

        Label iconLabel = new Label(icon);
        iconLabel.setStyle(
                "-fx-text-fill: " + accentColor + ";" +
                "-fx-font-size:23px;" +
                "-fx-font-weight:bold;"
        );

        StackPane iconBox = new StackPane(iconLabel);
        iconBox.setMinSize(58, 58);
        iconBox.setPrefSize(58, 58);
        iconBox.setMaxSize(58, 58);
        iconBox.setStyle(
                "-fx-background-color:#291833;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" + borderColor + ";" +
                "-fx-border-width:1.2;" +
                "-fx-border-radius:14;"
        );

        Label titleLabel = new Label(title);
        titleLabel.setStyle(
                "-fx-text-fill:#D7CFDE;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );

        Label valueLabel = new Label(value);
        valueLabel.setStyle(
                "-fx-text-fill:#FFFFFF;" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        Label descriptionLabel = new Label(description);
        descriptionLabel.setStyle(
                "-fx-text-fill:" + accentColor + ";" +
                "-fx-font-size:10px;"
        );

        VBox textContent = new VBox(3, titleLabel, valueLabel, descriptionLabel);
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
                "-fx-background-color:#21102C;" +
                "-fx-background-radius:15;" +
                "-fx-border-color:#4A2B58;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:15;" +
                "-fx-cursor:hand;";

        String hoverStyle =
                "-fx-background-color:#2B1635;" +
                "-fx-background-radius:15;" +
                "-fx-border-color:" + accentColor + ";" +
                "-fx-border-width:1.5;" +
                "-fx-border-radius:15;" +
                "-fx-cursor:hand;";

        card.setStyle(normalStyle);

        javafx.scene.effect.DropShadow shadow =
                new javafx.scene.effect.DropShadow();
        shadow.setRadius(8);
        shadow.setOffsetY(2);
        shadow.setColor(javafx.scene.paint.Color.rgb(0, 0, 0, 0.22));
        card.setEffect(shadow);

        card.setOnMouseEntered(e -> {
            card.setTranslateY(-4);
            card.setScaleX(1.018);
            card.setScaleY(1.018);

            javafx.scene.effect.DropShadow hoverShadow =
                    new javafx.scene.effect.DropShadow();
            hoverShadow.setRadius(22);
            hoverShadow.setOffsetY(7);
            hoverShadow.setColor(
                    javafx.scene.paint.Color.rgb(139, 77, 232, 0.30)
            );

            card.setEffect(hoverShadow);
            card.setStyle(hoverStyle);

            valueLabel.setStyle(
                    "-fx-text-fill:#FFFFFF;" +
                    "-fx-font-size:29px;" +
                    "-fx-font-weight:bold;"
            );

            titleLabel.setStyle(
                    "-fx-text-fill:#FFFFFF;" +
                    "-fx-font-size:12px;" +
                    "-fx-font-weight:bold;"
            );

            descriptionLabel.setStyle(
                    "-fx-text-fill:" + accentColor + ";" +
                    "-fx-font-size:10px;" +
                    "-fx-font-weight:bold;"
            );
        });

        card.setOnMouseExited(e -> {
            card.setTranslateY(0);
            card.setScaleX(1);
            card.setScaleY(1);
            card.setEffect(shadow);
            card.setStyle(normalStyle);

            valueLabel.setStyle(
                    "-fx-text-fill:#FFFFFF;" +
                    "-fx-font-size:28px;" +
                    "-fx-font-weight:bold;"
            );

            titleLabel.setStyle(
                    "-fx-text-fill:#D7CFDE;" +
                    "-fx-font-size:12px;" +
                    "-fx-font-weight:bold;"
            );

            descriptionLabel.setStyle(
                    "-fx-text-fill:" + accentColor + ";" +
                    "-fx-font-size:10px;"
            );
        });

        GridPane.setHgrow(card, Priority.ALWAYS);
        GridPane.setFillWidth(card, true);

        return card;
    }

    private String getCardBorder(String title) {
        if ("Total Users".equals(title)) return "#5A317D";
        if ("Total Dealers".equals(title)) return "#31567C";
        if ("Total Listings".equals(title)) return "#714719";
        if ("Active Auctions".equals(title)) return "#356C52";
        if ("Completed Auctions".equals(title)) return "#326D6C";
        if ("Pending Verification".equals(title)) return "#74334F";
        return "#4A2B58";
    }

    private String getCardIcon(String title) {
        if ("Total Users".equals(title)) return "♟";
        if ("Total Dealers".equals(title)) return "♜";
        if ("Total Listings".equals(title)) return "▣";
        if ("Active Auctions".equals(title)) return "⚒";
        if ("Completed Auctions".equals(title)) return "✓";
        if ("Pending Verification".equals(title)) return "◫";
        return "◆";
    }

    // Different accent for each dashboard card. Backend/data calls are untouched.
    private String getCardAccent(String title) {

        if ("Total Users".equals(title)) {
            return "#A86BE8";
        }

        if ("Total Dealers".equals(title)) {
            return "#64A7E8";
        }

        if ("Total Listings".equals(title)) {
            return "#F5A13A";
        }

        if ("Active Auctions".equals(title)) {
            return "#64D69A";
        }

        if ("Completed Auctions".equals(title)) {
            return "#62D6D3";
        }

        if ("Pending Verification".equals(title)) {
            return "#EF6CA7";
        }

        return PURPLE;
    }

    private HBox createMiddleSection() {

        middleSection =
                new HBox(
                        14
                );

        middleSection.getChildren().addAll(
                createAuctionChart(),
                createQuickSummary()
        );

        return middleSection;
    }

    private VBox createAuctionChart() {

        CategoryAxis xAxis =
                new CategoryAxis();

        NumberAxis yAxis =
                new NumberAxis();

        xAxis.setLabel(
                "Day"
        );

        yAxis.setLabel(
                "Auctions"
        );

        AreaChart<String, Number> chart =
                new AreaChart<>(
                        xAxis,
                        yAxis
                );

        chart.setTitle(
                "Auction Activity - Last 7 Days"
        );

        chart.setLegendVisible(
                false
        );

        chart.setAnimated(
                false
        );

        chart.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-padding:4;"
        );

        chart.getStylesheets().add(
                "data:text/css," +
                ".chart-plot-background{-fx-background-color:transparent;}" +
                ".chart-vertical-grid-lines{-fx-stroke:#3A2845;}" +
                ".chart-horizontal-grid-lines{-fx-stroke:#3A2845;}" +
                ".axis{-fx-tick-label-fill:#AAA3B0;}" +
                ".axis-label{-fx-text-fill:#AAA3B0;}" +
                ".chart-series-area-line{-fx-stroke:#B77BFF;}" +
                ".chart-series-area-fill{-fx-fill:#B77BFF;}"
        );


        chart.setPrefHeight(
                245
        );

        chart.setMinHeight(
                225
        );

        XYChart.Series<String, Number> created =
                new XYChart.Series<>();

        for (
                int i = 6;
                i >= 0;
                i--
        ) {

            LocalDate date =
                    LocalDate.now()
                            .minusDays(i);

            created.getData().add(
                    new XYChart.Data<>(
                            date.getDayOfMonth()
                                    + "/"
                                    + date.getMonthValue(),
                            countAuctionsForDate(
                                    date
                            )
                    )
            );
        }

        chart.getData().add(
                created
        );

        VBox card =
                chartCard(
                        "Auction Activity",
                        chart
                );

        HBox.setHgrow(
                card,
                Priority.ALWAYS
        );

        return card;
    }

    private VBox createQuickSummary() {

        VBox box =
                new VBox(
                        10
                );

        Label title =
                new Label(
                        "Quick Summary"
                );

        title.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;"
        );

        box.getChildren().addAll(
                title,
                createSummaryItem(
                        "Active Listings",
                        countActiveListings()
                ),
                createSummaryItem(
                        "Pending Verification",
                        countPendingVerifications()
                ),
                createSummaryItem(
                        "Active Auctions",
                        countActiveAuctions()
                ),
                createSummaryItem(
                        "Completed Auctions",
                        countCompletedAuctions()
                ),
                createSummaryItem(
                        "Total Views",
                        totalViews()
                )
        );

        box.setPadding(
                new Insets(16)
        );

        box.setPrefWidth(
                285
        );

        box.setMinHeight(225);

        box.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:15;" +
                "-fx-background-radius:15;" +
                "-fx-cursor:hand;"
        );

        return box;
    }

    private HBox createSummaryItem(
            String title,
            int value) {

        Label t =
                new Label(
                        title
                );

        t.setStyle(
                "-fx-text-fill:" +
                GREY +
                ";" +
                "-fx-font-size:14px;"
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label v =
                new Label(
                        String.valueOf(value)
                );

        v.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        HBox row =
                new HBox(
                        t,
                        spacer,
                        v
                );

        row.setPadding(
                new Insets(9)
        );

        row.setStyle(
                "-fx-background-color:#26162F;" +
                "-fx-background-radius:7;"
        );

        return row;
    }

    private VBox chartCard(
        String title,
        javafx.scene.Node node) {

    Label label =
            new Label(
                    title
            );

    label.setStyle(
            "-fx-text-fill:" +
            WHITE +
            ";" +
            "-fx-font-size:15px;" +
            "-fx-font-weight:bold;"
    );

    VBox box =
            new VBox(
                    10,
                    label,
                    node
            );

    box.setPadding(
            new Insets(16)
    );

    // NORMAL
    box.setStyle(
            "-fx-background-color:" +
            CARD +
            ";" +
            "-fx-border-color:" +
            BORDER +
            ";" +
            "-fx-border-width:1;" +
            "-fx-border-radius:10;" +
            "-fx-background-radius:10;" +
            "-fx-cursor:hand;"
    );

    return box;
}

    private VBox createRecentActivity() {

        recentActivity =
                new VBox(
                        10
                );

        recentActivity.setPadding(
                new Insets(0, 0, 18, 0)
        );

        Label title =
                new Label(
                        "Recent Activity"
                );

        title.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;"
        );

        recentActivity.getChildren().add(
                title
        );

        populateRecentActivity();

        return recentActivity;
    }

    private void populateRecentActivity() {

        if (recentActivity == null) {
            return;
        }

        VBox card =
                new VBox(
                        8
                );

        card.setPadding(
                new Insets(14, 16, 14, 16)
        );

        card.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-cursor:hand;"
        );

        int count = 0;

        for (
                ListingModel listing :
                listings
        ) {

            if (count >= 6) {
                break;
            }

            card.getChildren().add(
                    activityRow(
                            "Listing",
                            safe(
                                    listing.getAssetName()
                            ),
                            safe(
                                    listing.getStatus()
                            )
                    )
            );

            count++;
        }

        if (count < 6) {

            for (
                    AuctionModel auction :
                    auctions
            ) {

                if (count >= 6) {
                    break;
                }

                card.getChildren().add(
                        activityRow(
                                "Auction",
                                safe(
                                        auction.getAssetName()
                                ),
                                safe(
                                        auction.getStatus()
                                )
                        )
                );

                count++;
            }
        }

        if (count == 0) {

            Label empty =
                    new Label(
                            "No recent activity."
                    );

            empty.setStyle(
                    "-fx-text-fill:" +
                    GREY +
                    ";"
            );

            card.getChildren().add(
                    empty
            );
        }

        javafx.scene.effect.DropShadow recentShadow =
                new javafx.scene.effect.DropShadow();
        recentShadow.setRadius(14);
        recentShadow.setOffsetY(4);
        recentShadow.setColor(
                javafx.scene.paint.Color.rgb(0, 0, 0, 0.24)
        );
        card.setEffect(recentShadow);

        recentActivity.getChildren().add(
                card
        );

        recentActivity.setMinHeight(235);
    }

    private HBox activityRow(
            String type,
            String name,
            String status) {

        Label typeLabel =
                new Label(
                        type
                );

        typeLabel.setStyle(
                "-fx-text-fill:" +
                PURPLE +
                ";" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );

        Label nameLabel =
                new Label(
                        name
                );

        nameLabel.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;"
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label statusLabel =
                new Label(
                        status
                );

        statusLabel.setStyle(
                "-fx-text-fill:" +
                GREY +
                ";" +
                "-fx-font-size:12px;"
        );

        HBox row =
                new HBox(
                        12,
                        typeLabel,
                        nameLabel,
                        spacer,
                        statusLabel
                );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setPadding(
                new Insets(11, 10, 11, 10)
        );

        row.setMinHeight(44);

        row.setStyle(
                "-fx-background-color:#261A2C;" +
                "-fx-background-radius:8;" +
                "-fx-border-color:#39263F;" +
                "-fx-border-width:0 0 1 0;"
        );

        row.setOnMouseEntered(e ->
                row.setStyle(
                        "-fx-background-color:#30203A;" +
                        "-fx-background-radius:8;" +
                        "-fx-border-color:#63367A;" +
                        "-fx-border-width:0 0 1 0;"
                )
        );

        row.setOnMouseExited(e ->
                row.setStyle(
                        "-fx-background-color:#261A2C;" +
                        "-fx-background-radius:8;" +
                        "-fx-border-color:#39263F;" +
                        "-fx-border-width:0 0 1 0;"
                )
        );

        return row;
    }

   

    private void loadDashboardData() {

        users =
                safeList(
                        userController
                                .getAllUsers()
                );

        dealers =
                safeList(
                        dealerController
                                .getAllDealers()
                );

        listings =
                safeList(
                        listingsController
                                .getAllListings()
                );

        auctions =
                safeList(
                        auctionController
                                .getAllAuctions()
                );
    }

    private void updateDashboard() {

        if (statistics != null) {

            statistics.getChildren().clear();

            addStat(
                    0,
                    0,
                    String.valueOf(
                            users.size()
                    ),
                    "Total Users",
                    "Registered accounts"
            );

            addStat(
                    1,
                    0,
                    String.valueOf(
                            dealers.size()
                    ),
                    "Total Dealers",
                    "Registered dealers"
            );

            addStat(
                    2,
                    0,
                    String.valueOf(
                            listings.size()
                    ),
                    "Total Listings",
                    "All listings"
            );

            addStat(
                    0,
                    1,
                    String.valueOf(
                            countActiveAuctions()
                    ),
                    "Active Auctions",
                    "Currently active"
            );

            addStat(
                    1,
                    1,
                    String.valueOf(
                            countCompletedAuctions()
                    ),
                    "Completed Auctions",
                    "Successfully completed"
            );

            addStat(
                    2,
                    1,
                    String.valueOf(
                            countPendingVerifications()
                    ),
                    "Pending Verification",
                    "Needs admin review"
            );
        }

        if (middleSection != null) {

            middleSection.getChildren().clear();

            middleSection.getChildren().addAll(
                    createAuctionChart(),
                    createQuickSummary()
            );
        }

        if (recentActivity != null) {

            recentActivity.getChildren().clear();

            Label title =
                    new Label(
                            "Recent Activity"
                    );

            title.setStyle(
                    "-fx-text-fill:" +
                    WHITE +
                    ";" +
                    "-fx-font-size:19px;" +
                    "-fx-font-weight:bold;"
            );

            recentActivity.getChildren().add(
                    title
            );

            populateRecentActivity();
        }
    }

    private void addStat(
            int col,
            int row,
            String value,
            String title,
            String desc) {

        VBox card =
                createStatCard(
                        value,
                        title,
                        desc
                );

        statistics.add(
                card,
                col,
                row
        );

        GridPane.setHgrow(
                card,
                Priority.ALWAYS
        );
    }

    private int countActiveListings() {

        int count = 0;

        for (
                ListingModel listing :
                listings
        ) {

            if (
                    "Active".equalsIgnoreCase(
                            safe(
                                    listing.getStatus()
                            )
                    )
                    &&
                    "Approved".equalsIgnoreCase(
                            safe(
                                    listing.getVerificationStatus()
                            )
                    )
            ) {

                count++;
            }
        }

        return count;
    }

    private int countActiveAuctions() {

        int count = 0;

        for (
                AuctionModel auction :
                auctions
        ) {

            String status =
                    safe(
                            auction.getStatus()
                    );

            if (
                    "Live".equalsIgnoreCase(
                            status
                    )
            ) {

                count++;
            }
        }

        return count;
    }

    private int countCompletedAuctions() {

        int count = 0;

        for (
                AuctionModel auction :
                auctions
        ) {

            if (
                    "Completed".equalsIgnoreCase(
                            safe(
                                    auction.getStatus()
                            )
                    )
            ) {

                count++;
            }
        }

        return count;
    }

    private int countPendingVerifications() {

        int count = 0;

        for (
                DealerModel dealer :
                dealers
        ) {

            if (
                    "Pending".equalsIgnoreCase(
                            safe(
                                    dealer.getVerificationStatus()
                            )
                    )
            ) {

                count++;
            }
        }

        for (
                ListingModel listing :
                listings
        ) {

            if (
                    "Pending".equalsIgnoreCase(
                            safe(
                                    listing.getVerificationStatus()
                            )
                    )
            ) {

                count++;
            }
        }

        for (
                AuctionModel auction :
                auctions
        ) {

            if (
                    "Pending".equalsIgnoreCase(
                            safe(
                                    auction.getVerificationStatus()
                            )
                    )
            ) {

                count++;
            }
        }

        return count;
    }

    private int totalViews() {

        int total = 0;

        for (
                ListingModel listing :
                listings
        ) {

            total +=
                    listing.getViewCount();
        }

        return total;
    }

    private int countAuctionsForDate(
            LocalDate date) {

        int count = 0;

        for (
                AuctionModel auction :
                auctions
        ) {

            LocalDate created =
                    parseDate(
                            auction.getCreatedAt()
                    );

            if (
                    date.equals(
                            created
                    )
            ) {

                count++;
            }
        }

        return count;
    }

    private LocalDate parseDate(
            String value) {

        if (
                value == null ||
                value.isBlank()
        ) {

            return null;
        }

        try {

            return LocalDate.parse(
                    value
            );

        } catch (Exception ignored) {
        }

        try {

            return java.time.LocalDateTime
                    .parse(value)
                    .toLocalDate();

        } catch (Exception ignored) {
        }

        return null;
    }

    private <T> List<T> safeList(
            List<T> list) {

        return list == null
                ? new ArrayList<>()
                : list;
    }

    private String safe(
            String value) {

        return value == null
                ? ""
                : value;
    }
}