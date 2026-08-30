package com.core2web.view.dealer;

import java.util.ArrayList;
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
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ProgressIndicator;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class DealerAnalytics {

    private static final String BG_MAIN = "#030611";
    private static final String CARD_BG = "#080B1A";
    private static final String CARD_BORDER = "#171B32";
    private static final String TEXT_PRIMARY = "#FFFFFF";
    private static final String TEXT_MUTED = "#7E869E";
    private static final String ACCENT_PURPLE = "#9D2BFF";
    private static final String ACCENT_PURPLE_HOVER = "#8219DE";
    private static final String GREEN_TREND = "#10B981";
    private static final String RED_TREND = "#EF4444";

    private final ListingsController listingsController = new ListingsController();
    private final DealerController dealerController = new DealerController();
    private final AuctionController auctionController = new AuctionController();

    private final String dealerId;
    private DealerModel dealer;
    private List<ListingModel> listings = new ArrayList<>();
    private List<AuctionModel> auctions = new ArrayList<>();

    private VBox mainContent;
    private StackPane loadingOverlay;
    private String selectedTimeFilter = "Last 30 Days";
    private String activeTimeToggle = "Month";

    public DealerAnalytics(String dealerId) {
        this.dealerId = dealerId;
    }

    public StackPane getAnalyticsScene() {
        StackPane root = new StackPane();
        root.setStyle("-fx-background-color: " + BG_MAIN + ";");

        // Dynamic Neon & Glassmorphic CSS Engine with Dark ScrollBar Styling
        root.getStylesheets().add("data:text/css," +
            /* Modern Dark ScrollBar */
            ".scroll-pane { -fx-background-color: transparent; -fx-background: transparent; -fx-border-color: transparent; }" +
            ".scroll-pane > .viewport { -fx-background-color: transparent; }" +
            ".scroll-bar:vertical { -fx-background-color: transparent; -fx-pref-width: 8px; -fx-padding: 0; }" +
            ".scroll-bar:vertical .track { -fx-background-color: #080B1A; -fx-background-radius: 4px; -fx-border-color: transparent; }" +
            ".scroll-bar:vertical .thumb { -fx-background-color: #1E2548; -fx-background-radius: 4px; }" +
            ".scroll-bar:vertical .thumb:hover { -fx-background-color: #9D2BFF; }" +
            ".scroll-bar:vertical .thumb:pressed { -fx-background-color: #8219DE; }" +
            ".scroll-bar:vertical .increment-button, .scroll-bar:vertical .decrement-button { -fx-background-color: transparent; -fx-padding: 0; -fx-pref-height: 0; }" +
            ".scroll-bar:vertical .increment-arrow, .scroll-bar:vertical .decrement-arrow { -fx-shape: ' '; -fx-padding: 0; }" +

            /* Dropdown Popup */
            ".combo-box-popup .list-view { -fx-background-color: #0B0E22; -fx-background-insets: 0; -fx-padding: 6px; -fx-background-radius: 8px; -fx-border-color: #1F2542; -fx-border-radius: 8px; }" +
            ".combo-box-popup .list-cell { -fx-background-color: transparent; -fx-text-fill: #CBD5E1; -fx-padding: 8 14; -fx-font-size: 12px; }" +
            ".combo-box-popup .list-cell:filled:hover { -fx-background-color: #1A1F3C; -fx-text-fill: #A824FF; -fx-background-radius: 6px; }" +
            ".combo-box-popup .list-cell:filled:selected { -fx-background-color: #1A1F3C; -fx-text-fill: #A824FF; -fx-background-radius: 6px; }" +
            ".combo-box .arrow-button { -fx-background-color: transparent; }" +
            ".combo-box .arrow { -fx-background-color: #7E869E; }" +

            /* Chart Styling */
            ".chart { -fx-padding: 0; }" +
            ".chart-plot-background { -fx-background-color: transparent; }" +
            ".chart-vertical-grid-lines { -fx-stroke: transparent; }" +
            ".chart-horizontal-grid-lines { -fx-stroke: #14182E; -fx-stroke-dash-array: 4 4; }" +
            ".axis { -fx-tick-label-fill: #64748B; -fx-font-size: 10px; -fx-tick-mark-visible: false; -fx-border-color: transparent; }" +
            ".axis:bottom { -fx-border-color: #181D36 transparent transparent transparent; }" +
            ".axis:left { -fx-border-color: transparent #181D36 transparent transparent; }" +
            ".chart-series-line { -fx-stroke: #A824FF; -fx-stroke-width: 3px; -fx-effect: dropshadow(gaussian, rgba(168,36,255,0.6), 10, 0, 0, 0); }" +
            ".chart-line-symbol { -fx-background-color: #A824FF, #FFFFFF; -fx-background-insets: 0, 2; -fx-background-radius: 5px; -fx-padding: 4px; }" +
            ".data0.chart-pie { -fx-pie-color: #8B5CF6; }" +
            ".data1.chart-pie { -fx-pie-color: #06B6D4; }" +
            ".data2.chart-pie { -fx-pie-color: #F59E0B; }" +
            ".data3.chart-pie { -fx-pie-color: #F43F5E; }" +
            ".data4.chart-pie { -fx-pie-color: #10B981; }" +
            ".chart-legend { -fx-background-color: transparent; -fx-padding: 8px; }" +
            ".chart-legend-item { -fx-text-fill: #94A3B8; -fx-font-size: 11px; }" +
            ".progress-indicator .indicator { -fx-progress-color: #9D2BFF; }"
        );

        StackPane ambientGlowLayer = createAmbientGlowLayer();

        mainContent = new VBox(20);
        mainContent.setPadding(new Insets(24));
        mainContent.setStyle("-fx-background-color: transparent;");

        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);

        loadingOverlay = createLoadingOverlay();
        loadingOverlay.setVisible(false);

        root.getChildren().addAll(ambientGlowLayer, scrollPane, loadingOverlay);
        loadAnalyticsData();
        return root;
    }

    private StackPane createAmbientGlowLayer() {
        StackPane glowPane = new StackPane();
        glowPane.setMouseTransparent(true);

        Circle purpleGlow = new Circle(320);
        purpleGlow.setFill(new RadialGradient(
                0, 0, 0.5, 0.5, 0.5, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#9D2BFF", 0.08)),
                new Stop(1, Color.TRANSPARENT)
        ));
        StackPane.setAlignment(purpleGlow, Pos.TOP_LEFT);

        Circle blueGlow = new Circle(280);
        blueGlow.setFill(new RadialGradient(
                0, 0, 0.5, 0.5, 0.5, true, CycleMethod.NO_CYCLE,
                new Stop(0, Color.web("#06B6D4", 0.06)),
                new Stop(1, Color.TRANSPARENT)
        ));
        StackPane.setAlignment(blueGlow, Pos.BOTTOM_RIGHT);

        glowPane.getChildren().addAll(purpleGlow, blueGlow);
        return glowPane;
    }

    private StackPane createLoadingOverlay() {
        StackPane overlay = new StackPane();
        overlay.setStyle("-fx-background-color: rgba(3, 6, 17, 0.7);");

        ProgressIndicator spinner = new ProgressIndicator();
        spinner.setMaxSize(48, 48);

        Label loadingLbl = new Label("Updating Analytics...");
        loadingLbl.setStyle("-fx-text-fill: white; -fx-font-size: 13px; -fx-font-weight: bold;");

        VBox loadBox = new VBox(12, spinner, loadingLbl);
        loadBox.setAlignment(Pos.CENTER);
        overlay.getChildren().add(loadBox);
        return overlay;
    }

    private void loadAnalyticsData() {
        dealer = dealerController.getDealer(dealerId);
        listings = listingsController.getByDealerId(dealerId);
        auctions = auctionController.getByDealerId(dealerId);

        if (listings == null) listings = new ArrayList<>();
        if (auctions == null) auctions = new ArrayList<>();

        refreshAnalytics();
    }

    public void refreshAnalytics() {
        mainContent.getChildren().clear();

        mainContent.getChildren().add(createHeader());
        mainContent.getChildren().add(createKpiGrid());

        HBox chartsRow = new HBox(16, createRevenuePerformanceCard(), createRevenueSourcesCard());
        HBox.setHgrow(chartsRow.getChildren().get(0), Priority.ALWAYS);
        HBox.setHgrow(chartsRow.getChildren().get(1), Priority.ALWAYS);
        mainContent.getChildren().add(chartsRow);

        HBox bottomRow = new HBox(16, createAuctionPerformanceCard(), createTopAssetsCard(), createBiddingHeatmapCard());
        for (Node node : bottomRow.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }
        mainContent.getChildren().add(bottomRow);
    }

    private HBox createHeader() {
        VBox titleBox = new VBox(4);
        Label title = new Label("Analytics");
        title.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 26px; -fx-font-weight: 800;");
        Label subtitle = new Label("Understand your auction performance");
        subtitle.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 13px;");
        titleBox.getChildren().addAll(title, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        ComboBox<String> filterBox = createStyledDropdown();

        Button refreshBtn = new Button("↻  Refresh");
        refreshBtn.setStyle(
                "-fx-background-color: " + ACCENT_PURPLE + "; " +
                "-fx-text-fill: white; " +
                "-fx-font-weight: bold; " +
                "-fx-font-size: 12px; " +
                "-fx-border-radius: 8; " +
                "-fx-background-radius: 8; " +
                "-fx-pref-height: 38px; " +
                "-fx-padding: 0 20; " +
                "-fx-cursor: hand;"
        );
        refreshBtn.setOnMouseEntered(e -> refreshBtn.setStyle(refreshBtn.getStyle().replace(ACCENT_PURPLE, ACCENT_PURPLE_HOVER)));
        refreshBtn.setOnMouseExited(e -> refreshBtn.setStyle(refreshBtn.getStyle().replace(ACCENT_PURPLE_HOVER, ACCENT_PURPLE)));
        refreshBtn.setOnAction(e -> loadAnalyticsData());

        HBox header = new HBox(12, titleBox, spacer, filterBox, refreshBtn);
        header.setAlignment(Pos.CENTER_LEFT);
        return header;
    }

    private ComboBox<String> createStyledDropdown() {
        ComboBox<String> combo = new ComboBox<>(
                FXCollections.observableArrayList("Last 7 Days", "Last 30 Days", "Last 90 Days", "All Time")
        );
        combo.setValue(selectedTimeFilter);

        combo.setStyle(
                "-fx-background-color: #0E1328;" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;" +
                "-fx-border-color: " + CARD_BORDER + ";" +
                "-fx-border-radius: 8px;" +
                "-fx-background-radius: 8px;" +
                "-fx-pref-height: 38px;" +
                "-fx-cursor: hand;"
        );

        combo.setButtonCell(new ListCell<>() {
            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                } else {
                    setText(item);
                    setStyle("-fx-text-fill: #FFFFFF; -fx-font-size: 12px; -fx-font-weight: bold;");
                }
            }
        });

        combo.setOnAction(e -> {
            selectedTimeFilter = combo.getValue();
            refreshAnalytics();
        });

        return combo;
    }

    private GridPane createKpiGrid() {
        GridPane grid = new GridPane();
        grid.setHgap(14);
        grid.setVgap(14);

        int totalAuctionsCount = auctions.size();
        int totalBids = countBids();
        int completedCount = countAuctionStatus("Completed");
        int conversion = totalAuctionsCount > 0 ? (completedCount * 100) / totalAuctionsCount : 0;
        int activeListings = countListingStatus("Active");
        String rating = dealer == null ? "0.0" : String.format("%.1f", dealer.getRating());

        grid.add(createKpiCard("₹", "#3C1053", "#C05CFF", "Total Listings", String.valueOf(listings.size()), activeListings + " active items", activeListings > 0), 0, 0);
        grid.add(createKpiCard("◇", "#0F2847", "#38BDF8", "Auctions", String.valueOf(totalAuctionsCount), totalAuctionsCount + " total records", totalAuctionsCount > 0), 1, 0);
        grid.add(createKpiCard("♟", "#0F382E", "#34D399", "Total Bids", String.valueOf(totalBids), countViews() + " listing views", totalBids > 0), 2, 0);
        grid.add(createKpiCard("%", "#38290F", "#FBBF24", "Conversion", conversion + "%", completedCount + " closed of " + totalAuctionsCount, conversion > 0), 3, 0);
        grid.add(createKpiCard("★", "#421226", "#F43F5E", "Dealer Rating", rating, "Overall score", dealer != null && dealer.getRating() > 0), 4, 0);

        for (int i = 0; i < 5; i++) {
            GridPane.setHgrow(grid.getChildren().get(i), Priority.ALWAYS);
        }
        return grid;
    }

    private StackPane createKpiCard(String iconSymbol, String iconBg, String iconColor, String title, String val, String trend, boolean isPositive) {
        StackPane cardRoot = new StackPane();
        cardRoot.setAlignment(Pos.CENTER_LEFT);

        StackPane iconBox = new StackPane();
        iconBox.setPrefSize(40, 40);
        iconBox.setStyle("-fx-background-color: " + iconBg + "; -fx-background-radius: 10;");

        Label icon = new Label(iconSymbol);
        icon.setStyle("-fx-text-fill: " + iconColor + "; -fx-font-size: 17px; -fx-font-weight: bold;");
        iconBox.getChildren().add(icon);

        Label titleLbl = new Label(title);
        titleLbl.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 11px;");

        Label valLbl = new Label(val);
        valLbl.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 20px; -fx-font-weight: 800;");

        VBox titleValBox = new VBox(3, titleLbl, valLbl);
        HBox topRow = new HBox(12, iconBox, titleValBox);
        topRow.setAlignment(Pos.CENTER_LEFT);

        Label trendLbl = new Label(trend);
        trendLbl.setStyle("-fx-text-fill: " + (isPositive ? GREEN_TREND : TEXT_MUTED) + "; -fx-font-size: 11px;");

        VBox cardContent = new VBox(12, topRow, trendLbl);
        cardContent.setPadding(new Insets(16));
        cardContent.setStyle(
                "-fx-background-color: " + CARD_BG + "; " +
                "-fx-border-color: " + CARD_BORDER + "; " +
                "-fx-border-radius: 12; -fx-background-radius: 12;"
        );

        cardRoot.getChildren().add(cardContent);
        return cardRoot;
    }

    private StackPane createRevenuePerformanceCard() {
        StackPane cardRoot = new StackPane();

        Label title = new Label("Bidding Performance");
        title.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 16px; -fx-font-weight: bold;");

        HBox toggle = new HBox();
        toggle.setStyle("-fx-background-color: #0E1328; -fx-background-radius: 7; -fx-border-color: " + CARD_BORDER + "; -fx-border-radius: 7; -fx-padding: 2;");

        Button wBtn = createPillButton("Week", activeTimeToggle.equals("Week"));
        Button mBtn = createPillButton("Month", activeTimeToggle.equals("Month"));
        Button yBtn = createPillButton("Year", activeTimeToggle.equals("Year"));

        wBtn.setOnAction(e -> { activeTimeToggle = "Week"; refreshAnalytics(); });
        mBtn.setOnAction(e -> { activeTimeToggle = "Month"; refreshAnalytics(); });
        yBtn.setOnAction(e -> { activeTimeToggle = "Year"; refreshAnalytics(); });

        toggle.getChildren().addAll(wBtn, mBtn, yBtn);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);
        HBox top = new HBox(title, spacer, toggle);
        top.setAlignment(Pos.CENTER_LEFT);

        CategoryAxis xAxis = new CategoryAxis();
        NumberAxis yAxis = new NumberAxis();
        yAxis.setAutoRanging(true);

        LineChart<String, Number> lineChart = new LineChart<>(xAxis, yAxis);
        lineChart.setLegendVisible(false);
        lineChart.setPrefHeight(230);
        lineChart.setAnimated(false);

        XYChart.Series<String, Number> series = new XYChart.Series<>();

        if (auctions.isEmpty()) {
            series.getData().add(new XYChart.Data<>("No Data", 0));
        } else {
            int step = 1;
            for (AuctionModel auc : auctions) {
                if (auc != null) {
                    series.getData().add(new XYChart.Data<>("Auc " + (step++), auc.getBidCount()));
                }
            }
        }
        lineChart.getData().add(series);

        VBox content = new VBox(12, top, lineChart);
        styleCardContent(content);

        cardRoot.getChildren().add(content);

        if (countBids() == 0 && !auctions.isEmpty()) {
            Label noBidsHint = new Label("Active auctions have 0 bids recorded.");
            noBidsHint.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 12px; -fx-background-color: rgba(8,11,26,0.85); -fx-padding: 6 12; -fx-background-radius: 6;");
            StackPane.setAlignment(noBidsHint, Pos.CENTER);
            cardRoot.getChildren().add(noBidsHint);
        }

        return cardRoot;
    }

    private Button createPillButton(String text, boolean active) {
        Button btn = new Button(text);
        btn.setStyle(
                "-fx-background-color: " + (active ? ACCENT_PURPLE : "transparent") + "; " +
                "-fx-text-fill: " + (active ? "#FFFFFF" : TEXT_MUTED) + "; " +
                "-fx-font-size: 11px; -fx-font-weight: bold; -fx-padding: 4 12; -fx-background-radius: 5; -fx-cursor: hand;"
        );
        return btn;
    }

    private StackPane createRevenueSourcesCard() {
        StackPane cardRoot = new StackPane();

        Label title = new Label("Inventory Sources");
        title.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 16px; -fx-font-weight: bold;");

        PieChart pieChart = new PieChart();
        pieChart.setLegendVisible(true);
        pieChart.setLabelsVisible(false);
        pieChart.setPrefHeight(230);

        Map<String, Integer> categoryCounts = new HashMap<>();
        for (ListingModel listing : listings) {
            if (listing != null) {
                String cat = listing.getCategory() != null && !listing.getCategory().isBlank()
                        ? listing.getCategory()
                        : "General";
                categoryCounts.put(cat, categoryCounts.getOrDefault(cat, 0) + 1);
            }
        }

        if (categoryCounts.isEmpty()) {
            pieChart.getData().add(new PieChart.Data("Empty", 1));
        } else {
            for (Map.Entry<String, Integer> entry : categoryCounts.entrySet()) {
                pieChart.getData().add(new PieChart.Data(entry.getKey(), entry.getValue()));
            }
        }

        Circle centerHole = new Circle(46, Color.web(CARD_BG));
        Label centerValue = new Label(listings.size() + "\nTotal Items");
        centerValue.setStyle("-fx-text-fill: white; -fx-font-size: 11px; -fx-alignment: center; -fx-text-alignment: center; -fx-font-weight: 800;");

        StackPane donutHoleLayer = new StackPane(centerHole, centerValue);
        StackPane donutChartStack = new StackPane(pieChart, donutHoleLayer);

        VBox content = new VBox(12, title, donutChartStack);
        styleCardContent(content);

        cardRoot.getChildren().add(content);
        return cardRoot;
    }

    private StackPane createAuctionPerformanceCard() {
        StackPane cardRoot = new StackPane();

        Label title = new Label("Auction Performance");
        title.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 16px; -fx-font-weight: bold;");

        int completed = countAuctionStatus("Completed");
        int active = countAuctionStatus("Active");
        int upcoming = countAuctionStatus("Inactive") + countAuctionStatus("Upcoming");
        int cancelled = countAuctionStatus("Cancelled");

        VBox rows = new VBox(14,
                createStatusRow("#10B981", String.format("%02d", completed), "Completed", completed + " sales", completed > 0 ? GREEN_TREND : TEXT_MUTED),
                createStatusRow("#3B82F6", String.format("%02d", active), "Active", active + " live", active > 0 ? GREEN_TREND : TEXT_MUTED),
                createStatusRow("#8B5CF6", String.format("%02d", upcoming), "Upcoming", upcoming + " pending", TEXT_MUTED),
                createStatusRow("#EF4444", String.format("%02d", cancelled), "Cancelled", cancelled + " closed", cancelled > 0 ? RED_TREND : TEXT_MUTED)
        );

        VBox content = new VBox(18, title, rows);
        styleCardContent(content);

        cardRoot.getChildren().add(content);
        return cardRoot;
    }

    private HBox createStatusRow(String dotColor, String count, String label, String trend, String trendColor) {
        Circle dot = new Circle(4.5, Color.web(dotColor));
        Label countLbl = new Label(count);
        countLbl.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 15px; -fx-font-weight: 800;");
        Label nameLbl = new Label(label);
        nameLbl.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 13px;");

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label trendLbl = new Label(trend);
        trendLbl.setStyle("-fx-text-fill: " + trendColor + "; -fx-font-size: 12px; -fx-font-weight: bold;");

        HBox row = new HBox(10, dot, countLbl, nameLbl, spacer, trendLbl);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private StackPane createTopAssetsCard() {
        StackPane cardRoot = new StackPane();

        Label title = new Label("Top Performing Auctions");
        title.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 16px; -fx-font-weight: bold;");

        VBox rows = new VBox(14);

        List<AuctionModel> sorted = new ArrayList<>(auctions);
        sorted.sort((a, b) -> Integer.compare(b.getBidCount(), a.getBidCount()));

        int count = 0;
        for (AuctionModel auc : sorted) {
            if (count >= 4) break;
            rows.getChildren().add(createAssetRow(
                    "Auction #" + (count + 1),
                    auc.getBidCount() + " bids",
                    auc.getStatus(),
                    auc.getBidCount() > 0 ? "↑ Active" : "No Bids"
            ));
            count++;
        }

        if (rows.getChildren().isEmpty()) {
            Label empty = new Label("No auctions found");
            empty.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 12px;");
            rows.getChildren().add(empty);
        }

        VBox content = new VBox(18, title, rows);
        styleCardContent(content);

        cardRoot.getChildren().add(content);
        return cardRoot;
    }

    private HBox createAssetRow(String assetName, String bids, String status, String trend) {
        Label name = new Label(assetName);
        name.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 13px; -fx-font-weight: bold;");
        Label bidCount = new Label(bids);
        bidCount.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 11px;");
        VBox left = new VBox(2, name, bidCount);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label statusLbl = new Label(status);
        statusLbl.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 13px; -fx-font-weight: bold;");
        Label trendLbl = new Label(trend);
        trendLbl.setStyle("-fx-text-fill: " + (trend.contains("Active") ? GREEN_TREND : TEXT_MUTED) + "; -fx-font-size: 11px;");
        VBox right = new VBox(2, statusLbl, trendLbl);
        right.setAlignment(Pos.CENTER_RIGHT);

        HBox row = new HBox(left, spacer, right);
        row.setAlignment(Pos.CENTER_LEFT);
        return row;
    }

    private StackPane createBiddingHeatmapCard() {
        StackPane cardRoot = new StackPane();

        VBox headerBox = new VBox(2);
        Label title = new Label("Bidding Activity");
        title.setStyle("-fx-text-fill: " + TEXT_PRIMARY + "; -fx-font-size: 16px; -fx-font-weight: bold;");
        Label subtitle = new Label("Activity distribution");
        subtitle.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 11px;");
        headerBox.getChildren().addAll(title, subtitle);

        GridPane grid = new GridPane();
        grid.setHgap(5);
        grid.setVgap(5);

        String[] days = {"Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"};
        String[] shades = {"#10152B", "#271746", "#4E187D", "#7920B9", "#A824FF", "#C05CFF"};

        int totalBids = countBids();

        for (int r = 0; r < days.length; r++) {
            Label dayLbl = new Label(days[r]);
            dayLbl.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 10px;");
            dayLbl.setPrefWidth(26);
            grid.add(dayLbl, 0, r);

            for (int c = 1; c <= 7; c++) {
                Rectangle block = new Rectangle(16, 14);
                block.setArcWidth(4);
                block.setArcHeight(4);

                int shadeIndex;
                if (totalBids == 0) {
                    shadeIndex = 0;
                } else {
                    shadeIndex = Math.abs((totalBids * 3 + r * 2 + c * 5)) % shades.length;
                }
                block.setFill(Color.web(shades[shadeIndex]));
                grid.add(block, c, r);
            }
        }

        HBox legend = new HBox(5);
        legend.setAlignment(Pos.CENTER_RIGHT);
        Label low = new Label("Low");
        low.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 10px;");
        Label high = new Label("High");
        high.setStyle("-fx-text-fill: " + TEXT_MUTED + "; -fx-font-size: 10px;");
        legend.getChildren().add(low);
        for (String s : shades) {
            Rectangle rect = new Rectangle(9, 9);
            rect.setArcWidth(2);
            rect.setArcHeight(2);
            rect.setFill(Color.web(s));
            legend.getChildren().add(rect);
        }
        legend.getChildren().add(high);

        VBox content = new VBox(14, headerBox, grid, legend);
        styleCardContent(content);

        cardRoot.getChildren().add(content);
        return cardRoot;
    }

    private void styleCardContent(VBox card) {
        card.setPadding(new Insets(18));
        card.setStyle(
                "-fx-background-color: " + CARD_BG + "; " +
                "-fx-border-color: " + CARD_BORDER + "; " +
                "-fx-border-radius: 12; -fx-background-radius: 12;"
        );
    }

    private int countListingStatus(String status) {
        int count = 0;
        for (ListingModel listing : listings) {
            if (listing != null && status.equalsIgnoreCase(listing.getStatus())) {
                count++;
            }
        }
        return count;
    }

    private int countAuctionStatus(String status) {
        int count = 0;
        for (AuctionModel auction : auctions) {
            if (auction != null && status.equalsIgnoreCase(auction.getStatus())) {
                count++;
            }
        }
        return count;
    }

    private int countBids() {
        int count = 0;
        for (AuctionModel auction : auctions) {
            if (auction != null) {
                count += auction.getBidCount();
            }
        }
        return count;
    }

    private int countViews() {
        int count = 0;
        for (ListingModel listing : listings) {
            if (listing != null) {
                count += listing.getViewCount();
            }
        }
        return count;
    }
}