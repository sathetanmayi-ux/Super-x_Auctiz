package com.core2web.view.Buyer;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.Cursor;
import javafx.scene.layout.HBox;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.SVGPath;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.util.Duration;

public class BuyerDashboard extends Application {

    // ============================================================
    // AUCTIZ COLORS
    // ============================================================

    private static final String BG = "#05070D";
    private static final String SIDEBAR = "#080B12";

    private static final String CARD = "#0C101A";
    private static final String CARD_HOVER = "#121827";

    private static final String PURPLE = "#7C3AED";
    private static final String LIGHT_PURPLE = "#A855F7";

    private static final String WHITE = "#FFFFFF";
    private static final String TEXT = "#E7E7EF";
    private static final String MUTED = "#858A9A";

    private static final String BORDER = "#29223D";

    private static final String RED = "#FF3D61";


    // ============================================================
    // CURRENT SELECTED CATEGORY
    // ============================================================

    private String selectedCategory = "All";

    private Stage primaryStage;

    // Shows every live auction after clicking "View All"
    private boolean showAllLiveAuctions = false;

    private Label liveViewAllLabel;
    private Label endingViewAllLabel;

    private boolean showAllEndingSoon = false;

    private FlowPane endingSoonCards;


    // ============================================================
    // CARD CONTAINER
    // ============================================================

    private FlowPane auctionCards;


    // ============================================================
    // ASSET DATA
    //
    // name | details | price | time | image text | category | section
    // ============================================================

    private final ObservableList<String[]> assets = FXCollections.observableArrayList(

            // ---------------- VEHICLES ----------------

            new String[] {
                    "BMW X1 2021",
                    "SUV • 2021",
                    "₹12,45,000",
                    "00:04:57",
                    "BMW X1",
                    "Vehicles",
                    "Live",
                    "Pune, MH",
                    "Speed Auto Pvt. Ltd."
            },

            new String[] {
                    "Yamaha R15 V4",
                    "Sports Bike",
                    "₹1,35,000",
                    "00:32:12",
                    "YAMAHA",
                    "Vehicles",
                    "Live",
                    "Pune, MH",
                    "Yamaha Motors"
            },

            new String[] {
                    "Harley Davidson",
                    "Bike",
                    "₹2,80,000",
                    "00:02:35",
                    "HARLEY",
                    "Vehicles",
                    "Live",
                    "Mumbai, MH",
                    "Harley Auto Hub"
            },

            new String[] {
                    "Royal Enfield",
                    "Classic 350",
                    "₹1,75,000",
                    "00:08:21",
                    "ROYAL ENFIELD",
                    "Vehicles",
                    "Live",
                    "Pune, MH",
                    "Royal Motors"
            },


            // ---------------- ELECTRONICS ----------------

            new String[] {
                    "iPhone 16 Pro",
                    "128 GB • New",
                    "₹75,000",
                    "00:12:41",
                    "iPhone 16",
                    "Electronics",
                    "Live",
                    "Pune, MH",
                    "Tech World"
            },

            new String[] {
                    "Canon EOS 2000",
                    "Camera",
                    "₹45,000",
                    "00:05:17",
                    "CANON",
                    "Electronics",
                    "Live",
                    "Mumbai, MH",
                    "Canon Store"
            },


            // ---------------- WATCHES ----------------

            new String[] {
                    "Rolex Submariner",
                    "Luxury Watch",
                    "₹3,25,000",
                    "00:18:20",
                    "ROLEX",
                    "Watches",
                    "Live",
                    "Pune, MH",
                    "Luxury Time"
            },

            new String[] {
                    "Omega Seamaster",
                    "Luxury Watch",
                    "₹2,85,000",
                    "00:21:15",
                    "OMEGA",
                    "Watches",
                    "EndingSoon",
                    "Pune, MH",
                    "Elite Watches"
            },


            // ---------------- PROPERTY ----------------

            new String[] {
                    "2 BHK Apartment",
                    "Pune • 1200 sq.ft",
                    "₹85,00,000",
                    "01:25:20",
                    "PROPERTY",
                    "Property",
                    "EndingSoon",
                    "Pune, MH",
                    "Pune Properties"
            },

            new String[] {
                    "Commercial Office",
                    "Pune • 1800 sq.ft",
                    "₹1,25,00,000",
                    "02:10:45",
                    "OFFICE",
                    "Property",
                    "EndingSoon",
                    "Pune, MH",
                    "Prime Realty"
            },


            // ---------------- JEWELRY ----------------

            new String[] {
                    "Diamond Necklace",
                    "18K Gold • Diamond",
                    "₹2,40,000",
                    "00:45:12",
                    "DIAMOND",
                    "Jewelry",
                    "EndingSoon",
                    "Mumbai, MH",
                    "Diamond House"
            },

            new String[] {
                    "Gold Bracelet",
                    "22K Gold",
                    "₹1,20,000",
                    "01:15:30",
                    "GOLD",
                    "Jewelry",
                    "EndingSoon",
                    "Pune, MH",
                    "Gold Palace"
            },


            // ---------------- MACHINERY ----------------

            new String[] {
                    "Industrial Lathe",
                    "Heavy Machinery",
                    "₹6,50,000",
                    "02:20:15",
                    "LATHE",
                    "Machinery",
                    "EndingSoon",
                    "Pune, MH",
                    "Industrial Hub"
            },

            new String[] {
                    "CNC Machine",
                    "Industrial Equipment",
                    "₹12,00,000",
                    "03:15:40",
                    "CNC",
                    "Machinery",
                    "EndingSoon",
                    "Mumbai, MH",
                    "Machine World"
            }
    );

// ============================================================
    // START
    // ============================================================

    @Override
    public void start(Stage stage) {

        primaryStage = stage;

        BorderPane root = new BorderPane();

        applyGlobalFont(root);

        root.setStyle(
                "-fx-background-color: " + BG + ";"
        );


        // ========================================================
        // SIDEBAR
        // ========================================================

        root.setLeft(
                createSidebar()
        );


        // ========================================================
        // MAIN AREA
        // ========================================================

        BorderPane mainArea =
                new BorderPane();

        mainArea.setStyle(
                "-fx-background-color: " + BG + ";"
        );


        // ========================================================
        // TOP BAR
        // ========================================================

        mainArea.setTop(
                createTopBar()
        );


        // ========================================================
        // DASHBOARD
        // ========================================================

        mainArea.setCenter(
                createDashboard()
        );


        root.setCenter(
                mainArea
        );


        // ========================================================
        // SCENE
        // ========================================================

        Scene scene =
                new Scene(
                        root,
                        1450,
                        850
                );


        stage.setTitle(
                "Auctiz - Buyer Dashboard"
        );


        stage.setScene(
                scene
        );


        stage.setMinWidth(1100);

        stage.setMinHeight(700);


        stage.setMaximized(true);

        stage.show();


        // ========================================================
        // PAGE FADE
        // ========================================================

        FadeTransition fade =
                new FadeTransition(
                        Duration.millis(700),
                        root
                );


        fade.setFromValue(0);

        fade.setToValue(1);

        fade.play();
    }


    // ============================================================
    // GLOBAL DASHBOARD FONT
    // ============================================================

    private void applyGlobalFont(Parent root) {

        root.setStyle(
                root.getStyle()
                        + "-fx-font-family: 'Montserrat';"
        );
    }


    // ============================================================
    // SIDEBAR
    // ============================================================

    private VBox createSidebar() {

        VBox sidebar = new VBox();

        sidebar.setPrefWidth(238);
        sidebar.setMinWidth(238);
        sidebar.setMaxWidth(238);

        sidebar.setPadding(
                new Insets(24, 14, 20, 14)
        );

        sidebar.setSpacing(8);

        sidebar.setStyle(
                "-fx-background-color: #070A12;" +
                "-fx-border-color: #171B28;" +
                "-fx-border-width: 0 1 0 0;" +
                "-fx-font-family: 'Montserrat';"
        );


        // ========================================================
        // LOGO
        // ========================================================

        sidebar.getChildren().add(
                createLogo()
        );


        // ========================================================
        // NAVIGATION
        // ========================================================

        VBox menu = new VBox(7);

        menu.setPadding(
                new Insets(28, 0, 0, 0)
        );


        Button home =
                createMenuButton(
                        "⌂",
                        "Home",
                        true
                );

        Button explore =
                createMenuButton(
                        "⌕",
                        "Explore",
                        false
                );

        Button activity =
                createMenuButton(
                        "◇",
                        "My Activity",
                        false
                );

        Button wallet =
                createMenuButton(
                        "▣",
                        "Wallet",
                        false
                );

        Button profile =
                createMenuButton(
                        "●",
                        "Profile",
                        false
                );


        menu.getChildren().addAll(
                home,
                explore,
                activity,
                wallet,
                profile
        );


        Region spacer = new Region();

        VBox.setVgrow(
                spacer,
                Priority.ALWAYS
        );


        Button logout =
                createMenuButton(
                        "↪",
                        "Logout",
                        false
                );


        sidebar.getChildren().addAll(
                menu,
                spacer,
                logout
        );


        return sidebar;
    }





    // ============================================================
    // LOGO
    // ============================================================

