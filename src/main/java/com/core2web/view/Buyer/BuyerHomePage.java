package com.core2web.view.buyer;

import java.text.NumberFormat;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

import com.core2web.controller.AuctionController;
import com.core2web.controller.BuyerController;
import com.core2web.controller.ListingsController;
import com.core2web.model.AuctionModel;
import com.core2web.model.BuyerModel;
import com.core2web.model.ListingModel;
import com.core2web.model.UserModel;
import com.core2web.view.Login;
import com.core2web.view.SplashScreen;

import javafx.animation.KeyFrame;
import javafx.animation.ScaleTransition;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

public class BuyerHomePage {

        private static final String BG_APP = "#18051F";
        private static final String CARD_BG = "#22092D";
        private static final String CARD_BORDER = "#3B184C";
        private static final String CARD_BORDER_ACTIVE = "#A855F7";
        private static final String PURPLE_PRIMARY = "#7C3AED";
        private static final String PURPLE_GRADIENT = "linear-gradient(to bottom right, #9333EA 0%, #6B21A8 100%)";

        private static final String TEXT_MUTED = "#BBA4C7";
        private static final String LOGO_PATH = "/assets/images/logoImage.png";
        private static final double TOPBAR_LOGO_SIZE = 46.0;
        private static final double BANNER_LOGO_SIZE = 170.0;
        private final UserModel user;
        private final BuyerModel buyerModel;
        private BorderPane root;

        private final BuyerController buyerController = new BuyerController();

        private final AuctionController auctionController = new AuctionController();

        private final ListingsController listingsController = new ListingsController();

        private final TextField searchField = new TextField();

        private final ComboBox<String> categoryFilterBox = new ComboBox<String>();

        private final FlowPane auctionContainer = new FlowPane();

        private final FlowPane listingContainer = new FlowPane();

        private List<AuctionModel> allAuctions = new ArrayList<AuctionModel>();

        private List<ListingModel> allListings = new ArrayList<ListingModel>();

        private String selectedCategory = "All";

        private HBox categoryTabsContainer;

        private final List<Timeline> runningTimelines = new ArrayList<Timeline>();

        public BuyerHomePage(UserModel user) {

                this.user = user;

                this.buyerModel = (user != null &&
                                user.getEmail() != null)
                                                ? buyerController.getBuyerByEmail(
                                                                user.getEmail())
                                                : null;
        }

        public Scene getScene() {

                root = new BorderPane();

                root.setStyle(
                                "-fx-background-color: " +
                                                BG_APP +
                                                ";");

                root.setTop(
                                createTopBar());

                showHomePage();

                return new Scene(
                                root,
                                1366,
                                768);
        }

        private void showHomePage() {

                stopRunningTimelines();

                VBox content = createContent();

                ScrollPane scroll = new ScrollPane(
                                content);

                scroll.setFitToWidth(
                                true);

                scroll.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);

                scroll.setStyle(
                                "-fx-background-color: transparent;" +
                                                "-fx-background: " +
                                                BG_APP +
                                                ";" +
                                                "-fx-border-color: transparent;");

                root.setCenter(
                                scroll);

