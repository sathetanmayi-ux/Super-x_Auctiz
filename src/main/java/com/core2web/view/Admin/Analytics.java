package com.core2web.view.admin;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;

public class Analytics {

    private final String DARK = "#18051F";
    private final String CARD = "#0A0D18";
    private final String BORDER = "#292338";

    private final UserController userController = new UserController();
    private final DealerController dealerController = new DealerController();
    private final ListingsController listingsController = new ListingsController();
    private final AuctionController auctionController = new AuctionController();

    private List<UserModel> users = new ArrayList<>();
    private List<DealerModel> dealers = new ArrayList<>();
    private List<ListingModel> listings = new ArrayList<>();
    private List<AuctionModel> auctions = new ArrayList<>();

    private VBox mainContent;

    public BorderPane getAnalyticsScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + DARK + ";");

        mainContent = new VBox(15);
        mainContent.setPadding(new Insets(22));

        ScrollPane scroll = new ScrollPane(mainContent);
        scroll.setFitToWidth(true);
        scroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scroll.setStyle(
            "-fx-background-color:" + DARK + ";" +
            "-fx-background:" + DARK + ";" +
            "-fx-border-color:transparent;"
        );

        root.setCenter(scroll);

        loadAnalyticsData();
        return root;
    }

    private void loadAnalyticsData() {
        users = safeList(userController.getAllUsers());
        dealers = safeList(dealerController.getAllDealers());
        listings = safeList(listingsController.getAllListings());
        auctions = safeList(auctionController.getAllAuctions());

        refreshAnalytics();
    }

    public void refreshAnalytics() {
        if (mainContent == null) return;

        mainContent.getChildren().clear();

        Button refresh = new Button("↻ Refresh");
        refresh.setPrefHeight(38);
        refresh.setStyle(
            "-fx-background-color:#7020D5;" +
            "-fx-text-fill:white;" +
            "-fx-background-radius:7;" +
            "-fx-cursor:hand;"
        );

        refresh.setOnMouseEntered(e -> {
            refresh.setStyle(
                "-fx-background-color:#8B3BE6;" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:7;" +
                "-fx-cursor:hand;" +
                "-fx-effect:dropshadow(gaussian, #A855F7, 18, 0.35, 0, 0);"
            );
        });

        refresh.setOnMouseExited(e -> {
            refresh.setStyle(
                "-fx-background-color:#7020D5;" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:7;" +
                "-fx-cursor:hand;"
            );
        });

        refresh.setOnAction(e -> loadAnalyticsData());

        HBox refreshBox = new HBox(refresh);
        refreshBox.setAlignment(Pos.CENTER_RIGHT);

        mainContent.getChildren().addAll(
            createHeader(),
            refreshBox,
            createStatistics(),
            createChartsRow(),
            createDistributionRow()
        );
    }

    private HBox createHeader() {
        Label title = new Label("Analytics");
        title.setStyle("-fx-text-fill:white;-fx-font-size:27px;-fx-font-weight:bold;");

        Label subtitle = new Label("Live statistics calculated from your platform data");
        subtitle.setStyle("-fx-text-fill:#AAA6B8;-fx-font-size:13px;");

        return new HBox(new VBox(4, title, subtitle));
    }

    private HBox createStatistics() {
        HBox row = new HBox(12);

        row.getChildren().addAll(
            stat("₹" + formatNumber(totalRevenue()), "Total Revenue", "Completed auctions"),
            stat(String.valueOf(completedAuctions()), "Completed Auctions", "Sold assets"),
            stat(String.format("%.1f%%", successRate()), "Success Rate", "Completed / total"),
            stat(String.valueOf(activeAuctions()), "Active Auctions", "Currently active"),
            stat(String.valueOf(users.size()), "Users", "Registered accounts"),
            stat(String.valueOf(dealers.size()), "Dealers", "Registered dealers")
        );

        return row;
    }

    private VBox stat(String value, String title, String desc) {
        Label valueLabel = new Label(value);
        valueLabel.setStyle("-fx-text-fill:white;-fx-font-size:20px;-fx-font-weight:bold;");

        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-text-fill:#D6D2DE;-fx-font-size:11px;");

        Label descLabel = new Label(desc);
        descLabel.setStyle("-fx-text-fill:#C05CFF;-fx-font-size:9px;");

        VBox box = new VBox(5, valueLabel, titleLabel, descLabel);
        box.setPadding(new Insets(13));
        box.setMinHeight(100);
        box.setMaxWidth(Double.MAX_VALUE);
        box.setStyle(
            "-fx-background-color:" + CARD + ";" +
            "-fx-border-color:" + BORDER + ";" +
            "-fx-border-radius:9;" +
            "-fx-background-radius:9;"
        );

        HBox.setHgrow(box, Priority.ALWAYS);

        // Different glow colour for each statistic card.
        String glowColor;
        String hoverTextColor;

        if ("Total Revenue".equals(title)) {
            glowColor = "#A855F7";
            hoverTextColor = "#D8B4FE";
        } else if ("Completed Auctions".equals(title)) {
            glowColor = "#22C55E";
            hoverTextColor = "#86EFAC";
        } else if ("Success Rate".equals(title)) {
            glowColor = "#06B6D4";
            hoverTextColor = "#67E8F9";
        } else if ("Active Auctions".equals(title)) {
            glowColor = "#F59E0B";
            hoverTextColor = "#FCD34D";
        } else if ("Users".equals(title)) {
            glowColor = "#3B82F6";
            hoverTextColor = "#93C5FD";
        } else {
            glowColor = "#EC4899";
            hoverTextColor = "#F9A8D4";
        }

        addCardHoverEffect(box, glowColor, hoverTextColor);

        return box;
    }

    private HBox createChartsRow() {
        VBox revenue = chartCard("Revenue - Last 7 Days", revenueChart());
        VBox auctionsChart = chartCard("Auctions - Last 7 Days", auctionsChart());
        VBox success = chartCard("Auction Success Rate", successChart());

        return new HBox(12, revenue, auctionsChart, success);
    }

    private LineChart<String, Number> revenueChart() {
        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis();

        LineChart<String, Number> chart = new LineChart<>(x, y);
        chart.setLegendVisible(false);
        chart.setAnimated(false);
        chart.setPrefHeight(250);

        XYChart.Series<String, Number> series = new XYChart.Series<>();

        for (int i = 6; i >= 0; i--) {
            LocalDate date = LocalDate.now().minusDays(i);
            series.getData().add(
                new XYChart.Data<>(
                    date.getDayOfMonth() + "/" + date.getMonthValue(),
                    revenueForDate(date)
                )
            );
        }

        chart.getData().add(series);
        return chart;
    }

    private BarChart<String, Number> auctionsChart() {
        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis();

        BarChart<String, Number> chart = new BarChart<>(x, y);
        chart.setAnimated(false);
        chart.setLegendVisible(false);
        chart.setPrefHeight(250);
        chart.setCategoryGap(35);
        chart.setBarGap(5);

        XYChart.Series<String, Number> series = new XYChart.Series<>();

        for (int i = 6; i >= 0; i--) {
            LocalDate date = LocalDate.now().minusDays(i);
            series.getData().add(
                new XYChart.Data<>(
                    date.getDayOfMonth() + "/" + date.getMonthValue(),
                    auctionsCreatedForDate(date)
                )
            );
        }

        chart.getData().add(series);
        return chart;
    }

    private LineChart<String, Number> successChart() {
        CategoryAxis x = new CategoryAxis();
        NumberAxis y = new NumberAxis(0, 100, 20);

        LineChart<String, Number> chart = new LineChart<>(x, y);
        chart.setLegendVisible(false);
        chart.setAnimated(false);
        chart.setPrefHeight(250);

        XYChart.Series<String, Number> series = new XYChart.Series<>();

        for (int i = 6; i >= 0; i--) {
            LocalDate date = LocalDate.now().minusDays(i);
            series.getData().add(
                new XYChart.Data<>(
                    date.getDayOfMonth() + "/" + date.getMonthValue(),
                    successRateForDate(date)
                )
            );
        }

        chart.getData().add(series);
        return chart;
    }

    /*
     * Make all JavaFX chart text readable on the dark AUCTIZ theme.
     * UI styling only - no data/backend logic is changed.
     */
    private void makeChartTextVisible(javafx.scene.Node chart) {

        chart.applyCss();

        for (javafx.scene.Node node :
                chart.lookupAll(".axis .tick-label")) {

            node.setStyle(
                "-fx-fill:white;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:11px;"
            );
        }

        for (javafx.scene.Node node :
                chart.lookupAll(".axis-label")) {

            node.setStyle(
                "-fx-text-fill:white;" +
                "-fx-fill:white;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
            );
        }

        for (javafx.scene.Node node :
                chart.lookupAll(".chart-pie-label")) {

            node.setStyle(
                "-fx-fill:white;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
            );
        }

        for (javafx.scene.Node node :
                chart.lookupAll(".chart-legend-item-text")) {

            node.setStyle(
                "-fx-fill:white;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:11px;"
            );
        }

        for (javafx.scene.Node node :
                chart.lookupAll(".chart-title")) {

            node.setStyle(
                "-fx-fill:white;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
            );
        }

        for (javafx.scene.Node node :
                chart.lookupAll(".chart-pie-label-line")) {

            node.setStyle(
                "-fx-stroke:white;"
            );
        }
    }

    private VBox chartCard(String title, javafx.scene.Node chart) {
        Label label = new Label(title);
        label.setStyle("-fx-text-fill:white;-fx-font-size:13px;-fx-font-weight:bold;");

        VBox box = new VBox(10, label, chart);
        box.setPadding(new Insets(14));

        makeChartTextVisible(chart);
        box.setStyle(
            "-fx-background-color:" + CARD + ";" +
            "-fx-border-color:" + BORDER + ";" +
            "-fx-border-radius:9;" +
            "-fx-background-radius:9;"
        );

        HBox.setHgrow(box, Priority.ALWAYS);

        String glowColor;

        if ("Revenue - Last 7 Days".equals(title)) {
            glowColor = "#A855F7";
        } else if ("Auctions - Last 7 Days".equals(title)) {
            glowColor = "#06B6D4";
        } else {
            glowColor = "#22C55E";
        }

        addSimpleCardHoverEffect(box, glowColor);

        return box;
    }

    private HBox createDistributionRow() {
        VBox revenueCard = revenueByCategory();
        VBox listingCard = listingDistribution();
        VBox dealerCard = dealerPerformance();

        // Keep the Top Dealers card wide enough for dealer IDs to remain readable.
        dealerCard.setMinWidth(230);
        dealerCard.setPrefWidth(250);

        HBox.setHgrow(revenueCard, Priority.ALWAYS);
        HBox.setHgrow(listingCard, Priority.ALWAYS);
        HBox.setHgrow(dealerCard, Priority.NEVER);

        return new HBox(
            12,
            revenueCard,
            listingCard,
            dealerCard
        );
    }

    private VBox revenueByCategory() {
        Map<String, Double> data = new HashMap<>();

        for (AuctionModel auction : auctions) {
            if (!"Completed".equalsIgnoreCase(safe(auction.getStatus())))
                continue;

            String category = categoryOf(auction.getAuctionId());

            data.put(
                category,
                data.getOrDefault(category, 0.0)
                    + amount(auction.getWinningAmount())
            );
        }

        PieChart chart = new PieChart();

        for (Map.Entry<String, Double> entry : data.entrySet()) {
            if (entry.getValue() > 0)
                chart.getData().add(
                    new PieChart.Data(entry.getKey(), entry.getValue())
                );
        }

        chart.setLegendVisible(true);

        return distributionCard("Revenue by Category", chart);
    }

    private VBox listingDistribution() {
        Map<String, Integer> data = new HashMap<>();

        for (ListingModel listing : listings) {
            String category = safe(listing.getCategory());
            if (category.isBlank()) category = "Others";

            data.put(category, data.getOrDefault(category, 0) + 1);
        }

        PieChart chart = new PieChart();

        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            chart.getData().add(
                new PieChart.Data(entry.getKey(), entry.getValue())
            );
        }

        return distributionCard("Listings by Category", chart);
    }

    private VBox dealerPerformance() {
        VBox rows = new VBox(8);

        Map<String, Double> revenue = new HashMap<>();

        for (AuctionModel auction : auctions) {
            if (!"Completed".equalsIgnoreCase(safe(auction.getStatus())))
                continue;

            String dealer = safe(auction.getDealerId());

            revenue.put(
                dealer,
                revenue.getOrDefault(dealer, 0.0)
                    + amount(auction.getWinningAmount())
            );
        }

        List<Map.Entry<String, Double>> sorted =
            new ArrayList<>(revenue.entrySet());

        sorted.sort(
            (a, b) -> Double.compare(b.getValue(), a.getValue())
        );

        int limit = Math.min(5, sorted.size());

        for (int i = 0; i < limit; i++) {
            Map.Entry<String, Double> entry = sorted.get(i);

            Label label = new Label(
                (i + 1) + ". " + entry.getKey()
                    + "  ₹" + formatNumber(entry.getValue())
            );

            label.setStyle("-fx-text-fill:white;-fx-font-size:11px;-fx-font-weight:bold;");
            label.setMaxWidth(Double.MAX_VALUE);
            rows.getChildren().add(label);
        }

        if (limit == 0) {
            Label empty = new Label("No completed auction data.");
            empty.setStyle("-fx-text-fill:white;-fx-font-size:11px;");
            rows.getChildren().add(empty);
        }

        rows.setFillWidth(true);
        return distributionCard("Top Dealers", rows);
    }

    private VBox distributionCard(String title, javafx.scene.Node content) {
        Label label = new Label(title);
        label.setStyle("-fx-text-fill:white;-fx-font-size:13px;-fx-font-weight:bold;");

        VBox box = new VBox(10, label, content);
        box.setPadding(new Insets(14));

        makeChartTextVisible(content);
        box.setMinHeight(280);
        box.setStyle(
            "-fx-background-color:" + CARD + ";" +
            "-fx-border-color:" + BORDER + ";" +
            "-fx-border-radius:9;" +
            "-fx-background-radius:9;"
        );

        HBox.setHgrow(box, Priority.ALWAYS);
        return box;
    }

    /*
     * Adds a smooth hover effect with a different glow colour.
     * The normal card appearance is restored when the mouse leaves.
     */
    private void addCardHoverEffect(
            VBox card,
            String glowColor,
            String hoverTextColor) {

        String normalStyle =
            "-fx-background-color:" + CARD + ";" +
            "-fx-border-color:" + BORDER + ";" +
            "-fx-border-radius:9;" +
            "-fx-background-radius:9;";

        String hoverStyle =
            "-fx-background-color:" + CARD + ";" +
            "-fx-border-color:" + glowColor + ";" +
            "-fx-border-width:1.5;" +
            "-fx-border-radius:9;" +
            "-fx-background-radius:9;";

        DropShadow glow = new DropShadow();
        glow.setRadius(22);
        glow.setSpread(0.18);
        glow.setColor(Color.web(glowColor));

        card.setOnMouseEntered(e -> {
            card.setStyle(hoverStyle);
            card.setEffect(glow);

            for (javafx.scene.Node node : card.getChildren()) {
                if (node instanceof Label) {
                    ((Label) node).setStyle(
                        "-fx-text-fill:" + hoverTextColor + ";" +
                        "-fx-font-size:" +
                        (((Label) node).getFont().getSize()) + "px;" +
                        "-fx-font-weight:" +
                        (((Label) node).getFont().getStyle().contains("Bold")
                            ? "bold;" : "normal;")
                    );
                }
            }
        });

        card.setOnMouseExited(e -> {
            card.setStyle(normalStyle);
            card.setEffect(null);

            for (javafx.scene.Node node : card.getChildren()) {
                if (node instanceof Label) {
                    Label label = (Label) node;

                    if (label == card.getChildren().get(0)) {
                        label.setStyle(
                            "-fx-text-fill:white;" +
                            "-fx-font-size:20px;" +
                            "-fx-font-weight:bold;"
                        );
                    } else if (label == card.getChildren().get(1)) {
                        label.setStyle(
                            "-fx-text-fill:#D6D2DE;" +
                            "-fx-font-size:11px;"
                        );
                    } else {
                        label.setStyle(
                            "-fx-text-fill:#C05CFF;" +
                            "-fx-font-size:9px;"
                        );
                    }
                }
            }
        });
    }

    private void addSimpleCardHoverEffect(
            VBox card,
            String glowColor) {

        String normalStyle =
            "-fx-background-color:" + CARD + ";" +
            "-fx-border-color:" + BORDER + ";" +
            "-fx-border-radius:9;" +
            "-fx-background-radius:9;";

        String hoverStyle =
            "-fx-background-color:" + CARD + ";" +
            "-fx-border-color:" + glowColor + ";" +
            "-fx-border-width:1.5;" +
            "-fx-border-radius:9;" +
            "-fx-background-radius:9;";

        DropShadow glow = new DropShadow();
        glow.setRadius(22);
        glow.setSpread(0.18);
        glow.setColor(Color.web(glowColor));

        card.setOnMouseEntered(e -> {
            card.setStyle(hoverStyle);
            card.setEffect(glow);
        });

        card.setOnMouseExited(e -> {
            card.setStyle(normalStyle);
            card.setEffect(null);
        });
    }

    private int activeAuctions() {
        int count = 0;

        for (AuctionModel a : auctions)
            if ("Active".equalsIgnoreCase(safe(a.getStatus())))
                count++;

        return count;
    }

    private int completedAuctions() {
        int count = 0;

        for (AuctionModel a : auctions)
            if ("Completed".equalsIgnoreCase(safe(a.getStatus())))
                count++;

        return count;
    }

    private double totalRevenue() {
        double total = 0;

        for (AuctionModel a : auctions)
            if ("Completed".equalsIgnoreCase(safe(a.getStatus())))
                total += amount(a.getWinningAmount());

        return total;
    }

    private double successRate() {
        if (auctions.isEmpty()) return 0;
        return completedAuctions() * 100.0 / auctions.size();
    }

    private int auctionsCreatedForDate(LocalDate date) {
        int count = 0;

        for (AuctionModel a : auctions)
            if (date.equals(parseDate(a.getCreatedAt())))
                count++;

        return count;
    }

    private double revenueForDate(LocalDate date) {
        double total = 0;

        for (AuctionModel a : auctions) {
            if ("Completed".equalsIgnoreCase(safe(a.getStatus())) &&
                date.equals(parseDate(a.getUpdatedAt()))) {
                total += amount(a.getWinningAmount());
            }
        }

        return total;
    }

    private double successRateForDate(LocalDate date) {
        int total = 0;
        int completed = 0;

        for (AuctionModel a : auctions) {
            if (!date.equals(parseDate(a.getCreatedAt())))
                continue;

            total++;

            if ("Completed".equalsIgnoreCase(safe(a.getStatus())))
                completed++;
        }

        return total == 0 ? 0 : completed * 100.0 / total;
    }

    private String categoryOf(String listingId) {
        for (ListingModel listing : listings) {
            if (safe(listing.getListingId()).equals(listingId)) {
                String category = safe(listing.getCategory());
                return category.isBlank() ? "Others" : category;
            }
        }

        return "Others";
    }

    private LocalDate parseDate(String value) {
        if (value == null || value.isBlank())
            return null;

        try {
            return LocalDate.parse(value);
        } catch (Exception ignored) {}

        try {
            return LocalDateTime.parse(value).toLocalDate();
        } catch (Exception ignored) {}

        return null;
    }

    private double amount(String value) {
        if (value == null || value.isBlank())
            return 0;

        try {
            return Double.parseDouble(
                value.replace("₹", "")
                     .replace(",", "")
                     .trim()
            );
        } catch (Exception e) {
            return 0;
        }
    }

    private String formatNumber(double value) {
        if (value >= 10000000)
            return String.format("%.2f Cr", value / 10000000);

        if (value >= 100000)
            return String.format("%.2f L", value / 100000);

        if (value >= 1000)
            return String.format("%.2f K", value / 1000);

        return String.format("%.0f", value);
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }

    private <T> List<T> safeList(List<T> list) {
        return list == null ? new ArrayList<>() : list;
    }
}
