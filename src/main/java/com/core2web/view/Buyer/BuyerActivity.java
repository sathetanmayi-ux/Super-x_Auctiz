package com.core2web.view.Buyer;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.image.PixelReader;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class BuyerActivity extends Application {

    private static final String BG = "#05070D";
    private static final String SIDEBAR = "#080B12";
    private static final String CARD = "#0C101A";
    private static final String BORDER = "#29223D";
    private static final String PURPLE = "#7C3AED";
    private static final String LIGHT_PURPLE = "#A855F7";
    private static final String TEXT = "#F4F4F7";
    private static final String MUTED = "#858A9A";
    private static final String GREEN = "#39E75F";
    private static final String RED = "#FF465C";

    @Override
    public void start(Stage stage) {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + BG + ";-fx-font-family:Montserrat;");

        root.setLeft(createSidebar());
        root.setCenter(createActivityPage());

        Scene scene = new Scene(root, 1600, 900);

        stage.setTitle("Auctiz - My Activity");
        stage.setScene(scene);
        stage.setMinWidth(1200);
        stage.setMinHeight(700);
        stage.setMaximized(true);
        stage.show();
    }

    private VBox createSidebar() {

        VBox side = new VBox(8);

        // Wider sidebar like the reference design
        side.setPrefWidth(270);
        side.setMinWidth(270);
        side.setMaxWidth(270);

        side.setPadding(new Insets(22, 12, 18, 12));

        side.setStyle(
            "-fx-background-color:" + SIDEBAR + ";" +
            "-fx-border-color:#171B28;" +
            "-fx-border-width:0 1 0 0;"
        );

        // =========================
        // LOGO
        // =========================

        HBox logo = new HBox(10);
        logo.setAlignment(Pos.CENTER_LEFT);
        logo.setPadding(new Insets(4, 0, 30, 14));

        ImageView logoImage = new ImageView();

        try {
            Image log = new Image(
                getClass().getResourceAsStream("/asset/logo/mainLogo.jpeg")
            );

            // MainLogo.png contains the purple logo and AUCTIZ text.
            // Crop the image itself so ONLY the purple logo is displayed.
            int imageWidth = (int) log.getWidth();
            int imageHeight = (int) log.getHeight();

            int cropX = (int) (imageWidth * 0.30);
            int cropY = (int) (imageHeight * 0.08);
            int cropWidth = (int) (imageWidth * 0.40);
            int cropHeight = (int) (imageHeight * 0.56);

            PixelReader reader = log.getPixelReader();

            WritableImage logoOnly = new WritableImage(
                reader,
                cropX,
                cropY,
                cropWidth,
                cropHeight
            );

            logoImage.setImage(logoOnly);
            logoImage.setFitWidth(38);
            logoImage.setFitHeight(38);
            logoImage.setPreserveRatio(true);
            logoImage.setSmooth(true);

        } catch (Exception ex) {
            System.out.println("Logo not found: /asset/logo/MainLogo.png");
        }

        Label projectName = new Label("AUCTIZ");

        projectName.setStyle(
            "-fx-text-fill:#F8FAFC;" +
            "-fx-font-family:Montserrat;" +
            "-fx-font-size:19px;" +
            "-fx-font-weight:bold;"
        );

        logo.setMinHeight(48);
        logo.setSpacing(9);
        logo.getChildren().addAll(logoImage, projectName);

        // =========================
        // NAVIGATION
        // =========================

        VBox menu = new VBox(7);

        menu.getChildren().addAll(
            menuButton("⌂", "Home", false),
            menuButton("⌕", "Explore", false),
            menuButton("◇", "My Activity", true),
            menuButton("▣", "Wallet", false),
            menuButton("●", "Profile", false)
        );

        // Push Logout to bottom
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Button logout = menuButton("↪", "Logout", false);

        side.getChildren().addAll(
            logo,
            menu,
            spacer,
            logout
        );

        return side;
    }

    private Button menuButton(
            String icon,
            String text,
            boolean active) {

        Button b = new Button();

        b.setPrefWidth(246);
        b.setMinWidth(246);
        b.setMaxWidth(246);

        b.setPrefHeight(52);
        b.setMinHeight(52);

        b.setAlignment(Pos.CENTER_LEFT);

        Label i = new Label(icon);

        i.setMinWidth(25);
        i.setAlignment(Pos.CENTER);

        i.setStyle(
            "-fx-text-fill:" +
            (active ? "white" : "#A6AEC1") + ";" +
            "-fx-font-family:Montserrat;" +
            "-fx-font-size:17px;"
        );

        Label t = new Label(text);

        t.setStyle(
            "-fx-text-fill:" +
            (active ? "white" : "#A6AEC1") + ";" +
            "-fx-font-family:Montserrat;" +
            "-fx-font-size:15px;" +
            "-fx-font-weight:" +
            (active ? "bold" : "bold") + ";"
        );

        HBox box = new HBox(13, i, t);

        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(0, 0, 0, 10));

        b.setGraphic(box);

        setMenuStyle(b, active);

        if (!active) {

            b.setOnMouseEntered(
                e -> setMenuStyle(b, false, true)
            );

            b.setOnMouseExited(
                e -> setMenuStyle(b, false, false)
            );
        }

        return b;
    }

    private void setMenuStyle(
            Button b,
            boolean active) {

        setMenuStyle(b, active, false);
    }

    private void setMenuStyle(
            Button b,
            boolean active,
            boolean hover) {

        if (active) {

            b.setStyle(
                "-fx-background-color:" + PURPLE + ";" +
                "-fx-background-radius:9;" +
                "-fx-border-color:#A855F7;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:9;" +
                "-fx-cursor:hand;"
            );

        } else {

            b.setStyle(
                "-fx-background-color:" +
                (hover ? "#121827" : "transparent") + ";" +
                "-fx-background-radius:9;" +
                "-fx-border-color:" +
                (hover ? "#252D40" : "transparent") + ";" +
                "-fx-border-radius:9;" +
                "-fx-cursor:hand;"
            );
        }
    }

    private VBox createActivityPage() {

        VBox page = new VBox(18);
        page.setPadding(new Insets(28, 34, 32, 34));
        page.setFillWidth(true);
        page.setStyle("-fx-background-color:" + BG + ";");

        HBox heading = new HBox();
        heading.setAlignment(Pos.CENTER_LEFT);

        VBox titles = new VBox(3);

        Label title = new Label("3.  MY ACTIVITY");
        title.setStyle(
            "-fx-text-fill:" + TEXT + ";-fx-font-family:Montserrat;" +
            "-fx-font-size:25px;-fx-font-weight:bold;"
        );

        Label sub = new Label("Track your bids, purchases, offers and saved auctions");
        sub.setStyle("-fx-text-fill:" + MUTED + ";-fx-font-family:Montserrat;-fx-font-size:12px;");

        titles.getChildren().addAll(title, sub);

        Region space = new Region();
        HBox.setHgrow(space, Priority.ALWAYS);

        Label live = new Label("●  LIVE AUCTIONS");
        live.setStyle(
            "-fx-text-fill:#D8B4FE;-fx-background-color:#160D27;" +
            "-fx-border-color:#452070;-fx-border-radius:15;-fx-background-radius:15;" +
            "-fx-padding:7 13;-fx-font-family:Montserrat;-fx-font-size:10px;-fx-font-weight:bold;"
        );

        heading.getChildren().addAll(titles, space, live);

        StackPane contentArea = new StackPane();
        contentArea.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        contentArea.getChildren().add(createActivityContent("My Bids"));
        VBox.setVgrow(contentArea, Priority.ALWAYS);

        HBox tabs = createTabs(contentArea);

        page.getChildren().addAll(heading, tabs, contentArea);
        return page;
    }

    private HBox createTabs(StackPane contentArea) {

        HBox tabs = new HBox();
        tabs.setPadding(new Insets(5));
        tabs.setMaxWidth(Double.MAX_VALUE);
        tabs.setStyle(
            "-fx-background-color:" + CARD + ";" +
            "-fx-border-color:" + BORDER + ";" +
            "-fx-border-radius:18;-fx-background-radius:18;"
        );

        Button bids = tab("My Bids", true);
        Button purchases = tab("Purchases", false);
        Button offers = tab("Offers", false);
        Button watch = tab("Watchlist", false);

        Button[] all = {bids, purchases, offers, watch};

        bids.setOnAction(e -> switchActivityTab(
            contentArea, all, bids, "My Bids"
        ));

        purchases.setOnAction(e -> switchActivityTab(
            contentArea, all, purchases, "Purchases"
        ));

        offers.setOnAction(e -> switchActivityTab(
            contentArea, all, offers, "Offers"
        ));

        watch.setOnAction(e -> switchActivityTab(
            contentArea, all, watch, "Watchlist"
        ));

        for (Button selected : all) {
            HBox.setHgrow(selected, Priority.ALWAYS);
        }

        tabs.getChildren().addAll(bids, purchases, offers, watch);
        return tabs;
    }

    private void switchActivityTab(
            StackPane contentArea,
            Button[] all,
            Button selected,
            String tabName) {

        for (Button b : all) {
            applyTabStyle(b, b == selected);
        }

        contentArea.getChildren().setAll(
            createActivityContent(tabName)
        );
    }

    private Button tab(String text, boolean active) {
        Button b = new Button(text);
        b.setMaxWidth(Double.MAX_VALUE);
        b.setPrefHeight(76);
        applyTabStyle(b, active);
        return b;
    }

    private void applyTabStyle(Button b, boolean active) {
        b.setStyle(
            active
            ? "-fx-background-color:" + PURPLE + ";-fx-text-fill:white;" +
              "-fx-background-radius:14;-fx-font-family:Montserrat;-fx-font-size:20px;" +
              "-fx-font-weight:bold;-fx-cursor:hand;"
            : "-fx-background-color:transparent;-fx-text-fill:" + TEXT + ";" +
              "-fx-background-radius:14;-fx-font-family:Montserrat;-fx-font-size:20px;" +
              "-fx-font-weight:bold;-fx-cursor:hand;"
        );
    }

    private VBox createActivityContent(String type) {

        VBox tableCard = new VBox();
        tableCard.setFillWidth(true);
        tableCard.setStyle(
            "-fx-background-color:" + CARD + ";" +
            "-fx-border-color:" + BORDER + ";" +
            "-fx-border-radius:18;-fx-background-radius:18;"
        );

        GridPane table;

        if ("Purchases".equals(type)) {
            table = createPurchasesTable();
        } else if ("Offers".equals(type)) {
            table = createOffersTable();
        } else if ("Watchlist".equals(type)) {
            table = createWatchlistTable();
        } else {
            table = createBidTable();
        }

        tableCard.getChildren().add(table);

        if ("My Bids".equals(type)) {

            Region line = new Region();
            line.setPrefHeight(1);
            line.setStyle("-fx-background-color:#202836;");

            Label viewAll = new Label("View All Bids  →");
            viewAll.setMaxWidth(Double.MAX_VALUE);
            viewAll.setAlignment(Pos.CENTER);
            viewAll.setPadding(new Insets(22));

            viewAll.setStyle(
                "-fx-text-fill:" + LIGHT_PURPLE + ";" +
                "-fx-font-family:Montserrat;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
            );

            viewAll.setOnMouseEntered(e -> viewAll.setStyle(
                "-fx-text-fill:#C084FC;" +
                "-fx-font-family:Montserrat;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
            ));

            viewAll.setOnMouseExited(e -> viewAll.setStyle(
                "-fx-text-fill:" + LIGHT_PURPLE + ";" +
                "-fx-font-family:Montserrat;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
            ));

            viewAll.setOnMouseClicked(e -> showAllBids());

            tableCard.getChildren().addAll(line, viewAll);
        }

        VBox.setVgrow(tableCard, Priority.ALWAYS);
        return tableCard;
    }

    private GridPane createPurchasesTable() {

        GridPane table = createDataTable(
            new String[]{"Item", "Purchase Price", "Seller", "Status", "Purchased On"},
            new double[]{27, 18, 20, 17, 18}
        );

        addDataRow(table, 2, new String[]{
            "Apple MacBook Air M3", "₹1,08,000", "TechWorld Auctions",
            "Completed", "14 Aug 2026"
        }, GREEN);

        addDataRow(table, 4, new String[]{
            "Sony WH-1000XM5", "₹28,500", "AudioHub",
            "Completed", "12 Aug 2026"
        }, GREEN);

        addDataRow(table, 6, new String[]{
            "Royal Enfield Hunter 350", "₹1,92,000", "Moto Auctions",
            "Processing", "10 Aug 2026"
        }, LIGHT_PURPLE);

        addDataRow(table, 8, new String[]{
            "iPhone 15 Pro", "₹72,000", "SmartBid India",
            "Completed", "07 Aug 2026"
        }, GREEN);

        addDataRow(table, 10, new String[]{
            "Canon EOS 90D", "₹86,500", "Camera Mart",
            "Delivered", "03 Aug 2026"
        }, GREEN);

        return table;
    }

    private GridPane createOffersTable() {

        GridPane table = createDataTable(
            new String[]{"Asset", "Your Offer", "Seller Ask", "Status", "Expires In"},
            new double[]{27, 18, 18, 18, 19}
        );

        addDataRow(table, 2, new String[]{
            "Samsung Galaxy S25 Ultra", "₹96,000", "₹1,02,000",
            "Pending", "04:18:22"
        }, LIGHT_PURPLE);

        addDataRow(table, 4, new String[]{
            "DJI Mini 4 Pro", "₹72,000", "₹78,000",
            "Countered", "08:42:10"
        }, "#F59E0B");

        addDataRow(table, 6, new String[]{
            "Yamaha MT-15 V2", "₹1,42,000", "₹1,48,000",
            "Pending", "12:15:37"
        }, LIGHT_PURPLE);

        addDataRow(table, 8, new String[]{
            "iPad Pro M4", "₹88,000", "₹92,000",
            "Accepted", "Closed"
        }, GREEN);

        addDataRow(table, 10, new String[]{
            "Nikon Z6 II", "₹1,15,000", "₹1,25,000",
            "Rejected", "Closed"
        }, RED);

        return table;
    }

    private GridPane createWatchlistTable() {

        GridPane table = createDataTable(
            new String[]{"Asset", "Current Bid", "Your Last Bid", "Bids", "Ends In"},
            new double[]{27, 18, 18, 17, 20}
        );

        addDataRow(table, 2, new String[]{
            "Mercedes-Benz A-Class", "₹34,80,000", "₹34,20,000",
            "42", "00:16:48"
        }, TEXT);

        addDataRow(table, 4, new String[]{
            "Apple Vision Pro", "₹2,95,000", "₹2,80,000",
            "19", "00:38:12"
        }, TEXT);

        addDataRow(table, 6, new String[]{
            "Kawasaki Ninja 400", "₹4,95,000", "₹4,70,000",
            "36", "01:05:24"
        }, TEXT);

        addDataRow(table, 8, new String[]{
            "Leica Q3 Camera", "₹4,25,000", "₹4,10,000",
            "13", "01:22:09"
        }, TEXT);

        addDataRow(table, 10, new String[]{
            "Toyota Fortuner 2023", "₹38,50,000", "₹37,80,000",
            "51", "02:04:17"
        }, TEXT);

        return table;
    }

    private GridPane createDataTable(
            String[] headers,
            double[] widths) {

        GridPane table = new GridPane();

        table.setMaxWidth(Double.MAX_VALUE);
        table.setHgap(0);
        table.setVgap(0);

        for (int i = 0; i < headers.length; i++) {

            ColumnConstraints c = new ColumnConstraints();
            c.setPercentWidth(widths[i]);
            c.setHgrow(Priority.ALWAYS);

            table.getColumnConstraints().add(c);

            Label h = new Label(headers[i]);

            h.setMaxWidth(Double.MAX_VALUE);
            h.setPadding(new Insets(25, 18, 23, 18));

            h.setStyle(
                "-fx-text-fill:" + TEXT + ";" +
                "-fx-font-family:Montserrat;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;"
            );

            table.add(h, i, 0);
        }

        addLine(table, 1);

        return table;
    }

    private void addDataRow(
            GridPane table,
            int row,
            String[] values,
            String statusColor) {

        for (int i = 0; i < values.length; i++) {

            Label label = new Label(values[i]);

            label.setMaxWidth(Double.MAX_VALUE);
            label.setPadding(new Insets(24, 18, 24, 18));

            label.setStyle(
                "-fx-text-fill:" +
                (i == 3 ? statusColor : TEXT) +
                ";" +
                "-fx-font-family:Montserrat;" +
                "-fx-font-size:17px;" +
                "-fx-font-weight:bold;"
            );

            table.add(label, i, row);
        }

        addLine(table, row + 1);
    }

    private GridPane createBidTable() {

        GridPane table = new GridPane();
        table.setMaxWidth(Double.MAX_VALUE);
        table.setHgap(0);
        table.setVgap(0);

        String[] headers = {"Asset", "Current Bid", "Your Bid", "Status", "Ends In"};
        double[] widths = {28, 18, 18, 18, 18};

        for (int i = 0; i < headers.length; i++) {
            ColumnConstraints c = new ColumnConstraints();
            c.setPercentWidth(widths[i]);
            c.setHgrow(Priority.ALWAYS);
            table.getColumnConstraints().add(c);

            Label h = new Label(headers[i]);
            h.setMaxWidth(Double.MAX_VALUE);
            h.setPadding(new Insets(25, 18, 23, 18));
            h.setStyle(
                "-fx-text-fill:" + TEXT + ";-fx-font-family:Montserrat;" +
                "-fx-font-size:18px;-fx-font-weight:bold;"
            );
            table.add(h, i, 0);
        }

        addLine(table, 1);

        addRow(table, 2, "BMW X1 2021", "₹12,45,000", "₹12,20,000", "Highest", "00:04:37", GREEN);
        addRow(table, 4, "Rolls Submariner", "₹3,25,000", "₹3,00,000", "Outbid", "00:25:10", RED);
        addRow(table, 6, "iPhone 16 Pro", "₹52,000", "₹50,000", "Outbid", "00:12:41", RED);
        addRow(table, 8, "Yamaha R15 V4", "₹1,35,000", "₹1,30,000", "Outbid", "00:30:22", RED);

        return table;
    }

    private void addRow(
            GridPane table, int row, String asset, String current,
            String yours, String status, String time, String statusColor) {

        String[] values = {asset, current, yours, status, time};

        for (int i = 0; i < values.length; i++) {
            Label label = new Label(values[i]);
            label.setMaxWidth(Double.MAX_VALUE);
            label.setPadding(new Insets(24, 18, 24, 18));

            label.setStyle(
                "-fx-text-fill:" + (i == 3 ? statusColor : TEXT) + ";" +
                "-fx-font-family:Montserrat;-fx-font-size:17px;-fx-font-weight:bold;"
            );

            table.add(label, i, row);
        }

        addLine(table, row + 1);
    }


    // ============================================================
    // SHOW ALL BIDS
    // ============================================================

    private void showAllBids() {

        Stage bidsStage = new Stage();

        BorderPane root = new BorderPane();

        root.setStyle(
            "-fx-background-color:" + BG + ";" +
            "-fx-font-family:Montserrat;"
        );

        // -------------------------
        // Header
        // -------------------------

        HBox header = new HBox();
        header.setAlignment(Pos.CENTER_LEFT);
        header.setPadding(new Insets(25, 30, 20, 30));

        VBox titleBox = new VBox(5);

        Label title = new Label("ALL BIDS");
        title.setStyle(
            "-fx-text-fill:" + TEXT + ";" +
            "-fx-font-family:Montserrat;" +
            "-fx-font-size:26px;" +
            "-fx-font-weight:bold;"
        );

        Label subtitle = new Label(
            "Complete history of your bidding activity"
        );

        subtitle.setStyle(
            "-fx-text-fill:" + MUTED + ";" +
            "-fx-font-family:Montserrat;" +
            "-fx-font-size:13px;"
        );

        titleBox.getChildren().addAll(title, subtitle);

        // Spacer pushes the LIVE AUCTIONS badge to the right
        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label live = new Label("●  LIVE AUCTIONS");

        live.setStyle(
            "-fx-text-fill:#D8B4FE;" +
            "-fx-background-color:#160D27;" +
            "-fx-border-color:#452070;" +
            "-fx-border-radius:15;" +
            "-fx-background-radius:15;" +
            "-fx-padding:8 14;" +
            "-fx-font-family:Montserrat;" +
            "-fx-font-size:11px;" +
            "-fx-font-weight:bold;"
        );

        header.getChildren().addAll(titleBox, spacer, live);

        // -------------------------
        // Complete bids table
        // -------------------------

        GridPane table = new GridPane();

        table.setMaxWidth(Double.MAX_VALUE);
        table.setHgap(0);
        table.setVgap(0);

        table.setStyle(
            "-fx-background-color:" + CARD + ";" +
            "-fx-border-color:" + BORDER + ";" +
            "-fx-border-radius:18;" +
            "-fx-background-radius:18;"
        );

        String[] headers = {
            "Asset", "Current Bid", "Your Bid",
            "Status", "Bids", "Ends In"
        };

        double[] widths = {25, 16, 16, 16, 10, 17};

        for (int i = 0; i < headers.length; i++) {

            ColumnConstraints column = new ColumnConstraints();

            column.setPercentWidth(widths[i]);
            column.setHgrow(Priority.ALWAYS);

            table.getColumnConstraints().add(column);

            Label h = new Label(headers[i]);

            h.setMaxWidth(Double.MAX_VALUE);
            h.setPadding(new Insets(20, 16, 20, 16));

            h.setStyle(
                "-fx-text-fill:" + TEXT + ";" +
                "-fx-font-family:Montserrat;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
            );

            table.add(h, i, 0);
        }

        addLine(table, 1);

        // -------------------------
        // Additional realistic bids
        // -------------------------

        addFullBidRow(
            table, 2,
            "BMW X1 2021", "₹12,45,000", "₹12,20,000",
            "Highest", "18", "00:04:37", GREEN
        );

        addFullBidRow(
            table, 4,
            "Rolls Submariner", "₹3,25,000", "₹3,00,000",
            "Outbid", "27", "00:25:10", RED
        );

        addFullBidRow(
            table, 6,
            "iPhone 16 Pro", "₹52,000", "₹50,000",
            "Outbid", "14", "00:12:41", RED
        );

        addFullBidRow(
            table, 8,
            "Yamaha R15 V4", "₹1,35,000", "₹1,30,000",
            "Outbid", "21", "00:30:22", RED
        );

        addFullBidRow(
            table, 10,
            "MacBook Pro M4", "₹1,72,000", "₹1,68,000",
            "Highest", "11", "00:08:15", GREEN
        );

        addFullBidRow(
            table, 12,
            "Sony A7 IV Camera", "₹1,58,000", "₹1,55,000",
            "Highest", "9", "00:42:18", GREEN
        );

        addFullBidRow(
            table, 14,
            "Royal Enfield Classic 350", "₹2,18,000", "₹2,10,000",
            "Outbid", "31", "01:05:42", RED
        );

        addFullBidRow(
            table, 16,
            "Apple Watch Ultra 2", "₹78,500", "₹75,000",
            "Outbid", "16", "00:18:33", RED
        );

        addFullBidRow(
            table, 18,
            "Honda City ZX 2022", "₹9,85,000", "₹9,70,000",
            "Highest", "23", "01:12:09", GREEN
        );

        addFullBidRow(
            table, 20,
            "PS5 Slim", "₹48,500", "₹45,000",
            "Outbid", "12", "00:35:21", RED
        );

        addFullBidRow(
            table, 22,
            "Canon EOS R6", "₹1,42,000", "₹1,38,000",
            "Highest", "17", "00:52:40", GREEN
        );

        addFullBidRow(
            table, 24,
            "Kawasaki Ninja 650", "₹6,85,000", "₹6,70,000",
            "Outbid", "29", "01:24:11", RED
        );

        ScrollPane scrollPane = new ScrollPane(table);

        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(
            ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setStyle(
            "-fx-background:#05070D;" +
            "-fx-background-color:#05070D;"
        );

        VBox content = new VBox(12);

        content.setPadding(new Insets(0, 30, 20, 30));
        content.setFillWidth(true);

        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        // Back button - bottom right
        Button backButton = new Button("←  Back");

        backButton.setPrefHeight(42);
        backButton.setPrefWidth(110);

        backButton.setStyle(
            "-fx-background-color:#121827;" +
            "-fx-text-fill:" + TEXT + ";" +
            "-fx-border-color:" + BORDER + ";" +
            "-fx-border-radius:10;" +
            "-fx-background-radius:10;" +
            "-fx-font-family:Montserrat;" +
            "-fx-font-size:14px;" +
            "-fx-font-weight:bold;" +
            "-fx-cursor:hand;"
        );

        backButton.setOnMouseEntered(e -> backButton.setStyle(
            "-fx-background-color:" + PURPLE + ";" +
            "-fx-text-fill:white;" +
            "-fx-border-color:#A855F7;" +
            "-fx-border-radius:10;" +
            "-fx-background-radius:10;" +
            "-fx-font-family:Montserrat;" +
            "-fx-font-size:14px;" +
            "-fx-font-weight:bold;" +
            "-fx-cursor:hand;"
        ));

        backButton.setOnMouseExited(e -> backButton.setStyle(
            "-fx-background-color:#121827;" +
            "-fx-text-fill:" + TEXT + ";" +
            "-fx-border-color:" + BORDER + ";" +
            "-fx-border-radius:10;" +
            "-fx-background-radius:10;" +
            "-fx-font-family:Montserrat;" +
            "-fx-font-size:14px;" +
            "-fx-font-weight:bold;" +
            "-fx-cursor:hand;"
        ));

        backButton.setOnAction(e -> bidsStage.close());

        HBox backBox = new HBox(backButton);
        backBox.setAlignment(Pos.CENTER_RIGHT);

        content.getChildren().addAll(scrollPane, backBox);

        root.setTop(header);
        root.setCenter(content);

        Scene scene = new Scene(root, 1400, 800);

        bidsStage.setTitle("Auctiz - All Bids");
        bidsStage.setScene(scene);

        bidsStage.setMinWidth(1100);
        bidsStage.setMinHeight(650);

        bidsStage.show();
    }

    // ============================================================
    // FULL BID ROW
    // ============================================================

    private void addFullBidRow(
            GridPane table,
            int row,
            String asset,
            String current,
            String yours,
            String status,
            String bids,
            String time,
            String statusColor) {

        String[] values = {
            asset, current, yours, status, bids, time
        };

        for (int i = 0; i < values.length; i++) {

            Label label = new Label(values[i]);

            label.setMaxWidth(Double.MAX_VALUE);
            label.setPadding(new Insets(20, 16, 20, 16));

            label.setStyle(
                "-fx-text-fill:" +
                (i == 3 ? statusColor : TEXT) +
                ";" +
                "-fx-font-family:Montserrat;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;"
            );

            table.add(label, i, row);
        }

        addLine(table, row + 1);
    }

    private void addLine(GridPane table, int row) {
        Region line = new Region();
        line.setPrefHeight(1);
        line.setMaxWidth(Double.MAX_VALUE);
        line.setStyle("-fx-background-color:#202836;");
        table.add(line, 0, row, 5, 1);
    }
}
