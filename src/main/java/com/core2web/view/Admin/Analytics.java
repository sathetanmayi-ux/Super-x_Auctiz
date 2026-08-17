package com.core2web.view.Admin;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.LineChart;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;

public class Analytics {


    private final String DARK = "#050711";
    private final String CARD = "#0A0D18";
    private final String BORDER = "#292338";
    private final String PURPLE = "#8B2CFF";
    private final String LIGHT_PURPLE = "#C05CFF";
    private final String WHITE = "#FFFFFF";
    private final String GREY = "#AAA6B8";
    private final String GREEN = "#20E77A";

    public BorderPane getAnalyticsScene() {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + DARK + ";");

        VBox mainContent = new VBox(16);
        mainContent.setPadding(new Insets(22));
        mainContent.setStyle("-fx-background-color: " + DARK + ";");


        HBox topBar = createTopBar();
        GridPane stats = createStatistics();
        HBox graphRow1 = createGraphRow1();
        HBox graphRow2 = createGraphRow2();
        HBox infoBar = createInfoBar();

        mainContent.getChildren().addAll(topBar, stats, graphRow1, graphRow2,infoBar);

        ScrollPane scrollPane =new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background-color: #050711;-fx-background: #050711;-fx-border-color: transparent;");
        root.setCenter(scrollPane);

