package com.core2web.view.Admin;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.AreaChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;

import javafx.scene.chart.XYChart.Data;
import javafx.scene.chart.XYChart.Series;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class Dashboard {


    private final String DARK = "#050711";
    private final String CARD = "#0A0D18";
    private final String BORDER = "#292338";
    private final String PURPLE = "#8B2CFF";
    private final String LIGHT_PURPLE = "#B85CFF";
    private final String WHITE = "#FFFFFF";
    private final String GREY = "#AAA6B8";

    public BorderPane getadminDashBoardScene() {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + DARK + ";");

        VBox mainContent = new VBox(20);
        mainContent.setPadding(new Insets(28));
        mainContent.setStyle("-fx-background-color: " + DARK + ";");

        
        HBox topBar = createTopBar();
       
        GridPane statistics = createStatistics();
        HBox middleSection = createMiddleSection();
        VBox recentActivity = createRecentActivity();
        mainContent.getChildren().addAll(topBar,statistics,middleSection,recentActivity);

        ScrollPane scrollPane =new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background-color: #050711;-fx-background: #050711;-fx-border-color: transparent;");
        root.setCenter(scrollPane);

        
        return root;
    }

    

    private VBox createPageHeading() {

        Label title =new Label("Dashboard");
        title.setStyle("-fx-text-fill: white;-fx-font-size: 30px;-fx-font-weight: bold;");

        Label subtitle =new Label("Overview of the platform");
        subtitle.setStyle("-fx-text-fill: #AAA6B8;-fx-font-size: 15px;");

        return new VBox(4,title,subtitle);
    }

    private GridPane createStatistics() {

        GridPane grid =new GridPane();
        grid.setHgap(18);
        grid.setVgap(18);
        grid.add(createStatCard("Users","1,248","Total Registered","+12.5%"),0,0);
        grid.add(createStatCard("Dealers","82","Total Dealers","+8.3%"),1,0);
        grid.add(createStatCard("Active Auctions","146","Live Auctions","+6.7%"),2,0);
        grid.add(createStatCard("Total Assets","730","All Listed Assets","+9.1%"),3,0);

        return grid;
    }

    private VBox createStatCard(String title,String value,String subtitle,String growth) {

        Label titleLabel =new Label(title);
        titleLabel.setStyle("-fx-text-fill: #D6D2DE;-fx-font-size: 14px;");
        
        Label valueLabel =new Label(value);
        valueLabel.setStyle("-fx-text-fill: white;-fx-font-size: 32px;-fx-font-weight: bold;");

        Label subtitleLabel =new Label(subtitle);
        subtitleLabel.setStyle("-fx-text-fill: #AAA6B8;-fx-font-size: 12px;");

        Label growthLabel =new Label("↗ " + growth + " from last month");
        growthLabel.setStyle("-fx-text-fill: #00E676;-fx-font-size: 12px;");

        VBox card =new VBox(7,titleLabel,valueLabel,subtitleLabel,growthLabel);
        card.setPadding(new Insets(20));
        card.setPrefHeight(150);
        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle(" -fx-background-color: #0A0D18;-fx-background-radius: 15;-fx-border-color: #292338;-fx-border-radius: 15;-fx-border-width: 1;");

        GridPane.setHgrow(card,Priority.ALWAYS);

        return card;
    }

    private HBox createMiddleSection() {

        VBox auctionChart =createAuctionChart();

        VBox quickSummary =createQuickSummary();

        HBox.setHgrow(auctionChart,Priority.ALWAYS);

        return new HBox(18,auctionChart,quickSummary);
    }

    private VBox createAuctionChart() {

        CategoryAxis xAxis =new CategoryAxis();
        NumberAxis yAxis =new NumberAxis();

        xAxis.setTickLabelFill(Color.web(GREY));
        yAxis.setTickLabelFill(Color.web(GREY));
        yAxis.setLowerBound(0);
        yAxis.setUpperBound(120);
        yAxis.setTickUnit(20);

        AreaChart<String, Number> chart =new AreaChart<>(xAxis,yAxis);
        chart.setLegendVisible(false);
        chart.setAnimated(false);
        chart.setCreateSymbols(true);
        chart.setPrefHeight(310);
        chart.setStyle("-fx-background-color: transparent;-fx-padding: 5;");

        Series<String, Number> series =new Series<>();

        series.setData(FXCollections.observableArrayList(new Data<>("12 May", 40),new Data<>("13 May", 72),new Data<>("14 May", 58),new Data<>("15 May", 100),new Data<>("16 May", 84),new Data<>("17 May", 62),new Data<>("18 May", 85)));
        chart.getData().add(series);

        Label title =new Label("Auction Activity");
        title.setStyle("-fx-text-fill: white;-fx-font-size: 18px;-fx-font-weight: bold;");

        Label lastSeven =new Label(" (Last 7 Days)");
        lastSeven.setStyle("-fx-text-fill: #B85CFF;-fx-font-size: 14px;");

        HBox heading =new HBox(title,lastSeven);

        VBox card =new VBox(15,heading,chart);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: #0A0D18;-fx-background-radius: 15;-fx-border-color: #292338;-fx-border-radius: 15;");

        return card;
    }

    private VBox createQuickSummary() {

        Label title =new Label("Quick Summary");
        title.setStyle("-fx-text-fill: white;-fx-font-size: 18px;-fx-font-weight: bold;");

        VBox box =new VBox(14);
        box.setPadding(new Insets(20));
        box.setPrefWidth(370);
        box.getChildren().add(title);
        box.getChildren().add(createSummaryItem("Pending Verifications","Dealers awaiting verification","18"));
        box.getChildren().add(createSummaryItem("Open Disputes","Requires attention","7"));
        box.getChildren().add(createSummaryItem("Reported Listings","New reports","12"));
        box.getChildren().add(createSummaryItem("Reported Users","New user reports","5"));
        box.getChildren().add(createSummaryItem("System Alerts","Need immediate attention","3"));
        box.setStyle("-fx-background-color: #0A0D18;-fx-background-radius: 15;-fx-border-color: #292338;-fx-border-radius: 15;");

        return box;
    }

    private VBox createSummaryItem(String title,String subtitle,String number) {

        Label titleLabel =new Label(title);
        titleLabel.setStyle("-fx-text-fill: white;-fx-font-size: 14px;");
        Label subtitleLabel =new Label(subtitle);
        subtitleLabel.setStyle("-fx-text-fill: #AAA6B8;-fx-font-size: 11px;");
        VBox text =new VBox(3,titleLabel,subtitleLabel);

        Label numberLabel =new Label(number);
        numberLabel.setStyle("-fx-text-fill: white;-fx-font-size: 20px;-fx-font-weight: bold;");

        HBox row =new HBox(12,text,numberLabel);
        row.setAlignment(Pos.CENTER_LEFT);
        HBox.setHgrow(text,Priority.ALWAYS);
        VBox result =new VBox(row,new Separator());
        result.setSpacing(10);
        return result;
    }

    private VBox createRecentActivity() {

        Label title =new Label("Recent Activity");
        title.setStyle("-fx-text-fill: white;-fx-font-size: 18px; -fx-font-weight: bold;");

        Label viewAll =new Label("View All →");
        viewAll.setStyle("-fx-text-fill: #B85CFF;-fx-font-size: 13px;-fx-cursor: hand;");

        HBox heading = new HBox(title,viewAll);
        heading.setAlignment(Pos.CENTER_LEFT);

        HBox.setHgrow( title,Priority.ALWAYS);

        VBox activityList =new VBox();

        activityList.getChildren().add(createActivityRow("New dealer registration","Dealer ABC submitted registration","System","2 mins ago"));
        activityList.getChildren().add(createActivityRow("Auction created","Toyota Fortuner 2021 auction created by Dealer XYZ","Dealer XYZ","15 mins ago"));
        activityList.getChildren().add(createActivityRow("Dealer verified","Dealer DEF has been verified","Admin","30 mins ago"));
        activityList.getChildren().add(createActivityRow("Listing reported","Listing #4587 reported by a user","User","1 hour ago"));
        activityList.getChildren().add(createActivityRow("Auction completed","Honda City 2020 auction completed","System","2 hours ago"));

        VBox card =new VBox(15,heading,activityList);
        card.setPadding(new Insets(20));
        card.setStyle("-fx-background-color: #0A0D18;-fx-background-radius: 15;-fx-border-color: #292338;-fx-border-radius: 15;");

        return card;
    }

    private HBox createActivityRow(String activity,String details,String by,String time) {

        Label activityLabel =new Label(activity);
        activityLabel.setStyle("-fx-text-fill: white;-fx-font-size: 13px;");
        
        Label detailsLabel =new Label(details);
        detailsLabel.setStyle("-fx-text-fill: #AAA6B8;-fx-font-size: 12px;");

        VBox text =new VBox(4,activityLabel,detailsLabel);

        Label byLabel =new Label(by);
        byLabel.setStyle("-fx-text-fill: #C47CFF;-fx-background-color: #26103E;-fx-padding: 5 10;-fx-background-radius: 6;");

        Label timeLabel =new Label(time);

        timeLabel.setStyle(" -fx-text-fill: #AAA6B8;-fx-font-size: 12px;");

        HBox row =new HBox(20,text,  byLabel, timeLabel);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(13, 5, 13, 5));

        HBox.setHgrow( text, Priority.ALWAYS);

        return row;
    }
    private HBox createTopBar() {
         VBox pageHeading = createPageHeading();
        TextField search = new TextField();

        search.setPromptText(
                "Search anything..."
        );

        search.setPrefWidth(340);
        search.setPrefHeight(44);

        search.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: white;
                -fx-prompt-text-fill: #777384;
                -fx-border-color: #30283D;
                -fx-border-radius: 9;
                -fx-background-radius: 9;
                -fx-padding: 0 15;
                -fx-font-size: 13px;
                """);

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label notification =
                new Label("♧");

        notification.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 25px;
                """);

        Label count =
                new Label("4");

        count.setStyle("""
                -fx-background-color: #8B2CFF;
                -fx-text-fill: white;
                -fx-font-size: 10px;
                -fx-font-weight: bold;
                -fx-background-radius: 20;
                -fx-padding: 3 6;
                """);

        StackPane notificationBox =
                new StackPane(
                        notification,
                        count
                );

        StackPane.setAlignment(
                count,
                Pos.TOP_RIGHT
        );

        Label avatar =
                new Label("A");

        avatar.setAlignment(
                Pos.CENTER
        );

        avatar.setPrefSize(
                44,
                44
        );

        avatar.setStyle("""
                -fx-background-color: #39245A;
                -fx-text-fill: white;
                -fx-background-radius: 50;
                -fx-font-size: 18px;
                """);

        Label admin =
                new Label("Admin");

        admin.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-font-weight: bold;
                """);

        Label role =
                new Label("Super Administrator");

        role.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 11px;
                """);

        VBox adminInfo =
                new VBox(
                        2,
                        admin,
                        role
                );

        HBox adminBox =
                new HBox(
                        10,
                        avatar,
                        adminInfo
                );

        adminBox.setAlignment(
                Pos.CENTER_LEFT
        );

        Label arrow =
                new Label("⌄");

        arrow.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 18px;
                """);

        HBox right =
                new HBox(
                        22,
                        search,
                        notificationBox,
                        adminBox,
                        arrow
                );

        right.setAlignment(
                Pos.CENTER_RIGHT
        );

        HBox top =
                new HBox(
                        pageHeading,
                        spacer,
                        right
                );

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        return top;
    }
}