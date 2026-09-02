package com.core2web.view.dealer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.core2web.controller.AuctionController;
import com.core2web.controller.DealerController;
import com.core2web.controller.ListingsController;
import com.core2web.model.AuctionModel;
import com.core2web.model.DealerModel;
import com.core2web.model.ListingModel;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.effect.DropShadow;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class DealerAnalytics {

    private static final String BG_MAIN = "#18051F";
    private static final String CARD_BG = "#1A0B2E";
    private static final String CARD_BG_DARK = "#1A0B2E";
    private static final String CARD_BORDER = "#1E2438";

    private static final String FIELD_BG = "#0D101C";
    private static final String FIELD_BORDER = "#252C44";

    private static final String ACCENT_PURPLE = "#6366F1";
    private static final String ACCENT_PURPLE_HOVER = "#4F46E5";

    private static final String TEXT_PRIMARY = "#F8FAFC";
    private static final String TEXT_MUTED = "#94A3B8";
    private static final String TEXT_DIM = "#64748B";

    private static final String GREEN = "#34D399";
    private static final String BLUE = "#38BDF8";
    private static final String YELLOW = "#FBBF24";
    private static final String RED = "#F87171";
    private static final String PURPLE = "#A78BFA";

    // Card hover colours
    private static final String HOVER_PURPLE = "#A78BFA";
    private static final String HOVER_BLUE = "#38BDF8";
    private static final String HOVER_GREEN = "#34D399";
    private static final String HOVER_YELLOW = "#FBBF24";
    private static final String HOVER_PINK = "#FB7185";

   
    private final ListingsController listingsController =
            new ListingsController();

    private final DealerController dealerController =
            new DealerController();

    private final AuctionController auctionController =
            new AuctionController();

   
    private final String dealerId;

    private DealerModel dealer;

    private List<ListingModel> listings =
            new ArrayList<>();

    private List<AuctionModel> auctions =
            new ArrayList<>();

    private VBox mainContent;

    private StackPane loadingOverlay;

    private String selectedTimeFilter =
            "Last 30 Days";

  
    private static final DateTimeFormatter DISPLAY_TIME =
            DateTimeFormatter.ofPattern(
                    "dd MMM"
            );

    
    public DealerAnalytics(
            String dealerId) {

        this.dealerId = dealerId;
    }

    /* =========================================================
       MAIN SCENE
       ========================================================= */

    public StackPane getAnalyticsScene() {

        StackPane root =
                new StackPane();

        root.setStyle(
                "-fx-background-color: " +
                BG_MAIN + ";"
        );

        root.getStylesheets().add(
                createStylesheet()
        );

        mainContent =
                new VBox(20);

        mainContent.setPadding(
                new Insets(30, 36, 40, 36)
        );

        mainContent.setFillWidth(true);

        ScrollPane scroll =
                new ScrollPane(
                        mainContent
                );

        scroll.setFitToWidth(true);
        scroll.setFitToHeight(true);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setStyle(
                "-fx-background-color: transparent;"
        );

        loadingOverlay =
                createLoadingOverlay();

        loadingOverlay.setVisible(false);

        root.getChildren().addAll(
                scroll,
                loadingOverlay
        );

        loadAnalyticsData();

        return root;
    }

    /* =========================================================
       CSS
       ========================================================= */

    private String createStylesheet() {

        return "data:text/css," +

                ".scroll-pane {" +
                "-fx-background-color: transparent;" +
                "-fx-background: transparent;" +
                "-fx-border-color: transparent;" +
                "}" +

                ".scroll-pane > .viewport {" +
                "-fx-background-color: transparent;" +
                "}" +

                ".scroll-bar:vertical {" +
                "-fx-background-color: transparent;" +
                "-fx-pref-width: 9px;" +
                "-fx-padding: 0;" +
                "}" +

                ".scroll-bar:vertical .track {" +
                "-fx-background-color: transparent;" +
                "}" +

                ".scroll-bar:vertical .thumb {" +
                "-fx-background-color: #262D42;" +
                "-fx-background-radius: 8;" +
                "}" +

                ".scroll-bar:vertical .thumb:hover {" +
                "-fx-background-color: #6366F1;" +
                "}" +

                ".combo-box-popup .list-view {" +
                "-fx-background-color: #121624;" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: #262D42;" +
                "-fx-border-radius: 10;" +
                "-fx-padding: 4;" +
                "}" +

                ".combo-box-popup .list-cell {" +
                "-fx-background-color: transparent;" +
                "-fx-text-fill: #CBD5E1;" +
                "-fx-padding: 9 12;" +
                "-fx-font-size: 12px;" +
                "}" +

                ".combo-box-popup .list-cell:filled:hover {" +
                "-fx-background-color: #262142;" +
                "-fx-text-fill: #818CF8;" +
                "-fx-background-radius: 6;" +
                "}" +

                ".combo-box-popup .list-cell:filled:selected {" +
                "-fx-background-color: #4F46E5;" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 6;" +
                "}" +

                ".combo-box .arrow-button {" +
                "-fx-background-color: transparent;" +
                "}" +

                ".combo-box .arrow {" +
                "-fx-background-color: #94A3B8;" +
                "}" +

                ".chart-plot-background {" +
                "-fx-background-color: transparent;" +
                "}" +

                ".chart-vertical-grid-lines {" +
                "-fx-stroke: transparent;" +
                "}" +

                ".chart-horizontal-grid-lines {" +
                "-fx-stroke: #20253A;" +
                "-fx-stroke-dash-array: 4 4;" +
                "}" +

                ".axis {" +
                "-fx-tick-label-fill: #64748B;" +
                "-fx-font-size: 10px;" +
                "-fx-tick-mark-visible: false;" +
                "}" +

                ".axis:bottom {" +
                "-fx-border-color: #20253A transparent transparent transparent;" +
                "}" +

                ".axis:left {" +
                "-fx-border-color: transparent #20253A transparent transparent;" +
                "}" +

                ".chart-series-line {" +
                "-fx-stroke: #6366F1;" +
                "-fx-stroke-width: 3px;" +
                "}" +

                ".chart-line-symbol {" +
                "-fx-background-color: #6366F1, #121624;" +
                "-fx-background-insets: 0, 2;" +
                "-fx-background-radius: 6px;" +
                "-fx-padding: 4px;" +
                "}" +

                ".chart-legend {" +
                "-fx-background-color: transparent;" +
                "}" +

                ".chart-legend-item {" +
                "-fx-text-fill: #94A3B8;" +
                "-fx-font-size: 11px;" +
                "}" +

                ".data0.chart-pie {" +
                "-fx-pie-color: #6366F1;" +
                "}" +

                ".data1.chart-pie {" +
                "-fx-pie-color: #38BDF8;" +
                "}" +

                ".data2.chart-pie {" +
                "-fx-pie-color: #FBBF24;" +
                "}" +

                ".data3.chart-pie {" +
                "-fx-pie-color: #F87171;" +
                "}" +

                ".data4.chart-pie {" +
                "-fx-pie-color: #34D399;" +
                "}";
    }

    /* =========================================================
       LOADING
       ========================================================= */

    private StackPane createLoadingOverlay() {

        StackPane overlay =
                new StackPane();

        overlay.setStyle(
                "-fx-background-color: rgba(11,13,23,0.75);"
        );

        ProgressIndicator spinner =
                new ProgressIndicator();

        spinner.setMaxSize(
                45,
                45
        );

        Label label =
                new Label(
                        "Loading Analytics..."
                );

        label.setStyle(
                "-fx-text-fill: " +
                TEXT_PRIMARY +
                ";" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: 700;"
        );

        VBox box =
                new VBox(
                        12,
                        spinner,
                        label
                );

        box.setAlignment(
                Pos.CENTER
        );

        overlay.getChildren().add(
                box
        );

        return overlay;
    }

    /* =========================================================
       DATA LOADING
       ========================================================= */

    private void loadAnalyticsData() {

        if (loadingOverlay != null) {
            loadingOverlay.setVisible(true);
        }

        try {

            dealer =
                    dealerController.getDealer(
                            dealerId
                    );

            listings =
                    listingsController.getByDealerId(
                            dealerId
                    );

            auctions =
                    auctionController.getByDealerId(
                            dealerId
                    );

            if (listings == null) {
                listings =
                        new ArrayList<>();
            }

            if (auctions == null) {
                auctions =
                        new ArrayList<>();
            }

            refreshAnalytics();

        } finally {

            if (loadingOverlay != null) {
                loadingOverlay.setVisible(false);
            }
        }
    }

    /* =========================================================
       REFRESH
       ========================================================= */

    public void refreshAnalytics() {

        if (mainContent == null) {
            return;
        }

        mainContent.getChildren().clear();

        mainContent.getChildren().add(
                createHeader()
        );

        mainContent.getChildren().add(
                createKpiGrid()
        );

        HBox chartsRow =
                new HBox(
                        18,
                        createBiddingPerformanceCard(),
                        createInventoryDistributionCard()
                );

        HBox.setHgrow(
                chartsRow.getChildren().get(0),
                Priority.ALWAYS
        );

        HBox.setHgrow(
                chartsRow.getChildren().get(1),
                Priority.ALWAYS
        );

        mainContent.getChildren().add(
                chartsRow
        );

        HBox bottomRow =
                new HBox(
                        18,
                        createAuctionPerformanceCard(),
                        createTopAuctionsCard()
                );

        HBox.setHgrow(
                bottomRow.getChildren().get(0),
                Priority.ALWAYS
        );

        HBox.setHgrow(
                bottomRow.getChildren().get(1),
                Priority.ALWAYS
        );

        mainContent.getChildren().add(
                bottomRow
        );

        mainContent.getChildren().add(
                createSummaryCard()
        );
    }

    /* =========================================================
       HEADER
       ========================================================= */

    private HBox createHeader() {

        VBox titleBox =
                new VBox(5);

        Label title =
                new Label(
                        "Analytics"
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
                        "Track your inventory, auctions and bidding performance"
                );

        subtitle.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 13px;"
        );

        titleBox.getChildren().addAll(
                title,
                subtitle
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        ComboBox<String> filter =
                createTimeFilter();

        Button refresh =
                createPrimaryButton(
                        "↻  Refresh"
                );

        refresh.setOnAction(
                e -> loadAnalyticsData()
        );

        HBox header =
                new HBox(
                        12,
                        titleBox,
                        spacer,
                        filter,
                        refresh
                );

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        return header;
    }

    /* =========================================================
       TIME FILTER
       ========================================================= */

    private ComboBox<String> createTimeFilter() {

        ComboBox<String> combo =
                new ComboBox<>(
                        FXCollections.observableArrayList(
                                "Last 7 Days",
                                "Last 30 Days",
                                "Last 90 Days",
                                "All Time"
                        )
                );

        combo.setValue(
                selectedTimeFilter
        );

        combo.setPrefHeight(
                38
        );

        combo.setStyle(
                "-fx-background-color: #151A29;" +
                "-fx-text-fill: white;" +
                "-fx-border-color: #27314C;" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: 600;" +
                "-fx-cursor: hand;"
        );

        combo.setButtonCell(
                new ListCell<>() {

                    @Override
                    protected void updateItem(
                            String item,
                            boolean empty) {

                        super.updateItem(
                                item,
                                empty
                        );

                        if (empty ||
                                item == null) {

                            setText(null);

                        } else {

                            setText(item);

                            setStyle(
                                    "-fx-text-fill: white;" +
                                    "-fx-font-size: 12px;" +
                                    "-fx-font-weight: 600;"
                            );
                        }
                    }
                }
        );

        combo.setOnAction(
                e -> {

                    selectedTimeFilter =
                            combo.getValue();

                    refreshAnalytics();
                }
        );

        return combo;
    }

    /* =========================================================
       KPI GRID
       ========================================================= */

    private GridPane createKpiGrid() {

        GridPane grid =
                new GridPane();

        grid.setHgap(14);
        grid.setVgap(14);

        int totalListings =
                listings.size();

        int activeListings =
                countListingStatus(
                        "Active"
                );

        int totalAuctions =
                auctions.size();

        int liveAuctions =
                countAuctionStatus(
                        "Live"
                );

        int totalBids =
                countBids();

        int completedAuctions =
                countAuctionStatus(
                        "Completed"
                );

        int totalViews =
                countViews();

        double rating =
                dealer != null
                        ? dealer.getRating()
                        : 0.0;

        grid.add(
                createKpiCard(
                        "▣",
                        "#21183A",
                        PURPLE,
                        "Total Listings",
                        String.valueOf(
                                totalListings
                        ),
                        activeListings +
                                " active",
                        activeListings > 0
                ),
                0,
                0
        );

        grid.add(
                createKpiCard(
                        "◇",
                        "#10263A",
                        BLUE,
                        "Auctions",
                        String.valueOf(
                                totalAuctions
                        ),
                        liveAuctions +
                                " live now",
                        liveAuctions > 0
                ),
                1,
                0
        );

        grid.add(
                createKpiCard(
                        "♟",
                        "#102D26",
                        GREEN,
                        "Total Bids",
                        String.valueOf(
                                totalBids
                        ),
                        totalBids > 0
                                ? "Bids received"
                                : "No bids yet",
                        totalBids > 0
                ),
                2,
                0
        );

        grid.add(
                createKpiCard(
                        "◫",
                        "#322713",
                        YELLOW,
                        "Listing Views",
                        String.valueOf(
                                totalViews
                        ),
                        "Total views",
                        totalViews > 0
                ),
                3,
                0
        );

        grid.add(
                createKpiCard(
                        "★",
                        "#321521",
                        "#FB7185",
                        "Dealer Rating",
                        String.format(
                                "%.1f",
                                rating
                        ),
                        dealer != null
                                ? dealer.getTotalReviews() +
                                  " reviews"
                                : "No reviews",
                        rating > 0
                ),
                4,
                0
        );

        for (Node node :
                grid.getChildren()) {

            GridPane.setHgrow(
                    node,
                    Priority.ALWAYS
            );
        }

        return grid;
    }

    /* =========================================================
       KPI CARD
       ========================================================= */

    private StackPane createKpiCard(
            String iconSymbol,
            String iconBg,
            String iconColor,
            String title,
            String value,
            String subtitle,
            boolean positive) {

        StackPane root =
                new StackPane();

        VBox content =
                new VBox(12);

        content.setPadding(
                new Insets(16)
        );

        content.setStyle(
                "-fx-background-color: " +
                CARD_BG +
                ";" +
                "-fx-border-color: " +
                CARD_BORDER +
                ";" +
                "-fx-border-radius: 14;" +
                "-fx-background-radius: 14;"
        );

        StackPane iconBox =
                new StackPane();

        iconBox.setPrefSize(
                40,
                40
        );

        iconBox.setMaxSize(
                40,
                40
        );

        iconBox.setStyle(
                "-fx-background-color: " +
                iconBg +
                ";" +
                "-fx-background-radius: 10;"
        );

        Label icon =
                new Label(
                        iconSymbol
                );

        icon.setStyle(
                "-fx-text-fill: " +
                iconColor +
                ";" +
                "-fx-font-size: 17px;" +
                "-fx-font-weight: 800;"
        );

        iconBox.getChildren().add(
                icon
        );

        Label titleLabel =
                new Label(
                        title
                );

        titleLabel.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: 600;"
        );

        Label valueLabel =
                new Label(
                        value
                );

        valueLabel.setStyle(
                "-fx-text-fill: " +
                TEXT_PRIMARY +
                ";" +
                "-fx-font-size: 22px;" +
                "-fx-font-weight: 800;"
        );

        VBox valueBox =
                new VBox(
                        2,
                        titleLabel,
                        valueLabel
                );

        HBox top =
                new HBox(
                        12,
                        iconBox,
                        valueBox
                );

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        Label sub =
                new Label(
                        subtitle
                );

        sub.setStyle(
                "-fx-text-fill: " +
                (positive
                        ? GREEN
                        : TEXT_DIM) +
                ";" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: 600;"
        );

        content.getChildren().addAll(
                top,
                sub
        );

        root.getChildren().add(
                content
        );

        String normalStyle =
                "-fx-background-color: " +
                CARD_BG +
                ";" +
                "-fx-border-color: " +
                CARD_BORDER +
                ";" +
                "-fx-border-radius: 14;" +
                "-fx-background-radius: 14;";

        content.setStyle(
                normalStyle
        );

        /*
         * Every KPI gets its own hover character:
         * Listings = purple halo
         * Auctions = blue halo
         * Bids = green halo
         * Views = warm yellow halo
         * Rating = pink halo
         */
        double glowRadius = 24;
        double glowSpread = 0.06;
        double glowOpacity = 0.40;

        if ("Total Listings".equals(title)) {
            glowRadius = 26;
            glowSpread = 0.10;
            glowOpacity = 0.42;
        } else if ("Auctions".equals(title)) {
            glowRadius = 20;
            glowSpread = 0.16;
            glowOpacity = 0.45;
        } else if ("Total Bids".equals(title)) {
            glowRadius = 30;
            glowSpread = 0.04;
            glowOpacity = 0.36;
        } else if ("Listing Views".equals(title)) {
            glowRadius = 22;
            glowSpread = 0.12;
            glowOpacity = 0.40;
        } else if ("Dealer Rating".equals(title)) {
            glowRadius = 28;
            glowSpread = 0.08;
            glowOpacity = 0.44;
        }

        DropShadow cardGlow =
                new DropShadow(
                        glowRadius,
                        Color.web(
                                iconColor,
                                glowOpacity
                        )
                );

        cardGlow.setSpread(glowSpread);

        content.setOnMouseEntered(
                e -> {
                    content.setEffect(cardGlow);

                    String hoverTint = "#21183A";

                    if ("Total Listings".equals(title)) {
                        hoverTint = "#21183A";
                    } else if ("Auctions".equals(title)) {
                        hoverTint = "#10263A";
                    } else if ("Total Bids".equals(title)) {
                        hoverTint = "#102D26";
                    } else if ("Listing Views".equals(title)) {
                        hoverTint = "#322713";
                    } else if ("Dealer Rating".equals(title)) {
                        hoverTint = "#321521";
                    }

                    content.setStyle(
                            "-fx-background-color: " + hoverTint + ";" +
                            "-fx-border-color: " + iconColor + ";" +
                            "-fx-border-width: 1;" +
                            "-fx-border-radius: 14;" +
                            "-fx-background-radius: 14;"
                    );

                    content.setScaleX(1.006);
                    content.setScaleY(1.006);
                }
        );

        content.setOnMouseExited(
                e -> {
                    content.setEffect(null);
                    content.setStyle(normalStyle);
                    content.setScaleX(1.0);
                    content.setScaleY(1.0);
                }
        );

        return root;
    }

    /* =========================================================
       BIDDING PERFORMANCE
       ========================================================= */

    private StackPane createBiddingPerformanceCard() {

        StackPane root =
                new StackPane();

        Label title =
                createCardTitle(
                        "Bidding Performance"
                );

        Label subtitle =
                createCardSubtitle(
                        "Bid activity across your auctions"
                );

        VBox heading =
                new VBox(
                        3,
                        title,
                        subtitle
                );

        CategoryAxis xAxis =
                new CategoryAxis();

        NumberAxis yAxis =
                new NumberAxis();

        xAxis.setLabel(
                "Auctions"
        );

        yAxis.setLabel(
                "Number of Bids"
        );

        yAxis.setForceZeroInRange(
                true
        );

        LineChart<String, Number> chart =
                new LineChart<>(
                        xAxis,
                        yAxis
                );

        chart.setLegendVisible(
                false
        );

        chart.setAnimated(
                false
        );

        chart.setCreateSymbols(
                true
        );

        chart.setPrefHeight(
                260
        );

        XYChart.Series<String, Number>
                series =
                new XYChart.Series<>();

        List<AuctionModel> filtered =
                getFilteredAuctions();

        int index = 1;

        for (AuctionModel auction :
                filtered) {

            if (auction == null) {
                continue;
            }

            String label =
                    auction.getAssetName();

            if (label == null ||
                    label.isBlank()) {

                label =
                        "Auction " +
                        index;
            }

            if (label.length() > 12) {
                label =
                        label.substring(
                                0,
                                12
                        ) + "...";
            }

            series.getData().add(
                    new XYChart.Data<>(
                            label,
                            auction.getBidCount()
                    )
            );

            index++;
        }

        if (series.getData().isEmpty()) {

            series.getData().add(
                    new XYChart.Data<>(
                            "No Data",
                            0
                    )
            );
        }

        chart.getData().add(
                series
        );

        // Show the bid count directly on every graph point.
        for (XYChart.Data<String, Number> data :
                series.getData()) {

            StackPane point =
                    new StackPane();

            Circle dot =
                    new Circle(
                            5,
                            Color.web(
                                    ACCENT_PURPLE
                            )
                    );

            Label valueLabel =
                    new Label(
                            String.valueOf(
                                    data.getYValue()
                            )
                    );

            valueLabel.setStyle(
                    "-fx-text-fill: " +
                    TEXT_PRIMARY +
                    ";" +
                    "-fx-font-size: 10px;" +
                    "-fx-font-weight: 800;" +
                    "-fx-background-color: #121624;" +
                    "-fx-background-radius: 5;" +
                    "-fx-padding: 2 5;"
            );

            point.getChildren().addAll(
                    dot,
                    valueLabel
            );

            point.setTranslateY(
                    -18
            );

            data.setNode(
                    point
            );
        }

        VBox content =
                new VBox(
                        14,
                        heading,
                        chart
                );

        styleCard(
                content,
                HOVER_PURPLE
        );

        root.getChildren().add(
                content
        );

        return root;
    }

    /* =========================================================
       INVENTORY DISTRIBUTION
       ========================================================= */

    private StackPane createInventoryDistributionCard() {

        StackPane root =
                new StackPane();

        Label title =
                createCardTitle(
                        "Inventory Distribution"
                );

        Label subtitle =
                createCardSubtitle(
                        "Listings grouped by category"
                );

        PieChart chart =
                new PieChart();

        chart.setLabelsVisible(
                true
        );

        chart.setLegendVisible(
                true
        );

        chart.setPrefHeight(
                245
        );

        Map<String, Integer>
                categoryCounts =
                new HashMap<>();

        for (ListingModel listing :
                listings) {

            if (listing == null) {
                continue;
            }

            String category =
                    listing.getCategory();

            if (category == null ||
                    category.isBlank()) {

                category =
                        "General";
            }

            categoryCounts.put(
                    category,
                    categoryCounts.getOrDefault(
                            category,
                            0
                    ) + 1
            );
        }

        if (categoryCounts.isEmpty()) {

            chart.getData().add(
                    new PieChart.Data(
                            "No Listings",
                            1
                    )
            );

        } else {

            for (Map.Entry<String, Integer>
                    entry :
                    categoryCounts.entrySet()) {

                chart.getData().add(
                        new PieChart.Data(
                                entry.getKey(),
                                entry.getValue()
                        )
                );
            }
        }

        VBox content =
                new VBox(
                        14,
                        title,
                        subtitle,
                        chart
                );

        styleCard(
                content,
                HOVER_BLUE
        );

        root.getChildren().add(
                content
        );

        return root;
    }

    /* =========================================================
       AUCTION PERFORMANCE
       ========================================================= */

    private StackPane createAuctionPerformanceCard() {

        StackPane root =
                new StackPane();

        Label title =
                createCardTitle(
                        "Auction Performance"
                );

        Label subtitle =
                createCardSubtitle(
                        "Current auction status breakdown"
                );

        VBox rows =
                new VBox(
                        14
                );

        int scheduled =
                countAuctionStatus(
                        "Scheduled"
                );

        int live =
                countAuctionStatus(
                        "Live"
                );

        int completed =
                countAuctionStatus(
                        "Completed"
                );

        int cancelled =
                countAuctionStatus(
                        "Cancelled"
                );

        rows.getChildren().add(
                createStatusRow(
                        BLUE,
                        scheduled,
                        "Scheduled",
                        "Upcoming auctions"
                )
        );

        rows.getChildren().add(
                createStatusRow(
                        GREEN,
                        live,
                        "Live",
                        "Currently running"
                )
        );

        rows.getChildren().add(
                createStatusRow(
                        PURPLE,
                        completed,
                        "Completed",
                        "Finished auctions"
                )
        );

        rows.getChildren().add(
                createStatusRow(
                        RED,
                        cancelled,
                        "Cancelled",
                        "Cancelled auctions"
                )
        );

        VBox content =
                new VBox(
                        14,
                        title,
                        subtitle,
                        rows
                );

        styleCard(
                content,
                HOVER_GREEN
        );

        root.getChildren().add(
                content
        );

        return root;
    }

    /* =========================================================
       STATUS ROW
       ========================================================= */

    private HBox createStatusRow(
            String color,
            int count,
            String status,
            String description) {

        Circle dot =
                new Circle(
                        5,
                        Color.web(color)
                );

        Label countLabel =
                new Label(
                        String.valueOf(
                                count
                        )
                );

        countLabel.setStyle(
                "-fx-text-fill: " +
                TEXT_PRIMARY +
                ";" +
                "-fx-font-size: 15px;" +
                "-fx-font-weight: 800;"
        );

        Label statusLabel =
                new Label(
                        status
                );

        statusLabel.setStyle(
                "-fx-text-fill: " +
                TEXT_PRIMARY +
                ";" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: 700;"
        );

        Label descriptionLabel =
                new Label(
                        description
                );

        descriptionLabel.setStyle(
                "-fx-text-fill: " +
                TEXT_DIM +
                ";" +
                "-fx-font-size: 10.5px;"
        );

        VBox text =
                new VBox(
                        2,
                        statusLabel,
                        descriptionLabel
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label percentage =
                new Label(
                        getPercentageText(
                                count,
                                auctions.size()
                        )
                );

        percentage.setStyle(
                "-fx-text-fill: " +
                color +
                ";" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: 700;"
        );

        HBox row =
                new HBox(
                        10,
                        dot,
                        countLabel,
                        text,
                        spacer,
                        percentage
                );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        return row;
    }

    /* =========================================================
       TOP AUCTIONS
       ========================================================= */

    private StackPane createTopAuctionsCard() {

        StackPane root =
                new StackPane();

        Label title =
                createCardTitle(
                        "Top Performing Auctions"
                );

        Label subtitle =
                createCardSubtitle(
                        "Ranked by number of bids"
                );

        VBox rows =
                new VBox(
                        10
                );

        List<AuctionModel> sorted =
                new ArrayList<>(
                        auctions
                );

        sorted.sort(
                Comparator.comparingInt(
                        AuctionModel::getBidCount
                ).reversed()
        );

        int rank = 1;

        for (AuctionModel auction :
                sorted) {

            if (auction == null) {
                continue;
            }

            if (rank > 5) {
                break;
            }

            rows.getChildren().add(
                    createTopAuctionRow(
                            rank,
                            auction
                    )
            );

            rank++;
        }

        if (rows.getChildren().isEmpty()) {

            Label empty =
                    new Label(
                            "No auctions available"
                    );

            empty.setStyle(
                    "-fx-text-fill: " +
                    TEXT_MUTED +
                    ";" +
                    "-fx-font-size: 12px;"
            );

            rows.getChildren().add(
                    empty
            );
        }

        VBox content =
                new VBox(
                        14,
                        title,
                        subtitle,
                        rows
                );

        styleCard(
                content,
                HOVER_YELLOW
        );

        root.getChildren().add(
                content
        );

        return root;
    }

    /* =========================================================
       TOP AUCTION ROW
       ========================================================= */

    private HBox createTopAuctionRow(
            int rank,
            AuctionModel auction) {

        StackPane rankBox =
                new StackPane();

        rankBox.setPrefSize(
                32,
                32
        );

        rankBox.setMaxSize(
                32,
                32
        );

        rankBox.setStyle(
                "-fx-background-color: #1A2033;" +
                "-fx-background-radius: 8;"
        );

        Label rankLabel =
                new Label(
                        "#" + rank
                );

        rankLabel.setStyle(
                "-fx-text-fill: " +
                PURPLE +
                ";" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: 800;"
        );

        rankBox.getChildren().add(
                rankLabel
        );

        String name =
                safe(
                        auction.getAssetName()
                );

        if (name.length() > 22) {

            name =
                    name.substring(
                            0,
                            22
                    ) + "...";
        }

        Label nameLabel =
                new Label(
                        name
                );

        nameLabel.setStyle(
                "-fx-text-fill: " +
                TEXT_PRIMARY +
                ";" +
                "-fx-font-size: 12.5px;" +
                "-fx-font-weight: 700;"
        );

        Label statusLabel =
                new Label(
                        safe(
                                auction.getStatus()
                        )
                );

        statusLabel.setStyle(
                "-fx-text-fill: " +
                getStatusColor(
                        auction.getStatus()
                ) +
                ";" +
                "-fx-font-size: 10.5px;"
        );

        VBox info =
                new VBox(
                        3,
                        nameLabel,
                        statusLabel
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label bids =
                new Label(
                        auction.getBidCount() +
                        " bids"
                );

        bids.setStyle(
                "-fx-text-fill: " +
                BLUE +
                ";" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: 700;"
        );

        HBox row =
                new HBox(
                        10,
                        rankBox,
                        info,
                        spacer,
                        bids
                );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setPadding(
                new Insets(
                        8,
                        0,
                        8,
                        0
                )
        );

        String rowNormal =
                "-fx-background-color: transparent;" +
                "-fx-background-radius: 8;";

        String rowHover =
                "-fx-background-color: #21183A;" +
                "-fx-background-radius: 8;";

        row.setStyle(
                rowNormal
        );

        row.setOnMouseEntered(
                e -> row.setStyle(
                        rowHover
                )
        );

        row.setOnMouseExited(
                e -> row.setStyle(
                        rowNormal
                )
        );

        return row;
    }

    /* =========================================================
       SUMMARY
       ========================================================= */

    private StackPane createSummaryCard() {

        StackPane root =
                new StackPane();

        VBox content =
                new VBox(
                        8
                );

        content.setPadding(
                new Insets(18)
        );

        content.setStyle(
                "-fx-background-color: " +
                CARD_BG +
                ";" +
                "-fx-border-color: " +
                CARD_BORDER +
                ";" +
                "-fx-border-radius: 14;" +
                "-fx-background-radius: 14;"
        );

        Label title =
                createCardTitle(
                        "Business Summary"
                );

        Label summary =
                new Label(
                        buildSummaryText()
                );

        summary.setWrapText(
                true
        );

        summary.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 12px;" +
                "-fx-line-spacing: 3px;"
        );

        content.getChildren().addAll(
                title,
                summary
        );

        root.getChildren().add(
                content
        );

        DropShadow summaryGlow =
                new DropShadow(
                        20,
                        Color.web(
                                HOVER_PINK,
                                0.50
                        )
                );

        content.setOnMouseEntered(
                e -> {
                    content.setEffect(summaryGlow);
                    content.setScaleX(1.008);
                    content.setScaleY(1.008);
                }
        );

        content.setOnMouseExited(
                e -> {
                    content.setEffect(null);
                    content.setScaleX(1.0);
                    content.setScaleY(1.0);
                }
        );

        return root;
    }

    /* =========================================================
       SUMMARY TEXT
       ========================================================= */

    private String buildSummaryText() {

        int active =
                countListingStatus(
                        "Active"
                );

        int live =
                countAuctionStatus(
                        "Live"
                );

        int completed =
                countAuctionStatus(
                        "Completed"
                );

        int bids =
                countBids();

        return "You currently have " +
                listings.size() +
                " inventory item(s), " +
                active +
                " active listing(s), and " +
                auctions.size() +
                " auction(s). " +
                live +
                " auction(s) are live and " +
                completed +
                " auction(s) have been completed. " +
                "Your auctions have received " +
                bids +
                " total bid(s).";
    }

    /* =========================================================
       CARD HELPERS
       ========================================================= */

    private Label createCardTitle(
            String text) {

        Label label =
                new Label(
                        text
                );

        label.setStyle(
                "-fx-text-fill: " +
                TEXT_PRIMARY +
                ";" +
                "-fx-font-size: 16px;" +
                "-fx-font-weight: 800;"
        );

        return label;
    }

    private Label createCardSubtitle(
            String text) {

        Label label =
                new Label(
                        text
                );

        label.setStyle(
                "-fx-text-fill: " +
                TEXT_DIM +
                ";" +
                "-fx-font-size: 11px;"
        );

        return label;
    }

    private void styleCard(
            VBox card,
            String hoverColor) {

        card.setPadding(
                new Insets(18)
        );

        String normalStyle =
                "-fx-background-color: " +
                CARD_BG +
                ";" +
                "-fx-border-color: " +
                CARD_BORDER +
                ";" +
                "-fx-border-radius: 14;" +
                "-fx-background-radius: 14;";

        card.setStyle(
                normalStyle
        );

        DropShadow cardGlow =
                new DropShadow(
                        20,
                        Color.web(
                                hoverColor,
                                0.50
                        )
                );

        card.setOnMouseEntered(
                e -> {
                    card.setEffect(cardGlow);
                    card.setScaleX(1.008);
                    card.setScaleY(1.008);
                }
        );

        card.setOnMouseExited(
                e -> {
                    card.setEffect(null);
                    card.setScaleX(1.0);
                    card.setScaleY(1.0);
                }
        );

        VBox.setVgrow(
                card,
                Priority.ALWAYS
        );
    }

    /* =========================================================
       BUTTON
       ========================================================= */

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
                        18,
                        0,
                        18
                )
        );

        String base =
                "-fx-background-color: " +
                ACCENT_PURPLE +
                ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 10;" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: 700;" +
                "-fx-cursor: hand;";

        String hover =
                "-fx-background-color: " +
                ACCENT_PURPLE_HOVER +
                ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 10;" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: 700;" +
                "-fx-cursor: hand;";

        button.setStyle(
                base
        );

        button.setOnMouseEntered(
                e -> button.setStyle(
                        hover
                )
        );

        button.setOnMouseExited(
                e -> button.setStyle(
                        base
                )
        );

        return button;
    }

    /* =========================================================
       DATA HELPERS
       ========================================================= */

    private int countListingStatus(
            String status) {

        int count = 0;

        for (ListingModel listing :
                listings) {

            if (listing != null &&
                    status.equalsIgnoreCase(
                            safe(
                                    listing.getStatus()
                            )
                    )) {

                count++;
            }
        }

        return count;
    }

    private int countAuctionStatus(
            String status) {

        int count = 0;

        for (AuctionModel auction :
                auctions) {

            if (auction != null &&
                    status.equalsIgnoreCase(
                            safe(
                                    auction.getStatus()
                            )
                    )) {

                count++;
            }
        }

        return count;
    }

    private int countBids() {

        int count = 0;

        for (AuctionModel auction :
                auctions) {

            if (auction != null) {

                count +=
                        Math.max(
                                0,
                                auction.getBidCount()
                        );
            }
        }

        return count;
    }

    private int countViews() {

        int count = 0;

        for (ListingModel listing :
                listings) {

            if (listing != null) {

                count +=
                        Math.max(
                                0,
                                listing.getViewCount()
                        );
            }
        }

        return count;
    }

    /* =========================================================
       FILTERED AUCTIONS
       ========================================================= */

    private List<AuctionModel>
    getFilteredAuctions() {

        if ("All Time".equals(
                selectedTimeFilter
        )) {

            return new ArrayList<>(
                    auctions
            );
        }

        int days = 30;

        if ("Last 7 Days".equals(
                selectedTimeFilter
        )) {

            days = 7;

        } else if ("Last 90 Days".equals(
                selectedTimeFilter
        )) {

            days = 90;
        }

        LocalDateTime cutoff =
                LocalDateTime.now()
                        .minusDays(
                                days
                        );

        List<AuctionModel> result =
                new ArrayList<>();

        for (AuctionModel auction :
                auctions) {

            if (auction == null) {
                continue;
            }

            String created =
                    auction.getCreatedAt();

            if (created == null ||
                    created.isBlank()) {

                result.add(
                        auction
                );

                continue;
            }

            try {

                LocalDateTime date =
                        LocalDateTime.parse(
                                created
                        );

                if (!date.isBefore(
                        cutoff
                )) {

                    result.add(
                            auction
                    );
                }

            } catch (
                    DateTimeParseException e) {

                /*
                 * Existing records may contain
                 * timestamps in a different format.
                 * Keep them visible rather than
                 * silently removing them.
                 */

                result.add(
                        auction
                );
            }
        }

        return result;
    }

    /* =========================================================
       STATUS COLOR
       ========================================================= */

    private String getStatusColor(
            String status) {

        if (status == null) {
            return TEXT_MUTED;
        }

        if ("Live".equalsIgnoreCase(
                status
        )) {

            return GREEN;
        }

        if ("Scheduled".equalsIgnoreCase(
                status
        )) {

            return BLUE;
        }

        if ("Completed".equalsIgnoreCase(
                status
        )) {

            return PURPLE;
        }

        if ("Cancelled".equalsIgnoreCase(
                status
        )) {

            return RED;
        }

        return TEXT_MUTED;
    }

    /* =========================================================
       PERCENTAGE
       ========================================================= */

    private String getPercentageText(
            int value,
            int total) {

        if (total <= 0) {
            return "0%";
        }

        double percentage =
                ((double) value /
                        total) *
                        100.0;

        return String.format(
                "%.0f%%",
                percentage
        );
    }

    /* =========================================================
       SAFE STRING
       ========================================================= */

    private String safe(
            String value) {

        return value == null
                ? ""
                : value;
    }
}