    private HBox createLogo() {

        HBox logoBox =
                new HBox(8);


        logoBox.setAlignment(
                Pos.CENTER_LEFT
        );


        try {

            Image logoImage =
                    new Image(
                            getClass()
                                    .getResourceAsStream(
                                            "/asset/logo/mainLogo.jpeg"
                                    )
                    );


            ImageView logo =
                    new ImageView(
                            logoImage
                    );


            /*
             * Use the upper portion of your
             * uploaded Auctiz logo.
             */

            logo.setViewport(
                    new Rectangle2D(
                            450,
                            70,
                            670,
                            600
                    )
            );


            logo.setFitWidth(
                    38
            );


            logo.setFitHeight(
                    38
            );


            logo.setPreserveRatio(
                    true
            );


            Label logoText =
                    new Label(
                            "AUCTIZ"
                    );


            logoText.setStyle(
                    "-fx-text-fill: white;" +
                    "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 21px;" +
                    "-fx-font-weight: bold;"
            );


            logoBox.getChildren().addAll(
                    logo,
                    logoText
            );


        } catch (Exception e) {

            Label logoIcon =
                    new Label("▲");


            logoIcon.setStyle(
                    "-fx-text-fill: " +
                    LIGHT_PURPLE + ";" +
                    "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 28px;" +
                    "-fx-font-weight: bold;"
            );


            Label logoText =
                    new Label(
                            "AUCTIZ"
                    );


            logoText.setStyle(
                    "-fx-text-fill: white;" +
                    "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 21px;" +
                    "-fx-font-weight: bold;"
            );


            logoBox.getChildren().addAll(
                    logoIcon,
                    logoText
            );
        }


        return logoBox;
    }


    // ============================================================
    // MENU BUTTON
    // ============================================================

    private Button createMenuButton(
            String icon,
            String text,
            boolean active
    ) {

        Button button = new Button();

        button.setPrefWidth(210);
        button.setMinWidth(210);
        button.setMaxWidth(210);

        button.setPrefHeight(48);
        button.setMinHeight(48);
        button.setMaxHeight(48);

        button.setAlignment(
                Pos.CENTER_LEFT
        );

        Label iconLabel = new Label(icon);

        iconLabel.setMinWidth(22);

        iconLabel.setAlignment(
                Pos.CENTER
        );

        iconLabel.setStyle(
                "-fx-text-fill: " +
                (active ? "#FFFFFF" : "#8E96AA") +
                ";" +
                "-fx-font-family: 'Montserrat';" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 17px;"
        );


        Label textLabel = new Label(text);

        textLabel.setStyle(
                "-fx-text-fill: " +
                (active ? "#FFFFFF" : "#AAB0C0") +
                ";" +
                "-fx-font-family: 'Montserrat';" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;"
        );


        HBox content = new HBox(
                14,
                iconLabel,
                textLabel
        );

        content.setAlignment(
                Pos.CENTER_LEFT
        );


        button.setGraphic(
                content
        );


        button.setStyle(
                getSidebarButtonStyle(active)
        );


        // ========================================================
        // HOVER
        // ========================================================

        if (!active) {

            button.setOnMouseEntered(e -> {

                button.setStyle(
                        "-fx-background-color: #111522;" +
                        "-fx-background-radius: 8;" +
                        "-fx-border-color: #262C3D;" +
                        "-fx-border-width: 1;" +
                        "-fx-border-radius: 8;" +
                        "-fx-cursor: hand;" +
                        "-fx-font-family: 'Montserrat';"
                );

                textLabel.setStyle(
                        "-fx-text-fill: #FFFFFF;" +
                        "-fx-font-family: 'Montserrat';" +
                        "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;"
                );

                iconLabel.setStyle(
                        "-fx-text-fill: #B985FF;" +
                        "-fx-font-family: 'Montserrat';" +
                        "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 17px;"
                );
            });


            button.setOnMouseExited(e -> {

                button.setStyle(
                        getSidebarButtonStyle(false)
                );

                textLabel.setStyle(
                        "-fx-text-fill: #AAB0C0;" +
                        "-fx-font-family: 'Montserrat';" +
                        "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;"
                );

                iconLabel.setStyle(
                        "-fx-text-fill: #8E96AA;" +
                        "-fx-font-family: 'Montserrat';" +
                        "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 17px;"
                );
            });
        }


        return button;
    }


    private String getSidebarButtonStyle(
            boolean active
    ) {

        if (active) {

            return
                    "-fx-background-color: linear-gradient(" +
                    "to right, #8338F5, #7630E6" +
                    ");" +
                    "-fx-background-radius: 9;" +
                    "-fx-border-color: #9D5CFF;" +
                    "-fx-border-width: 1;" +
                    "-fx-border-radius: 9;" +
                    "-fx-cursor: hand;" +
                    "-fx-font-family: 'Montserrat';";
        }


        return
                "-fx-background-color: transparent;" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: transparent;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 8;" +
                "-fx-cursor: hand;" +
                "-fx-font-family: 'Montserrat';";
    }





    // ============================================================
    // TOP BAR
    // ============================================================

    private HBox createTopBar() {

        HBox topBar =
                new HBox(18);


        topBar.setPadding(
                new Insets(
                        17,
                        25,
                        17,
                        25
                )
        );


        topBar.setAlignment(
                Pos.CENTER
        );


        topBar.setStyle(
                "-fx-background-color: " +
                BG + ";" +
                "-fx-border-color: " +
                BORDER + ";" +
                "-fx-border-width: 0 0 1 0;"
        );


        // ========================================================
        // SEARCH
        // ========================================================

        TextField search =
                new TextField();


        search.setPromptText(
                "Search assets, auctions..."
        );


        search.setPrefWidth(
                445
        );


        search.setPrefHeight(
                40
        );


        search.setStyle(
                "-fx-background-color: " +
                CARD + ";" +
                "-fx-text-fill: white;" +
                "-fx-prompt-text-fill: " +
                MUTED + ";" +
                "-fx-border-color: " +
                BORDER + ";" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 0 15;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 12px;"
        );


        // ========================================================
        // SEARCH FUNCTION
        // ========================================================

        search.textProperty()
                .addListener(
                        (observable, oldValue, newValue) -> {

                            searchAssets(
                                    newValue
                            );

                        }
                );


        // ========================================================
        // SPACER
        // ========================================================

        Region spacer =
                new Region();


        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );


        // ========================================================
        // CHANGEABLE LOCATION
        // ========================================================

        Label locationIcon = new Label("⌖");
        locationIcon.setStyle(
                "-fx-text-fill: #C084FC;" +
                "-fx-font-family: 'Montserrat';" +
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;"
        );

        Label location = new Label("Pune, MH");
        location.setStyle(
                "-fx-text-fill: " +
                TEXT + ";" +
                "-fx-font-family: 'Montserrat';" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;"
        );

