package com.core2web.view.buyer;

import com.core2web.controller.BuyerController;
import com.core2web.controller.UserController;
import com.core2web.model.BuyerModel;
import com.core2web.session.BuyerSession;
import com.core2web.view.SplashScreen;


import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;


public class BuyerDashboard {

        private static final String BG = "#18051F";
        private static final String SIDEBAR = "#0A0D18";
        private static final String MUTED = "#AAA6B8";
        private static final String PURPLE = "#7020D5";
        private static final String BORDER = "#292338";

        private String uid;
        private String email;
        private  BuyerController buyerController = new BuyerController();
        private  BuyerModel buyerModel;
        private UserController userController;

        private final BorderPane root = new BorderPane();

        private final StackPane centerPane = new StackPane();

        

        public BuyerDashboard(
                        String uid) {

                this.uid = uid;
                buyerModel= buyerController.getBuyerById(uid);
               email=buyerModel.getEmail();

        }

        public Scene getScene(
                        ) {
                root.setStyle(
                                "-fx-background-color:" +
                                                BG + ";");

                root.setTop(
                                createTopBar());

                root.setLeft(
                                createSidebar());

                root.setCenter(
                                centerPane);

                Scene scene = new Scene(
                                root,
                                1366,
                                768);

                showDashboardHome();
                return scene;
        }

        private VBox createSidebar() {

                VBox sidebar = new VBox(6);

                sidebar.setPrefWidth(215);
                sidebar.setMinWidth(215);

                sidebar.setPadding(
                                new Insets(
                                                22,
                                                10,
                                                15,
                                                10));

                sidebar.setStyle(
                                "-fx-background-color:" +
                                                SIDEBAR + ";" +
                                                "-fx-border-color:" +
                                                BORDER + ";" +
                                                "-fx-border-width:0 1 0 0;");

                Label logo = label(
                                "◢ AUCTIZ",
                                "white",
                                22,
                                true);

                Button dashboard = nav(
                                "▣  Dashboard",
                                true);

                Button home = nav(
                                "⌂  Home",
                                false);

                Button auctions = nav(
                                "ϟ  Auctions",
                                false);

                Button watchlist = nav(
                                "♡  Watchlist",
                                false);

                Button bids = nav(
                                "🔨  My Bids",
                                false);

                Button wallet = nav(
                                "₹  Wallet",
                                false);

                Button reports = nav(
                                "⚑  Reports",
                                false);

                Button profile = nav(
                                "♙  Profile",
                                false);

                dashboard.setOnAction(
                                e -> showDashboardHome());

                home.setOnAction(
                                e -> goToBuyerHome(
                                                home));

                auctions.setOnAction(
                                e -> showAuctions());

                watchlist.setOnAction(
                                e -> showWatchlist());

                bids.setOnAction(
                                e -> showBids());

                wallet.setOnAction(
                                e -> showWallet());

                reports.setOnAction(
                                e -> showReports());

                profile.setOnAction(
                                e -> showProfile());

                Region spacer = new Region();

                VBox.setVgrow(
                                spacer,
                                Priority.ALWAYS);

                Button logout = nav(
                                "↪  Logout",
                                false);

                logout.setOnAction(
                                e -> logout());

                sidebar.getChildren().addAll(
                                logo,
                                dashboard,
                                home,
                                auctions,
                                watchlist,
                                bids,
                                wallet,
                                reports,
                                profile,
                                spacer,
                                logout);

                return sidebar;
        }

        private HBox createTopBar() {

                HBox top = new HBox();

                top.setPrefHeight(64);
                top.setMinHeight(64);

                top.setPadding(
                                new Insets(
                                                0,
                                                25,
                                                0,
                                                25));

                top.setAlignment(
                                Pos.CENTER_LEFT);

                top.setStyle(
                                "-fx-background-color:" +
                                                SIDEBAR + ";" +
                                                "-fx-border-color:" +
                                                BORDER + ";" +
                                                "-fx-border-width:0 0 1 0;");

                Label title = label(
                                "Buyer Dashboard",
                                "white",
                                15,
                                true);

                Region spacer = new Region();

                HBox.setHgrow(
                                spacer,
                                Priority.ALWAYS);

                String displayName = BuyerSession.getDisplayName();

                if (displayName == null ||
                                displayName.isBlank()) {

                        displayName = "Buyer";
                }

                Label user = label(
                                "👤 " + displayName,
                                "white",
                                12,
                                false);

                top.getChildren().addAll(
                                title,
                                spacer,
                                user);

                return top;
        }

        private void showDashboardHome() {

                BuyerModel buyer = uid == null
                                ? null
                                : buyerController.getBuyerById(
                                                uid);

                VBox content = new VBox(20);

                content.setPadding(
                                new Insets(25));

                content.setStyle(
                                "-fx-background-color:" +
                                                BG + ";");

                Label title = label(
                                "Buyer Dashboard",
                                "white",
                                26,
                                true);

                Label subtitle = label(
                                "Manage your AUCTIZ account and activity.",
                                MUTED,
                                13,
                                false);

                HBox stats = new HBox(15);

                stats.getChildren().addAll(
                                createStat(
                                                "🔨",
                                                "My Bids",
                                                "0"),

                                createStat(
                                                "🏆",
                                                "Purchases",
                                                "0"),

                                createStat(
                                                "♡",
                                                "Watchlist",
                                                buyer == null
                                                                ? "0"
                                                                : String.valueOf(
                                                                                buyer.getWatchlistIds()
                                                                                                .size())),

                                createStat(
                                                "₹",
                                                "Wallet",
                                                "₹ 0"));

                content.getChildren().addAll(
                                title,
                                subtitle,
                                stats);

                setCenter(
                                content);
        }

