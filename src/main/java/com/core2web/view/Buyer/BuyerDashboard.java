
package com.core2web.view.buyer;

import java.util.List;

import com.core2web.controller.BidController;
import com.core2web.controller.BuyerController;
import com.core2web.controller.UserController;
import com.core2web.controller.WalletController;
import com.core2web.model.BidModel;
import com.core2web.model.BuyerModel;
import com.core2web.model.UserModel;

import com.core2web.view.Login;
import com.core2web.view.SplashScreen;

import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class BuyerDashboard {

    private final String PURPLE = "#3A0750";
    private final String DARK = "#18051F";
    private final String SIDEBAR_DARK = "#02060E";
    private final String BORDER = "#B85CFF";
    private final String MUTED = "#C8C5D3";

    private String uid;
    private String email;

    private BuyerController buyerController =
            new BuyerController();

    private BuyerModel buyerModel;

    private UserController userController =
            new UserController();

    private final BorderPane root =
            new BorderPane();

    private StackPane centerPane;

    private final HBox dashboardItem =
            createNavItem(
                    "\\assets\\icons\\dashboard.png",
                    "Dashboard");

    private final HBox homeItem =
            createNavItem(
                    "\\assets\\icons\\DealerDashboard.png",
                    "Home");

    private final HBox bidsItem =
            createNavItem(
                    "\\assets\\icons\\BuyerBids.png",
                    "My Bids");

    private final HBox walletItem =
            createNavItem(
                    "\\assets\\icons\\Wallet.png",
                    "Wallet");

    private final HBox reportsItem =
            createNavItem(
                    "\\assets\\icons\\reports-disputes.png",
                    "Reports");

    private final HBox profileItem =
            createNavItem(
                    "\\assets\\icons\\Profile.png",
                    "Profile");

    private final HBox logoutItem =
            createNavItem(
                    "\\assets\\icons\\logout.png",
                    "Logout");


    // ============================================================
    // CONSTRUCTOR
    // ============================================================

    public BuyerDashboard(String uid) {

        this.uid = uid;

        buyerModel =
                buyerController.getBuyerById(uid);

        if (buyerModel != null) {

            email =
                    buyerModel.getEmail();
        }
    }


    // ============================================================
    // SCENE
    // ============================================================

    public Scene getScene() {

        root.setStyle(
                "-fx-background-color: " +
                        DARK + ";");

        centerPane =
                new StackPane();

        centerPane.setStyle(
                "-fx-background-color: " +
                        DARK + ";");

        centerPane.setPadding(
                new Insets(2));

        root.setLeft(
                createSidebar());

        root.setCenter(
                centerPane);

        root.setTop(
                createTopBar());

        setupNavigation();

        showDashboardHome();

        return new Scene(
                root,
                1500,
                800);
    }


    // ============================================================
    // SIDEBAR
    // ============================================================

    private VBox createSidebar() {

        VBox sidebar =
                new VBox(8);

        sidebar.setPrefWidth(240);

        sidebar.setMinWidth(240);

        sidebar.setPadding(
                new Insets(
                        20,
                        12,
                        20,
                        12));

        sidebar.setStyle(
                "-fx-background-color: linear-gradient(" +
                        "to bottom, " +
                        "#02060E 0%, " +
                        "#18051F 45%, " +
                        "#2D1E36 100%);" +

                        "-fx-border-color: " +
                        BORDER + ";" +

                        "-fx-border-width: 0 1 0 0;");

        sidebar.getChildren().addAll(

                dashboardItem,
                bidsItem,
                walletItem,
                reportsItem,
                profileItem,
                homeItem,
                logoutItem
        );

        return sidebar;
    }


    // ============================================================
    // TOP BAR
    // ============================================================

    private HBox createTopBar() {

        String name =
                "Buyer";

        String displayName =
                buyerModel == null
                        ? null
                        : buyerModel.getFullName();

        if (displayName != null &&
                !displayName.isBlank()) {

            name =
                    displayName;
        }

        HBox logoBox =
                createLogoSection();

        Label welcome =
                new Label(
                        "Welcome, " +
                                name);

        welcome.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;");

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS);

        HBox bar =
                new HBox(
                        logoBox,
                        spacer,
                        welcome);

        bar.setAlignment(
                Pos.CENTER_LEFT);

        bar.setPadding(
                new Insets(
                        15,
                        22,
                        15,
                        22));

        bar.setStyle(
                "-fx-background-color: " +
                        "linear-gradient(" +
                        "to bottom, " +
                        "#2D1E36 0%, " +
                        "#18051F 55%, " +
                        "#02060E 100%);" +

                        "-fx-border-color: " +
                        BORDER + ";" +

                        "-fx-border-width: 0 0 1 0;");

        return bar;
    }


    // ============================================================
    // LOGO
    // ============================================================

    private HBox createLogoSection() {

        HBox box =
                new HBox(12);

        box.setAlignment(
                Pos.CENTER_LEFT);

        ImageView logo =
                new ImageView(
                        "\\assets\\images\\logoImage.png");

        logo.setFitWidth(60);

        logo.setFitHeight(40);

        logo.setPreserveRatio(true);

        VBox titleBox =
                new VBox(2);

        Text title =
                new Text("AUCTIZ");

        title.setFill(
                Color.WHITE);

        title.setStyle(
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;" +
                "-fx-letter-spacing: 3px;");

        Text subtitle =
                new Text("Buyer Panel");

        subtitle.setFill(
                Color.web("#A855F7"));

        subtitle.setStyle(
                "-fx-font-size: 14px;");

        titleBox.getChildren().addAll(
                title,
                subtitle);

        box.getChildren().addAll(
                logo,
                titleBox);

        return box;
    }


    // ============================================================
    // NAVIGATION ITEM
    // ============================================================

    private HBox createNavItem(
            String imagePath,
            String text) {

        Image image =
                new Image(imagePath);

        ImageView imageView =
                new ImageView(image);

        imageView.setFitWidth(21);

        imageView.setFitHeight(21);

        imageView.setPreserveRatio(true);

        Text label =
                new Text(text);

        label.setFill(
                Color.web(MUTED));

        label.setStyle(
                "-fx-font-size: 14px;");

        HBox box =
                new HBox(
                        14,
                        imageView,
                        label);

        box.setAlignment(
                Pos.CENTER_LEFT);

        box.setPrefHeight(48);

        box.setMaxWidth(
                Double.MAX_VALUE);

        box.setPadding(
                new Insets(
                        0,
                        15,
                        0,
                        15));

        box.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;");

        box.setOnMouseEntered(e -> {

            box.setStyle(
                    "-fx-background-color: " +
                    PURPLE + ";" +

                    "-fx-background-radius: 8;" +

                    "-fx-cursor: hand;");

            label.setFill(
                    Color.WHITE);
        });

        box.setOnMouseExited(e -> {

            box.setStyle(
                    "-fx-background-color: transparent;" +
                    "-fx-background-radius: 8;" +
                    "-fx-cursor: hand;");

            label.setFill(
                    Color.web(MUTED));
        });

        return box;
    }


    // ============================================================
    // NAVIGATION
    // ============================================================

    private void setupNavigation() {

        dashboardItem.setOnMouseClicked(e -> {

            showDashboardHome();

        });

        homeItem.setOnMouseClicked(e -> {

            goToBuyerHome();

        });

        bidsItem.setOnMouseClicked(e -> {

            showBids();

        });

        walletItem.setOnMouseClicked(e -> {

            showWallet();

        });

        reportsItem.setOnMouseClicked(e -> {

            showReports();

        });

        profileItem.setOnMouseClicked(e -> {

            showProfile();

        });

        logoutItem.setOnMouseClicked(e -> {

            logout();

        });
    }


    // ============================================================
    // DASHBOARD HOME
    // ============================================================

    private void showDashboardHome() {

        BuyerModel buyer =
                uid == null
                        ? null
                        : buyerController
                                .getBuyerById(uid);

        VBox content =
                new VBox(20);

        content.setPadding(
                new Insets(25));

        content.setStyle(
                "-fx-background-color: " +
                        DARK + ";");


        // --------------------------------------------------------
        // TITLE
        // --------------------------------------------------------

        Label title =
                new Label(
                        "Buyer Dashboard");

        title.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 26px;" +
                "-fx-font-weight: bold;");


        // --------------------------------------------------------
        // SUBTITLE
        // --------------------------------------------------------

        Label subtitle =
                new Label(
                        "Manage your AUCTIZ account and activity.");

        subtitle.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 13px;");


        // --------------------------------------------------------
        // STAT CARDS
        // --------------------------------------------------------

        HBox stats =
                new HBox(15);

        stats.getChildren().addAll(

                createStat(
                        "\\assets\\icons\\BuyerBids.png",
                        "My Bids",
                        getBidCount()),



                createStat(
                        "\\assets\\icons\\Watchlist.png",
                        "Watchlist",
                        buyer == null ||
                        buyer.getWatchlistIds() == null
                                ? "0"
                                : String.valueOf(
                                        buyer
                                                .getWatchlistIds()
                                                .size())),

                createStat(
                        "\\assets\\icons\\Wallet.png",
                        "Wallet",
                        getWalletBalance())
        );


        // --------------------------------------------------------
        // RECENT ACTIVITY
        // --------------------------------------------------------

        VBox recentActivity =
                createRecentActivity();


        // --------------------------------------------------------
        // ADD TO DASHBOARD
        // --------------------------------------------------------

        content.getChildren().addAll(
                title,
                subtitle,
                stats,
                recentActivity);

        setCenter(content);
    }


    // ============================================================
    // STAT CARD
    // ============================================================

    private VBox createStat(
            String iconPath,
            String title,
            String value) {

        String accent = getStatAccent(title);
        String cardColor = getStatCardColor(title);

        VBox card =
                new VBox(9);

        card.setPrefWidth(190);
        card.setPrefHeight(120);
        card.setPadding(
                new Insets(16));

        card.setStyle(
                "-fx-background-color:" + cardColor + ";" +
                "-fx-border-color:" + accent + "55;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;");

        ImageView icon =
                new ImageView(
                        new Image(iconPath));

        icon.setFitWidth(18);
        icon.setFitHeight(18);
        icon.setPreserveRatio(true);

        StackPane iconBox =
                new StackPane(icon);

        iconBox.setPrefSize(36, 36);
        iconBox.setMinSize(36, 36);
        iconBox.setMaxSize(36, 36);

        iconBox.setStyle(
                "-fx-background-color:" + accent + "24;" +
                "-fx-border-color:" + accent + "75;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;");

        Label titleLabel =
                label(
                        title,
                        MUTED,
                        11,
                        false);

        Label valueLabel =
                label(
                        value,
                        "white",
                        22,
                        true);

        Region accentLine =
                new Region();

        accentLine.setPrefHeight(4);
        accentLine.setMaxWidth(
                Double.MAX_VALUE);

        accentLine.setStyle(
                "-fx-background-color:" + accent + ";" +
                "-fx-background-radius:3;");

        card.getChildren().addAll(
                iconBox,
                titleLabel,
                valueLabel,
                accentLine);

        addStatHover(
                card,
                accent,
                cardColor);

        return card;
    }


    private String getStatAccent(
            String title) {

        switch (title) {

            case "My Bids":
                return "#A855F7";

            case "Purchases":
                return "#A78BFA";

            case "Watchlist":
                return "#E879F9";

            case "Wallet":
                return "#818CF8";

            default:
                return BORDER;
        }
    }


    private String getStatCardColor(
            String title) {

        switch (title) {

            case "My Bids":
                return "#291A33";

            case "Purchases":
                return "#2A1D35";

            case "Watchlist":
                return "#2D1932";

            case "Wallet":
                return "#241C34";

            default:
                return "#241A2D";
        }
    }


    // ============================================================
    // HOVER EFFECTS
    // ============================================================

    private void addStatHover(
            VBox card,
            String accent,
            String normalColor) {

        card.setOnMouseEntered(e -> {

            ScaleTransition transition =
                    new ScaleTransition(
                            Duration.millis(160),
                            card);

            transition.setToX(1.02);
            transition.setToY(1.02);

            transition.play();

            card.setStyle(
                    "-fx-background-color:" +
                            normalColor + ";" +

                    "-fx-border-color:" +
                            accent + "D9;" +

                    "-fx-border-width:1.4;" +
                    "-fx-border-radius:12;" +
                    "-fx-background-radius:12;" +

                    "-fx-effect:dropshadow(" +
                            "gaussian, " +
                            accent + "55, " +
                            "16, 0.18, 0, 2);" +

                    "-fx-cursor:hand;");
        });

        card.setOnMouseExited(e -> {

            ScaleTransition transition =
                    new ScaleTransition(
                            Duration.millis(160),
                            card);

            transition.setToX(1);
            transition.setToY(1);

            transition.play();

            card.setStyle(
                    "-fx-background-color:" +
                            normalColor + ";" +

                    "-fx-border-color:" +
                            accent + "55;" +

                    "-fx-border-width:1;" +
                    "-fx-border-radius:12;" +
                    "-fx-background-radius:12;" +
                    "-fx-effect:null;");
        });
    }


    // ============================================================
    // RECENT ACTIVITY CONTAINER
    // ============================================================

    private VBox createRecentActivity() {

        VBox container =
                new VBox(14);

        container.setPadding(
                new Insets(20));

        container.setMaxWidth(
                Double.MAX_VALUE);

        container.setStyle(
                "-fx-background-color:#140B1A;" +
                "-fx-border-color:#392343;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;");


        // --------------------------------------------------------
        // HEADER
        // --------------------------------------------------------

        Label title =
                new Label(
                        "Recent Activity");

        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;");


        Label subtitle =
                new Label(
                        "Your latest bidding and auction activity.");

        subtitle.setStyle(
                "-fx-text-fill:" +
                        MUTED + ";" +
                "-fx-font-size:11px;");


        // --------------------------------------------------------
        // ACTIVITY LIST
        // --------------------------------------------------------

        VBox activityList =
                new VBox(8);

        activityList.getChildren().addAll(

                createActivityRow(
                        "●",
                        "Bid Placed",
                        "You placed a bid on an auction",
                        "Recently"),

                createActivityRow(
                        "●",
                        "Watchlist Updated",
                        "An item was added to your watchlist",
                        "Recently"),

                createActivityRow(
                        "●",
                        "Auction Activity",
                        "Check your active auctions and bids",
                        "Recently")
        );


        container.getChildren().addAll(
                title,
                subtitle,
                activityList);

        return container;
    }


    // ============================================================
    // ACTIVITY ROW
    // ============================================================

    private HBox createActivityRow(
            String iconText,
            String activityTitle,
            String description,
            String time) {

        HBox row =
                new HBox(12);

        row.setAlignment(
                Pos.CENTER_LEFT);

        row.setPadding(
                new Insets(12));

        row.setStyle(
                "-fx-background-color:#211827;" +
                "-fx-border-color:#382640;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;");


        // --------------------------------------------------------
        // ICON
        // --------------------------------------------------------

        String activityAccent = getActivityAccent(activityTitle);

        Label icon =
                new Label(iconText);

        icon.setStyle(
                "-fx-text-fill:" + activityAccent + ";" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;");


        // --------------------------------------------------------
        // DETAILS
        // --------------------------------------------------------

        VBox details =
                new VBox(3);

        Label title =
                new Label(
                        activityTitle);

        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;");

        Label descriptionLabel =
                new Label(
                        description);

        descriptionLabel.setStyle(
                "-fx-text-fill:" +
                        MUTED + ";" +
                "-fx-font-size:10px;");

        details.getChildren().addAll(
                title,
                descriptionLabel);


        // --------------------------------------------------------
        // SPACER
        // --------------------------------------------------------

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS);


        // --------------------------------------------------------
        // TIME
        // --------------------------------------------------------

        Label timeLabel =
                new Label(
                        time);

        timeLabel.setStyle(
                "-fx-text-fill:#777384;" +
                "-fx-font-size:9px;");


        row.getChildren().addAll(
                icon,
                details,
                spacer,
                timeLabel);

        addActivityHover(row);

        return row;
    }


    private String getActivityAccent(String activityTitle) {

        switch (activityTitle) {
            case "Bid Placed":
                return "#A855F7";
            case "Watchlist Updated":
                return "#D946EF";
            case "Auction Activity":
                return "#8B5CF6";
            default:
                return BORDER;
        }
    }


    private void addActivityHover(HBox row) {

        row.setOnMouseEntered(e -> {

            ScaleTransition transition =
                    new ScaleTransition(
                            Duration.millis(140),
                            row);

            transition.setToX(1.008);
            transition.setToY(1.008);
            transition.play();

            row.setStyle(
                    "-fx-background-color:#2A1B31;" +
                    "-fx-border-color:#6F3E88;" +
                    "-fx-border-width:1.1;" +
                    "-fx-border-radius:8;" +
                    "-fx-background-radius:8;" +
                    "-fx-cursor:hand;");
        });

        row.setOnMouseExited(e -> {

            ScaleTransition transition =
                    new ScaleTransition(
                            Duration.millis(140),
                            row);

            transition.setToX(1);
            transition.setToY(1);
            transition.play();

            row.setStyle(
                    "-fx-background-color:#211827;" +
                    "-fx-border-color:#382640;" +
                    "-fx-border-width:1;" +
                    "-fx-border-radius:8;" +
                    "-fx-background-radius:8;");
        });
    }


    // ============================================================
    // BIDS
    // ============================================================

    private void showBids() {

        ScrollPane scrollPane =
                new ScrollPane(
                        new BuyerBids(
                                uid)
                                .getContent());

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER);

        scrollPane.setStyle(
                "-fx-background-color:" +
                        DARK + ";" +

                "-fx-background:" +
                        DARK + ";" +

                "-fx-border-color:transparent;");

        centerPane
                .getChildren()
                .setAll(scrollPane);
    }


    // ============================================================
    // WALLET
    // ============================================================

    private void showWallet() {

        ScrollPane scrollPane =
                new ScrollPane(
                        new BuyerWallet(
                                uid)
                                .getContent());

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER);

        scrollPane.setStyle(
                "-fx-background-color:" +
                        DARK + ";" +

                "-fx-background:" +
                        DARK + ";" +

                "-fx-border-color:transparent;");

        centerPane
                .getChildren()
                .setAll(scrollPane);
    }


    // ============================================================
    // REPORTS
    // ============================================================

    private void showReports() {

        ScrollPane scrollPane =
                new ScrollPane(
                        new BuyerReports(
                                uid)
                                .getContent());

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER);

        scrollPane.setStyle(
                "-fx-background-color:" +
                        DARK + ";" +

                "-fx-background:" +
                        DARK + ";" +

                "-fx-border-color:transparent;");

        centerPane
                .getChildren()
                .setAll(scrollPane);
    }


    // ============================================================
    // PROFILE
    // ============================================================

    private void showProfile() {

        ScrollPane scrollPane =
                new ScrollPane(
                        new BuyerProfile(
                                uid)
                                .getContent());

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER);

        scrollPane.setStyle(
                "-fx-background-color:" +
                        DARK + ";" +

                "-fx-background:" +
                        DARK + ";" +

                "-fx-border-color:transparent;");

        centerPane
                .getChildren()
                .setAll(scrollPane);
    }


    // ============================================================
    // BUYER HOME
    // ============================================================

    private void goToBuyerHome() {

        UserModel user =
                userController
                        .getUser(email);

        BuyerHomePage buyerHomePage =
                new BuyerHomePage(user);

        SplashScreen.splashStage
                .setScene(
                        buyerHomePage
                                .getScene());
    }


    // ============================================================
    // CENTER
    // ============================================================

    private void setCenter(
            javafx.scene.Node node) {

        centerPane
                .getChildren()
                .setAll(node);
    }


    // ============================================================
    // LABEL
    // ============================================================

    private Label label(
            String text,
            String color,
            int size,
            boolean bold) {

        Label label =
                new Label(text);

        label.setStyle(
                "-fx-text-fill:" +
                        color + ";" +

                "-fx-font-size:" +
                        size + "px;" +

                (bold
                        ? "-fx-font-weight:bold;"
                        : ""));

        return label;
    }


    // ============================================================
    // LOGOUT
    // ============================================================

    private void logout() {

        Login login =
                new Login();

        SplashScreen.splashStage
                .setScene(
                        login.getLoginScene(
                                "welcomePage"));
    }
    private String getWalletBalance() {

    try {

        WalletController walletController =
                new WalletController();

        double balance =
                walletController.getBalance(
                        uid
                );

        return String.format(
                "₹ %.2f",
                balance
        );

    } catch (Exception e) {

        e.printStackTrace();

        return "₹ 0.00";
    }
}
private String getBidCount() {

    try {

        BidController bidController =
                new BidController();

        List<BidModel> bids =
                bidController.getBuyerBids(uid);
        int count = bids == null
                ? 0
                : bids.size();
        return String.valueOf(count);

    } catch (Exception e) {

        e.printStackTrace();

        return null;
    }
}

}