        return root;
    }

    
    private HBox createTopBar() {
        VBox heading = createHeading();
        Label dateRange =new Label("▣   May 12, 2025 - May 18, 2025   ▾");
        dateRange.setPrefHeight(44);
        dateRange.setPadding(new Insets(0, 15, 0, 15));
        dateRange.setAlignment(Pos.CENTER);
        dateRange.setStyle("-fx-background-color: #080B14;-fx-text-fill: white;-fx-border-color: #30283D;-fx-border-radius: 8;-fx-background-radius: 8;-fx-font-size: 11px;");

        Label export =new Label("↓   Export Report");
        export.setPrefHeight(44);
        export.setPadding(new Insets(0, 16, 0, 16));
        export.setAlignment(Pos.CENTER);
        export.setStyle("-fx-background-color: #080B14;-fx-text-fill: white;-fx-border-color: #30283D;-fx-border-radius: 8;-fx-background-radius: 8;-fx-font-size: 11px;-fx-cursor: hand;");
        Region spacer = new Region();

        HBox.setHgrow(spacer,Priority.ALWAYS);

        Label notification =new Label("♧");
        notification.setStyle("-fx-text-fill: white;-fx-font-size: 24px;");
        
        Label count =new Label("4");
        count.setStyle("-fx-background-color: #8B2CFF;-fx-text-fill: white;-fx-background-radius: 20;-fx-padding: 3 6;-fx-font-size: 9px;");

        HBox notificationBox = new HBox(notification,count);
        notificationBox.setAlignment(Pos.TOP_RIGHT);

        Label avatar =new Label("A");
        avatar.setPrefSize(44,44);
        avatar.setAlignment(Pos.CENTER);
        avatar.setStyle("-fx-background-color: #39245A;-fx-text-fill: white;-fx-background-radius: 50;-fx-font-size: 18px;");

        Label admin =new Label("Admin");
        admin.setStyle("-fx-text-fill: white;-fx-font-size: 14px;-fx-font-weight: bold;");

        Label role =new Label("Super Administrator");
        role.setStyle(" -fx-text-fill: #AAA6B8;-fx-font-size: 10px;");

        VBox adminInfo =new VBox(2,admin,role);

        HBox adminBox =new HBox(10,avatar,adminInfo);
        adminBox.setAlignment(Pos.CENTER_LEFT);

        Label arrow =new Label("⌄");

        arrow.setStyle("-fx-text-fill: #AAA6B8; -fx-font-size: 18px;");

        HBox right =new HBox(20,notificationBox,  adminBox,arrow);

        right.setAlignment(Pos.CENTER_RIGHT);

        return new HBox( heading,  dateRange, export,spacer,right);
    }

    
    private VBox createHeading() {
        
        Label title =new Label("Analytics");

        title.setStyle("-fx-text-fill: white;-fx-font-size: 28px;-fx-font-weight: bold;");

        Label subtitle =new Label("Track platform performance and key insights");

        subtitle.setStyle("-fx-text-fill: #AAA6B8;-fx-font-size: 13px;");

        return new VBox(3,title,subtitle);
    }

    
    private GridPane createStatistics() {

        GridPane grid =new GridPane();
        grid.setHgap(12);
        grid.setVgap(12);
        grid.add(createStatCard("▣","Total Revenue","₹48,75,000","+12.5%","from last 30 days"),0,0);
        grid.add(createStatCard("🛒","Assets Sold","342","+8.3%","from last 30 days"),1,0);
        grid.add(createStatCard("◎","Auction Success Rate","78.4%","+6.1%","from last 30 days"),2,0);
        grid.add(createStatCard("⚑","Active Auctions","146","","Live auctions"),3,0);
        grid.add(createStatCard("♟","Total Users","1,248","+10.2%","from last 30 days"),4,0);
        grid.add(createStatCard("▣","Total Dealers","82","+5.4%","from last 30 days"),5,0);

        return grid;
    }

    private VBox createStatCard( String icon,String title,String value,String change,String description) {

        Label iconLabel = new Label(icon);
        iconLabel.setPrefSize(48,48);
        iconLabel.setAlignment(Pos.CENTER);
        iconLabel.setStyle("-fx-background-color: #24103D;-fx-text-fill: #B52CFF;-fx-background-radius: 50%;-fx-font-size: 20px;");

        Label titleLabel = new Label(title);
        titleLabel.setStyle(" -fx-text-fill: #D6D2DE;-fx-font-size: 11px;");
        Label valueLabel =new Label(value);
        valueLabel.setStyle("-fx-text-fill: white;-fx-font-size: 23px;-fx-font-weight: bold;");
        Label changeLabel;

        if (!change.isEmpty()) {

            changeLabel =new Label("↗ " + change +" " + description);
            changeLabel.setStyle("-fx-text-fill: #20E77A;-fx-font-size: 9px;");

        } else {

            changeLabel =new Label(description);
            changeLabel.setStyle("-fx-text-fill: #C05CFF;-fx-font-size: 9px;");
        }

        VBox text =new VBox(3,titleLabel,valueLabel,changeLabel);

        HBox top =new HBox(10, iconLabel,text);
        top.setAlignment(Pos.CENTER_LEFT);
        
        VBox card =new VBox(top);
        card.setPadding(new Insets(13));
        card.setPrefHeight(105);
        card.setStyle("-fx-background-color: #0A0D18;-fx-border-color: #292338;-fx-border-radius: 9;-fx-background-radius: 9;");

        GridPane.setHgrow(card,Priority.ALWAYS);

        return card;
    }

    
    private HBox createGraphRow1() {

        VBox revenue =createRevenueChart();

        VBox auctions =createAuctionsChart();

        VBox success =createSuccessChart();

        HBox.setHgrow( revenue,Priority.ALWAYS);

        HBox.setHgrow(auctions,Priority.ALWAYS);

        HBox.setHgrow(success,Priority.ALWAYS);

        return new HBox(12,revenue,auctions,success);
    }

    
    private VBox createRevenueChart() {

        Label title =new Label("Revenue Overview");

        title.setStyle("-fx-text-fill: white;-fx-font-size: 14px;-fx-font-weight: bold;");

        Label dropdown =new Label("Daily   ▾");
        dropdown.setStyle(" -fx-background-color: #080B14;-fx-text-fill: #D6D2DE;  -fx-border-color: #30283D; -fx-border-radius: 6;-fx-background-radius: 6;-fx-padding: 8 10;-fx-font-size: 9px;");

        Region spacer =new Region();

        HBox.setHgrow(spacer,Priority.ALWAYS);

        HBox header =new HBox(title,spacer,dropdown);
        header.setAlignment( Pos.CENTER_LEFT);

        CategoryAxis xAxis =new CategoryAxis();

        NumberAxis yAxis =new NumberAxis();

        xAxis.setTickLabelFill(Color.web(GREY));

        yAxis.setTickLabelFill(Color.web(GREY));

        xAxis.setTickLabelFont(Font.font(9));

        yAxis.setTickLabelFont(Font.font(9));

        yAxis.setLabel("");

        LineChart<String, Number> chart =new LineChart<>(xAxis, yAxis);

        chart.setLegendVisible(false);

        chart.setAnimated(false);

        chart.setCreateSymbols(true);

        chart.setPrefHeight(240);

        chart.setStyle(" -fx-background-color: transparent;-fx-border-color: transparent;");

        XYChart.Series<String, Number> series =new XYChart.Series<>();
        series.getData().add(new XYChart.Data<>("12 May", 3.1));
        series.getData().add(new XYChart.Data<>("13 May", 6.0));
        series.getData().add(new XYChart.Data<>("14 May", 5.1));
        series.getData().add(new XYChart.Data<>("15 May", 7.3));
        series.getData().add(new XYChart.Data<>("16 May", 6.2));
        series.getData().add(new XYChart.Data<>("17 May", 5.2));
        series.getData().add(new XYChart.Data<>("18 May", 8.4));

        chart.getData().add(series);

        VBox box =createChartCard(header,chart);

        return box;
    }

    
    private VBox createAuctionsChart() {

        Label title =new Label("Auctions Overview");

        title.setStyle("-fx-text-fill: white;-fx-font-size: 14px;-fx-font-weight: bold;");

        Label dropdown =new Label("Daily   ▾");

        dropdown.setStyle("-fx-background-color: #080B14; -fx-text-fill: #D6D2DE;-fx-border-color: #30283D; -fx-border-radius: 6;-fx-background-radius: 6;-fx-padding: 8 10;-fx-font-size: 9px;");

        Region spacer =
                new Region();

        HBox.setHgrow(spacer,Priority.ALWAYS);

        HBox header =new HBox( title,spacer, dropdown);

        header.setAlignment( Pos.CENTER_LEFT);

        CategoryAxis xAxis =new CategoryAxis();

        NumberAxis yAxis =new NumberAxis();
        xAxis.setTickLabelFill(Color.web(GREY));

        yAxis.setTickLabelFill(Color.web(GREY));

        BarChart<String, Number> chart =new BarChart<>(xAxis,yAxis);

        chart.setAnimated(false);
        chart.setLegendVisible(true);
        chart.setPrefHeight(240);
        chart.setStyle("-fx-background-color: transparent;-fx-border-color: transparent;");

        XYChart.Series<String, Number> created =new XYChart.Series<>();
        created.setName("Created");

        XYChart.Series<String, Number> completed =new XYChart.Series<>();
        completed.setName("Completed");

        String[] days = {"12 May","13 May","14 May", "15 May","16 May","17 May","18 May"};

        int[] createdValues = {65, 100, 80, 70, 95, 75, 100};

        int[] completedValues = {44, 47, 47, 53, 51, 49, 57};

        for (int i = 0; i < days.length; i++) {

            created.getData().add(  new XYChart.Data<>(days[i],createdValues[i] ));

            completed.getData().add(new XYChart.Data<>(days[i],completedValues[i]));
        }

        chart.getData().addAll( created,completed);

        VBox box =createChartCard(header,chart);

        return box;
    }

    
    private VBox createSuccessChart() {

        Label title =new Label("Auction Success Rate (%)");

        title.setStyle("-fx-text-fill: white;-fx-font-size: 14px;-fx-font-weight: bold;");

        Label dropdown =new Label("Daily   ▾");

        dropdown.setStyle("-fx-background-color: #080B14;-fx-text-fill: #D6D2DE; -fx-border-color: #30283D;-fx-border-radius: 6;-fx-background-radius: 6;-fx-padding: 8 10;-fx-font-size: 9px;");

        Region spacer =
                new Region();

        HBox.setHgrow( spacer,Priority.ALWAYS);

        HBox header =new HBox(title, spacer,dropdown);

        header.setAlignment(Pos.CENTER_LEFT);

        CategoryAxis xAxis =new CategoryAxis();

        NumberAxis yAxis =new NumberAxis(0,100,20);

        xAxis.setTickLabelFill(Color.web(GREY));

        yAxis.setTickLabelFill(Color.web(GREY));

        LineChart<String, Number> chart =new LineChart<>(xAxis, yAxis);

        chart.setLegendVisible(false);
        chart.setAnimated(false);
        chart.setCreateSymbols(true);
        chart.setPrefHeight(240);

        XYChart.Series<String, Number> series =new XYChart.Series<>();

        series.getData().add(new XYChart.Data<>("12 May", 55));
        series.getData().add(new XYChart.Data<>("13 May", 63));
        series.getData().add(new XYChart.Data<>("14 May", 78));
        series.getData().add(new XYChart.Data<>("15 May", 68));
        series.getData().add(new XYChart.Data<>("16 May", 88));
        series.getData().add(new XYChart.Data<>("17 May", 72));
        series.getData().add(new XYChart.Data<>("18 May", 71));

        chart.getData().add(series);

        VBox box =
                createChartCard(
                        header,
                        chart
                );

        return box;
    }

    
    private VBox createChartCard(
            HBox header,
            javafx.scene.Node chart) {

        VBox card =
                new VBox(
                        10,
                        header,
                        chart
                );

        card.setPadding(
                new Insets(15)
        );

        card.setPrefHeight(290);

        card.setStyle("""
                -fx-background-color: #0A0D18;
                -fx-background-radius: 9;
                -fx-border-color: #292338;
                -fx-border-radius: 9;
                """);

        HBox.setHgrow(
                card,
                Priority.ALWAYS
        );

        return card;
    }

    
    private HBox createGraphRow2() {

        VBox revenueCategory =
                createRevenueCategory();

        VBox dealers =
                createTopDealers();

        VBox category =
                createCategoryDistribution();

        HBox.setHgrow(
                revenueCategory,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                dealers,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                category,
                Priority.ALWAYS
        );

        return new HBox(
                12,
                revenueCategory,
                dealers,
                category
        );
    }

    
    private VBox createRevenueCategory() {

        Label title =
                new Label("Revenue by Category");

        title.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-font-weight: bold;
                """);

        PieChart chart =
                new PieChart();

        chart.setData(
                FXCollections.observableArrayList(
                        new PieChart.Data(
                                "Vehicles",
                                59
                        ),
                        new PieChart.Data(
                                "Electronics",
                                17.6
                        ),
                        new PieChart.Data(
                                "Jewelry",
                                10.6
                        ),
                        new PieChart.Data(
                                "Properties",
                                7
                        ),
                        new PieChart.Data(
                                "Others",
                                5.9
                        )
                )
        );

        chart.setLegendVisible(true);

        chart.setLabelsVisible(false);

        chart.setStartAngle(
                90
        );

        chart.setPrefSize(
                280,
                250
        );

        StackPane chartArea =
                new StackPane(
                        chart
                );

        Label amount =
                new Label("₹48,75,000");

        amount.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 17px;
                -fx-font-weight: bold;
                """);

        Label revenue =
                new Label("Total Revenue");

        revenue.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 9px;
                """);

        VBox centerText =
                new VBox(
                        2,
                        amount,
                        revenue
                );

        centerText.setAlignment(
                Pos.CENTER
        );

        chartArea.getChildren().add(
                centerText
        );

        Label footer =
                new Label(
                        "View full report  →"
                );

        footer.setStyle("""
                -fx-text-fill: #C05CFF;
                -fx-font-size: 11px;
                """);

        footer.setAlignment(
                Pos.CENTER
        );

        VBox card =
                new VBox(
                        10,
                        title,
                        chartArea,
                        footer
                );

        card.setAlignment(
                Pos.TOP_LEFT
        );

        card.setPadding(
                new Insets(15)
        );

        card.setPrefHeight(350);

        card.setStyle("""
                -fx-background-color: #0A0D18;
                -fx-background-radius: 9;
                -fx-border-color: #292338;
                -fx-border-radius: 9;
                """);

        return card;
    }

    
    private VBox createTopDealers() {

        Label title =
                new Label("Top Performing Dealers");

        title.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-font-weight: bold;
                """);

        Label filter =
                new Label("By Revenue   ▾");

        filter.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: #D6D2DE;
                -fx-border-color: #30283D;
                -fx-border-radius: 6;
                -fx-background-radius: 6;
                -fx-padding: 7 9;
                -fx-font-size: 8px;
                """);

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        HBox header =
                new HBox(
                        title,
                        spacer,
                        filter
                );

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox dealerList =
                new VBox(0);

        dealerList.getChildren().add(
                createDealer(
                        "1",
                        "ABC",
                        "Dealer ABC",
                        "ABC Motors",
                        "₹12,45,000",
                        "86"
                )
        );

        dealerList.getChildren().add(
                createDealer(
                        "2",
                        "XYZ",
                        "Dealer XYZ",
                        "XYZ Autos",
                        "₹8,90,000",
                        "62"
                )
        );

        dealerList.getChildren().add(
                createDealer(
                        "3",
                        "SW",
                        "Speed Wheels",
                        "Speed Wheels Pvt. Ltd.",
                        "₹6,75,000",
                        "48"
                )
        );

        dealerList.getChildren().add(
                createDealer(
                        "4",
                        "AD",
                        "Auto Deals",
                        "Auto Deals India",
                        "₹5,40,000",
                        "37"
                )
        );

        dealerList.getChildren().add(
                createDealer(
                        "5",
                        "CP",
                        "Car Planet",
                        "Car Planet India",
                        "₹4,80,000",
                        "31"
                )
        );

        Label footer =
                new Label(
                        "View all dealers  →"
                );

        footer.setStyle("""
                -fx-text-fill: #C05CFF;
                -fx-font-size: 11px;
                """);

        footer.setAlignment(
                Pos.CENTER
        );

        VBox card =
                new VBox(
                        10,
                        header,
                        dealerList,
                        footer
                );

        card.setPadding(
                new Insets(15)
        );

        card.setPrefHeight(350);

        card.setStyle("""
                -fx-background-color: #0A0D18;
                -fx-background-radius: 9;
                -fx-border-color: #292338;
                -fx-border-radius: 9;
                """);

        return card;
    }

    private HBox createDealer(
            String rank,
            String logo,
            String name,
            String company,
            String revenue,
            String sold) {

        Label rankLabel =
                new Label(rank);

        rankLabel.setPrefWidth(20);

        rankLabel.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 10px;
                """);

        Label logoLabel =
                new Label(logo);

        logoLabel.setPrefSize(
                30,
                30
        );

        logoLabel.setAlignment(
                Pos.CENTER
        );

        logoLabel.setStyle("""
                -fx-background-color: #24103D;
                -fx-text-fill: #C05CFF;
                -fx-background-radius: 50%;
                -fx-font-size: 8px;
                """);

        Label nameLabel =
                new Label(
                        name + "\n" + company
                );

        nameLabel.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 9px;
                """);

        VBox dealerName =
                new VBox(
                        2,
                        nameLabel
                );

        Region spacer1 =
                new Region();

        HBox.setHgrow(
                spacer1,
                Priority.ALWAYS
        );

        Label revenueLabel =
                new Label(revenue);

        revenueLabel.setPrefWidth(
                90
        );

        revenueLabel.setStyle("""
                -fx-text-fill: #D6D2DE;
                -fx-font-size: 9px;
                """);

        Label soldLabel =
                new Label(sold);

        soldLabel.setPrefWidth(
                45
        );

        soldLabel.setStyle("""
                -fx-text-fill: #D6D2DE;
                -fx-font-size: 9px;
                """);

        HBox row =
                new HBox(
                        7,
                        rankLabel,
                        logoLabel,
                        dealerName,
                        spacer1,
                        revenueLabel,
                        soldLabel
                );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setPadding(
                new Insets(8, 2, 8, 2)
        );

        row.setStyle("""
                -fx-border-color: transparent transparent #292338 transparent;
                -fx-border-width: 0 0 1 0;
                """);

        return row;
    }

    
    private VBox createCategoryDistribution() {

        Label title =
                new Label("Category Distribution");

        title.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-font-weight: bold;
                """);

        PieChart chart =
                new PieChart();

        chart.setData(
                FXCollections.observableArrayList(
                        new PieChart.Data(
                                "SUV",
                                42
                        ),
                        new PieChart.Data(
                                "Sedan",
                                28
                        ),
                        new PieChart.Data(
                                "Hatchback",
                                16
                        ),
                        new PieChart.Data(
                                "Luxury",
                                9
                        ),
                        new PieChart.Data(
                                "Others",
                                5
                        )
                )
        );

        chart.setLabelsVisible(false);

        chart.setLegendVisible(true);

        chart.setStartAngle(
                90
        );

        chart.setPrefSize(
                280,
                250
        );

        StackPane chartArea =
                new StackPane(
                        chart
                );

        Label total =
                new Label("730");

        total.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 20px;
                -fx-font-weight: bold;
                """);

        Label assets =
                new Label("Total Assets");

        assets.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 9px;
                """);

        VBox center =
                new VBox(
                        2,
                        total,
                        assets
                );

        center.setAlignment(
                Pos.CENTER
        );

        chartArea.getChildren().add(
                center
        );

        Label footer =
                new Label(
                        "View full report  →"
                );

        footer.setStyle("""
                -fx-text-fill: #C05CFF;
                -fx-font-size: 11px;
                """);

        footer.setAlignment(
                Pos.CENTER
        );

        VBox card =
                new VBox(
                        10,
                        title,
                        chartArea,
                        footer
                );

        card.setPadding(
                new Insets(15)
        );

        card.setPrefHeight(350);

        card.setStyle("""
                -fx-background-color: #0A0D18;
                -fx-background-radius: 9;
                -fx-border-color: #292338;
                -fx-border-radius: 9;
                """);

        return card;
    }

    
    private HBox createInfoBar() {

        Label icon =
                new Label("ⓘ");

        icon.setStyle("""
                -fx-text-fill: #C05CFF;
                -fx-font-size: 15px;
                """);

        Label text =
                new Label(
                        "Analytics data is updated every 30 minutes. " +
                        "All values are based on the selected date range."
                );

        text.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 10px;
                """);

        HBox bar =
                new HBox(
                        10,
                        icon,
                        text
                );

        bar.setAlignment(
                Pos.CENTER_LEFT
        );

        bar.setPadding(
                new Insets(10, 15, 10, 15)
        );

        bar.setStyle("""
                -fx-background-color: #0A0D18;
                -fx-border-color: #292338;
                -fx-border-radius: 8;
                -fx-background-radius: 8;
                """);

        return bar;
    }
}