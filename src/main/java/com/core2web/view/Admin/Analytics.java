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
    private final String CARD = "#21102C";
    private final String BORDER = "#4A2B58";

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
                        "-fx-border-color:transparent;");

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
        if (mainContent == null)
            return;

        mainContent.getChildren().clear();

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


        refresh.setOnAction(e -> loadAnalyticsData());

        HBox refreshBox = new HBox(refresh);
        refreshBox.setAlignment(Pos.CENTER_RIGHT);

        mainContent.getChildren().addAll(
                createHeader(),
                refreshBox,
                createStatistics(),
                createChartsRow(),
                createDistributionRow());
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
                stat(String.valueOf(dealers.size()), "Dealers", "Registered dealers"));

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
                        "-fx-background-radius:9;");

        HBox.setHgrow(box, Priority.ALWAYS);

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
                            revenueForDate(date)));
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
                            auctionsCreatedForDate(date)));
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
                            successRateForDate(date)));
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

        for (javafx.scene.Node node : chart.lookupAll(".axis .tick-label")) {

            node.setStyle(
                    "-fx-fill:white;" +
                            "-fx-text-fill:white;" +
                            "-fx-font-size:11px;");
        }

        for (javafx.scene.Node node : chart.lookupAll(".axis-label")) {

            node.setStyle(
                    "-fx-text-fill:white;" +
                            "-fx-fill:white;" +
                            "-fx-font-size:12px;" +
                            "-fx-font-weight:bold;");
        }

        for (javafx.scene.Node node : chart.lookupAll(".chart-pie-label")) {

            node.setStyle(
                    "-fx-fill:white;" +
                            "-fx-text-fill:white;" +
                            "-fx-font-size:12px;" +
                            "-fx-font-weight:bold;");
        }

        for (javafx.scene.Node node : chart.lookupAll(".chart-legend-item-text")) {

            node.setStyle(
                    "-fx-fill:white;" +
                            "-fx-text-fill:white;" +
                            "-fx-font-size:11px;");
        }

        for (javafx.scene.Node node : chart.lookupAll(".chart-title")) {

            node.setStyle(
                    "-fx-fill:white;" +
                            "-fx-text-fill:white;" +
                            "-fx-font-size:13px;" +
                            "-fx-font-weight:bold;");
        }

        for (javafx.scene.Node node : chart.lookupAll(".chart-pie-label-line")) {

            node.setStyle(
                    "-fx-stroke:white;");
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
                        "-fx-background-radius:9;");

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

        VBox listingCard = listingDistribution();
        VBox auctionCard = auctionDistribution();
        VBox dealerCard = dealerPerformance();

        listingCard.setPrefWidth(0);
        auctionCard.setPrefWidth(0);
        dealerCard.setPrefWidth(250);

        HBox.setHgrow(listingCard, Priority.ALWAYS);
        HBox.setHgrow(auctionCard, Priority.ALWAYS);
        HBox.setHgrow(dealerCard, Priority.NEVER);

        return new HBox(
                12,
                listingCard,
                auctionCard,
                dealerCard);
    }

    private VBox auctionDistribution() {

        Map<String, Integer> data = new HashMap<>();

        for (AuctionModel auction : auctions) {

            String category = safe(auction.getCategory());

            if (category.isBlank())
                category = "Others";

            data.put(
                    category,
                    data.getOrDefault(category, 0) + 1);
        }

        PieChart chart = new PieChart();

        for (Map.Entry<String, Integer> entry : data.entrySet()) {

            chart.getData().add(
                    new PieChart.Data(
                            entry.getKey(),
                            entry.getValue()));
        }

        chart.setLegendVisible(true);
        chart.setPrefSize(500, 300);
        chart.setMinSize(500, 300);
        chart.setMaxSize(500, 300);

        return distributionCard(
                "Auctions by Category",
                chart,
                "#06B6D4");
    }

    private VBox listingDistribution() {
        Map<String, Integer> data = new HashMap<>();

        for (ListingModel listing : listings) {
            String category = safe(listing.getCategory());
            if (category.isBlank())
                category = "Others";

            data.put(category, data.getOrDefault(category, 0) + 1);
        }

        PieChart chart = new PieChart();

        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            chart.getData().add(
                    new PieChart.Data(entry.getKey(), entry.getValue()));
        }
        chart.setLegendVisible(true);
        chart.setPrefSize(500, 300);
        chart.setMinSize(500, 300);
        chart.setMaxSize(500, 300);

        return distributionCard("Listings by Category", chart, "#A855F7");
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
                            + amount(auction.getWinningAmount()));
        }

        List<Map.Entry<String, Double>> sorted = new ArrayList<>(revenue.entrySet());

        sorted.sort(
                (a, b) -> Double.compare(b.getValue(), a.getValue()));

        int limit = Math.min(5, sorted.size());

        for (int i = 0; i < limit; i++) {
            Map.Entry<String, Double> entry = sorted.get(i);

            Label label = new Label(
                    (i + 1) + ". " + entry.getKey()
                            + "  ₹" + formatNumber(entry.getValue()));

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
        return distributionCard(
                "Top Dealers",
                rows,
                "#EC4899");
    }

    private VBox distributionCard(
            String title,
            javafx.scene.Node content,
            String glowColor) {

        Label label = new Label(title);

        label.setStyle(
                "-fx-text-fill:white;" +
                        "-fx-font-size:13px;" +
                        "-fx-font-weight:bold;");

        VBox box = new VBox(10, label, content);

        box.setPadding(new Insets(14));
        box.setMinHeight(280);
        box.setStyle(
                "-fx-background-color:" + CARD + ";" +
                        "-fx-border-color:" + BORDER + ";" +
                        "-fx-border-radius:9;" +
                        "-fx-background-radius:9;");

        HBox.setHgrow(box, Priority.ALWAYS);

        makeChartTextVisible(content);

        addDistributionHoverEffect(box, glowColor);

        return box;
    }

    private void addDistributionHoverEffect(
            VBox card,
            String glowColor) {

        String normalStyle = "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;";

        String hoverStyle = "-fx-background-color:" + CARD + ";" +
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

            Label title = (Label) card.getChildren().get(0);

            title.setStyle(
                    "-fx-text-fill:" + glowColor + ";" +
                            "-fx-font-size:14px;" +
                            "-fx-font-weight:bold;");
        });

        card.setOnMouseExited(e -> {

            card.setStyle(normalStyle);
            card.setEffect(null);

            Label title = (Label) card.getChildren().get(0);

            title.setStyle(
                    "-fx-text-fill:white;" +
                            "-fx-font-size:13px;" +
                            "-fx-font-weight:bold;");
        });
    }

    private void addCardHoverEffect(
            VBox card,
            String glowColor,
            String hoverTextColor) {

        String normalStyle = "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;";

        String hoverStyle = "-fx-background-color:" + CARD + ";" +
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

            Label valueLabel = (Label) card.getChildren().get(0);
            Label titleLabel = (Label) card.getChildren().get(1);
            Label descLabel = (Label) card.getChildren().get(2);

            valueLabel.setStyle(
                    "-fx-text-fill:" + hoverTextColor + ";" +
                            "-fx-font-size:24px;" +
                            "-fx-font-weight:bold;");

            titleLabel.setStyle(
                    "-fx-text-fill:" + hoverTextColor + ";" +
                            "-fx-font-size:12px;" +
                            "-fx-font-weight:bold;");

            descLabel.setStyle(
                    "-fx-text-fill:" + hoverTextColor + ";" +
                            "-fx-font-size:10px;" +
                            "-fx-font-weight:bold;");
        });

        card.setOnMouseExited(e -> {

            card.setStyle(normalStyle);
            card.setEffect(null);

            Label valueLabel = (Label) card.getChildren().get(0);
            Label titleLabel = (Label) card.getChildren().get(1);
            Label descLabel = (Label) card.getChildren().get(2);

            valueLabel.setStyle(
                    "-fx-text-fill:white;" +
                            "-fx-font-size:20px;" +
                            "-fx-font-weight:bold;");

            titleLabel.setStyle(
                    "-fx-text-fill:#D6D2DE;" +
                            "-fx-font-size:11px;" +
                            "-fx-font-weight:normal;");

            descLabel.setStyle(
                    "-fx-text-fill:#C05CFF;" +
                            "-fx-font-size:9px;" +
                            "-fx-font-weight:normal;");
        });
    }

    private void addSimpleCardHoverEffect(
            VBox card,
            String glowColor) {

        String normalStyle = "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;";

        String hoverStyle = "-fx-background-color:" + CARD + ";" +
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
        if (auctions.isEmpty())
            return 0;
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

    private LocalDate parseDate(String value) {
        if (value == null || value.isBlank())
            return null;

        try {
            return LocalDate.parse(value);
        } catch (Exception ignored) {
        }

        try {
            return LocalDateTime.parse(value).toLocalDate();
        } catch (Exception ignored) {
        }

        return null;
    }

    private double amount(String value) {
        if (value == null || value.isBlank())
            return 0;

        try {
            return Double.parseDouble(
                    value.replace("₹", "")
                            .replace(",", "")
                            .trim());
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