        private VBox createStat(
                        String icon,
                        String title,
                        String value) {

                VBox card = new VBox(5);

                card.setPrefWidth(190);

                card.setPadding(
                                new Insets(16));

                card.setStyle(
                                "-fx-background-color:#0A0D18;" +
                                                "-fx-border-color:" +
                                                BORDER + ";" +
                                                "-fx-border-radius:12;" +
                                                "-fx-background-radius:12;");

                card.getChildren().addAll(
                                label(
                                                icon,
                                                "white",
                                                18,
                                                false),

                                label(
                                                title,
                                                MUTED,
                                                11,
                                                false),

                                label(
                                                value,
                                                "white",
                                                21,
                                                true));

                return card;
        }

        private void showAuctions() {

                ScrollPane scrollPane = new ScrollPane(
                                new BuyerAuctions(
                                                uid).getContent());

                scrollPane.setFitToWidth(true);

                scrollPane.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);

                scrollPane.setStyle(
                                "-fx-background-color:#18051F;" +
                                                "-fx-background:#18051F;" +
                                                "-fx-border-color:transparent;");

                centerPane
                                .getChildren()
                                .setAll(scrollPane);
        }

        private void showWatchlist() {

                ScrollPane scrollPane = new ScrollPane(
                                new BuyerWatchlist(
                                                uid).getContent());

                scrollPane.setFitToWidth(true);

                scrollPane.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);

                scrollPane.setStyle(
                                "-fx-background-color:#18051F;" +
                                                "-fx-background:#18051F;" +
                                                "-fx-border-color:transparent;");

                centerPane
                                .getChildren()
                                .setAll(scrollPane);
        }

        private void showBids() {

                ScrollPane scrollPane = new ScrollPane(
                                new BuyerBids(
                                                uid).getContent());

                scrollPane.setFitToWidth(true);

                scrollPane.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);

                scrollPane.setStyle(
                                "-fx-background-color:#18051F;" +
                                                "-fx-background:#18051F;" +
                                                "-fx-border-color:transparent;");

                centerPane
                                .getChildren()
                                .setAll(scrollPane);
        }

        private void showWallet() {

                ScrollPane scrollPane = new ScrollPane(
                                new BuyerWallet(
                                                uid).getContent());

                scrollPane.setFitToWidth(true);

                scrollPane.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);

                scrollPane.setStyle(
                                "-fx-background-color:#18051F;" +
                                                "-fx-background:#18051F;" +
                                                "-fx-border-color:transparent;");

                centerPane
                                .getChildren()
                                .setAll(scrollPane);
        }

        private void showReports() {

                ScrollPane scrollPane = new ScrollPane(
                                new BuyerReports(
                                                uid).getContent());

                scrollPane.setFitToWidth(true);

                scrollPane.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);

                scrollPane.setStyle(
                                "-fx-background-color:#18051F;" +
                                                "-fx-background:#18051F;" +
                                                "-fx-border-color:transparent;");

                centerPane
                                .getChildren()
                                .setAll(scrollPane);

        }

        private void showProfile() {

                ScrollPane scrollPane = new ScrollPane(
                                new BuyerProfile(
                                                uid).getContent());

                scrollPane.setFitToWidth(true);

                scrollPane.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);

                scrollPane.setStyle(
                                "-fx-background-color:#18051F;" +
                                                "-fx-background:#18051F;" +
                                                "-fx-border-color:transparent;");

                centerPane
                                .getChildren()
                                .setAll(scrollPane);
        }

        private void goToBuyerHome(
                        Button source) {
                BuyerHomePage buyerHomePage = new BuyerHomePage(userController.getUser(email));
               SplashScreen.splashStage.setScene(buyerHomePage.getScene());
        }

        private void setCenter(
                        javafx.scene.Node node) {

                centerPane
                                .getChildren()
                                .setAll(node);
        }

        private Button nav(
                        String text,
                        boolean active) {

                Button button = new Button(text);

                button.setPrefWidth(195);
                button.setPrefHeight(42);

                button.setAlignment(
                                Pos.CENTER_LEFT);

                button.setPadding(
                                new Insets(
                                                0,
                                                12,
                                                0,
                                                12));

                button.setStyle(
                                "-fx-background-color:" +
                                                (active
                                                                ? PURPLE
                                                                : "transparent")
                                                +
                                                ";" +
                                                "-fx-text-fill:" +
                                                (active
                                                                ? "white"
                                                                : MUTED)
                                                +
                                                ";" +
                                                "-fx-background-radius:8;" +
                                                "-fx-font-size:13px;");

                return button;
        }

        private Label label(
                        String text,
                        String color,
                        int size,
                        boolean bold) {

                Label label = new Label(text);

                label.setStyle(
                                "-fx-text-fill:" +
                                                color + ";" +
                                                "-fx-font-size:" +
                                                size +
                                                "px;" +
                                                (bold
                                                                ? "-fx-font-weight:bold;"
                                                                : ""));

                return label;
        }

        private void logout() {

                BuyerSession.clear();

                System.out.println(
                                "Buyer logged out.");
        }
}