                loadData();
        }

        private void showBuyerSection(
                        Node content) {

                stopRunningTimelines();

                ScrollPane scroll = new ScrollPane(
                                content);

                scroll.setFitToWidth(
                                true);

                scroll.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);

                scroll.setStyle(
                                "-fx-background-color: transparent;" +
                                                "-fx-background: " +
                                                BG_APP +
                                                ";" +
                                                "-fx-border-color: transparent;");

                root.setCenter(
                                scroll);
        }

        private void openBuyerSection(
                        String section) {

                if (buyerModel == null) {
                        System.out.println(
                                        "Unable to open Buyer section: buyer not found.");
                        return;
                }

                String uid = buyerModel.getBuyerId();

                switch (section) {

                        case "home":
                                showHomePage();
                                break;

                        case "bids":
                                showBuyerSection(
                                                new BuyerBids(uid)
                                                                .getContent());
                                break;

                        case "wallet":
                                showBuyerSection(
                                                new BuyerWallet(uid)
                                                                .getContent());
                                break;

                        case "reports":
                                showBuyerSection(
                                                new BuyerReports(uid)
                                                                .getContent());
                                break;

                        case "profile":
                                showBuyerSection(
                                                new BuyerProfile(uid)
                                                                .getContent());
                                break;

                        default:
                                showHomePage();
                                break;
                }
        }

        private void logout() {

                Login login = new Login();

                SplashScreen.splashStage.setScene(login.getLoginScene("welcomePage"));
        }

        private void stopRunningTimelines() {

                for (Timeline timeline : runningTimelines) {

                        if (timeline != null) {
                                timeline.stop();
                        }
                }

                runningTimelines.clear();
        }

        private HBox createTopBar() {

                HBox logoBox = createBrandLogo();

                HBox navigation = new HBox(
                                4);

                navigation.setAlignment(
                                Pos.CENTER);

                navigation.setPadding(
                                new Insets(
                                                0,
                                                8,
                                                0,
                                                18));

                HBox homeItem = createTopNavItem("/assets/icons/DealerDashboard.png", "Home");

                HBox bidsItem = createTopNavItem("/assets/icons/BuyerBids.png", "My Bids");

                HBox walletItem = createTopNavItem("/assets/icons/Wallet.png", "Wallet");

                HBox reportsItem = createTopNavItem("/assets/icons/reports-disputes.png", "Reports");

                HBox profileItem = createTopNavItem("/assets/icons/Profile.png", "Profile");

                homeItem.setOnMouseClicked(
                                e -> {
                                        selectTopNavItem(homeItem);
                                        openBuyerSection("home");
                                });

                bidsItem.setOnMouseClicked(
                                e -> {
                                        selectTopNavItem(bidsItem);
                                        openBuyerSection("bids");
                                });

                walletItem.setOnMouseClicked(
                                e -> {
                                        selectTopNavItem(walletItem);
                                        openBuyerSection("wallet");
                                });

                reportsItem.setOnMouseClicked(
                                e -> {
                                        selectTopNavItem(reportsItem);
                                        openBuyerSection("reports");
                                });

                profileItem.setOnMouseClicked(
                                e -> {
                                        selectTopNavItem(profileItem);
                                        openBuyerSection("profile");
                                });

                navigation.getChildren().addAll(
                                homeItem,
                                bidsItem,
                                walletItem,
                                reportsItem,
                                profileItem);

                selectTopNavItem(homeItem);

                Region spacer = new Region();

                HBox.setHgrow(
                                spacer,
                                Priority.ALWAYS);

                Button wishlist = createWishlistButton();

                wishlist.setOnAction(
                                e -> openWatchlist());

                HBox logoutItem = createTopNavItem("/assets/icons/logout.png", "Logout");

                logoutItem.setOnMouseClicked(
                                e -> logout());

                HBox bar = new HBox(
                                8,
                                logoBox,
                                navigation,
                                spacer,

                                wishlist,
                                logoutItem);

                bar.setAlignment(
                                Pos.CENTER_LEFT);

                bar.setPadding(
                                new Insets(
                                                10,
                                                22,
                                                10,
                                                22));

                bar.setMinHeight(76);
                bar.setPrefHeight(76);

                bar.setStyle(
                                "-fx-background-color:" +
                                                "linear-gradient(" +
                                                "to bottom," +
                                                "#2D1E36 0%," +
                                                "#18051F 55%," +
                                                "#02060E 100%);" +
                                                "-fx-border-color:#B85CFF;" +
                                                "-fx-border-width:0 0 1 0;");

                return bar;
        }

        private HBox createTopNavItem(
                        String imagePath,
                        String text) {

                ImageView imageView = null;

                try {

                        Image image = new Image(imagePath);
                        imageView = new ImageView(image);

                        imageView.setFitWidth(21);
                        imageView.setFitHeight(21);
                        imageView.setPreserveRatio(true);
                        imageView.setSmooth(true);

                } catch (Exception e) {

                        System.out.println(
                                        "Top nav icon not found: "
                                                        + imagePath);
                }

                Text label = new Text(text);

                label.setFill(
                                Color.web("#C8C5D3"));

                label.setStyle(
                                "-fx-font-size:14px;");

                HBox box = new HBox(
                                10);

                box.setAlignment(
                                Pos.CENTER_LEFT);

                if (imageView != null) {

                        box.getChildren().add(
                                        imageView);
                }

                box.getChildren().add(
                                label);

                box.setPrefHeight(42);
                box.setMinHeight(42);

                box.setPrefWidth(
                                Region.USE_COMPUTED_SIZE);

                box.setPadding(
                                new Insets(
                                                0,
                                                10,
                                                0,
                                                10));

                applyTopNavNormalStyle(
                                box,
                                label);

                box.setOnMouseEntered(
                                e -> {

                                        if (box == selectedTopNavItem) {

                                                applyTopNavSelectedStyle(
                                                                box,
                                                                label);

                                        } else {

                                                applyTopNavHoverStyle(
                                                                box,
                                                                label);
                                        }
                                });

                box.setOnMouseExited(
                                e -> {

                                        if (box == selectedTopNavItem) {

                                                applyTopNavSelectedStyle(
                                                                box,
                                                                label);

                                        } else {

                                                applyTopNavNormalStyle(
                                                                box,
                                                                label);
                                        }
                                });

                return box;
        }

        private HBox selectedTopNavItem;

        private void selectTopNavItem(
                        HBox item) {

                if (selectedTopNavItem != null &&
                                selectedTopNavItem != item) {

                        Text oldLabel = null;

                        for (Node node : selectedTopNavItem.getChildren()) {

                                if (node instanceof Text) {

                                        oldLabel = (Text) node;
                                        break;
                                }
                        }

                        if (oldLabel != null) {

                                applyTopNavNormalStyle(
                                                selectedTopNavItem,
                                                oldLabel);
                        }
                }

                selectedTopNavItem = item;

                Text label = null;

                for (Node node : item.getChildren()) {

                        if (node instanceof Text) {

                                label = (Text) node;
                                break;
                        }
                }

                if (label != null) {

                        applyTopNavSelectedStyle(
                                        item,
                                        label);
                }
        }

        private void applyTopNavNormalStyle(
                        HBox box,
                        Text label) {

                label.setFill(
                                Color.web(
                                                "#C8C5D3"));

                label.setStyle(
                                "-fx-font-size:14px;");

                box.setStyle(
                                "-fx-background-color:transparent;" +
                                                "-fx-background-radius:10;" +
                                                "-fx-cursor:hand;");

                box.setScaleX(1);
                box.setScaleY(1);
        }

        private void applyTopNavHoverStyle(
                        HBox box,
                        Text label) {

                label.setFill(
                                Color.WHITE);

                label.setStyle(
                                "-fx-font-size:14px;");

                box.setStyle(
                                "-fx-background-color:#3A0750;" +
                                                "-fx-background-radius:10;" +
                                                "-fx-cursor:hand;" +
                                                "-fx-effect:dropshadow(gaussian, rgba(168,107,232,0.28), 12, 0.2, 0, 2);");

                box.setScaleX(1.02);
                box.setScaleY(1.02);
        }

        private void applyTopNavSelectedStyle(
                        HBox box,
                        Text label) {

                label.setFill(
                                Color.WHITE);

                label.setStyle(
                                "-fx-font-size:14px;" +
                                                "-fx-font-weight:bold;");

                box.setStyle(
                                "-fx-background-color:#3A0750;" +
                                                "-fx-background-radius:10;" +
                                                "-fx-cursor:hand;" +
                                                "-fx-effect:dropshadow(gaussian, rgba(168,107,232,0.35), 12, 0.25, 0, 2);");

                box.setScaleX(1.02);
                box.setScaleY(1.02);
        }

        private Button createWishlistButton() {

                Button btn = new Button("♡");

                btn.setPrefSize(
                                48,
                                48);

                btn.setMinSize(
                                48,
                                48);

                btn.setMaxSize(
                                48,
                                48);

                btn.setCursor(
                                Cursor.HAND);

                btn.setStyle(
                                "-fx-background-color:#18051F;" +
                                                "-fx-border-color:#B85CFF;" +
                                                "-fx-border-width:1;" +
                                                "-fx-border-radius:10;" +
                                                "-fx-background-radius:10;" +
                                                "-fx-text-fill:#C8C5D3;" +
                                                "-fx-font-size:19px;" +
                                                "-fx-alignment:center;" +
                                                "-fx-cursor:hand;");

                btn.setOnMouseEntered(
                                e -> btn.setStyle(
                                                "-fx-background-color:#3A0750;" +
                                                                "-fx-border-color:#B85CFF;" +
                                                                "-fx-border-width:1;" +
                                                                "-fx-border-radius:10;" +
                                                                "-fx-background-radius:10;" +
                                                                "-fx-text-fill:#FFFFFF;" +
                                                                "-fx-font-size:19px;" +
                                                                "-fx-alignment:center;" +
                                                                "-fx-cursor:hand;" +
                                                                "-fx-effect:dropshadow(gaussian, rgba(168,107,232,0.28), 12, 0.2, 0, 2);"));

                btn.setOnMouseExited(
                                e -> btn.setStyle(
                                                "-fx-background-color:#18051F;" +
                                                                "-fx-border-color:#B85CFF;" +
                                                                "-fx-border-width:1;" +
                                                                "-fx-border-radius:10;" +
                                                                "-fx-background-radius:10;" +
                                                                "-fx-text-fill:#C8C5D3;" +
                                                                "-fx-font-size:19px;" +
                                                                "-fx-alignment:center;" +
                                                                "-fx-cursor:hand;"));

                return btn;
        }

        private void applyAuctionCardHover(
                        javafx.scene.layout.Region card) {

                final String normalStyle = card.getStyle();

                card.setOnMouseEntered(
                                e -> {
                                        card.setStyle(
                                                        normalStyle +
                                                                        ";-fx-effect:dropshadow(gaussian, rgba(168,107,232,0.35), 18, 0.22, 0, 5);");
                                        card.setScaleX(1.015);
                                        card.setScaleY(1.015);
                                });

                card.setOnMouseExited(
                                e -> {
                                        card.setStyle(
                                                        normalStyle);
                                        card.setScaleX(1);
                                        card.setScaleY(1);
                                });
        }

        private HBox createBrandLogo() {

                HBox brand = new HBox();

                brand.setAlignment(
                                Pos.CENTER_LEFT);

                brand.setCursor(
                                Cursor.HAND);

                ImageView logoView = getLogoImageView(
                                TOPBAR_LOGO_SIZE,
                                TOPBAR_LOGO_SIZE);

                if (logoView != null) {

                        brand.getChildren().add(
                                        logoView);

                } else {

                        Label placeholder = new Label("▲");

                        placeholder.setStyle(
                                        "-fx-font-size: 30px;" +
                                                        "-fx-text-fill: #C084FC;");

                        brand.getChildren().add(
                                        placeholder);
                }

                return brand;
        }

        private ImageView getLogoImageView(
                        double width,
                        double height) {

                try {

                        Image logoImg = new Image(
                                        getClass()
                                                        .getResourceAsStream(
                                                                        LOGO_PATH),
                                        width,
                                        height,
                                        true,
                                        true);

                        ImageView logoView = new ImageView(
                                        logoImg);

                        logoView.setFitWidth(
                                        width);

                        logoView.setFitHeight(
                                        height);

                        logoView.setPreserveRatio(
                                        true);

                        logoView.setSmooth(
                                        true);

                        return logoView;

                } catch (Exception ignored) {

                        return null;
                }
        }

        private VBox createContent() {

                VBox content = new VBox(34);

                content.setPadding(
                                new Insets(
                                                32,
                                                48,
                                                56,
                                                48));

                StackPane heroBanner = createHeroBanner();

                HBox searchBar = createSearchBar();

                categoryTabsContainer = createCategoryTabs();

                HBox auctionsHeader = createSectionHeader(
                                "Featured Live Auctions",
                                "View All Auctions →",
                                () -> {

                                        selectedCategory = "All";

                                        searchField.clear();

                                        categoryFilterBox.setValue(
                                                        "All Categories");

                                        syncCategoryTabs(
                                                        "All");

                                        performSearch();
                                });

                auctionContainer.setHgap(
                                22);

                auctionContainer.setVgap(
                                22);

                auctionContainer.setPrefWrapLength(
                                1280);

                HBox listingsHeader = createSectionHeader(
                                "Featured Active Listings",
                                "View All Listings →",
                                () -> {

                                        selectedCategory = "All";

                                        searchField.clear();

                                        categoryFilterBox.setValue(
                                                        "All Categories");

                                        syncCategoryTabs(
                                                        "All");

                                        performSearch();
                                });

                listingContainer.setHgap(
                                22);

                listingContainer.setVgap(
                                22);

                listingContainer.setPrefWrapLength(
                                1280);

                HBox bottomFeatures = createBottomFeatures();

                content.getChildren().addAll(
                                heroBanner,
                                searchBar,
                                categoryTabsContainer,

                                auctionsHeader,
                                auctionContainer,

                                listingsHeader,
                                listingContainer,

                                bottomFeatures);

                return content;
        }

        private StackPane createHeroBanner() {

                StackPane hero = new StackPane();

                hero.setPrefHeight(
                                260);

                hero.setStyle(
                                "-fx-background-color: linear-gradient(" +
                                                "to right, #1A0724 0%, " +
                                                "#2A093D 50%, " +
                                                "#3D0C59 100%);" +

                                                "-fx-border-color: #4C1D6B;" +

                                                "-fx-border-radius: 20;" +

                                                "-fx-background-radius: 20;");

                BorderPane inner = new BorderPane();

                inner.setPadding(
                                new Insets(
                                                36,
                                                54,
                                                36,
                                                54));

                VBox left = new VBox(10);

                left.setAlignment(
                                Pos.CENTER_LEFT);

                HBox headline = new HBox(8);

                headline.setAlignment(
                                Pos.CENTER_LEFT);

                Label headlinePrefix = new Label(
                                "Where the Clock Adds the");

                headlinePrefix.setStyle(
                                "-fx-text-fill: white;" +
                                                "-fx-font-size: 32px;" +
                                                "-fx-font-weight: 900;");

                Label headlineAccent = new Label(
                                "Thrill.");

                headlineAccent.setStyle(
                                "-fx-text-fill: #C084FC;" +
                                                "-fx-font-size: 32px;" +
                                                "-fx-font-weight: 900;");

                headline.getChildren().addAll(
                                headlinePrefix,
                                headlineAccent);

                Label sub = new Label(
                                "Bid in real-time, purchase high-end assets " +
                                                "and participate in verified public auctions.");

                sub.setStyle(
                                "-fx-text-fill: " +
                                                TEXT_MUTED +
                                                ";" +
                                                "-fx-font-size: 14px;");

                HBox ctaBox = new HBox(14);

                ctaBox.setPadding(
                                new Insets(
                                                10,
                                                0,
                                                0,
                                                0));

                Button browseBtn = new Button(
                                "Browse Auctions →");

                browseBtn.setCursor(
                                Cursor.HAND);

                browseBtn.setStyle(
                                "-fx-background-color: " +
                                                PURPLE_GRADIENT +
                                                ";" +
                                                "-fx-text-fill: white;" +
                                                "-fx-font-weight: 800;" +
                                                "-fx-font-size: 13px;" +
                                                "-fx-background-radius: 10;" +
                                                "-fx-padding: 11 24 11 24;");

                browseBtn.setOnAction(
                                e -> {

                                        selectedCategory = "All";

                                        syncCategoryTabs(
                                                        "All");

                                        categoryFilterBox.setValue(
                                                        "All Categories");

                                        performSearch();
                                });

                Button howBtn = new Button(
                                "How It Works ▷");

                howBtn.setCursor(
                                Cursor.HAND);

                howBtn.setStyle(
                                "-fx-background-color: rgba(255,255,255,0.06);" +
                                                "-fx-border-color: #552575;" +
                                                "-fx-text-fill: white;" +
                                                "-fx-font-weight: 700;" +
                                                "-fx-font-size: 13px;" +
                                                "-fx-border-radius: 10;" +
                                                "-fx-background-radius: 10;" +
                                                "-fx-padding: 11 22 11 22;");

                ctaBox.getChildren().addAll(
                                browseBtn,
                                howBtn);

                left.getChildren().addAll(
                                headline,
                                sub,
                                ctaBox);

                StackPane rightStage = new StackPane();

                rightStage.setAlignment(
                                Pos.CENTER);

                ImageView bannerLogo = getLogoImageView(
                                BANNER_LOGO_SIZE,
                                BANNER_LOGO_SIZE);

                if (bannerLogo != null) {

                        rightStage.getChildren().add(
                                        bannerLogo);

                } else {

                        Label placeholderLogo = new Label("▲");

                        placeholderLogo.setStyle(
                                        "-fx-font-size: 72px;" +
                                                        "-fx-text-fill: #C084FC;");

                        rightStage.getChildren().add(
                                        placeholderLogo);
                }

                inner.setLeft(
                                left);

                inner.setRight(
                                rightStage);

                hero.getChildren().add(
                                inner);

                return hero;
        }

        private HBox createSearchBar() {

                HBox box = new HBox(12);

                box.setAlignment(
                                Pos.CENTER_LEFT);

                box.setPadding(
                                new Insets(6));

                box.setStyle(
                                "-fx-background-color: #21092B;" +
                                                "-fx-border-color: " +
                                                CARD_BORDER +
                                                ";" +
                                                "-fx-border-radius: 14;" +
                                                "-fx-background-radius: 14;");

                Label searchIcon = new Label(
                                "  🔍");

                searchIcon.setStyle(
                                "-fx-font-size: 14px;" +
                                                "-fx-text-fill: #8E6C9E;");

                searchField.setPromptText(
                                "Search auctions by name, city or state...");

                searchField.setPrefHeight(
                                44);

                searchField.setStyle(
                                "-fx-background-color: transparent;" +
                                                "-fx-text-fill: white;" +
                                                "-fx-prompt-text-fill: #8E6C9E;" +
                                                "-fx-font-size: 14px;");

                HBox.setHgrow(
                                searchField,
                                Priority.ALWAYS);

                searchField.textProperty()
                                .addListener(
                                                (obs, oldVal, newVal) -> performSearch());

                categoryFilterBox.getItems().clear();

                categoryFilterBox.getItems().addAll(
                                "All Categories",
                                "Vehicle",
                                "Electronics",
                                "Real Estate",
                                "Watches");

                categoryFilterBox.setValue(
                                "All Categories");

                categoryFilterBox.setPrefHeight(
                                42);

                categoryFilterBox.setPrefWidth(
                                170);

                categoryFilterBox.setCursor(
                                Cursor.HAND);

                categoryFilterBox.setStyle(
                                "-fx-background-color: #2B0E38;" +
                                                "-fx-border-color: #4C1D6B;" +
                                                "-fx-border-radius: 10;" +
                                                "-fx-background-radius: 10;" +
                                                "-fx-mark-color: #FFFFFF;");

                categoryFilterBox.setButtonCell(
                                new ListCell<String>() {

                                        @Override
                                        protected void updateItem(
                                                        String item,
                                                        boolean empty) {

                                                super.updateItem(
                                                                item,
                                                                empty);

                                                if (empty ||
                                                                item == null) {

                                                        setText(null);

                                                } else {

                                                        setText(item);

                                                        setStyle(
                                                                        "-fx-text-fill: #FFFFFF;" +
                                                                                        "-fx-font-size: 13px;" +
                                                                                        "-fx-font-weight: bold;");
                                                }
                                        }
                                });

                categoryFilterBox.setCellFactory(
                                lv -> new ListCell<String>() {

                                        @Override
                                        protected void updateItem(
                                                        String item,
                                                        boolean empty) {

                                                super.updateItem(
                                                                item,
                                                                empty);

                                                if (empty ||
                                                                item == null) {

                                                        setText(null);

                                                        setStyle(
                                                                        "-fx-background-color: #21092B;");

                                                } else {

                                                        setText(item);

                                                        setStyle(
                                                                        "-fx-background-color: #21092B;" +
                                                                                        "-fx-text-fill: #FFFFFF;" +
                                                                                        "-fx-font-size: 13px;" +
                                                                                        "-fx-padding: 8 12;");
                                                }
                                        }
                                });

                categoryFilterBox.setOnAction(
                                e -> {

                                        String val = categoryFilterBox.getValue();

                                        if (val != null) {

                                                selectedCategory = val.equals(
                                                                "All Categories")
                                                                                ? "All"
                                                                                : val;

                                                syncCategoryTabs(
                                                                selectedCategory);

                                                performSearch();
                                        }
                                });

                Button searchBtn = new Button(
                                "Search");

                searchBtn.setPrefHeight(
                                42);

                searchBtn.setPrefWidth(
                                110);

                searchBtn.setCursor(
                                Cursor.HAND);

                searchBtn.setStyle(
                                "-fx-background-color: " +
                                                PURPLE_PRIMARY +
                                                ";" +
                                                "-fx-text-fill: white;" +
                                                "-fx-font-weight: 800;" +
                                                "-fx-font-size: 13px;" +
                                                "-fx-background-radius: 10;");

                searchBtn.setOnAction(
                                e -> performSearch());

                box.getChildren().addAll(
                                searchIcon,
                                searchField,
                                categoryFilterBox,
                                searchBtn);

                return box;
        }

        private HBox createCategoryTabs() {

                HBox box = new HBox(18);

                box.setAlignment(
                                Pos.CENTER);

                box.getChildren().addAll(
                                createCategoryCard(
                                                "All",
                                                "⊞",
                                                true),

                                createCategoryCard(
                                                "Vehicle",
                                                "🚗",
                                                false),

                                createCategoryCard(
                                                "Electronics",
                                                "💻",
                                                false),

                                createCategoryCard(
                                                "Real Estate",
                                                "🏢",
                                                false),

                                createCategoryCard(
                                                "Watches",
                                                "⌚",
                                                false));

                return box;
        }

        private VBox createCategoryCard(
                        String name,
                        String icon,
                        boolean active) {

                VBox card = new VBox(8);

                card.setAlignment(
                                Pos.CENTER);

                card.setPrefSize(
                                175,
                                88);

                card.setCursor(
                                Cursor.HAND);

                card.setUserData(
                                name);

                updateCategoryCardStyle(
                                card,
                                active);

                Label iconLbl = new Label(icon);

                iconLbl.setStyle(
                                "-fx-font-size: 22px;");

                Label nameLbl = new Label(name);

                nameLbl.setStyle(
                                "-fx-text-fill: #FFFFFF;" +
                                                "-fx-font-size: 13px;" +
                                                "-fx-font-weight: 800;");

                card.getChildren().addAll(
                                iconLbl,
                                nameLbl);

                card.setOnMouseClicked(
                                e -> {

                                        selectedCategory = name;

                                        syncCategoryTabs(
                                                        selectedCategory);

                                        categoryFilterBox.setValue(
                                                        name.equals("All")
                                                                        ? "All Categories"
                                                                        : name);

                                        performSearch();
                                });

                return card;
        }

        private void syncCategoryTabs(
                        String categoryName) {

                if (categoryTabsContainer == null) {
                        return;
                }

                for (Node node : categoryTabsContainer.getChildren()) {

                        if (node instanceof VBox) {

                                VBox card = (VBox) node;

                                boolean match = categoryName.equalsIgnoreCase(
                                                (String) card.getUserData());

                                updateCategoryCardStyle(
                                                card,
                                                match);
                        }
                }
        }

        private void updateCategoryCardStyle(
                        VBox card,
                        boolean active) {

                if (active) {

                        card.setStyle(
                                        "-fx-background-color: #340E45;" +
                                                        "-fx-border-color: " +
                                                        CARD_BORDER_ACTIVE +
                                                        ";" +
                                                        "-fx-border-radius: 14;" +
                                                        "-fx-background-radius: 14;" +
                                                        "-fx-border-width: 2;");

                } else {

                        card.setStyle(
                                        "-fx-background-color: #200829;" +
                                                        "-fx-border-color: " +
                                                        CARD_BORDER +
                                                        ";" +
                                                        "-fx-border-radius: 14;" +
                                                        "-fx-background-radius: 14;" +
                                                        "-fx-border-width: 1;");
                }
        }

        private HBox createSectionHeader(
                        String title,
                        String actionText,
                        Runnable onAction) {

                HBox header = new HBox();

                header.setAlignment(
                                Pos.CENTER_LEFT);

                header.setPadding(
                                new Insets(
                                                10,
                                                0,
                                                0,
                                                0));

                Label titleLbl = new Label(title);

                titleLbl.setStyle(
                                "-fx-text-fill: white;" +
                                                "-fx-font-size: 19px;" +
                                                "-fx-font-weight: 900;");

                Region spacer = new Region();

                HBox.setHgrow(
                                spacer,
                                Priority.ALWAYS);

                Label link = new Label(
                                actionText);

                link.setCursor(
                                Cursor.HAND);

                link.setStyle(
                                "-fx-text-fill: #C084FC;" +
                                                "-fx-font-size: 13px;" +
                                                "-fx-font-weight: bold;");

                link.setOnMouseClicked(
                                e -> onAction.run());

                header.getChildren().addAll(
                                titleLbl,
                                spacer,
                                link);

                return header;
        }

        private VBox createAuctionCard(
                        AuctionModel auction) {

                VBox card = new VBox();

                card.setPrefWidth(
                                290);

                card.setMaxWidth(
                                290);

                card.setCursor(
                                Cursor.HAND);

                card.setStyle(
                                "-fx-background-color: " +
                                                CARD_BG +
                                                ";" +

                                                "-fx-border-color: " +
                                                CARD_BORDER +
                                                ";" +

                                                "-fx-border-radius: 16;" +

                                                "-fx-background-radius: 16;");

                StackPane imagePane = createImage(
                                auction.getImageUrls(),
                                330, 205

                );

                boolean isLive = "Live".equalsIgnoreCase(
                                auction.getStatus());

                Label statusBadge = new Label(
                                isLive
                                                ? "● LIVE"
                                                : "● UPCOMING");

                statusBadge.setStyle(
                                "-fx-background-color: " +
                                                (isLive
                                                                ? "rgba(16, 185, 129, 0.9)"
                                                                : "rgba(124, 58, 237, 0.9)")
                                                +
                                                ";" +
                                                "-fx-text-fill: white;" +
                                                "-fx-font-size: 9px;" +
                                                "-fx-font-weight: 900;" +
                                                "-fx-background-radius: 6;" +
                                                "-fx-padding: 4 8 4 8;");

                StackPane.setAlignment(
                                statusBadge,
                                Pos.TOP_LEFT);

                StackPane.setMargin(
                                statusBadge,
                                new Insets(12));

                String auctionWatchlistId = "AUCTION:" + auction.getAuctionId();

                boolean auctionLiked = buyerModel != null &&
                                buyerController.isInWatchlist(
                                                buyerModel.getBuyerId(),
                                                auctionWatchlistId);

                Button favBtn = new Button(
                                auctionLiked
                                                ? "♥"
                                                : "♡");

                favBtn.setPrefSize(
                                30,
                                30);

                favBtn.setStyle(
                                "-fx-background-color: " +
                                                (auctionLiked
                                                                ? "#EF4444"
                                                                : "rgba(0,0,0,0.6)")
                                                +
                                                ";" +
                                                "-fx-text-fill: white;" +
                                                "-fx-font-size: 13px;" +
                                                "-fx-background-radius: 15;");

                favBtn.setOnAction(
                                e -> {

                                        if (buyerModel == null) {

                                                System.out.println(
                                                                "Unable to update wishlist: buyer not found.");

                                                e.consume();
                                                return;
                                        }

                                        String auctionId = auction.getAuctionId();

                                        if (auctionId == null ||
                                                        auctionId.isBlank()) {

                                                e.consume();
                                                return;
                                        }

                                        String watchlistId = "AUCTION:" + auctionId;

                                        boolean currentlyLiked = buyerController.isInWatchlist(
                                                        buyerModel.getBuyerId(),
                                                        watchlistId);

                                        boolean success;

                                        if (currentlyLiked) {

                                                success = buyerController.removeFromWatchlist(
                                                                buyerModel.getBuyerId(),
                                                                watchlistId);

                                        } else {

                                                success = buyerController.addToWatchlist(
                                                                buyerModel.getBuyerId(),
                                                                watchlistId);
                                        }

                                        if (success) {

                                                boolean likedNow = !currentlyLiked;

                                                favBtn.setText(
                                                                likedNow
                                                                                ? "♥"
                                                                                : "♡");

                                                favBtn.setStyle(
                                                                "-fx-background-color: " +
                                                                                (likedNow
                                                                                                ? "#EF4444"
                                                                                                : "rgba(0,0,0,0.6)")
                                                                                +
                                                                                ";" +
                                                                                "-fx-text-fill: white;" +
                                                                                "-fx-font-size: 12px;" +
                                                                                "-fx-background-radius: 14;");
                                        }

                                        e.consume();
                                });

                StackPane.setAlignment(
                                favBtn,
                                Pos.TOP_RIGHT);

                StackPane.setMargin(
                                favBtn,
                                new Insets(12));

                imagePane.getChildren().addAll(
                                statusBadge,
                                favBtn);

                VBox details = new VBox(6);

                details.setPadding(
                                new Insets(14));

                Label title = new Label(
                                safe(
                                                auction.getAssetName(),
                                                "Asset Item"));

                title.setStyle(
                                "-fx-text-fill: white;" +
                                                "-fx-font-size: 14px;" +
                                                "-fx-font-weight: bold;");

                Label category = new Label(
                                safe(
                                                auction.getCategory(),
                                                "General"));

                category.setStyle(
                                "-fx-text-fill: " +
                                                TEXT_MUTED +
                                                ";" +
                                                "-fx-font-size: 11px;");

                Label priceTitle = new Label(
                                isLive
                                                ? "Current Bid"
                                                : "Starting Price");

                priceTitle.setStyle(
                                "-fx-text-fill: " +
                                                TEXT_MUTED +
                                                ";" +
                                                "-fx-font-size: 10px;");

                HBox bottom = new HBox();

                bottom.setAlignment(
                                Pos.CENTER_LEFT);

                Label price = new Label(
                                formatPrice(
                                                safe(
                                                                auction.getCurrentBid(),
                                                                auction.getStartingPrice())));

                price.setStyle(
                                "-fx-text-fill: #D8B4FE;" +
                                                "-fx-font-size: 16px;" +
                                                "-fx-font-weight: 900;");

                Region spacer = new Region();

                HBox.setHgrow(
                                spacer,
                                Priority.ALWAYS);

                HBox timerBadge = new HBox(4);

                timerBadge.setAlignment(
                                Pos.CENTER);

                timerBadge.setPadding(
                                new Insets(
                                                3,
                                                8,
                                                3,
                                                8));

                timerBadge.setStyle(
                                "-fx-background-color: #2F0E3D;" +
                                                "-fx-border-color: #4F1F69;" +
                                                "-fx-border-radius: 6;" +
                                                "-fx-background-radius: 6;");

                Label timer = new Label(
                                "⏱ Calculating...");

                timer.setStyle(
                                "-fx-text-fill: #D8B4FE;" +
                                                "-fx-font-size: 10px;" +
                                                "-fx-font-weight: bold;");

                timerBadge.getChildren().add(
                                timer);

                attachLiveCountdown(
                                timer,
                                auction);

                bottom.getChildren().addAll(
                                price,
                                spacer,
                                timerBadge);

                details.getChildren().addAll(
                                title,
                                category,
                                priceTitle,
                                bottom);
                card.getChildren().addAll(
                                imagePane,
                                details);

                addCardHoverEffect(card);

                card.setOnMouseClicked(
                                e -> openAuction(
                                                String.valueOf(
                                                                auction.getAuctionId())));
                return card;
        }

        private void attachLiveCountdown(
                        Label label,
                        AuctionModel auction) {

                Timeline timeline = new Timeline(
                                new KeyFrame(
                                                javafx.util.Duration.seconds(1),
                                                e -> updateCountdown(
                                                                label,
                                                                auction)));

                timeline.setCycleCount(
                                Timeline.INDEFINITE);

                updateCountdown(
                                label,
                                auction);

                timeline.play();

                runningTimelines.add(
                                timeline);
        }

        private void updateCountdown(
                        Label label,
                        AuctionModel auction) {

                try {

                        LocalDateTime now = LocalDateTime.now();

                        LocalDateTime start = LocalDateTime.parse(
                                        auction.getStartTime());

                        LocalDateTime end = LocalDateTime.parse(
                                        auction.getEndTime());

                        if (now.isBefore(start)) {

                                Duration duration = Duration.between(
                                                now,
                                                start);

                                label.setText(
                                                "⏱ Starts " +
                                                                formatDuration(
                                                                                duration));

                                return;
                        }

                        if (now.isBefore(end)) {

                                Duration duration = Duration.between(
                                                now,
                                                end);

                                label.setText(
                                                "⏱ " +
                                                                formatDuration(
                                                                                duration));

                                return;
                        }

                        label.setText(
                                        "⏱ Ended");

                } catch (Exception e) {

                        label.setText(
                                        "⏱ --");
                }
        }

        private String formatDuration(
                        Duration duration) {

                long totalSeconds = Math.max(
                                0,
                                duration.getSeconds());

                long days = totalSeconds / 86400;

                long hours = (totalSeconds % 86400) / 3600;

                long minutes = (totalSeconds % 3600) / 60;

                long seconds = totalSeconds % 60;

                if (days > 0) {

                        return String.format(
                                        "%dd %02dh %02dm",
                                        days,
                                        hours,
                                        minutes);
                }

                return String.format(
                                "%02dh %02dm %02ds",
                                hours,
                                minutes,
                                seconds);
        }

        private VBox createListingCard(
                        ListingModel listing) {

                VBox card = new VBox();

                card.setPrefWidth(
                                290);

                card.setMaxWidth(
                                290);

                card.setCursor(
                                Cursor.HAND);

                card.setStyle(
                                "-fx-background-color: " +
                                                CARD_BG +
                                                ";" +

                                                "-fx-border-color: " +
                                                CARD_BORDER +
                                                ";" +

                                                "-fx-border-radius: 16;" +

                                                "-fx-background-radius: 16;");

                StackPane imagePane = createImage(
                                listing.getImageUrls(),
                                330,
                                205);

                Label statusBadge = new Label(
                                "● ACTIVE");

                statusBadge.setStyle(
                                "-fx-background-color: rgba(16, 185, 129, 0.9);" +
                                                "-fx-text-fill: white;" +
                                                "-fx-font-size: 9px;" +
                                                "-fx-font-weight: 900;" +
                                                "-fx-background-radius: 6;" +
                                                "-fx-padding: 4 8 4 8;");

                StackPane.setAlignment(
                                statusBadge,
                                Pos.TOP_LEFT);

                StackPane.setMargin(
                                statusBadge,
                                new Insets(12));

                String listingWatchlistId = "LISTING:" + listing.getListingId();

                boolean listingLiked = buyerModel != null &&
                                buyerController.isInWatchlist(
                                                buyerModel.getBuyerId(),
                                                listingWatchlistId);

                Button favBtn = new Button(
                                listingLiked
                                                ? "♥"
                                                : "♡");

                favBtn.setPrefSize(
                                30,
                                30);

                favBtn.setStyle(
                                "-fx-background-color: " +
                                                (listingLiked
                                                                ? "#EF4444"
                                                                : "rgba(0,0,0,0.6)")
                                                +
                                                ";" +
                                                "-fx-text-fill: white;" +
                                                "-fx-font-size: 13px;" +
                                                "-fx-background-radius: 15;");

                favBtn.setOnAction(
                                e -> {

                                        if (buyerModel == null) {

                                                System.out.println(
                                                                "Unable to update wishlist: buyer not found.");

                                                e.consume();
                                                return;
                                        }

                                        String listingId = listing.getListingId();

                                        if (listingId == null ||
                                                        listingId.isBlank()) {

                                                e.consume();
                                                return;
                                        }

                                        String watchlistId = "LISTING:" + listingId;

                                        boolean currentlyLiked = buyerController.isInWatchlist(
                                                        buyerModel.getBuyerId(),
                                                        watchlistId);

                                        boolean success;

                                        if (currentlyLiked) {

                                                success = buyerController.removeFromWatchlist(
                                                                buyerModel.getBuyerId(),
                                                                watchlistId);

                                        } else {

                                                success = buyerController.addToWatchlist(
                                                                buyerModel.getBuyerId(),
                                                                watchlistId);
                                        }

                                        if (success) {

                                                boolean likedNow = !currentlyLiked;

                                                favBtn.setText(
                                                                likedNow
                                                                                ? "♥"
                                                                                : "♡");

                                                favBtn.setStyle(
                                                                "-fx-background-color: " +
                                                                                (likedNow
                                                                                                ? "#EF4444"
                                                                                                : "rgba(0,0,0,0.6)")
                                                                                +
                                                                                ";" +
                                                                                "-fx-text-fill: white;" +
                                                                                "-fx-font-size: 12px;" +
                                                                                "-fx-background-radius: 14;");
                                        }

                                        e.consume();
                                });

                StackPane.setAlignment(
                                favBtn,
                                Pos.TOP_RIGHT);

                StackPane.setMargin(
                                favBtn,
                                new Insets(12));

                imagePane.getChildren().addAll(
                                statusBadge,
                                favBtn);

                VBox details = new VBox(6);

                details.setPadding(
                                new Insets(14));

                Label title = new Label(
                                safe(
                                                listing.getAssetName(),
                                                "Asset Item"));

                title.setStyle(
                                "-fx-text-fill: white;" +
                                                "-fx-font-size: 14px;" +
                                                "-fx-font-weight: bold;");

                Label category = new Label(
                                safe(
                                                listing.getCategory(),
                                                "General"));

                category.setStyle(
                                "-fx-text-fill: " +
                                                TEXT_MUTED +
                                                ";" +
                                                "-fx-font-size: 11px;");

                Label location = new Label(
                                locationText(
                                                listing.getCity(),
                                                listing.getState()));

                location.setStyle(
                                "-fx-text-fill: " +
                                                TEXT_MUTED +
                                                ";" +
                                                "-fx-font-size: 10px;");

                Label priceTitle = new Label(
                                "Price");

                priceTitle.setStyle(
                                "-fx-text-fill: " +
                                                TEXT_MUTED +
                                                ";" +
                                                "-fx-font-size: 10px;");

                HBox bottom = new HBox();

                bottom.setAlignment(
                                Pos.CENTER_LEFT);

                Label price = new Label(
                                formatPrice(
                                                safe(
                                                                listing.getStartingPrice(),
                                                                "0")));

                price.setStyle(
                                "-fx-text-fill: #D8B4FE;" +
                                                "-fx-font-size: 16px;" +
                                                "-fx-font-weight: 900;");

                Region spacer = new Region();

                HBox.setHgrow(
                                spacer,
                                Priority.ALWAYS);

                Label view = new Label(
                                "View Details →");

                view.setStyle(
                                "-fx-text-fill: #C084FC;" +
                                                "-fx-font-size: 10px;" +
                                                "-fx-font-weight: bold;");

                bottom.getChildren().addAll(
                                price,
                                spacer,
                                view);

                details.getChildren().addAll(
                                title,
                                category,
                                location,
                                priceTitle,
                                bottom);

                card.getChildren().addAll(
                                imagePane,
                                details);

                card.setOnMouseClicked(
                                e -> openListing(
                                                listing.getListingId()));

                return card;
        }

        private StackPane createImage(
                        List<String> urls,
                        double width,
                        double height) {

                StackPane container = new StackPane();

                container.setPrefSize(
                                width,
                                height);

                container.setStyle(
                                "-fx-background-color: #120317;" +
                                                "-fx-background-radius: 16 16 0 0;");

                if (urls != null &&
                                !urls.isEmpty() &&
                                urls.get(0) != null &&
                                !urls.get(0).trim().isEmpty()) {

                        try {

                                Image image = new Image(
                                                urls.get(0),
                                                width,
                                                height,
                                                true,
                                                true,
                                                true);

                                ImageView imageView = new ImageView(
                                                image);

                                imageView.setFitWidth(
                                                width);

                                imageView.setFitHeight(
                                                height);

                                imageView.setPreserveRatio(
                                                true);

                                Rectangle clip = new Rectangle(
                                                width,
                                                height);

                                clip.setArcWidth(
                                                28);

                                clip.setArcHeight(
                                                28);

                                imageView.setClip(
                                                clip);

                                container.getChildren().add(
                                                imageView);

                                return container;

                        } catch (Exception ignored) {
                        }
                }

                Label placeholder = new Label(
                                "▣");

                placeholder.setStyle(
                                "-fx-text-fill: #441A59;" +
                                                "-fx-font-size: 38px;");

                container.getChildren().add(
                                placeholder);

                return container;
        }

        private HBox createBottomFeatures() {

                HBox box = new HBox(18);

                box.setPadding(
                                new Insets(
                                                26,
                                                0,
                                                0,
                                                0));

                box.getChildren().addAll(
                                featurePill(
                                                "📦",
                                                "Verified Assets",
                                                "All items thoroughly inspected & certified before auction."),

                                featurePill(
                                                "🔨",
                                                "Real-Time Bidding",
                                                "Sub-second live stream bidding synchronization."),

                                featurePill(
                                                "🛡",
                                                "Secure Escrow",
                                                "Automated payments protected with encrypted escrow."),

                                featurePill(
                                                "🏷",
                                                "Zero Hidden Fees",
                                                "Transparent pricing and verified fair market value."));

                return box;
        }

        private HBox featurePill(
                        String icon,
                        String title,
                        String subtitle) {

                HBox pill = new HBox(12);

                pill.setAlignment(
                                Pos.CENTER_LEFT);

                pill.setPadding(
                                new Insets(16));

                pill.setStyle(
                                "-fx-background-color: #21092B;" +
                                                "-fx-border-color: " +
                                                CARD_BORDER +
                                                ";" +
                                                "-fx-border-radius: 14;" +
                                                "-fx-background-radius: 14;");

                HBox.setHgrow(
                                pill,
                                Priority.ALWAYS);

                StackPane iconBox = new StackPane();

                iconBox.setPrefSize(
                                44,
                                44);

                iconBox.setStyle(
                                "-fx-background-color: #2F0E3D;" +
                                                "-fx-background-radius: 10;" +
                                                "-fx-border-color: #4F1F69;" +
                                                "-fx-border-radius: 10;");

                Label iconLbl = new Label(
                                icon);

                iconLbl.setStyle(
                                "-fx-font-size: 19px;");

                iconBox.getChildren().add(
                                iconLbl);

                VBox text = new VBox(3);

                Label t = new Label(
                                title);

                t.setStyle(
                                "-fx-text-fill: white;" +
                                                "-fx-font-weight: 800;" +
                                                "-fx-font-size: 13px;");

                Label s = new Label(
                                subtitle);

                s.setWrapText(
                                true);

                s.setStyle(
                                "-fx-text-fill: " +
                                                TEXT_MUTED +
                                                ";" +
                                                "-fx-font-size: 11px;");

                text.getChildren().addAll(
                                t,
                                s);

                pill.getChildren().addAll(
                                iconBox,
                                text);

                return pill;
        }

        private String formatPrice(
                        String val) {

                try {

                        double amt = Double.parseDouble(
                                        val);

                        return NumberFormat
                                        .getCurrencyInstance(
                                                        new Locale(
                                                                        "en",
                                                                        "IN"))
                                        .format(amt)
                                        .replace(
                                                        "₹",
                                                        "₹ ");

                } catch (Exception e) {

                        return "₹ " + val;
                }
        }

        private String safe(
                        String value,
                        String fallback) {

                return value == null ||
                                value.trim().isEmpty()
                                                ? fallback
                                                : value;
        }

        private String locationText(
                        String city,
                        String state) {

                if (city == null ||
                                city.isBlank()) {

                        return safe(
                                        state,
                                        "Location unavailable");
                }

                if (state == null ||
                                state.isBlank()) {

                        return city;
                }

                return city +
                                ", " +
                                state;
        }

        private void loadData() {

                allAuctions = auctionController.getAllAuctions();

                if (allAuctions == null) {

                        allAuctions = new ArrayList<AuctionModel>();
                }

                for (AuctionModel auction : allAuctions) {

                        if (auction != null &&
                                        auction.getAuctionId() != null) {

                                auctionController.synchronizeStatus(
                                                auction.getAuctionId());
                        }
                }

                allAuctions = auctionController.getAllAuctions();

                if (allAuctions == null) {

                        allAuctions = new ArrayList<AuctionModel>();
                }

                allAuctions = allAuctions.stream()
                                .filter(
                                                a -> a != null &&
                                                                "Approved"
                                                                                .equalsIgnoreCase(
                                                                                                a.getVerificationStatus())
                                                                &&
                                                                ("Scheduled"
                                                                                .equalsIgnoreCase(
                                                                                                a.getStatus())
                                                                                ||
                                                                                "Live"
                                                                                                .equalsIgnoreCase(
                                                                                                                a.getStatus())))
                                .collect(
                                                Collectors.toList());

                allListings = listingsController.getByStatus(
                                "Active");

                if (allListings == null) {

                        allListings = new ArrayList<ListingModel>();
                }

                allListings = allListings.stream()
                                .filter(
                                                listing -> listing != null &&
                                                                "Active"
                                                                                .equalsIgnoreCase(
                                                                                                listing.getStatus())
                                                                &&
                                                                "Approved"
                                                                                .equalsIgnoreCase(
                                                                                                listing.getVerificationStatus()))
                                .collect(
                                                Collectors.toList());

                displayAuctions(
                                allAuctions);

                displayListings(
                                allListings);
        }

        private void performSearch() {

                String search = searchField
                                .getText()
                                .trim()
                                .toLowerCase(
                                                Locale.ROOT);

                String categoryFilter = categoryFilterBox.getValue();

                List<AuctionModel> filteredAuctions = allAuctions.stream()
                                .filter(
                                                a -> {

                                                        boolean matchesSearch = search.isEmpty()
                                                                        ||
                                                                        (a.getAssetName() != null &&
                                                                                        a.getAssetName()
                                                                                                        .toLowerCase()
                                                                                                        .contains(search))
                                                                        ||
                                                                        (a.getCity() != null &&
                                                                                        a.getCity()
                                                                                                        .toLowerCase()
                                                                                                        .contains(search))
                                                                        ||
                                                                        (a.getState() != null &&
                                                                                        a.getState()
                                                                                                        .toLowerCase()
                                                                                                        .contains(search));

                                                        boolean matchesTab = selectedCategory.equals(
                                                                        "All")
                                                                        ||
                                                                        (a.getCategory() != null &&
                                                                                        a.getCategory()
                                                                                                        .equalsIgnoreCase(
                                                                                                                        selectedCategory));

                                                        boolean matchesCombo = categoryFilter == null
                                                                        ||
                                                                        categoryFilter.equals(
                                                                                        "All Categories")
                                                                        ||
                                                                        (a.getCategory() != null &&
                                                                                        a.getCategory()
                                                                                                        .equalsIgnoreCase(
                                                                                                                        categoryFilter));

                                                        return matchesSearch &&
                                                                        matchesTab &&
                                                                        matchesCombo;
                                                })
                                .collect(
                                                Collectors.toList());

                List<ListingModel> filteredListings = allListings.stream()
                                .filter(
                                                listing -> {

                                                        boolean matchesSearch = search.isEmpty()
                                                                        ||
                                                                        (listing.getAssetName() != null &&
                                                                                        listing.getAssetName()
                                                                                                        .toLowerCase()
                                                                                                        .contains(search))
                                                                        ||
                                                                        (listing.getCity() != null &&
                                                                                        listing.getCity()
                                                                                                        .toLowerCase()
                                                                                                        .contains(search))
                                                                        ||
                                                                        (listing.getState() != null &&
                                                                                        listing.getState()
                                                                                                        .toLowerCase()
                                                                                                        .contains(search));

                                                        boolean matchesTab = selectedCategory.equals(
                                                                        "All")
                                                                        ||
                                                                        (listing.getCategory() != null &&
                                                                                        listing.getCategory()
                                                                                                        .equalsIgnoreCase(
                                                                                                                        selectedCategory));

                                                        boolean matchesCombo = categoryFilter == null
                                                                        ||
                                                                        categoryFilter.equals(
                                                                                        "All Categories")
                                                                        ||
                                                                        (listing.getCategory() != null &&
                                                                                        listing.getCategory()
                                                                                                        .equalsIgnoreCase(
                                                                                                                        categoryFilter));

                                                        return matchesSearch &&
                                                                        matchesTab &&
                                                                        matchesCombo;
                                                })
                                .collect(
                                                Collectors.toList());

                displayAuctions(
                                filteredAuctions);

                displayListings(
                                filteredListings);
        }

        private void displayAuctions(
                        List<AuctionModel> auctions) {

                for (Timeline timeline : runningTimelines) {

                        timeline.stop();
                }

                runningTimelines.clear();

                auctionContainer
                                .getChildren()
                                .clear();

                if (auctions == null ||
                                auctions.isEmpty()) {

                        Label empty = new Label(
                                        "No auctions found matching your criteria.");

                        empty.setStyle(
                                        "-fx-text-fill: #BBA4C7;" +
                                                        "-fx-font-size: 13px;" +
                                                        "-fx-padding: 20 0;");

                        auctionContainer
                                        .getChildren()
                                        .add(
                                                        empty);

                        return;
                }

                for (AuctionModel auction : auctions) {

                        auctionContainer
                                        .getChildren()
                                        .add(
                                                        createAuctionCard(
                                                                        auction));
                }
        }

        private void displayListings(
                        List<ListingModel> listings) {

                listingContainer
                                .getChildren()
                                .clear();

                if (listings == null ||
                                listings.isEmpty()) {

                        Label empty = new Label(
                                        "No active listings found matching your criteria.");

                        empty.setStyle(
                                        "-fx-text-fill: #BBA4C7;" +
                                                        "-fx-font-size: 13px;" +
                                                        "-fx-padding: 20 0;");

                        listingContainer
                                        .getChildren()
                                        .add(
                                                        empty);

                        return;
                }

                for (ListingModel listing : listings) {

                        listingContainer
                                        .getChildren()
                                        .add(
                                                        createListingCard(
                                                                        listing));
                }
        }

        private void openAuction(
                        String auctionId) {

                if (auctionId == null ||
                                auctionId.isBlank()) {

                        return;
                }

                if (user == null) {

                        System.out.println(
                                        "Unable to open auction: user is null.");

                        return;
                }

                AuctionDetails auctionDetails = new AuctionDetails(
                                auctionId,
                                buyerModel != null
                                                ? buyerModel.getBuyerId()
                                                : null,
                                user);

                Scene scene = auctionDetails.getScene();

                if (scene != null) {

                        SplashScreen.splashStage
                                        .setScene(
                                                        scene);
                }
        }

        private void openListing(
                        String listingId) {

                if (listingId == null ||
                                listingId.isBlank()) {

                        return;
                }

                if (user == null) {

                        System.out.println(
                                        "Unable to open listing: user is null.");

                        return;
                }

                ListingDetails listingDetails = new ListingDetails(
                                listingId,
                                buyerModel != null
                                                ? buyerModel.getBuyerId()
                                                : null,
                                user);

                Scene scene = listingDetails.getScene();

                if (scene != null) {

                        SplashScreen.splashStage
                                        .setScene(
                                                        scene);
                }
        }

        private void addCardHoverEffect(VBox card) {

                final String normalStyle = "-fx-background-color: " + CARD_BG + ";" +
                                "-fx-border-color: " + CARD_BORDER + ";" +
                                "-fx-border-radius: 16;" +
                                "-fx-background-radius: 16;";

                final String hoverStyle = "-fx-background-color: #2B0D38;" +
                                "-fx-border-color: #A855F7;" +
                                "-fx-border-width: 1.5;" +
                                "-fx-border-radius: 16;" +
                                "-fx-background-radius: 16;" +
                                "-fx-effect: dropshadow(gaussian, rgba(168,85,247,0.35), 18, 0.25, 0, 5);" +
                                "-fx-cursor: hand;";

                ScaleTransition scaleUp = new ScaleTransition(
                                javafx.util.Duration.millis(150),
                                card);

                scaleUp.setToX(1.025);
                scaleUp.setToY(1.025);

                ScaleTransition scaleDown = new ScaleTransition(
                                javafx.util.Duration.millis(150),
                                card);

                scaleDown.setToX(1.0);
                scaleDown.setToY(1.0);

                card.setOnMouseEntered(e -> {

                        card.setStyle(hoverStyle);

                        scaleDown.stop();
                        scaleUp.playFromStart();
                });

                card.setOnMouseExited(e -> {

                        card.setStyle(normalStyle);

                        scaleUp.stop();
                        scaleDown.playFromStart();
                });
        }

        private void openWatchlist() {

                if (buyerModel == null) {
                        return;
                }

                BuyerWatchlist buyerWatchlist = new BuyerWatchlist(
                                buyerModel.getBuyerId());

                BorderPane borderPane = new BorderPane();

                buyerWatchlist.callback = new Runnable() {

                        @Override
                        public void run() {

                                SplashScreen.splashStage
                                                .setScene(
                                                                getScene());
                        }
                };

                borderPane.setCenter(
                                buyerWatchlist.getContent());

                SplashScreen.splashStage
                                .setScene(
                                                new Scene(
                                                                borderPane));
        }
}