        HBox locationBox = new HBox(6);
        locationBox.setAlignment(Pos.CENTER);
        locationBox.setPadding(new Insets(7, 10, 7, 10));
        locationBox.setCursor(Cursor.HAND);
        locationBox.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-background-radius: 6;" +
                "-fx-border-color: transparent;" +
                "-fx-border-radius: 6;"
        );
        locationBox.getChildren().addAll(locationIcon, location);

        // --------------------------------------------------------
        // LOCATION SELECTOR
        // --------------------------------------------------------

        Popup locationPopup = new Popup();

        VBox locationPanel = new VBox(4);
        locationPanel.setPrefWidth(190);
        locationPanel.setPadding(new Insets(10));
        locationPanel.setStyle(
                "-fx-background-color: #0B0F18;" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: #29223D;" +
                "-fx-border-radius: 10;" +
                "-fx-border-width: 1;"
        );

        Label locationTitle = new Label("Select Location");
        locationTitle.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-family: 'Montserrat';" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 2 4 7 4;"
        );
        locationPanel.getChildren().add(locationTitle);

        String[] locations = {
                "Pune, MH",
                "Mumbai, MH",
                "Nagpur, MH",
                "Nashik, MH",
                "Delhi, DL",
                "Bengaluru, KA"
        };

        for (String city : locations) {
            Label option = new Label(city);
            option.setMaxWidth(Double.MAX_VALUE);
            option.setPadding(new Insets(8, 9, 8, 9));
            option.setStyle(
                    "-fx-text-fill: #AAB0C0;" +
                    "-fx-font-family: 'Montserrat';" +
                    "-fx-font-size: 11px;" +
                    "-fx-background-radius: 6;" +
                    "-fx-cursor: hand;"
            );

            option.setOnMouseEntered(e ->
                    option.setStyle(
                            "-fx-text-fill: white;" +
                            "-fx-font-family: 'Montserrat';" +
                            "-fx-font-size: 11px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-background-color: #211638;" +
                            "-fx-background-radius: 6;" +
                            "-fx-cursor: hand;"
                    )
            );

            option.setOnMouseExited(e ->
                    option.setStyle(
                            "-fx-text-fill: #AAB0C0;" +
                            "-fx-font-family: 'Montserrat';" +
                            "-fx-font-size: 11px;" +
                            "-fx-background-radius: 6;" +
                            "-fx-cursor: hand;"
                    )
            );

            option.setOnMouseClicked(e -> {
                location.setText(city);
                locationPopup.hide();
            });

            locationPanel.getChildren().add(option);
        }

        locationPopup.getContent().add(locationPanel);
        locationPopup.setAutoHide(true);
        locationPopup.setHideOnEscape(true);

        locationBox.setOnMouseClicked(e -> {
            if (locationPopup.isShowing()) {
                locationPopup.hide();
            } else {
                double x = locationBox.localToScreen(
                        locationBox.getBoundsInLocal()
                ).getMinX();

                double y = locationBox.localToScreen(
                        locationBox.getBoundsInLocal()
                ).getMaxY() + 8;

                locationPopup.show(locationBox, x, y);
            }
        });

        locationBox.setOnMouseEntered(e -> {
            locationBox.setStyle(
                    "-fx-background-color: #121827;" +
                    "-fx-background-radius: 6;" +
                    "-fx-border-color: #29223D;" +
                    "-fx-border-radius: 6;"
            );
            locationIcon.setStyle(
                    "-fx-text-fill: #C084FC;" +
                    "-fx-font-family: 'Montserrat';" +
                    "-fx-font-size: 15px;" +
                    "-fx-font-weight: bold;"
            );
        });

        locationBox.setOnMouseExited(e ->
                locationBox.setStyle(
                        "-fx-background-color: transparent;" +
                        "-fx-background-radius: 6;" +
                        "-fx-border-color: transparent;" +
                        "-fx-border-radius: 6;"
                )
        );


        // ========================================================
        // NOTIFICATION
        // ========================================================

        StackPane notification =
                createNotificationIcon();


        // ========================================================
        // WALLET
        // ========================================================

        Label wallet =
                new Label(
                        "▣  ₹25,430"
                );


        wallet.setStyle(
                "-fx-text-fill: " +
                TEXT + ";" +
                "-fx-background-color: " +
                CARD + ";" +
                "-fx-background-radius: 2;" +
                "-fx-border-color: " +
                BORDER + ";" +
                "-fx-border-radius: 2;" +
                "-fx-padding: 9 14;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;"
        );


        // ========================================================
        // PROFILE
        // ========================================================

        Circle profileCircle =
                new Circle(
                        19,
                        Color.web(
                                PURPLE
                        )
                );


        Label profileLetter =
                new Label(
                        "S"
                );


        profileLetter.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 13px;"
        );


        StackPane profile =
                new StackPane(
                        profileCircle,
                        profileLetter
                );


        // ========================================================
        // TOP BAR
        // ========================================================

        topBar.getChildren().addAll(
                search,
                spacer,
                locationBox,
                notification,
                wallet,
                profile
        );


        return topBar;
    }


    // ============================================================
    // NOTIFICATION ICON
    // ============================================================

    private StackPane createNotificationIcon() {

        StackPane notification = new StackPane();

        notification.setPrefSize(42, 42);
        notification.setMinSize(42, 42);
        notification.setMaxSize(42, 42);

        // --------------------------------------------------------
        // Circular notification button
        // --------------------------------------------------------

        Circle buttonBackground =
                new Circle(
                        19,
                        Color.web("#0D111C")
                );

        buttonBackground.setStroke(
                Color.web(BORDER)
        );

        buttonBackground.setStrokeWidth(1);

        // --------------------------------------------------------
        // Bell
        // --------------------------------------------------------

        SVGPath bell = new SVGPath();

        bell.setContent(
                "M19 17H5V15L7 13V9C7 6.24 9.24 4 12 4" +
                "C14.76 4 17 6.24 17 9V13L19 15V17Z" +
                "M10 20H14"
        );

        bell.setFill(Color.TRANSPARENT);

        bell.setStroke(Color.WHITE);
        bell.setStrokeWidth(1.7);

        bell.setStrokeLineCap(
                javafx.scene.shape.StrokeLineCap.ROUND
        );

        bell.setStrokeLineJoin(
                javafx.scene.shape.StrokeLineJoin.ROUND
        );

        // --------------------------------------------------------
        // Notification badge
        // --------------------------------------------------------

        Circle badgeCircle =
                new Circle(
                        8,
                        Color.web(RED)
                );

        badgeCircle.setStroke(
                Color.web(BG)
        );

        badgeCircle.setStrokeWidth(2);

        Label badgeNumber =
                new Label("3");

        badgeNumber.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 8px;" +
                "-fx-font-weight: bold;"
        );

        StackPane badge =
                new StackPane(
                        badgeCircle,
                        badgeNumber
                );

        badge.setPrefSize(17, 17);
        badge.setMinSize(17, 17);
        badge.setMaxSize(17, 17);

        StackPane.setAlignment(
                badge,
                Pos.TOP_RIGHT
        );

        StackPane.setMargin(
                badge,
                new Insets(0, 0, 0, 0)
        );

        notification.getChildren().addAll(
                buttonBackground,
                bell,
                badge
        );

        // --------------------------------------------------------
        // Notification popup
        // --------------------------------------------------------

        Popup popup = new Popup();

        VBox notificationPanel =
                new VBox(0);

        notificationPanel.setPrefWidth(330);

        notificationPanel.setStyle(
                "-fx-background-color: #0B0F18;" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: #29223D;" +
                "-fx-border-radius: 10;" +
                "-fx-border-width: 1;"
        );

        DropShadow popupShadow =
                new DropShadow();

        popupShadow.setRadius(20);

        popupShadow.setOffsetY(6);

        popupShadow.setColor(
                Color.color(0, 0, 0, 0.45)
        );

        notificationPanel.setEffect(
                popupShadow
        );

        // Header

        HBox header =
                new HBox();

        header.setPadding(
                new Insets(14, 16, 12, 16)
        );

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        Label title =
                new Label("Notifications");

        title.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;"
        );

        Region headerSpacer =
                new Region();

        HBox.setHgrow(
                headerSpacer,
                Priority.ALWAYS
        );

        Label unread =
                new Label("3 new");

        unread.setStyle(
                "-fx-text-fill: #C084FC;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;"
        );

        header.getChildren().addAll(
                title,
                headerSpacer,
                unread
        );

        // Notification rows

        VBox rows =
                new VBox(1);

        rows.getChildren().addAll(

                createNotificationRow(
                        "New bid received",
                        "BMW X1 • ₹12,45,000",
                        "2 min ago"
                ),

                createNotificationRow(
                        "Auction ending soon",
                        "Harley Davidson",
                        "8 min ago"
                ),

                createNotificationRow(
                        "You are outbid",
                        "Yamaha R15 V4",
                        "15 min ago"
                )
        );

        Label viewAll =
                new Label("View all notifications");

        viewAll.setMaxWidth(
                Double.MAX_VALUE
        );

        viewAll.setAlignment(
                Pos.CENTER
        );

        viewAll.setPadding(
                new Insets(12)
        );

        viewAll.setStyle(
                "-fx-text-fill: #A855F7;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;" +
                "-fx-cursor: hand;"
        );

        viewAll.setOnMouseEntered(
                e -> viewAll.setStyle(
                        "-fx-text-fill: #C084FC;" +
                        "-fx-font-family: Montserrat;" +
                        "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 11px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;"
                )
        );

        viewAll.setOnMouseExited(
                e -> viewAll.setStyle(
                        "-fx-text-fill: #A855F7;" +
                        "-fx-font-family: Montserrat;" +
                        "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 11px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;"
                )
        );

        notificationPanel.getChildren().addAll(
                header,
                rows,
                viewAll
        );

        popup.getContent().add(
                notificationPanel
        );

        popup.setAutoHide(true);
        popup.setHideOnEscape(true);

        // --------------------------------------------------------
        // Click notification button
        // --------------------------------------------------------

        notification.setOnMouseClicked(e -> {

            if (popup.isShowing()) {

                popup.hide();

            } else {

                double x =
                        notification.localToScreen(
                                notification.getBoundsInLocal()
                        ).getMaxX()
                        - 330;

                double y =
                        notification.localToScreen(
                                notification.getBoundsInLocal()
                        ).getMaxY()
                        + 8;

                popup.show(
                        notification,
                        x,
                        y
                );
            }
        });

        // --------------------------------------------------------
        // Hover animation
        // --------------------------------------------------------

        notification.setOnMouseEntered(e -> {

            buttonBackground.setFill(
                    Color.web("#171126")
            );

            buttonBackground.setStroke(
                    Color.web(LIGHT_PURPLE)
            );

            bell.setStroke(
                    Color.web(LIGHT_PURPLE)
            );

            ScaleTransition scale =
                    new ScaleTransition(
                            Duration.millis(130),
                            notification
                    );

            scale.setToX(1.08);
            scale.setToY(1.08);

            scale.play();
        });

        notification.setOnMouseExited(e -> {

            buttonBackground.setFill(
                    Color.web("#0D111C")
            );

            buttonBackground.setStroke(
                    Color.web(BORDER)
            );

            bell.setStroke(
                    Color.WHITE
            );

            ScaleTransition scale =
                    new ScaleTransition(
                            Duration.millis(130),
                            notification
                    );

            scale.setToX(1);
            scale.setToY(1);

            scale.play();
        });

        return notification;
    }


    // ============================================================
    // NOTIFICATION ROW
    // ============================================================

    private HBox createNotificationRow(
            String titleText,
            String messageText,
            String timeText
    ) {

        HBox row =
                new HBox(10);

        row.setPadding(
                new Insets(11, 14, 11, 14)
        );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-cursor: hand;"
        );

        Circle dot =
                new Circle(
                        4,
                        Color.web(PURPLE)
                );

        VBox textBox =
                new VBox(3);

        HBox.setHgrow(
                textBox,
                Priority.ALWAYS
        );

        Label title =
                new Label(titleText);

        title.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;"
        );

        Label message =
                new Label(messageText);

        message.setStyle(
                "-fx-text-fill: #9A9EAE;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 10px;"
        );

        textBox.getChildren().addAll(
                title,
                message
        );

        Label time =
                new Label(timeText);

        time.setStyle(
                "-fx-text-fill: #666B7A;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 9px;"
        );

        row.getChildren().addAll(
                dot,
                textBox,
                time
        );

        row.setOnMouseEntered(
                e -> row.setStyle(
                        "-fx-background-color: #121827;" +
                        "-fx-cursor: hand;"
                )
        );

        row.setOnMouseExited(
                e -> row.setStyle(
                        "-fx-background-color: transparent;" +
                        "-fx-cursor: hand;"
                )
        );

        return row;
    }


    // ============================================================
    // DASHBOARD
    // ============================================================

    private ScrollPane createDashboard() {

        VBox content =
                new VBox(
                        20
                );


        content.setPadding(
                new Insets(
                        25,
                        30,
                        35,
                        30
                )
        );


        content.setStyle(
                "-fx-background-color: " +
                BG + ";"
        );


        // ========================================================
        // WELCOME
        // ========================================================

        VBox welcome =
                new VBox(
                        5
                );


        Label title =
                new Label(
                        "Welcome back, Sakshi! 👋"
                );


        title.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 24px;" +
                "-fx-font-weight: bold;"
        );


        Label subtitle =
                new Label(
                        "Find the best deals on Auctiz"
                );


        subtitle.setStyle(
                "-fx-text-fill: " +
                MUTED + ";" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 12px;"
        );


        welcome.getChildren().addAll(
                title,
                subtitle
        );


        // ========================================================
        // CATEGORY BUTTONS
        // ========================================================

        HBox categories =
                new HBox(
                        9
                );

        // The bar fills the available scene width,
        // but individual buttons keep a fixed size.
        categories.setMaxWidth(Double.MAX_VALUE);
        categories.setMinHeight(46);
        categories.setPrefHeight(46);
        categories.setAlignment(Pos.CENTER_LEFT);
        categories.setPadding(new Insets(4, 8, 4, 8));
        categories.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: transparent;" +
                "-fx-border-width: 0;"
        );


        String[] categoryNames = {

                "All",
                "Vehicles",
                "Property",
                "Electronics",
                "Jewelry",
                "Watches",
                "Machinery",
                "More"

        };


        for (String categoryName :
                categoryNames) {


            Button category =
                    new Button(
                            categoryName
                    );

            double width = getCategoryWidth(categoryName);

            // FIXED WIDTH: clicking a category will never
            // make the selected button larger or smaller.
            category.setMinWidth(width);
            category.setPrefWidth(width);
            category.setMaxWidth(width);

            category.setMinHeight(36);
            category.setPrefHeight(36);
            category.setMaxHeight(36);


            category.setStyle(
                    getCategoryStyle(
                            categoryName.equals(
                                    selectedCategory
                            )
                    )
            );


            // ====================================================
            // CATEGORY CLICK
            // ====================================================

            category.setOnAction(
                    e -> {

                        selectedCategory =
                                category.getText();

                        showAllLiveAuctions = false;
                        showAllEndingSoon = false;

                        if (liveViewAllLabel != null) {
                            liveViewAllLabel.setText("View All");
                        }

                        if (endingViewAllLabel != null) {
                            endingViewAllLabel.setText("View All");
                        }

                        updateCategoryButtons(
                                categories
                        );


                        filterAssets(
                                selectedCategory
                        );

                    }
            );


            // ====================================================
            // HOVER
            // ====================================================

            category.setOnMouseEntered(
                    e -> {

                        if (!category
                                .getText()
                                .equals(
                                        selectedCategory
                                )) {

                            category.setStyle(
                                    getCategoryHoverStyle()
                            );
                        }

                    }
            );


            category.setOnMouseExited(
                    e -> {

                        category.setStyle(
                                getCategoryStyle(
                                        category
                                                .getText()
                                                .equals(
                                                        selectedCategory
                                                )
                                )
                        );

                    }
            );


            categories.getChildren().add(
                    category
            );
        }


        // ========================================================
        // LIVE AUCTIONS HEADER
        // ========================================================

        HBox liveHeader =
                createSectionHeader(
                        "Live Auctions"
                );


        // ========================================================
        // CARD CONTAINER
        // ========================================================

        auctionCards =
                new FlowPane();

        auctionCards.setHgap(15);
        auctionCards.setVgap(15);

        auctionCards.setAlignment(
                Pos.TOP_LEFT
        );

        auctionCards.setPrefWrapLength(1100);


        // Initial dashboard preview: first 4 items.
        showAllLiveAuctions = false;
        showAllEndingSoon = false;

        filterAssets(
                selectedCategory
        );


        // ========================================================
        // ENDING SOON HEADER
        // ========================================================

        HBox endingHeader =
                createSectionHeader(
                        "Ending Soon"
                );


        // ========================================================
        // ENDING SOON CARDS
        // ========================================================

        endingSoonCards =
                new FlowPane();

        endingSoonCards.setHgap(15);
        endingSoonCards.setVgap(15);

        endingSoonCards.setAlignment(
                Pos.TOP_LEFT
        );

        endingSoonCards.setPrefWrapLength(1100);

        filterEndingSoon(selectedCategory);


        // ========================================================
        // ADD CONTENT
        // ========================================================

        content.getChildren().addAll(

                welcome,

                categories,

                liveHeader,

                auctionCards,

                endingHeader,

                endingSoonCards

        );


        // ========================================================
        // SCROLL
        // ========================================================

        ScrollPane scroll =
                new ScrollPane(
                        content
                );


        scroll.setFitToWidth(
                true
        );


        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );


        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );


        scroll.setStyle(
                "-fx-background-color: " +
                BG + ";" +
                "-fx-background: " +
                BG + ";" +
                "-fx-border-color: transparent;"
        );


        Platform.runLater(
                () -> {

                    if (scroll.lookup(
                            ".viewport"
                    ) != null) {

                        scroll.lookup(
                                ".viewport"
                        ).setStyle(
                                "-fx-background-color: " +
                                BG + ";"
                        );
                    }

                }
        );


        return scroll;
    }


    // ============================================================
    // CATEGORY BUTTON STYLE
    // ============================================================

    private String getCategoryStyle(
            boolean active
    ) {

        // Active/inactive styles use the SAME padding.
        // Only the color changes, so the button size stays identical.
        if (active) {

            return
                    "-fx-background-color: " +
                    PURPLE + ";" +
                    "-fx-text-fill: white;" +
                    "-fx-background-radius: 2;" +
                    "-fx-border-color: #A855F7;" +
                    "-fx-border-radius: 2;" +
                    "-fx-border-width: 1;" +
                    "-fx-font-family: Montserrat;" +
                    "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 11px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-padding: 0 10;" +
                    "-fx-cursor: hand;";

        }


        return
                "-fx-background-color: " +
                CARD + ";" +
                "-fx-text-fill: " +
                MUTED + ";" +
                "-fx-border-color: " +
                BORDER + ";" +
                "-fx-border-radius: 2;" +
                "-fx-background-radius: 2;" +
                "-fx-border-width: 1;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 0 10;" +
                "-fx-cursor: hand;";
    }


    // ============================================================
    // FIXED CATEGORY WIDTHS
    // ============================================================

    private double getCategoryWidth(String category) {

        switch (category) {

            case "All":
                return 82;

            case "Vehicles":
                return 120;

            case "Property":
                return 120;

            case "Electronics":
                return 144;

            case "Jewelry":
                return 120;

            case "Watches":
                return 120;

            case "Machinery":
                return 132;

            case "More":
                return 94;

            default:
                return 90;
        }
    }


    // ============================================================
    // CATEGORY HOVER STYLE
    // ============================================================

    private String getCategoryHoverStyle() {

        return
                "-fx-background-color: #211638;" +
                "-fx-text-fill: #C084FC;" +
                "-fx-background-radius: 2;" +
                "-fx-border-color: " +
                PURPLE + ";" +
                "-fx-border-radius: 2;" +
                "-fx-border-width: 1;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 0 10;" +
                "-fx-cursor: hand;";
    }


    // ============================================================
    // UPDATE CATEGORY BUTTONS
    // ============================================================

    private void updateCategoryButtons(
            HBox categories
    ) {

        for (
                javafx.scene.Node node :
                categories.getChildren()
        ) {


            if (node instanceof Button) {

                Button button =
                        (Button) node;


                button.setStyle(
                        getCategoryStyle(
                                button.getText()
                                        .equals(
                                                selectedCategory
                                        )
                        )
                );
            }
        }
    }


    // ============================================================
    // FILTER ASSETS
    // ============================================================

    private void filterAssets(
            String category
    ) {

        if (auctionCards == null) {

            return;
        }


        auctionCards.getChildren().clear();

        int displayedCount = 0;

        for (String[] asset :
                assets) {

            String assetCategory =
                    asset[5];

            String assetSection =
                    asset[6];

            if (!assetSection.equals("Live")) {
                continue;
            }

            boolean categoryMatch =
                    category.equals("All")
                    ||
                    assetCategory.equals(category);

            if (!categoryMatch) {
                continue;
            }

            // Preview = first 4 matching items.
            // View All = every matching item.
            if (!showAllLiveAuctions
                    && displayedCount >= 4) {
                break;
            }



                VBox card =
                        createAuctionCard(asset[0],

                                asset[1],

                                asset[2],

                                asset[3],

                                asset[4],

                                asset[5],

                                asset[6],

                                asset[7],

                                asset[8]);


                auctionCards.getChildren().add(
                        card
                );

                displayedCount++;
        }


        // ========================================================
        // NO RESULTS
        // ========================================================

        if (
                auctionCards
                        .getChildren()
                        .isEmpty()
        ) {


            Label noResult =
                    new Label(
                            "No assets available in " +
                            category
                    );


            noResult.setStyle(
                    "-fx-text-fill: " +
                    MUTED + ";" +
                    "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 13px;"
            );


            auctionCards.getChildren().add(
                    noResult
            );
        }
    }


    // ============================================================
    // SEARCH
    // ============================================================

    private void searchAssets(
            String searchText
    ) {

        if (auctionCards == null) {

            return;
        }


        auctionCards
                .getChildren()
                .clear();


        String search =
                searchText
                        .toLowerCase()
                        .trim();

        int searchDisplayedCount = 0;


        for (String[] asset :
                assets) {


            String name =
                    asset[0]
                            .toLowerCase();


            String details =
                    asset[1]
                            .toLowerCase();


            String category =
                    asset[5];

            String assetSection =
                    asset[6];

            if (!assetSection.equals("Live")) {
                continue;
            }


            boolean categoryMatch =
                    selectedCategory.equals(
                            "All"
                    )
                    ||
                    category.equals(
                            selectedCategory
                    );


            boolean searchMatch =
                    search.isEmpty()
                    ||
                    name.contains(
                            search
                    )
                    ||
                    details.contains(
                            search
                    )
                    ||
                    category
                            .toLowerCase()
                            .contains(
                                    search
                            );


            if (
                    categoryMatch
                    &&
                    searchMatch
            ) {

                if (!showAllLiveAuctions
                        && searchDisplayedCount >= 4) {
                    break;
                }

                auctionCards.getChildren().add(

                        createAuctionCard(asset[0],

                                asset[1],

                                asset[2],

                                asset[3],

                                asset[4],

                            asset[5],

                            asset[6],

                                asset[7],

                                asset[8])
                );

                searchDisplayedCount++;
            }
        }


        // ========================================================
        // NO SEARCH RESULTS
        // ========================================================

        if (
                auctionCards
                        .getChildren()
                        .isEmpty()
        ) {


            Label noResult =
                    new Label(
                            "No assets found"
                    );


            noResult.setStyle(
                    "-fx-text-fill: " +
                    MUTED + ";" +
                    "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 13px;"
            );


            auctionCards.getChildren().add(
                    noResult
            );
        }
    }


    // ============================================================
    // FILTER ENDING SOON
    // ============================================================

    private void filterEndingSoon(
            String category
    ) {

        if (endingSoonCards == null) {
            return;
        }

        endingSoonCards.getChildren().clear();

        int displayedCount = 0;

        for (String[] asset : assets) {

            String assetCategory = asset[5];

            String assetSection = asset[6];

            if (!assetSection.equals("EndingSoon")) {
                continue;
            }

            boolean categoryMatch =
                    category.equals("All")
                    ||
                    assetCategory.equals(category);

            if (!categoryMatch) {
                continue;
            }

            // Preview = first 3 matching items.
            // View All = every matching item.
            if (!showAllEndingSoon
                    && displayedCount >= 4) {
                break;
            }

            endingSoonCards.getChildren().add(
                    createAuctionCard(asset[0],
                            asset[1],
                            asset[2],
                            asset[3],
                            asset[4],
                            asset[5],
                            asset[6],

                                asset[7],

                                asset[8])
            );

            displayedCount++;
        }

        if (endingSoonCards.getChildren().isEmpty()) {

            Label noResult =
                    new Label(
                            "No ending-soon assets found"
                    );

            noResult.setStyle(
                    "-fx-text-fill: " +
                    MUTED + ";" +
                    "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 13px;" +
                    "-fx-font-family: Montserrat;"
            );

            endingSoonCards.getChildren().add(
                    noResult
            );
        }
    }


    // ============================================================
    // SECTION HEADER
    // ============================================================

    private HBox createSectionHeader(
            String title
    ) {

        HBox header =
                new HBox();


        header.setAlignment(
                Pos.CENTER_LEFT
        );


        Label heading =
                new Label(
                        title
                );


        heading.setStyle(
                "-fx-text-fill: " +
                TEXT + ";" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;"
        );


        Region spacer =
                new Region();


        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );


        Label viewAll =
                new Label(
                        "View All"
                );


        viewAll.setStyle(
                "-fx-text-fill: " +
                LIGHT_PURPLE + ";" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 11px;" +
                "-fx-cursor: hand;"
        );

        // ========================================================
        // VIEW ALL - LIVE AUCTIONS
        // ========================================================

        if (title.equals("Live Auctions")) {

            liveViewAllLabel = viewAll;

            viewAll.setOnMouseClicked(e -> {

                if (showAllLiveAuctions) {

                    showAllLiveAuctions = false;
                    filterAssets(selectedCategory);
                    viewAll.setText("View All");

                } else {

                    showAllLiveAuctions = true;
                    filterAssets(selectedCategory);
                    viewAll.setText("← Back");
                }

            });

            viewAll.setOnMouseEntered(e -> {

                viewAll.setStyle(
                        "-fx-text-fill: white;" +
                        "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 11px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;"
                );

            });

            viewAll.setOnMouseExited(e -> {

                viewAll.setStyle(
                        "-fx-text-fill: " +
                        LIGHT_PURPLE + ";" +
                        "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 11px;" +
                        "-fx-cursor: hand;"
                );

            });
        }


        // ========================================================
        // VIEW ALL - ENDING SOON
        // ========================================================

        if (title.equals("Ending Soon")) {

            endingViewAllLabel = viewAll;

            viewAll.setOnMouseClicked(e -> {

                if (showAllEndingSoon) {

                    showAllEndingSoon = false;

                    filterEndingSoon(
                            selectedCategory
                    );

                    viewAll.setText("View All");

                } else {

                    showAllEndingSoon = true;

                    filterEndingSoon(
                            selectedCategory
                    );

                    viewAll.setText("← Back");
                }
            });

            viewAll.setOnMouseEntered(e -> {

                viewAll.setStyle(
                        "-fx-text-fill: white;" +
                        "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 11px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-cursor: hand;"
                );

            });

            viewAll.setOnMouseExited(e -> {

                viewAll.setStyle(
                        "-fx-text-fill: " +
                        LIGHT_PURPLE + ";" +
                        "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 11px;" +
                        "-fx-cursor: hand;"
                );

            });
        }


        header.getChildren().addAll(
                heading,
                spacer,
                viewAll
        );


        return header;
    }


    // ============================================================
    // AUCTION CARD
    // ============================================================

    private VBox createAuctionCard(
            String name,
            String details,
            String price,
            String time,
            String imageText,
            String category,
            String section,
            String location,
            String dealer
    ) {


        VBox card =
                new VBox(
                        9
                );


        card.setPrefWidth(
                260
        );


        card.setPrefHeight(
                290
        );


        card.setPadding(
                new Insets(
                        10
                )
        );


        card.setStyle(
                "-fx-background-color: " +
                CARD + ";" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: " +
                BORDER + ";" +
                "-fx-border-radius: 10;"
        );


        // ========================================================
        // IMAGE AREA
        // ========================================================

        StackPane imageBox =
                new StackPane();


        Rectangle image =
                new Rectangle(
                        238,
                        135
                );


        image.setArcWidth(
                10
        );


        image.setArcHeight(
                10
        );


        image.setFill(
                Color.web(
                        "#111421"
                )
        );


        // ========================================================
        // PURPLE GLOW
        // ========================================================

        DropShadow glow =
                new DropShadow();


        glow.setRadius(
                16
        );


        glow.setSpread(
                0.08
        );


        glow.setColor(
                Color.web(
                        PURPLE,
                        0.18
                )
        );


        image.setEffect(
                glow
        );


        // ========================================================
        // IMAGE PLACEHOLDER
        // ========================================================

        Label imageLabel =
                new Label(
                        imageText
                );


        imageLabel.setStyle(
                "-fx-text-fill: #56596A;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );


        // ========================================================
        // LIVE BADGE
        // ========================================================

        Label live =
                new Label(
                        section.equals("Live") ? "● LIVE" : "● ENDING SOON"
                );


        live.setStyle(
                "-fx-background-color: #35165C;" +
                "-fx-text-fill: #D7A5FF;" +
                "-fx-background-radius: 5;" +
                "-fx-padding: 4 7;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 9px;" +
                "-fx-font-weight: bold;"
        );


        StackPane.setAlignment(
                live,
                Pos.TOP_LEFT
        );


        StackPane.setMargin(
                live,
                new Insets(
                        8
                )
        );


        imageBox.getChildren().addAll(

                image,

                imageLabel,

                live

        );


        // ========================================================
        // IMAGE CLICK -> FULL AUCTION DETAILS
        // ========================================================

        imageBox.setCursor(Cursor.HAND);

        imageBox.setOnMouseClicked(e ->
                showAssetDetails(
                        name,
                        details,
                        price,
                        time,
                        imageText,
                        category,
                        section
                )
        );

        imageBox.setOnMouseEntered(e -> {

            ScaleTransition imageScale =
                    new ScaleTransition(
                            Duration.millis(150),
                            imageBox
                    );

            imageScale.setToX(1.025);
            imageScale.setToY(1.025);
            imageScale.play();
        });

        imageBox.setOnMouseExited(e -> {

            ScaleTransition imageScale =
                    new ScaleTransition(
                            Duration.millis(150),
                            imageBox
                    );

            imageScale.setToX(1);
            imageScale.setToY(1);
            imageScale.play();
        });


        // ========================================================
        // NAME
        // ========================================================

        Label assetName =
                new Label(
                        name
                );


        assetName.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;"
        );


        // ========================================================
        // DETAILS
        // ========================================================

        Label assetDetails =
                new Label(
                        details
                );


        assetDetails.setStyle(
                "-fx-text-fill: " +
                MUTED + ";" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 10px;"
        );


        // ========================================================
        // PRICE
        // ========================================================

        HBox priceBox =
                new HBox(
                        7
                );


        priceBox.setAlignment(
                Pos.CENTER_LEFT
        );


        Label bidText =
                new Label(
                        "Current Bid"
                );


        bidText.setStyle(
                "-fx-text-fill: " +
                TEXT + ";" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;"
        );


        Label priceText =
                new Label(
                        price
                );


        priceText.setStyle(
                "-fx-text-fill: " +
                TEXT + ";" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;"
        );


        priceBox.getChildren().addAll(
                bidText,
                priceText
        );


        // ========================================================
        // BOTTOM
        // ========================================================

        HBox bottom =
                new HBox();


        bottom.setAlignment(
                Pos.CENTER_LEFT
        );


        Label countdown =
                new Label(
                        "⏱ " + time
                );


        countdown.setStyle(
                "-fx-text-fill: " +
                RED + ";" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;"
        );


        Region spacer =
                new Region();


        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );


        Button bidButton =
                new Button(
                        "Place Bid"
                );


        bidButton.setStyle(
                "-fx-background-color: " +
                PURPLE + ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 6;" +
                "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 10px;" +
                "-fx-padding: 7 10;" +
                "-fx-cursor: hand;"
        );


        // ========================================================
        // PLACE BID ACTION
        // ========================================================

        bidButton.setOnAction(e -> {

            ScaleTransition press =
                    new ScaleTransition(
                            Duration.millis(90),
                            bidButton
                    );

            press.setToX(0.94);
            press.setToY(0.94);
            press.setAutoReverse(true);
            press.setCycleCount(2);
            press.play();

            showBidDialog(
                    name,
                    price,
                    time
            );
        });


        // ========================================================
        // BID BUTTON HOVER
        // ========================================================

        bidButton.setOnMouseEntered(
                e -> {

                    bidButton.setStyle(
                            "-fx-background-color: " +
                            LIGHT_PURPLE + ";" +
                            "-fx-text-fill: white;" +
                            "-fx-background-radius: 7;" +
                            "-fx-border-color: #C084FC;" +
                            "-fx-border-radius: 7;" +
                            "-fx-border-width: 1;" +
                            "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 10px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 7 10;" +
                            "-fx-cursor: hand;"
                    );

                    DropShadow bidGlow = new DropShadow();
                    bidGlow.setRadius(14);
                    bidGlow.setSpread(0.12);
                    bidGlow.setColor(Color.web(LIGHT_PURPLE, 0.45));
                    bidButton.setEffect(bidGlow);

                    ScaleTransition scale =
                            new ScaleTransition(
                                    Duration.millis(120),
                                    bidButton
                            );
                    scale.setToX(1.05);
                    scale.setToY(1.05);
                    scale.play();

                }
        );


        bidButton.setOnMouseExited(
                e -> {

                    bidButton.setStyle(
                            "-fx-background-color: " +
                            PURPLE + ";" +
                            "-fx-text-fill: white;" +
                            "-fx-background-radius: 6;" +
                            "-fx-font-family: \'Montserrat\';" + "-fx-font-size: 10px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-padding: 7 10;" +
                            "-fx-cursor: hand;"
                    );

                    bidButton.setEffect(null);

                    ScaleTransition scale =
                            new ScaleTransition(
                                    Duration.millis(120),
                                    bidButton
                            );
                    scale.setToX(1);
                    scale.setToY(1);
                    scale.play();

                }
        );


        bottom.getChildren().addAll(
                countdown,
                spacer,
                bidButton
        );


        // ========================================================
        // CARD CONTENT
        // ========================================================

        card.getChildren().addAll(

                imageBox,

                assetName,

                assetDetails,

                priceBox,

                bottom

        );


        // ========================================================
        // CARD HOVER
        // ========================================================

        card.setOnMouseEntered(
                e -> {

                    card.setStyle(
                            "-fx-background-color: " +
                            CARD_HOVER + ";" +
                            "-fx-background-radius: 10;" +
                            "-fx-border-color: " +
                            PURPLE + ";" +
                            "-fx-border-radius: 10;"
                    );


                    ScaleTransition scale =
                            new ScaleTransition(
                                    Duration.millis(
                                            160
                                    ),
                                    card
                            );


                    scale.setToX(
                            1.025
                    );


                    scale.setToY(
                            1.025
                    );


                    scale.play();

                }
        );


        card.setOnMouseExited(
                e -> {

                    card.setStyle(
                            "-fx-background-color: " +
                            CARD + ";" +
                            "-fx-background-radius: 10;" +
                            "-fx-border-color: " +
                            BORDER + ";" +
                            "-fx-border-radius: 10;"
                    );


                    ScaleTransition scale =
                            new ScaleTransition(
                                    Duration.millis(
                                            160
                                    ),
                                    card
                            );


                    scale.setToX(
                            1
                    );


                    scale.setToY(
                            1
                    );


                    scale.play();

                }
        );


        return card;
    }


    // ============================================================
    // FULL AUCTION DETAILS
    // ============================================================

    private void showAssetDetails(
            String name,
            String details,
            String price,
            String time,
            String imageText,
            String category,
            String section
    ) {

        Stage detailsStage = new Stage();

        detailsStage.setTitle("Auctiz - " + name);
        detailsStage.setResizable(false);

        VBox root = new VBox(16);
        root.setPadding(new Insets(22));
        root.setPrefWidth(650);
        root.setStyle(
                "-fx-background-color: #080B12;" +
                "-fx-border-color: #29223D;" +
                "-fx-border-width: 1;" +
                "-fx-font-family: Montserrat;"
        );

        HBox top = new HBox(18);
        top.setAlignment(Pos.CENTER_LEFT);

        StackPane preview = new StackPane();
        Rectangle previewBox = new Rectangle(250, 180);
        previewBox.setArcWidth(14);
        previewBox.setArcHeight(14);
        previewBox.setFill(Color.web("#111421"));

        DropShadow previewGlow = new DropShadow();
        previewGlow.setRadius(20);
        previewGlow.setSpread(0.10);
        previewGlow.setColor(Color.web(PURPLE, 0.30));
        previewBox.setEffect(previewGlow);

        Label previewText = new Label(imageText);
        previewText.setStyle(
                "-fx-text-fill: #73788A;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 24px;" +
                "-fx-font-weight: bold;"
        );

        preview.getChildren().addAll(previewBox, previewText);

        VBox heading = new VBox(7);

        Label title = new Label(name);
        title.setWrapText(true);
        title.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 23px;" +
                "-fx-font-weight: bold;"
        );

        Label categoryLabel = new Label(category + "  •  " + section);
        categoryLabel.setStyle(
                "-fx-text-fill: #C084FC;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;"
        );

        heading.getChildren().addAll(title, categoryLabel);
        top.getChildren().addAll(preview, heading);

        Label currentBidTitle = new Label("CURRENT BID");
        currentBidTitle.setStyle(
                "-fx-text-fill: #858A9A;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;"
        );

        Label currentBid = new Label(price);
        currentBid.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 22px;" +
                "-fx-font-weight: bold;"
        );

        VBox bidInfo = new VBox(3, currentBidTitle, currentBid);

        HBox info = new HBox(34);
        info.getChildren().addAll(
                createDetailItem("Category", category),
                createDetailItem("Auction", section.equals("Live") ? "Live Auction" : "Ending Soon"),
                createDetailItem("Time Left", time)
        );

        Label detailsTitle = new Label("Asset Details");
        detailsTitle.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;"
        );

        Label detailsText = new Label(details);
        detailsText.setWrapText(true);
        detailsText.setMaxWidth(Double.MAX_VALUE);
        detailsText.setStyle(
                "-fx-text-fill: #AAB0C0;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 12px;"
        );

        VBox sellerBox = new VBox(4);
        sellerBox.setPadding(new Insets(12));
        sellerBox.setStyle(
                "-fx-background-color: #0E1320;" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: #29223D;" +
                "-fx-border-radius: 8;"
        );

        Label sellerTitle = new Label("Dealer / Agent Information");
        sellerTitle.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;"
        );

        Label sellerInfo = new Label(
                "Seller details will appear here when the Dealer / Agent adds them."
        );
        sellerInfo.setWrapText(true);
        sellerInfo.setStyle(
                "-fx-text-fill: #858A9A;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 11px;"
        );

        sellerBox.getChildren().addAll(sellerTitle, sellerInfo);

        Button placeBid = new Button("Place Bid");
        placeBid.setPrefWidth(150);
        placeBid.setPrefHeight(42);
        placeBid.setStyle(
                "-fx-background-color: linear-gradient(to right, #7C3AED, #A855F7);" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: #C084FC;" +
                "-fx-border-radius: 8;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-cursor: hand;"
        );

        DropShadow bidShadow = new DropShadow();
        bidShadow.setRadius(12);
        bidShadow.setColor(Color.web(LIGHT_PURPLE, 0.30));
        placeBid.setEffect(bidShadow);

        placeBid.setOnMouseEntered(e -> {
            ScaleTransition t = new ScaleTransition(Duration.millis(120), placeBid);
            t.setToX(1.05);
            t.setToY(1.05);
            t.play();
        });

        placeBid.setOnMouseExited(e -> {
            ScaleTransition t = new ScaleTransition(Duration.millis(120), placeBid);
            t.setToX(1);
            t.setToY(1);
            t.play();
        });

        placeBid.setOnAction(e -> {
            showBidDialog(name, price, time);
        });

        Button close = new Button("Close");
        close.setPrefWidth(100);
        close.setPrefHeight(42);
        close.setStyle(
                "-fx-background-color: #111522;" +
                "-fx-text-fill: #B5BAC9;" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: #29223D;" +
                "-fx-border-radius: 8;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 12px;" +
                "-fx-cursor: hand;"
        );
        close.setOnAction(e -> detailsStage.close());

        Region buttonSpacer = new Region();
        HBox.setHgrow(buttonSpacer, Priority.ALWAYS);

        HBox buttons = new HBox(10, buttonSpacer, close, placeBid);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        root.getChildren().addAll(
                top,
                bidInfo,
                info,
                detailsTitle,
                detailsText,
                sellerBox,
                buttons
        );

        Scene scene = new Scene(root);
        detailsStage.setScene(scene);
        detailsStage.show();
    }


    private VBox createDetailItem(String labelText, String valueText) {

        Label label = new Label(labelText);
        label.setStyle(
                "-fx-text-fill: #858A9A;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;"
        );

        Label value = new Label(valueText);
        value.setStyle(
                "-fx-text-fill: #E7E7EF;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;"
        );

        return new VBox(3, label, value);
    }


    // ============================================================
    // BID DIALOG
    // ============================================================

    private void showBidDialog(
            String assetName,
            String currentPrice,
            String timeLeft
    ) {

        // ========================================================
        // PROFESSIONAL BID WINDOW
        // ========================================================

        Stage bidStage = new Stage();

        bidStage.initOwner(primaryStage);
        bidStage.initModality(
                javafx.stage.Modality.WINDOW_MODAL
        );

        bidStage.setTitle("Place Bid - " + assetName);
        bidStage.setResizable(false);


        // ========================================================
        // MAIN CARD
        // ========================================================

        VBox card = new VBox(18);

        card.setPadding(
                new Insets(24)
        );

        card.setPrefWidth(500);
        card.setPrefHeight(560);

        card.setStyle(
                "-fx-background-color: linear-gradient(to bottom, #101522, #090C14);" +
                "-fx-background-radius: 14;" +
                "-fx-border-color: #3B245E;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 14;"
        );

        card.setEffect(
                new DropShadow(
                        28,
                        Color.rgb(124, 58, 237, 0.30)
                )
        );


        // ========================================================
        // HEADER
        // ========================================================

        HBox header = new HBox(14);

        header.setAlignment(
                Pos.CENTER_LEFT
        );


        StackPane auctionIcon =
                new StackPane();

        Circle iconCircle =
                new Circle(
                        25,
                        Color.web("#24114A")
                );

        iconCircle.setStroke(
                Color.web("#8B5CF6")
        );

        iconCircle.setStrokeWidth(1.2);

        Label hammer =
                new Label("⚡");

        hammer.setStyle(
                "-fx-text-fill: #C084FC;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );

        auctionIcon.getChildren().addAll(
                iconCircle,
                hammer
        );


        VBox titleBox = new VBox(3);

        Label title =
                new Label("Place Your Bid");

        title.setStyle(
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 21px;" +
                "-fx-font-weight: bold;"
        );

        Label subtitle =
                new Label("Live auction • Make your best offer");

        subtitle.setStyle(
                "-fx-text-fill: #858A9A;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 11px;"
        );

        titleBox.getChildren().addAll(
                title,
                subtitle
        );

        Region headerSpacer = new Region();

        HBox.setHgrow(
                headerSpacer,
                Priority.ALWAYS
        );


        Button close =
                new Button("×");

        close.setPrefSize(34, 34);

        close.setStyle(
                "-fx-background-color: #151A27;" +
                "-fx-text-fill: #A9B0C0;" +
                "-fx-background-radius: 5;" +
                "-fx-border-color: #2A3040;" +
                "-fx-border-radius: 5;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 20px;" +
                "-fx-cursor: hand;"
        );

        close.setOnAction(
                e -> bidStage.close()
        );

        header.getChildren().addAll(
                auctionIcon,
                titleBox,
                headerSpacer,
                close
        );


        // ========================================================
        // AUCTION NAME
        // ========================================================

        VBox auctionBox =
                new VBox(5);

        Label auctionLabel =
                new Label("AUCTION ITEM");

        auctionLabel.setStyle(
                "-fx-text-fill: #858A9A;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;"
        );

        Label auctionName =
                new Label(assetName);

        auctionName.setWrapText(true);

        auctionName.setStyle(
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 16px;" +
                "-fx-font-weight: bold;"
        );

        auctionBox.getChildren().addAll(
                auctionLabel,
                auctionName
        );


        // ========================================================
        // CURRENT BID + TIME
        // ========================================================

        HBox infoRow =
                new HBox(10);

        VBox currentBox =
                createBidInfoBox(
                        "CURRENT BID",
                        currentPrice,
                        "#C084FC"
                );

        VBox timeBox =
                createBidInfoBox(
                        "TIME LEFT",
                        "◷  " + timeLeft,
                        "#FF4D6D"
                );

        HBox.setHgrow(
                currentBox,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                timeBox,
                Priority.ALWAYS
        );

        infoRow.getChildren().addAll(
                currentBox,
                timeBox
        );


        // ========================================================
        // BID INPUT
        // ========================================================

        VBox inputSection =
                new VBox(8);

        Label inputTitle =
                new Label("YOUR BID AMOUNT");

        inputTitle.setStyle(
                "-fx-text-fill: #C5CAD6;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;"
        );


        TextField bidField =
                new TextField();

        bidField.setPromptText(
                "Enter your bid amount"
        );

        bidField.setPrefHeight(50);

        // ========================================================
        // NUMBERS ONLY - BLOCK LETTERS AND SYMBOLS
        // ========================================================

        bidField.setTextFormatter(
                new TextFormatter<String>(
                        change -> {

                            String newText =
                                    change.getControlNewText();

                            // Allow empty text and digits only.
                            if (newText.matches("\\d*")) {
                                return change;
                            }

                            return null;
                        }
                )
        );

        bidField.setStyle(
                "-fx-background-color: #080B12;" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-prompt-text-fill: #5E6575;" +
                "-fx-background-radius: 5;" +
                "-fx-border-color: #34234F;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 5;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 15px;" +
                "-fx-padding: 0 14;"
        );


        // Suggested minimum bid.
        String numericPrice =
                currentPrice.replaceAll(
                        "[^0-9]",
                        ""
                );

// Parse the current bid first.
// The final variable below can safely be used inside
// the quick-bid and Place Bid lambda expressions.
long parsedCurrentValue = 0;

try {
    parsedCurrentValue = Long.parseLong(numericPrice);
} catch (NumberFormatException ignored) {
    parsedCurrentValue = 0;
}

final long currentValue = parsedCurrentValue;

long minimumBid =
        currentValue + 1000;


        Label minimumLabel =
                new Label(
                        "Minimum suggested bid: ₹" +
                        String.format(
                                "%,d",
                                minimumBid
                        )
                );

        minimumLabel.setStyle(
                "-fx-text-fill: #858A9A;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 10px;"
        );


        inputSection.getChildren().addAll(
                inputTitle,
                bidField,
                minimumLabel
        );


        // ========================================================
        // QUICK BID BUTTONS
        // ========================================================

        Label quickLabel =
                new Label("QUICK BID");

        quickLabel.setStyle(
                "-fx-text-fill: #858A9A;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;"
        );


        HBox quickBids =
                new HBox(8);

        long[] increments =
                {
                        1000,
                        5000,
                        10000,
                        25000
                };

        for (long increment : increments) {

            long value =
                    currentValue + increment;

            Button quick =
                    new Button(
                            "+ ₹" +
                            String.format(
                                    "%,d",
                                    increment
                            )
                    );

            quick.setPrefHeight(34);

            quick.setStyle(
                    "-fx-background-color: #121827;" +
                    "-fx-text-fill: #BFA3FF;" +
                    "-fx-background-radius: 4;" +
                    "-fx-border-color: #302446;" +
                    "-fx-border-radius: 4;" +
                    "-fx-font-family: Montserrat;" +
                    "-fx-font-size: 10px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-cursor: hand;"
            );

            quick.setOnMouseEntered(
                    e -> quick.setStyle(
                            "-fx-background-color: #24114A;" +
                            "-fx-text-fill: #FFFFFF;" +
                            "-fx-background-radius: 4;" +
                            "-fx-border-color: #8B5CF6;" +
                            "-fx-border-radius: 4;" +
                            "-fx-font-family: Montserrat;" +
                            "-fx-font-size: 10px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-cursor: hand;"
                    )
            );

            quick.setOnMouseExited(
                    e -> quick.setStyle(
                            "-fx-background-color: #121827;" +
                            "-fx-text-fill: #BFA3FF;" +
                            "-fx-background-radius: 4;" +
                            "-fx-border-color: #302446;" +
                            "-fx-border-radius: 4;" +
                            "-fx-font-family: Montserrat;" +
                            "-fx-font-size: 10px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-cursor: hand;"
                    )
            );

            quick.setOnAction(
                    e -> bidField.setText(
                            String.valueOf(value)
                    )
            );

            quickBids.getChildren().add(
                    quick
            );
        }


        // ========================================================
        // MESSAGE
        // ========================================================

        Label message =
                new Label();

        message.setWrapText(true);

        message.setStyle(
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 11px;"
        );


        // ========================================================
        // PLACE BID BUTTON
        // ========================================================

        Button placeBid =
                new Button("PLACE BID  →");

        placeBid.setPrefWidth(450);
        placeBid.setPrefHeight(50);

        placeBid.setStyle(
                "-fx-background-color: linear-gradient(to right, #7C3AED, #A855F7);" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-background-radius: 5;" +
                "-fx-border-color: #C084FC;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 5;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;" +
                "-fx-cursor: hand;"
        );


        placeBid.setOnMouseEntered(
                e -> {
                    placeBid.setStyle(
                            "-fx-background-color: linear-gradient(to right, #8B5CF6, #C084FC);" +
                            "-fx-text-fill: #FFFFFF;" +
                            "-fx-background-radius: 5;" +
                            "-fx-border-color: #E9D5FF;" +
                            "-fx-border-width: 1;" +
                            "-fx-border-radius: 5;" +
                            "-fx-font-family: Montserrat;" +
                            "-fx-font-size: 14px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-cursor: hand;"
                    );

                    placeBid.setEffect(
                            new DropShadow(
                                    18,
                                    Color.rgb(
                                            168,
                                            85,
                                            247,
                                            0.55
                                    )
                            )
                    );
                }
        );


        placeBid.setOnMouseExited(
                e -> {
                    placeBid.setStyle(
                            "-fx-background-color: linear-gradient(to right, #7C3AED, #A855F7);" +
                            "-fx-text-fill: #FFFFFF;" +
                            "-fx-background-radius: 5;" +
                            "-fx-border-color: #C084FC;" +
                            "-fx-border-width: 1;" +
                            "-fx-border-radius: 5;" +
                            "-fx-font-family: Montserrat;" +
                            "-fx-font-size: 14px;" +
                            "-fx-font-weight: bold;" +
                            "-fx-cursor: hand;"
                    );

                    placeBid.setEffect(null);
                }
        );


        // ========================================================
        // BID ACTION
        // ========================================================

        placeBid.setOnAction(
                e -> {

                    String entered =
                            bidField.getText().trim();

                    if (entered.isEmpty()) {

                        message.setText(
                                "Please enter your bid amount."
                        );

                        message.setStyle(
                                "-fx-text-fill: #FF5577;" +
                                "-fx-font-family: Montserrat;" +
                                "-fx-font-size: 11px;"
                        );

                        return;
                    }


                    String clean =
                            entered.replaceAll(
                                    "[₹,\\s]",
                                    ""
                            );

                    long bidValue;

                    try {

                        bidValue =
                                Long.parseLong(
                                        clean
                                );

                    } catch (Exception ex) {

                        message.setText(
                                "Enter a valid numeric bid amount."
                        );

                        message.setStyle(
                                "-fx-text-fill: #FF5577;" +
                                "-fx-font-family: Montserrat;" +
                                "-fx-font-size: 11px;"
                        );

                        return;
                    }


                    if (bidValue <= currentValue) {

                        message.setText(
                                "Your bid must be higher than the current bid of "
                                + currentPrice + "."
                        );

                        message.setStyle(
                                "-fx-text-fill: #FF5577;" +
                                "-fx-font-family: Montserrat;" +
                                "-fx-font-size: 11px;" +
                                "-fx-font-weight: bold;"
                        );

                        return;
                    }


                    // Successful bid.
                    System.out.println(
                            "Bid placed for " +
                            assetName +
                            ": ₹" +
                            bidValue
                    );


                    message.setText(
                            "✓ Bid placed successfully!"
                    );

                    message.setStyle(
                            "-fx-text-fill: #4ADE80;" +
                            "-fx-font-family: Montserrat;" +
                            "-fx-font-size: 12px;" +
                            "-fx-font-weight: bold;"
                    );


                    placeBid.setText(
                            "BID PLACED ✓"
                    );

                    placeBid.setDisable(true);

                    bidField.setDisable(true);


                    FadeTransition successFade =
                            new FadeTransition(
                                    Duration.millis(450),
                                    message
                            );

                    successFade.setFromValue(0);
                    successFade.setToValue(1);
                    successFade.play();


                    javafx.animation.PauseTransition bidClosePause =
                            new javafx.animation.PauseTransition(
                                    Duration.seconds(0.8)
                            );

                    bidClosePause.setOnFinished(
                            event -> bidStage.close()
                    );

                    bidClosePause.play();
                }
        );


        // ========================================================
        // FOOTER
        // ========================================================

        Label secure =
                new Label(
                        "🔒  Your bid is submitted securely"
                );

        secure.setStyle(
                "-fx-text-fill: #666D7D;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 10px;"
        );


        card.getChildren().addAll(
                header,
                auctionBox,
                infoRow,
                inputSection,
                quickLabel,
                quickBids,
                message,
                placeBid,
                secure
        );


        // ========================================================
        // SCENE + ANIMATION
        // ========================================================

        StackPane root =
                new StackPane(card);

        root.setPadding(
                new Insets(8)
        );

        root.setStyle(
                "-fx-background-color: #05070D;"
        );


        Scene scene =
                new Scene(
                        root,
                        520,
                        580
                );

        scene.setFill(
                Color.web("#05070D")
        );

        bidStage.setScene(scene);


        if (primaryStage != null) {

            bidStage.setX(
                    primaryStage.getX()
                    + (primaryStage.getWidth() - 520) / 2
            );

            bidStage.setY(
                    primaryStage.getY()
                    + (primaryStage.getHeight() - 580) / 2
            );
        }


        card.setOpacity(0);
        card.setScaleX(0.96);
        card.setScaleY(0.96);


        bidStage.show();


        FadeTransition fade =
                new FadeTransition(
                        Duration.millis(220),
                        card
                );

        fade.setFromValue(0);
        fade.setToValue(1);
        fade.play();


        ScaleTransition scale =
                new ScaleTransition(
                        Duration.millis(220),
                        card
                );

        scale.setFromX(0.96);
        scale.setFromY(0.96);
        scale.setToX(1);
        scale.setToY(1);
        scale.play();
    }


    // ============================================================
    // BID INFO BOX
    // ============================================================

    private VBox createBidInfoBox(
            String title,
            String value,
            String accent
    ) {

        VBox box =
                new VBox(5);

        box.setPadding(
                new Insets(12)
        );

        box.setPrefHeight(70);

        box.setStyle(
                "-fx-background-color: #0B0F18;" +
                "-fx-background-radius: 5;" +
                "-fx-border-color: #252B3A;" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 5;"
        );


        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill: #737B8C;" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 9px;" +
                "-fx-font-weight: bold;"
        );


        Label valueLabel =
                new Label(value);

        valueLabel.setStyle(
                "-fx-text-fill: " +
                accent + ";" +
                "-fx-font-family: Montserrat;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;"
        );


        box.getChildren().addAll(
                titleLabel,
                valueLabel
        );

        return box;
    }
}