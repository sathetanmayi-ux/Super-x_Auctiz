package com.core2web.view.Buyer;

import javafx.beans.binding.Bindings;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Popup;
import javafx.scene.effect.DropShadow;
import javafx.scene.shape.SVGPath;
import javafx.animation.ScaleTransition;
import javafx.util.Duration;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class BuyerExplore extends Application {

    private static final String BG = "#05070D";
    private static final String SIDEBAR = "#080B12";
    private static final String CARD = "#0C101A";
    private static final String PURPLE = "#7C3AED";
    private static final String LIGHT_PURPLE = "#A855F7";
    private static final String BORDER = "#29223D";
    private static final String TEXT = "#E7E7EF";
    private static final String MUTED = "#858A9A";
    private static final String RED = "#FF3D61";

    // ================= EASY TO CHANGE WINDOW SIZE =================
    // Change these values whenever you want a different Scene size.
    private static final double SCENE_WIDTH = 1600;
    private static final double SCENE_HEIGHT = 900;
    private static final double MIN_WIDTH = 1200;
    private static final double MIN_HEIGHT = 700;

    private final GridPane auctionGrid = new GridPane();
    private final TextField search = new TextField();
    private final ComboBox<String> category = new ComboBox<>();
    private final ComboBox<String> location = new ComboBox<>();
    private final ComboBox<String> price = new ComboBox<>();
    private final ComboBox<String> saleType = new ComboBox<>();

    private Label resultCountLabel;
    private Label emptyResultsLabel;

    // Search suggestions dropdown
    private Popup searchPopup;
    private ListView<String> searchSuggestions;

    @Override
    public void start(Stage stage) {

        BorderPane root = new BorderPane();

        root.setStyle(
                "-fx-background-color:" + BG + ";" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;"
        );

        root.setLeft(createSidebar());
        root.setCenter(createMain());

        // Same Scene and Stage size as BuyerDashboard
        Scene scene = new Scene(root, SCENE_WIDTH, SCENE_HEIGHT);

        stage.setTitle("Auctiz - Buyer Explore");
        stage.setScene(scene);

        // Global typography: Montserrat + Bold.
        String fontCss =
                ".root, .label, .button, .text-field, .combo-box, " +
                ".list-cell, .check-box, .radio-button, .tooltip {" +
                "    -fx-font-family: Montserrat;" +
                "    -fx-font-weight: bold;" +
                "}";

        scene.getStylesheets().add(
                "data:text/css," +
                java.net.URLEncoder.encode(
                        fontCss,
                        java.nio.charset.StandardCharsets.UTF_8
                )
        );

        // Apply the custom dark-purple dropdown design to all filter ComboBoxes.
        applyComboBoxDropdownStyle(scene);

        stage.setMinWidth(MIN_WIDTH);
        stage.setMinHeight(MIN_HEIGHT);

        // Open in the same full desktop layout
        stage.setMaximized(true);

        stage.show();
    }

    // ================= SIDEBAR =================

    private VBox createSidebar() {

        VBox side = new VBox();

        side.setPrefWidth(254);
        side.setMinWidth(254);
        side.setMaxWidth(254);

        side.setPadding(
                new Insets(26, 14, 18, 15)
        );

        side.setStyle(
                "-fx-background-color:" + SIDEBAR + ";" +
                "-fx-border-color:#171B28;" +
                "-fx-border-width:0 1 0 0;"
        );

        // ---------------- AUCTIZ BRAND ----------------

        // ---------------- AUCTIZ LOGO ----------------

        HBox logoBox = new HBox();

        logoBox.setAlignment(
                Pos.CENTER_LEFT
        );

        logoBox.setPadding(
                new Insets(0, 0, 28, 4)
        );

        javafx.scene.image.ImageView logoView =
                new javafx.scene.image.ImageView();

        try {

            javafx.scene.image.Image logoImage =
                    new javafx.scene.image.Image(
                            getClass().getResourceAsStream(
                                    "/asset/logo/MainLogo.png"
                            )
                    );

            logoView.setImage(logoImage);

        } catch (Exception e) {

            System.err.println(
                    "Auctiz logo not found: " +
                    "/asset/logo/auctiz_dashboard_logo_exact.png"
            );
        }

        logoView.setFitWidth(154);
        logoView.setFitHeight(48);
        logoView.setPreserveRatio(true);

        logoBox.getChildren().add(
                logoView
        );

        VBox menu = new VBox(8);

        menu.getChildren().addAll(
                menuButton("⌂", "Home", false),
                menuButton("⌕", "Explore", true),
                menuButton("◇", "My Activity", false),
                menuButton("▣", "Wallet", false),
                menuButton("●", "Profile", false)
        );

        Region spacer = new Region();

        VBox.setVgrow(
                spacer,
                Priority.ALWAYS
        );

        side.getChildren().addAll(
                logoBox,
                menu,
                spacer,
                menuButton("↪", "Logout", false)
        );

        return side;
    }

    private Button menuButton(
            String icon,
            String name,
            boolean active
    ) {

        Button button = new Button();

        button.setPrefWidth(224);
        button.setMinWidth(224);
        button.setMaxWidth(224);

        button.setPrefHeight(52);
        button.setMinHeight(52);
        button.setMaxHeight(52);

        button.setAlignment(Pos.CENTER_LEFT);
        button.setPadding(
                new Insets(0, 14, 0, 13)
        );

        Label iconLabel = new Label(icon);

        iconLabel.setPrefWidth(22);
        iconLabel.setAlignment(Pos.CENTER);

        iconLabel.setStyle(
                "-fx-text-fill:" +
                (active ? "white" : "#8B93A7") + ";" +
                "-fx-font-family:Montserrat;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;"
        );

        Label text = new Label(name);

        text.setStyle(
                "-fx-text-fill:" +
                (active ? "white" : "#A5ACBC") + ";" +
                "-fx-font-family:Montserrat;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;"
        );

        HBox box = new HBox(
                13,
                iconLabel,
                text
        );

        box.setAlignment(Pos.CENTER_LEFT);

        button.setGraphic(box);

        if (active) {

            button.setStyle(
                    "-fx-background-color:" + PURPLE + ";" +
                    "-fx-background-radius:9;" +
                    "-fx-border-color:#A855F7;" +
                    "-fx-border-width:1;" +
                    "-fx-border-radius:9;" +
                    "-fx-cursor:hand;"
            );

        } else {

            button.setStyle(
                    "-fx-background-color:transparent;" +
                    "-fx-background-radius:9;" +
                    "-fx-cursor:hand;"
            );

            button.setOnMouseEntered(
                    e -> button.setStyle(
                            "-fx-background-color:#101522;" +
                            "-fx-background-radius:9;" +
                            "-fx-cursor:hand;"
                    )
            );

            button.setOnMouseExited(
                    e -> button.setStyle(
                            "-fx-background-color:transparent;" +
                            "-fx-background-radius:9;" +
                            "-fx-cursor:hand;"
                    )
            );
        }

        return button;
    }

    // ================= MAIN =================

private BorderPane createMain() {

        BorderPane main = new BorderPane();

        main.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        main.setMinWidth(0);
        main.setMaxWidth(Double.MAX_VALUE);

        main.setTop(createTopBar());
        main.setCenter(createExploreContent());

        return main;
    }

    // ================= TOP BAR =================

    // ================= BUYER DASHBOARD TOP BAR =================

    private HBox createTopBar() {

        HBox top = new HBox(18);

        top.setPrefHeight(80);
        top.setMinHeight(80);
        top.setMaxHeight(80);

        top.setPadding(
                new Insets(17, 22, 17, 28)
        );

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        top.setStyle(
                "-fx-background-color:" + BG + ";" +
                "-fx-border-color:#1B1F2C;" +
                "-fx-border-width:0 0 1 0;"
        );

        // ---------------- SEARCH ----------------

        search.setPromptText(
                "Search assets, auctions..."
        );

        search.setPrefWidth(490);
        search.setMinWidth(420);
        search.setPrefHeight(44);

        search.setStyle(
                "-fx-background-color:#0C101A;" +
                "-fx-text-fill:white;" +
                "-fx-prompt-text-fill:#858A9A;" +
                "-fx-border-color:#29223D;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:12px;" +
                "-fx-padding:0 14;"
        );

        // Search only shows matching products in the dropdown.
        // The auction products/cards below are never hidden or changed.
        createSearchSuggestions();

        search.textProperty().addListener(
                (obs, oldValue, newValue) -> {

                    String query =
                            newValue == null
                                    ? ""
                                    : newValue.trim().toLowerCase();

                    // IMPORTANT:
                    // Do not filter, hide, remove or rearrange auction cards.
                    // The complete product grid always stays visible.
                    updateSearchSuggestions(query);
                }
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        // ---------------- LOCATION ----------------

        Button locationButton =
                new Button("⌖  Pune, MH");

        locationButton.setPrefHeight(42);
        locationButton.setMinWidth(105);

        locationButton.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:#E7E7EF;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:7;" +
                "-fx-cursor:hand;"
        );

        locationButton.setOnMouseEntered(
                e -> locationButton.setStyle(
                        "-fx-background-color:#111622;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                        "-fx-font-size:12px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:7;" +
                        "-fx-cursor:hand;"
                )
        );

        locationButton.setOnMouseExited(
                e -> locationButton.setStyle(
                        "-fx-background-color:transparent;" +
                        "-fx-text-fill:#E7E7EF;" +
                        "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                        "-fx-font-size:12px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:7;" +
                        "-fx-cursor:hand;"
                )
        );

        locationButton.setOnAction(
                e -> showLocationDialog(locationButton)
        );

        // ---------------- NOTIFICATION ----------------

        StackPane notification =
                notification();

        // ---------------- WALLET ----------------

        Button wallet =
                new Button("▣  ₹25,430");

        wallet.setPrefWidth(98);
        wallet.setPrefHeight(42);

        wallet.setStyle(
                "-fx-background-color:#0C101A;" +
                "-fx-text-fill:#E7E7EF;" +
                "-fx-border-color:#29223D;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:7;" +
                "-fx-background-radius:7;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        wallet.setOnAction(
                e -> showWalletDialog(wallet)
        );

        // ---------------- PROFILE ----------------

        Circle circle =
                new Circle(
                        21,
                        Color.web(PURPLE)
                );

        Label letter =
                new Label("S");

        letter.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-weight:bold;" +
                "-fx-font-size:13px;"
        );

        StackPane profile =
                new StackPane(
                        circle,
                        letter
                );

        profile.setPrefSize(42, 42);

        profile.setStyle(
                "-fx-cursor:hand;"
        );

        profile.setOnMouseClicked(
                e -> showProfileDialog(profile)
        );

        top.getChildren().addAll(
                search,
                spacer,
                locationButton,
                notification,
                wallet,
                profile
        );

        return top;
    }

    // ================= SEARCH SUGGESTIONS =================

    private void createSearchSuggestions() {

        searchSuggestions = new ListView<>();
        searchSuggestions.setPrefHeight(0);
        searchSuggestions.setMaxHeight(250);
        searchSuggestions.setFocusTraversable(false);

        searchSuggestions.setStyle(
                "-fx-background-color:#0B0F18;" +
                "-fx-control-inner-background:#0B0F18;" +
                "-fx-border-color:#29223D;" +
                "-fx-border-width:1;" +
                "-fx-background-radius:8;" +
                "-fx-border-radius:8;" +
                "-fx-padding:4;"
        );

        searchSuggestions.setCellFactory(
                list -> new ListCell<String>() {

                    {
                        setPrefHeight(42);
                        setStyle(
                                "-fx-background-color:transparent;" +
                                "-fx-text-fill:#E7E7EF;" +
                                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                                "-fx-font-size:11px;" +
                                "-fx-padding:0 12;" +
                                "-fx-cursor:hand;"
                        );
                    }

                    @Override
                    protected void updateItem(
                            String item,
                            boolean empty
                    ) {
                        super.updateItem(item, empty);

                        if (empty || item == null) {

                            setText(null);
                            setStyle(
                                    "-fx-background-color:transparent;"
                            );

                        } else {

                            setText(item);

                            setStyle(
                                    "-fx-background-color:transparent;" +
                                    "-fx-text-fill:#E7E7EF;" +
                                    "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                                    "-fx-font-size:11px;" +
                                    "-fx-padding:0 12;" +
                                    "-fx-cursor:hand;"
                            );
                        }
                    }
                }
        );

        searchSuggestions.setOnMouseEntered(
                e -> {
                    // Keep the suggestion popup visible while hovering.
                }
        );

        searchSuggestions.setOnMouseClicked(
                e -> {

                    String selected =
                            searchSuggestions.getSelectionModel()
                                    .getSelectedItem();

                    if (selected != null) {

                        search.setText(selected);
                        search.positionCaret(
                                search.getText().length()
                        );

                        searchPopup.hide();
                    }
                }
        );

        searchPopup = new Popup();

        VBox panel = new VBox();

        panel.setPrefWidth(490);
        panel.setMaxWidth(490);
        panel.setStyle(
                "-fx-background-color:#0B0F18;" +
                "-fx-background-radius:8;" +
                "-fx-border-color:#29223D;" +
                "-fx-border-radius:8;" +
                "-fx-border-width:1;"
        );

        panel.getChildren().add(searchSuggestions);

        searchPopup.getContent().add(panel);
        searchPopup.setAutoHide(true);
        searchPopup.setHideOnEscape(true);

        search.focusedProperty().addListener(
                (obs, oldValue, focused) -> {

                    if (!focused) {
                        // Give the ListView click time to complete.
                        javafx.application.Platform.runLater(
                                () -> {
                                    if (searchPopup != null &&
                                            searchPopup.isShowing()) {
                                        searchPopup.hide();
                                    }
                                }
                        );
                    }
                }
        );
    }

    private void updateSearchSuggestions(String query) {

        if (searchPopup == null ||
                searchSuggestions == null) {
            return;
        }

        searchSuggestions.getItems().clear();

        if (query.isEmpty()) {
            searchPopup.hide();
            return;
        }

        // Even ONE character is enough to show matching products.
        // Example:
        // "b" -> BMW X1 2021
        // "i" -> iPhone 16 Pro
        // "c" -> Canon EOS 2000, CNC Machine
        // The product cards themselves are never changed.
        auctionGrid.setAlignment(Pos.TOP_LEFT);

        for (Node node : auctionGrid.getChildren()) {

            if (!(node instanceof VBox)) {
                continue;
            }

            VBox card = (VBox) node;

            Object rawItem =
                    card.getProperties().get("auctionItem");

            if (!(rawItem instanceof String[])) {
                continue;
            }

            String[] item = (String[]) rawItem;

            String productName =
                    item[0] == null
                            ? ""
                            : item[0].toLowerCase();

            String searchable =
                    (
                            item[0] + " " +
                            item[1] + " " +
                            item[2] + " " +
                            item[3] + " " +
                            item[4]
                    ).toLowerCase();

            // Match from the product name OR its searchable information.
            if ((productName.contains(query) ||
                    searchable.contains(query)) &&
                    !searchSuggestions.getItems()
                            .contains(item[0])) {

                searchSuggestions.getItems().add(item[0]);
            }
        }

        if (searchSuggestions.getItems().isEmpty()) {
            searchPopup.hide();
            return;
        }

        // Show all matching products in the dropdown.
        int count = searchSuggestions.getItems().size();

        searchSuggestions.setPrefHeight(
                Math.min(
                        300,
                        count * 42 + 8
                )
        );

        if (!searchPopup.isShowing() &&
                search.getScene() != null) {

            javafx.geometry.Bounds bounds =
                    search.localToScreen(
                            search.getBoundsInLocal()
                    );

            searchPopup.show(
                    search,
                    bounds.getMinX(),
                    bounds.getMaxY() + 5
            );

        } else if (searchPopup.isShowing()) {

            javafx.geometry.Bounds bounds =
                    search.localToScreen(
                            search.getBoundsInLocal()
                    );

            searchPopup.setX(
                    bounds.getMinX()
            );

            searchPopup.setY(
                    bounds.getMaxY() + 5
            );
        }
    }

    // ================= DASHBOARD-STYLE NOTIFICATION =================

    private StackPane notification() {

        StackPane notification = new StackPane();

        notification.setPrefSize(42, 42);
        notification.setMinSize(42, 42);
        notification.setMaxSize(42, 42);

        // Same circular notification button as BuyerDashboard.
        Circle buttonBackground =
                new Circle(
                        19,
                        Color.web("#0D111C")
                );

        buttonBackground.setStroke(
                Color.web(BORDER)
        );

        buttonBackground.setStrokeWidth(1);

        // Proper vector bell icon.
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

        // Same red unread badge.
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
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:8px;" +
                "-fx-font-weight:bold;"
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

        notification.getChildren().addAll(
                buttonBackground,
                bell,
                badge
        );

        // --------------------------------------------------------
        // Dashboard-style dropdown.
        // This is a Popup, not a new Scene or Stage.
        // --------------------------------------------------------

        Popup popup = new Popup();

        VBox notificationPanel =
                new VBox(0);

        notificationPanel.setPrefWidth(330);
        notificationPanel.setMaxWidth(330);

        notificationPanel.setStyle(
                "-fx-background-color:#0B0F18;" +
                "-fx-background-radius:10;" +
                "-fx-border-color:#29223D;" +
                "-fx-border-radius:10;" +
                "-fx-border-width:1;"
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
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;"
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
                "-fx-text-fill:#C084FC;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;"
        );

        header.getChildren().addAll(
                title,
                headerSpacer,
                unread
        );

        // Notification rows — same information style as Dashboard.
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
                "-fx-text-fill:#A855F7;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        viewAll.setOnMouseEntered(
                e -> viewAll.setStyle(
                        "-fx-text-fill:#C084FC;" +
                        "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                        "-fx-font-size:11px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-cursor:hand;"
                )
        );

        viewAll.setOnMouseExited(
                e -> viewAll.setStyle(
                        "-fx-text-fill:#A855F7;" +
                        "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                        "-fx-font-size:11px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-cursor:hand;"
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

        // Click = open/close the dropdown.
        notification.setOnMouseClicked(
                e -> {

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

                    e.consume();
                }
        );

        // Same small hover animation as Dashboard.
        notification.setOnMouseEntered(
                e -> {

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
                }
        );

        notification.setOnMouseExited(
                e -> {

                    buttonBackground.setFill(
                            Color.web("#0D111C")
                    );

                    buttonBackground.setStroke(
                            Color.web(BORDER)
                    );

                    bell.setStroke(Color.WHITE);

                    ScaleTransition scale =
                            new ScaleTransition(
                                    Duration.millis(130),
                                    notification
                            );

                    scale.setToX(1.0);
                    scale.setToY(1.0);
                    scale.play();
                }
        );

        return notification;
    }

    private VBox createNotificationRow(
            String title,
            String message,
            String time
    ) {

        VBox row =
                new VBox(3);

        row.setPadding(
                new Insets(10, 14, 10, 14)
        );

        row.setMaxWidth(
                Double.MAX_VALUE
        );

        row.setStyle(
                "-fx-background-color:#0B0F18;" +
                "-fx-cursor:hand;"
        );

        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill:#E7E7EF;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;"
        );

        Label messageLabel =
                new Label(message);

        messageLabel.setStyle(
                "-fx-text-fill:#858A9A;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:9px;"
        );

        Label timeLabel =
                new Label(time);

        timeLabel.setStyle(
                "-fx-text-fill:#6F7484;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:8px;"
        );

        row.getChildren().addAll(
                titleLabel,
                messageLabel,
                timeLabel
        );

        row.setOnMouseEntered(
                e -> row.setStyle(
                        "-fx-background-color:#121827;" +
                        "-fx-cursor:hand;"
                )
        );

        row.setOnMouseExited(
                e -> row.setStyle(
                        "-fx-background-color:#0B0F18;" +
                        "-fx-cursor:hand;"
                )
        );

        return row;
    }

    // ================= TOP BAR ACTIONS =================

    private Popup createDashboardPopup(
            Region owner,
            double width
    ) {

        Popup popup = new Popup();

        VBox panel = new VBox();

        panel.setPrefWidth(width);
        panel.setMaxWidth(width);

        panel.setStyle(
                "-fx-background-color:#0B0F18;" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:10;"
        );

        javafx.scene.effect.DropShadow shadow =
                new javafx.scene.effect.DropShadow();

        shadow.setRadius(18);
        shadow.setOffsetY(6);
        shadow.setColor(
                Color.color(0, 0, 0, 0.45)
        );

        panel.setEffect(shadow);

        popup.getContent().add(panel);

        popup.setAutoHide(true);
        popup.setHideOnEscape(true);

        return popup;
    }

    private Label popupTitle(
            String text
    ) {

        Label label =
                new Label(text);

        label.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;"
        );

        return label;
    }

    private Button popupOption(
            String text
    ) {

        Button button =
                new Button(text);

        button.setMaxWidth(
                Double.MAX_VALUE
        );

        button.setAlignment(
                Pos.CENTER_LEFT
        );

        button.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:#E7E7EF;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:10px;" +
                "-fx-background-radius:6;" +
                "-fx-padding:9 10;" +
                "-fx-cursor:hand;"
        );

        button.setOnMouseEntered(
                e -> button.setStyle(
                        "-fx-background-color:#121827;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                        "-fx-font-size:10px;" +
                        "-fx-background-radius:6;" +
                        "-fx-padding:9 10;" +
                        "-fx-cursor:hand;"
                )
        );

        button.setOnMouseExited(
                e -> button.setStyle(
                        "-fx-background-color:transparent;" +
                        "-fx-text-fill:#E7E7EF;" +
                        "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                        "-fx-font-size:10px;" +
                        "-fx-background-radius:6;" +
                        "-fx-padding:9 10;" +
                        "-fx-cursor:hand;"
                )
        );

        return button;
    }

    private void showLocationDialog(Button locationButton) {

        Popup popup = new Popup();

        VBox panel = new VBox(4);

        panel.setPrefWidth(238);
        panel.setMinWidth(238);
        panel.setMaxWidth(238);

        panel.setPadding(
                new Insets(16, 12, 14, 12)
        );

        panel.setStyle(
                "-fx-background-color:#0B0F18;" +
                "-fx-background-radius:12;" +
                "-fx-border-color:#29223D;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:12;"
        );

        DropShadow shadow = new DropShadow();
        shadow.setRadius(18);
        shadow.setOffsetY(6);
        shadow.setColor(
                Color.color(0, 0, 0, 0.45)
        );

        panel.setEffect(shadow);

        Label title =
                new Label("Select Location");

        title.setPadding(
                new Insets(0, 8, 8, 8)
        );

        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;"
        );

        VBox locations =
                new VBox(2);

        String[] places = {
                "Pune, MH",
                "Mumbai, MH",
                "Nagpur, MH",
                "Nashik, MH",
                "Delhi, DL",
                "Bengaluru, KA"
        };

        for (String place : places) {

            Button option =
                    new Button(place);

            option.setMaxWidth(
                    Double.MAX_VALUE
            );

            option.setPrefHeight(40);

            option.setAlignment(
                    Pos.CENTER_LEFT
            );

            option.setPadding(
                    new Insets(0, 12, 0, 12)
            );

            option.setStyle(
                    "-fx-background-color:transparent;" +
                    "-fx-text-fill:#B8BDCA;" +
                    "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                    "-fx-font-size:13px;" +
                    "-fx-background-radius:6;" +
                    "-fx-cursor:hand;"
            );

            option.setOnMouseEntered(
                    e -> option.setStyle(
                            "-fx-background-color:#151A27;" +
                            "-fx-text-fill:white;" +
                            "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                            "-fx-font-size:13px;" +
                            "-fx-background-radius:6;" +
                            "-fx-cursor:hand;"
                    )
            );

            option.setOnMouseExited(
                    e -> option.setStyle(
                            "-fx-background-color:transparent;" +
                            "-fx-text-fill:#B8BDCA;" +
                            "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                            "-fx-font-size:13px;" +
                            "-fx-background-radius:6;" +
                            "-fx-cursor:hand;"
                    )
            );

            option.setOnAction(
                    e -> {
                        locationButton.setText(
                                "⌖  " + place
                        );

                        popup.hide();
                    }
            );

            locations.getChildren().add(
                    option
            );
        }

        panel.getChildren().addAll(
                title,
                locations
        );

        popup.getContent().add(panel);

        popup.setAutoHide(true);
        popup.setHideOnEscape(true);

        javafx.geometry.Bounds bounds =
                locationButton.localToScreen(
                        locationButton.getBoundsInLocal()
                );

        double x =
                bounds.getMinX();

        double y =
                bounds.getMaxY() + 8;

        popup.show(
                locationButton,
                x,
                y
        );
    }

    private void showBelow(
            Popup popup,
            Region owner,
            double width
    ) {

        javafx.geometry.Bounds bounds =
                owner.localToScreen(
                        owner.getBoundsInLocal()
                );

        double x =
                bounds.getMaxX() - width;

        double y =
                bounds.getMaxY() + 8;

        popup.show(
                owner,
                x,
                y
        );
    }



    private void showWalletDialog(Button owner) {

        Popup popup =
                createDashboardPopup(
                        owner,
                        260
                );

        VBox panel =
                (VBox) popup.getContent().get(0);

        panel.setPadding(
                new Insets(15)
        );

        Label title =
                popupTitle("Wallet");

        Label balance =
                new Label("₹25,430");

        balance.setStyle(
                "-fx-text-fill:#C084FC;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:23px;" +
                "-fx-font-weight:bold;"
        );

        Label available =
                new Label("Available Balance");

        available.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:9px;"
        );

        Button addMoney =
                popupOption("+  Add Money");

        Button history =
                popupOption("▣  Transaction History");

        panel.getChildren().addAll(
                title,
                balance,
                available,
                new Separator(),
                addMoney,
                history
        );

        showBelow(
                popup,
                owner,
                260
        );
    }

    private void showProfileDialog(StackPane owner) {

        Popup popup =
                createDashboardPopup(
                        owner,
                        240
                );

        VBox panel =
                (VBox) popup.getContent().get(0);

        panel.setPadding(
                new Insets(15)
        );

        HBox user =
                new HBox(10);

        user.setAlignment(
                Pos.CENTER_LEFT
        );

        Circle avatar =
                new Circle(
                        20,
                        Color.web(PURPLE)
                );

        Label initial =
                new Label("S");

        initial.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
        );

        StackPane avatarBox =
                new StackPane(
                        avatar,
                        initial
                );

        VBox details =
                new VBox(2);

        Label name =
                new Label("Sakshi");

        name.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );

        Label role =
                new Label("Buyer Account");

        role.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:9px;"
        );

        details.getChildren().addAll(
                name,
                role
        );

        user.getChildren().addAll(
                avatarBox,
                details
        );

        Button profile =
                popupOption("●  Profile");

        Button settings =
                popupOption("⚙  Settings");

        Button logout =
                popupOption("↪  Logout");

        panel.getChildren().addAll(
                user,
                new Separator(),
                profile,
                settings,
                logout
        );

        showBelow(
                popup,
                owner,
                240
        );
    }

    // ================= EXPLORE CONTENT =================

    private ScrollPane createExploreContent() {

        final double LEFT_RIGHT_PADDING = 28;

        VBox content = new VBox(15);

        content.setPadding(
                new Insets(24, LEFT_RIGHT_PADDING, 32, LEFT_RIGHT_PADDING)
        );

        content.setFillWidth(true);
        content.setMinWidth(0);
        content.setMaxWidth(Double.MAX_VALUE);

        content.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        // ================= HEADER =================

        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);
        header.setMaxWidth(Double.MAX_VALUE);

        VBox heading = new VBox(2);

        Label title = new Label("Explore Auctions");

        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:22px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle = new Label(
                "Discover vehicles, property, electronics and more"
        );

        subtitle.setStyle(
                "-fx-text-fill:#858A9A;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:11px;"
        );

        heading.getChildren().addAll(title, subtitle);

        Region headerSpace = new Region();
        HBox.setHgrow(headerSpace, Priority.ALWAYS);

        Label live = new Label("• LIVE AUCTIONS");

        live.setStyle(
                "-fx-text-fill:#C084FC;" +
                "-fx-background-color:#160D27;" +
                "-fx-border-color:#3B2160;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:14;" +
                "-fx-background-radius:14;" +
                "-fx-padding:6 12;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;"
        );

        header.getChildren().addAll(
                heading,
                headerSpace,
                live
        );

        // ================= FILTERS =================

        HBox filterRow = createFilterRow();

        // ================= RESULTS =================

        HBox resultRow = new HBox(10);
        resultRow.setAlignment(Pos.CENTER_LEFT);
        resultRow.setMaxWidth(Double.MAX_VALUE);
        resultRow.setPadding(new Insets(4, 0, 2, 0));

        resultCountLabel = new Label("128 Results Found");
        Label result = resultCountLabel;

        result.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );

        Label allAuctions = new Label("All auctions");

        allAuctions.setStyle(
                "-fx-text-fill:#9AA0B1;" +
                "-fx-background-color:#151025;" +
                "-fx-border-color:#30204D;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;" +
                "-fx-padding:5 11;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:9px;"
        );

        Region resultSpace = new Region();
        HBox.setHgrow(resultSpace, Priority.ALWAYS);

        Label sortLabel = new Label("Sort by");

        sortLabel.setStyle(
                "-fx-text-fill:#858A9A;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:10px;"
        );

        ComboBox<String> sortBox = new ComboBox<>();

        sortBox.getItems().addAll(
                "Newest",
                "Price: Low",
                "Price: High"
        );

        sortBox.setValue("Newest");
        sortBox.setPrefWidth(140);
        sortBox.setPrefHeight(36);

        styleCombo(sortBox);

        resultRow.getChildren().addAll(
                result,
                allAuctions,
                resultSpace,
                sortLabel,
                sortBox
        );

        // ================= GRID =================

        createCards();

        content.getChildren().addAll(
                header,
                filterRow,
                resultRow,
                auctionGrid
        );

        ScrollPane scroll = new ScrollPane(content);

        scroll.setFitToWidth(true);
        scroll.setFitToHeight(false);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scroll.setPannable(false);

        // Keep the ScrollPane and its viewport dark.
        // JavaFX otherwise shows a white viewport when the content
        // does not fill the entire available height.
        scroll.setStyle(
                "-fx-background-color:" + BG + ";" +
                "-fx-background:" + BG + ";" +
                "-fx-border-color:transparent;" +
                "-fx-padding:0;"
        );

        content.setStyle(
                "-fx-background-color:" + BG + ";" +
                "-fx-background:" + BG + ";"
        );

        /*
         * IMPORTANT:
         * Bind the content and grid to the actual ScrollPane viewport.
         * This makes four cards fill the available Dashboard width.
         * No hard-coded 1500px card area.
         */
        content.prefWidthProperty().bind(
                Bindings.createDoubleBinding(
                        () -> scroll.getViewportBounds().getWidth(),
                        scroll.viewportBoundsProperty()
                )
        );

        auctionGrid.prefWidthProperty().bind(
                Bindings.createDoubleBinding(
                        () -> scroll.getViewportBounds().getWidth()
                                - (LEFT_RIGHT_PADDING * 2),
                        scroll.viewportBoundsProperty()
                )
        );

        auctionGrid.minWidthProperty().bind(
                auctionGrid.prefWidthProperty()
        );

        // Apply the professional purple scrollbar.
        installExploreScrollBarStyle(scroll);

        // Explicitly style the ScrollPane viewport so no white area appears.
        String viewportCss =
                ".scroll-pane {" +
                "    -fx-background-color: " + BG + ";" +
                "    -fx-background: " + BG + ";" +
                "}" +
                ".scroll-pane > .viewport {" +
                "    -fx-background-color: " + BG + ";" +
                "}" +
                ".scroll-pane .corner {" +
                "    -fx-background-color: " + BG + ";" +
                "}";

        scroll.getStylesheets().add(
                "data:text/css," +
                java.net.URLEncoder.encode(
                        viewportCss,
                        java.nio.charset.StandardCharsets.UTF_8
                )
        );

        return scroll;
    }

    private void installExploreScrollBarStyle(
            ScrollPane scroll
    ) {

        String css =
                ".scroll-bar:vertical {" +
                "    -fx-background-color: transparent;" +
                "    -fx-pref-width: 9px;" +
                "    -fx-padding: 2px;" +
                "}" +
                ".scroll-bar:vertical .track {" +
                "    -fx-background-color: #080B12;" +
                "    -fx-background-radius: 8px;" +
                "}" +
                ".scroll-bar:vertical .thumb {" +
                "    -fx-background-color: #6D35D9;" +
                "    -fx-background-radius: 8px;" +
                "}" +
                ".scroll-bar:vertical .thumb:hover {" +
                "    -fx-background-color: #A855F7;" +
                "}" +
                ".scroll-bar .increment-button," +
                ".scroll-bar .decrement-button {" +
                "    -fx-background-color: transparent;" +
                "    -fx-padding: 0;" +
                "}" +
                ".scroll-bar .increment-arrow," +
                ".scroll-bar .decrement-arrow {" +
                "    -fx-shape: \"\";" +
                "    -fx-padding: 0;" +
                "}";

        javafx.scene.Scene scene = scroll.getScene();

        if (scene != null) {
            scene.getStylesheets().add(
                    "data:text/css," +
                    java.net.URLEncoder.encode(
                            css,
                            java.nio.charset.StandardCharsets.UTF_8
                    )
            );
        } else {
            scroll.sceneProperty().addListener(
                    (obs, oldScene, newScene) -> {

                        if (newScene != null) {

                            newScene.getStylesheets().add(
                                    "data:text/css," +
                                    java.net.URLEncoder.encode(
                                            css,
                                            java.nio.charset.StandardCharsets.UTF_8
                                    )
                            );
                        }
                    }
            );
        }
    }


    // ================= FILTERS =================

    private HBox createFilterRow() {

        HBox row = new HBox(14);

        row.setAlignment(Pos.BOTTOM_LEFT);
        row.setMaxWidth(Double.MAX_VALUE);
        row.setFillHeight(true);
        row.setPadding(new Insets(2, 0, 4, 0));

        category.getItems().setAll(
                "All",
                "Vehicles",
                "Property",
                "Electronics",
                "Jewelry",
                "Watches",
                "Machinery"
        );

        location.getItems().setAll(
                "Pune",
                "Mumbai",
                "Delhi",
                "Nagpur",
                "All"
        );

        price.getItems().setAll(
                "All",
                "Under ₹50K",
                "₹50K - ₹1L",
                "₹1L - ₹10L",
                "Above ₹10L"
        );

        saleType.getItems().setAll(
                "All",
                "Live",
                "Ending Soon"
        );

        category.setValue("All");
        location.setValue("Pune");
        price.setValue("All");
        saleType.setValue("All");

        category.setPrefWidth(180);
        location.setPrefWidth(180);
        price.setPrefWidth(180);
        saleType.setPrefWidth(180);

        category.setMaxWidth(Double.MAX_VALUE);
        location.setMaxWidth(Double.MAX_VALUE);
        price.setMaxWidth(Double.MAX_VALUE);
        saleType.setMaxWidth(Double.MAX_VALUE);

        category.setPrefHeight(36);
        location.setPrefHeight(36);
        price.setPrefHeight(36);
        saleType.setPrefHeight(36);

        styleCombo(category);
        styleCombo(location);
        styleCombo(price);
        styleCombo(saleType);

        Label c = smallLabel("CATEGORY");
        Label l = smallLabel("LOCATION");
        Label p = smallLabel("PRICE RANGE");
        Label s = smallLabel("SALE TYPE");

        VBox categoryBox =
                filterGroup(c, category);

        VBox locationBox =
                filterGroup(l, location);

        VBox priceBox =
                filterGroup(p, price);

        VBox saleBox =
                filterGroup(s, saleType);

        HBox.setHgrow(categoryBox, Priority.ALWAYS);
        HBox.setHgrow(locationBox, Priority.ALWAYS);
        HBox.setHgrow(priceBox, Priority.ALWAYS);
        HBox.setHgrow(saleBox, Priority.ALWAYS);

        Button filter =
                new Button("FILTER");

        filter.setPrefHeight(38);
        filter.setPrefWidth(108);

        filter.setStyle(
                "-fx-background-color:" + PURPLE + ";" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:7;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        filter.setOnMouseEntered(
                e -> filter.setStyle(
                        "-fx-background-color:" +
                        LIGHT_PURPLE + ";" +
                        "-fx-text-fill:white;" +
                        "-fx-background-radius:7;" +
                        "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                        "-fx-font-size:10px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-cursor:hand;"
                )
        );

        filter.setOnMouseExited(
                e -> filter.setStyle(
                        "-fx-background-color:" +
                        PURPLE + ";" +
                        "-fx-text-fill:white;" +
                        "-fx-background-radius:7;" +
                        "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                        "-fx-font-size:10px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-cursor:hand;"
                )
        );

        // Apply the selected filters when FILTER is clicked.
        filter.setOnAction(
                e -> applyAuctionFilters()
        );

        row.getChildren().addAll(
                categoryBox,
                locationBox,
                priceBox,
                saleBox,
                filter
        );

        return row;
    }


    private VBox filterGroup(
            Label label,
            ComboBox<String> combo
    ) {

        VBox box = new VBox(5);

        box.setFillWidth(true);

        box.getChildren().addAll(
                label,
                combo
        );

        return box;
    }

    private Label smallLabel(String text) {

        Label label = new Label(text);

        label.setStyle(
                "-fx-text-fill:#9CA3B5;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;"
        );

        return label;
    }

    private void styleCombo(
            ComboBox<String> combo
    ) {

        combo.setStyle(
                "-fx-background-color:#0C101A;" +
                "-fx-text-fill:" + TEXT + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:11px;" +
                "-fx-cursor:hand;"
        );

        // Text shown inside the closed ComboBox.
        combo.setButtonCell(
                new ListCell<String>() {

                    {
                        setStyle(
                                "-fx-background-color:transparent;" +
                                "-fx-text-fill:#E7E7EF;" +
                                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                                "-fx-font-size:11px;" +
                                "-fx-padding:0 8;"
                        );
                    }

                    @Override
                    protected void updateItem(
                            String item,
                            boolean empty
                    ) {
                        super.updateItem(item, empty);

                        if (empty || item == null) {
                            setText(null);
                        } else {
                            setText(item);
                        }

                        setStyle(
                                "-fx-background-color:transparent;" +
                                "-fx-text-fill:#E7E7EF;" +
                                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                                "-fx-font-size:11px;" +
                                "-fx-padding:0 8;"
                        );
                    }
                }
        );

        // Each item in the opened dropdown.
        combo.setCellFactory(
                list -> new ListCell<String>() {

                    {
                        setPrefHeight(36);
                    }

                    @Override
                    protected void updateItem(
                            String item,
                            boolean empty
                    ) {
                        super.updateItem(item, empty);

                        if (empty || item == null) {

                            setText(null);

                            setStyle(
                                    "-fx-background-color:#0B0F18;"
                            );

                        } else {

                            setText(item);

                            setStyle(
                                    "-fx-background-color:#0B0F18;" +
                                    "-fx-text-fill:#D8DCE7;" +
                                    "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                                    "-fx-font-size:11px;" +
                                    "-fx-padding:0 12;" +
                                    "-fx-cursor:hand;"
                            );

                            setOnMouseEntered(
                                    e -> setStyle(
                                            "-fx-background-color:#1B1230;" +
                                            "-fx-text-fill:white;" +
                                            "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                                            "-fx-font-size:11px;" +
                                            "-fx-font-weight:bold;" +
                                            "-fx-padding:0 12;" +
                                            "-fx-cursor:hand;"
                                    )
                            );

                            setOnMouseExited(
                                    e -> setStyle(
                                            "-fx-background-color:#0B0F18;" +
                                            "-fx-text-fill:#D8DCE7;" +
                                            "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                                            "-fx-font-size:11px;" +
                                            "-fx-padding:0 12;" +
                                            "-fx-cursor:hand;"
                                    )
                            );
                        }
                    }
                }
        );
    }

    private void applyComboBoxDropdownStyle(
            javafx.scene.Scene scene
    ) {

        String css =
                ".combo-box-popup {" +
                "    -fx-background-color: #0B0F18;" +
                "    -fx-background-radius: 8;" +
                "    -fx-border-color: #29223D;" +
                "    -fx-border-radius: 8;" +
                "    -fx-border-width: 1;" +
                "}" +

                ".combo-box-popup .list-view {" +
                "    -fx-background-color: #0B0F18;" +
                "    -fx-background-radius: 8;" +
                "    -fx-border-color: transparent;" +
                "    -fx-padding: 4;" +
                "}" +

                ".combo-box-popup .list-cell {" +
                "    -fx-background-color: #0B0F18;" +
                "    -fx-text-fill: #D8DCE7;" +
                "    -fx-font-family: Montserrat;" +
                "    -fx-font-size: 11px;" +
                "    -fx-padding: 9 12;" +
                "}" +

                ".combo-box-popup .list-cell:hover {" +
                "    -fx-background-color: #1B1230;" +
                "    -fx-text-fill: white;" +
                "}" +

                ".combo-box-popup .list-cell:selected {" +
                "    -fx-background-color: #7C3AED;" +
                "    -fx-text-fill: white;" +
                "}" +

                ".combo-box-popup .scroll-bar:vertical {" +
                "    -fx-background-color: transparent;" +
                "    -fx-pref-width: 7px;" +
                "}" +

                ".combo-box-popup .scroll-bar:vertical .thumb {" +
                "    -fx-background-color: #6D35D9;" +
                "    -fx-background-radius: 8px;" +
                "}" +

                ".combo-box-popup .scroll-bar:vertical .track {" +
                "    -fx-background-color: #080B12;" +
                "    -fx-background-radius: 8px;" +
                "}";

        scene.getStylesheets().add(
                "data:text/css," +
                java.net.URLEncoder.encode(
                        css,
                        java.nio.charset.StandardCharsets.UTF_8
                )
        );
    }

    // ================= FILTER LOGIC =================

    private void applyAuctionFilters() {

        String selectedCategory =
                category.getValue() == null
                        ? "All"
                        : category.getValue();

        String selectedLocation =
                location.getValue() == null
                        ? "All"
                        : location.getValue();

        String selectedPrice =
                price.getValue() == null
                        ? "All"
                        : price.getValue();

        String selectedSaleType =
                saleType.getValue() == null
                        ? "All"
                        : saleType.getValue();

        int visibleCount = 0;

        for (Node node : auctionGrid.getChildren()) {

            if (!(node instanceof VBox)) {
                continue;
            }

            VBox card = (VBox) node;

            Object rawItem =
                    card.getProperties().get("auctionItem");

            if (!(rawItem instanceof String[])) {
                continue;
            }

            String[] item = (String[]) rawItem;

            boolean categoryMatch =
                    matchesCategory(
                            item,
                            selectedCategory
                    );

            boolean locationMatch =
                    matchesLocation(
                            item,
                            selectedLocation
                    );

            boolean priceMatch =
                    matchesPrice(
                            item,
                            selectedPrice
                    );

            boolean saleTypeMatch =
                    matchesSaleType(
                            selectedSaleType
                    );

            boolean show =
                    categoryMatch &&
                    locationMatch &&
                    priceMatch &&
                    saleTypeMatch;

            card.setVisible(show);
            card.setManaged(show);

            if (show) {
                visibleCount++;
            }
        }

        if (resultCountLabel != null) {
            resultCountLabel.setText(
                    visibleCount + " Results Found"
            );
        }
    }

    private boolean matchesCategory(
            String[] item,
            String selected
    ) {

        if ("All".equals(selected)) {
            return true;
        }

        String details =
                (
                        item[0] + " " +
                        item[1] + " " +
                        item[3]
                ).toLowerCase();

        switch (selected) {

            case "Vehicles":
                return details.contains("bmw") ||
                        details.contains("piat") ||
                        details.contains("ford") ||
                        details.contains("motorcycle") ||
                        details.contains("royal enfield") ||
                        details.contains("suv") ||
                        details.contains("sedan");

            case "Property":
                return details.contains("property") ||
                        details.contains("apartment") ||
                        details.contains("bhk");

            case "Electronics":
                return details.contains("iphone") ||
                        details.contains("camera") ||
                        details.contains("canon") ||
                        details.contains("electronics");

            case "Jewelry":
                return details.contains("jewelry") ||
                        details.contains("jewel");

            case "Watches":
                return details.contains("rolex") ||
                        details.contains("watch");

            case "Machinery":
                return details.contains("cnc") ||
                        details.contains("machine") ||
                        details.contains("industrial");

            default:
                return true;
        }
    }

    private boolean matchesLocation(
            String[] item,
            String selected
    ) {

        if ("All".equals(selected)) {
            return true;
        }

        String itemLocation =
                item[4] == null
                        ? ""
                        : item[4].toLowerCase();

        return itemLocation.startsWith(
                selected.toLowerCase()
        );
    }

    private boolean matchesPrice(
            String[] item,
            String selected
    ) {

        if ("All".equals(selected)) {
            return true;
        }

        double amount = parsePrice(item[2]);

        switch (selected) {

            case "Under ₹50K":
                return amount < 50000;

            case "₹50K - ₹1L":
                return amount >= 50000 &&
                        amount <= 100000;

            case "₹1L - ₹10L":
                return amount > 100000 &&
                        amount <= 1000000;

            case "Above ₹10L":
                return amount > 1000000;

            default:
                return true;
        }
    }

    private double parsePrice(String value) {

        if (value == null) {
            return 0;
        }

        try {

            String clean =
                    value.replace("₹", "")
                            .replace(",", "")
                            .trim();

            return Double.parseDouble(clean);

        } catch (NumberFormatException e) {

            return 0;
        }
    }

    private boolean matchesSaleType(
            String selected
    ) {

        // Current sample auction data is marked LIVE.
        if ("All".equals(selected) ||
                "Live".equals(selected)) {
            return true;
        }

        // There are no "Ending Soon" records in the
        // current sample data, so this correctly returns
        // no cards for that selection.
        if ("Ending Soon".equals(selected)) {
            return false;
        }

        return true;
    }

    // ================= AUCTION GRID =================

    private void createCards() {

        auctionGrid.getChildren().clear();

        final double GAP = 14.0;

        auctionGrid.setHgap(20);
        auctionGrid.setVgap(20);
        auctionGrid.setAlignment(Pos.TOP_LEFT);

        auctionGrid.setPadding(
                new Insets(0, 0, 20, 0)
        );

        auctionGrid.setMinWidth(0);
        auctionGrid.setMaxWidth(Double.MAX_VALUE);

        String[][] data = {
                {"BMW X1 2021", "SUV • 2021", "₹12,45,000", "BMW X1", "Pune, MH"},
                {"Piat 1300", "Sedan • 2020", "₹95,000", "PIAT", "Pune, MH"},
                {"iPhone 16 Pro", "128 GB • New", "₹75,000", "IPHONE", "Pune, MH"},
                {"Ford City 2020", "Sedan • Used", "₹4,50,000", "FORD", "Pune, MH"},
                {"Royal Enfield Classic 350", "Motorcycle", "₹1,75,000", "ROYAL ENFIELD", "Pune, MH"},
                {"Canon EOS 2000", "Camera", "₹45,000", "CANON", "Pune, MH"},
                {"Rolex Submariner", "Luxury Watch", "₹3,25,000", "ROLEX", "Pune, MH"},
                {"2 BHK Apartment", "Property • 1200 sq.ft", "₹65,00,000", "PROPERTY", "Pune, MH"},
                {"CNC Machine", "Industrial", "₹12,00,000", "MACHINE", "Pune, MH"}
        };

        for (int i = 0; i < data.length; i++) {

            VBox card = auctionCard(data[i]);

            card.setMinWidth(0);
            card.setMaxWidth(Double.MAX_VALUE);

            GridPane.setHgrow(
                    card,
                    Priority.ALWAYS
            );

            GridPane.setFillWidth(
                    card,
                    true
            );

            auctionGrid.add(
                    card,
                    i % 4,
                    i / 4
            );
        }

        auctionGrid.getColumnConstraints().clear();

        for (int i = 0; i < 4; i++) {

            ColumnConstraints column =
                    new ColumnConstraints();

            // Exact 25% columns.
            // The GridPane itself is bound to the viewport width.
            column.setPercentWidth(25);

            column.setHgrow(
                    Priority.ALWAYS
            );

            column.setFillWidth(true);

            auctionGrid.getColumnConstraints()
                    .add(column);
        }
    }




    private VBox auctionCard(
            String[] item
    ) {

        VBox card = new VBox(7);

        // Store searchable information for this auction card.
        card.getProperties().put(
                "searchText",
                (
                        item[0] + " " +
                        item[1] + " " +
                        item[2] + " " +
                        item[3] + " " +
                        item[4]
                ).toLowerCase()
        );

        // Keep the complete item data for the search suggestions.
        card.getProperties().put("auctionItem", item);

        card.setMinWidth(0);
        card.setPrefWidth(340);
        card.setMaxWidth(340);
        card.setPadding(new Insets(12));

        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;"
        );

        StackPane image =
                new StackPane();

        Rectangle imageBg =
                new Rectangle();

        imageBg.setHeight(168);
        imageBg.setArcWidth(7);
        imageBg.setArcHeight(7);
        imageBg.setFill(
                Color.web("#121722")
        );

        Label imageText =
                new Label(item[3]);

        imageText.setStyle(
                "-fx-text-fill:#626A7B;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
        );

        Label live =
                new Label("● LIVE");

        live.setStyle(
                "-fx-background-color:#32105E;" +
                "-fx-text-fill:#D8B4FE;" +
                "-fx-background-radius:3;" +
                "-fx-padding:3 5;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:7px;" +
                "-fx-font-weight:bold;"
        );

        StackPane.setAlignment(
                live,
                Pos.TOP_LEFT
        );

        StackPane.setMargin(
                live,
                new Insets(6)
        );

        image.setMaxWidth(Double.MAX_VALUE);
        image.setPrefHeight(168);
        image.setMinWidth(0);

        imageBg.widthProperty().bind(
                image.widthProperty()
        );

        image.setMinWidth(0);
        image.setMaxWidth(Double.MAX_VALUE);

        image.getChildren().addAll(
                imageBg,
                imageText,
                live
        );

        // Click the auction image to open the full auction details window.
        image.setOnMouseClicked(
                e -> showAssetDetails(item, image)
        );

        image.setStyle(
                "-fx-cursor:hand;"
        );

        Label name =
                new Label(item[0]);

        name.setMaxWidth(
                Double.MAX_VALUE
        );

        name.setStyle(
                "-fx-text-fill:" + TEXT + ";" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
        );

        Label detail =
                new Label(item[1]);

        detail.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:11px;"
        );

        Label bid =
                new Label(
                        "Current Bid  " + item[2]
                );

        bid.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
        );

        Label time =
                new Label("◷ 00:12:41");

        time.setStyle(
                "-fx-text-fill:#FF3D61;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;"
        );

        Label place =
                new Label("⌖ " + item[4]);

        place.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:10px;"
        );

        Button bidButton =
                new Button("Place Bid");

        bidButton.setPrefWidth(112);
        bidButton.setPrefHeight(38);

        bidButton.setStyle(
                "-fx-background-color:" + PURPLE + ";" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:4;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:8px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        bidButton.setOnMouseEntered(
                e -> bidButton.setStyle(
                        "-fx-background-color:" +
                        LIGHT_PURPLE + ";" +
                        "-fx-text-fill:white;" +
                        "-fx-background-radius:4;" +
                        "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                        "-fx-font-size:8px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-cursor:hand;"
                )
        );

        bidButton.setOnMouseExited(
                e -> bidButton.setStyle(
                        "-fx-background-color:" +
                        PURPLE + ";" +
                        "-fx-text-fill:white;" +
                        "-fx-background-radius:4;" +
                        "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                        "-fx-font-size:8px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-cursor:hand;"
                )
        );

        bidButton.setOnAction(
                e -> showBid(item)
        );

        HBox bottom =
                new HBox(7);

        bottom.setMaxWidth(
                Double.MAX_VALUE
        );

        bottom.setAlignment(
                Pos.CENTER_LEFT
        );

        Region spacer = new Region();
        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        bottom.getChildren().addAll(
                time,
                spacer,
                bidButton
        );

        card.getChildren().addAll(
                image,
                name,
                detail,
                bid,
                place,
                bottom
        );

        VBox.setVgrow(
                image,
                Priority.NEVER
        );

        card.setOnMouseEntered(
                e -> card.setStyle(
                        "-fx-background-color:#111622;" +
                        "-fx-border-color:" + LIGHT_PURPLE + ";" +
                        "-fx-border-radius:5;" +
                        "-fx-background-radius:5;" +
                        "-fx-font-family:Montserrat;-fx-font-weight:bold;"
                )
        );

        card.setOnMouseExited(
                e -> card.setStyle(
                        "-fx-background-color:" + CARD + ";" +
                        "-fx-border-color:" + BORDER + ";" +
                        "-fx-border-radius:5;" +
                        "-fx-background-radius:5;" +
                        "-fx-font-family:Montserrat;-fx-font-weight:bold;"
                )
        );

        return card;
    }

    // ================= AUCTION IMAGE DETAILS =================

    private void showAssetDetails(String[] item, Node sourceNode) {

        Stage detailStage = new Stage();

        detailStage.setTitle("Auctiz - " + item[0]);
        detailStage.initModality(javafx.stage.Modality.WINDOW_MODAL);

        if (sourceNode.getScene() != null &&
                sourceNode.getScene().getWindow() != null) {
            detailStage.initOwner(sourceNode.getScene().getWindow());
        }

        // Exact screenshot size.
        final double WIDTH = 803;
        final double HEIGHT = 654;

        Pane root = new Pane();

        root.setPrefSize(WIDTH, HEIGHT);
        root.setStyle(
                "-fx-background-color:" + BG + ";" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;"
        );

        // =========================================================
        // IMAGE — x: 27, y: 25, width: 313, height: 229
        // =========================================================

        StackPane imagePane = new StackPane();

        Rectangle imageBackground = new Rectangle(
                313,
                229
        );

        imageBackground.setArcWidth(12);
        imageBackground.setArcHeight(12);
        imageBackground.setFill(
                Color.web("#121722")
        );
        imageBackground.setStroke(
                Color.web("#27164F")
        );
        imageBackground.setStrokeWidth(1.5);

        Label imageLabel = new Label(item[3]);

        imageLabel.setStyle(
                "-fx-text-fill:#7B8498;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:30px;" +
                "-fx-font-weight:bold;"
        );

        imagePane.getChildren().addAll(
                imageBackground,
                imageLabel
        );

        imagePane.setPrefSize(313, 229);
        imagePane.setMinSize(313, 229);
        imagePane.setMaxSize(313, 229);
        imagePane.setStyle("-fx-cursor:hand;");

        imagePane.setLayoutX(27);
        imagePane.setLayoutY(25);

        // Clicking the image keeps the same detail window behavior.
        imagePane.setOnMouseClicked(
                e -> showAssetDetails(item, sourceNode)
        );

        // =========================================================
        // TITLE — x: 363, y: 29
        // =========================================================

        Label title = new Label(item[0]);

        title.setLayoutX(363);
        title.setLayoutY(29);

        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:30px;" +
                "-fx-font-weight:bold;"
        );

        // =========================================================
        // SUBTITLE — x: 363, y: 73
        // =========================================================

        Label subtitle = new Label(
                item[1] + "  •  Live"
        );

        subtitle.setLayoutX(363);
        subtitle.setLayoutY(73);

        subtitle.setStyle(
                "-fx-text-fill:#A855F7;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;"
        );

        // =========================================================
        // CURRENT BID — below image
        // =========================================================

        Label currentBidTitle = new Label("CURRENT BID");

        currentBidTitle.setLayoutX(27);
        currentBidTitle.setLayoutY(271);

        currentBidTitle.setStyle(
                "-fx-text-fill:#9CA3B5;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:12px;"
        );

        Label currentBid = new Label(item[2]);

        currentBid.setLayoutX(27);
        currentBid.setLayoutY(292);

        currentBid.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        // =========================================================
        // STATS
        // =========================================================

        VBox categoryBox = detailStat(
                "Category",
                item[1].split("•")[0].trim()
        );

        categoryBox.setLayoutX(27);
        categoryBox.setLayoutY(344);

        VBox auctionBox = detailStat(
                "Auction",
                "Live Auction"
        );

        auctionBox.setLayoutX(125);
        auctionBox.setLayoutY(344);

        VBox timeBox = detailStat(
                "Time Left",
                "00:04:57"
        );

        timeBox.setLayoutX(251);
        timeBox.setLayoutY(344);

        // =========================================================
        // ASSET DETAILS
        // =========================================================

        Label assetTitle = new Label("Asset Details");

        assetTitle.setLayoutX(27);
        assetTitle.setLayoutY(399);

        assetTitle.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;"
        );

        Label assetDetails = new Label(item[1]);

        assetDetails.setLayoutX(27);
        assetDetails.setLayoutY(441);

        assetDetails.setStyle(
                "-fx-text-fill:#B8BDCA;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:14px;"
        );

        // =========================================================
        // DEALER / AGENT INFORMATION
        // x: 27, y: 480, width: 756, height: 74
        // =========================================================

        VBox dealerBox = new VBox(6);

        dealerBox.setPadding(
                new Insets(14)
        );

        dealerBox.setPrefSize(756, 74);
        dealerBox.setMinSize(756, 74);
        dealerBox.setMaxSize(756, 74);

        dealerBox.setLayoutX(27);
        dealerBox.setLayoutY(480);

        dealerBox.setStyle(
                "-fx-background-color:#0F1420;" +
                "-fx-border-color:#29223D;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;"
        );

        Label dealerTitle = new Label(
                "Dealer / Agent Information"
        );

        dealerTitle.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;"
        );

        Label dealerText = new Label(
                "Seller details will appear when the Dealer / Agent adds them."
        );

        dealerText.setStyle(
                "-fx-text-fill:#858A9A;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:12px;"
        );

        dealerBox.getChildren().addAll(
                dealerTitle,
                dealerText
        );

        // =========================================================
        // CLOSE BUTTON — x: 457, y: 573
        // =========================================================

        Button closeButton = new Button("Close");

        closeButton.setPrefSize(125, 54);
        closeButton.setLayoutX(457);
        closeButton.setLayoutY(573);

        closeButton.setStyle(
                "-fx-background-color:#111622;" +
                "-fx-text-fill:#D8DCE7;" +
                "-fx-border-color:#29223D;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:13px;" +
                "-fx-cursor:hand;"
        );

        closeButton.setOnAction(
                e -> detailStage.close()
        );

        // =========================================================
        // PLACE BID BUTTON — x: 595, y: 573
        // =========================================================

        Button placeBidButton = new Button("Place Bid");

        placeBidButton.setPrefSize(188, 54);
        placeBidButton.setLayoutX(595);
        placeBidButton.setLayoutY(573);

        placeBidButton.setStyle(
                "-fx-background-color:" + PURPLE + ";" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:9;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        placeBidButton.setOnMouseEntered(
                e -> placeBidButton.setStyle(
                        "-fx-background-color:" + LIGHT_PURPLE + ";" +
                        "-fx-text-fill:white;" +
                        "-fx-background-radius:9;" +
                        "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-cursor:hand;"
                )
        );

        placeBidButton.setOnMouseExited(
                e -> placeBidButton.setStyle(
                        "-fx-background-color:" + PURPLE + ";" +
                        "-fx-text-fill:white;" +
                        "-fx-background-radius:9;" +
                        "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-cursor:hand;"
                )
        );

        placeBidButton.setOnAction(
                e -> {
                    detailStage.close();
                    showBid(item);
                }
        );

        // Add everything in exact visual order.
        root.getChildren().addAll(
                imagePane,
                title,
                subtitle,
                currentBidTitle,
                currentBid,
                categoryBox,
                auctionBox,
                timeBox,
                assetTitle,
                assetDetails,
                dealerBox,
                closeButton,
                placeBidButton
        );

        Scene detailScene = new Scene(
                root,
                WIDTH,
                HEIGHT
        );

        detailStage.setScene(detailScene);
        detailStage.setResizable(false);

        detailStage.setOnShown(
                e -> detailStage.centerOnScreen()
        );

        detailStage.show();
    }

    private VBox detailStat(
            String labelText,
            String valueText
    ) {

        VBox box = new VBox(4);

        Label label = new Label(labelText);

        label.setStyle(
                "-fx-text-fill:#858A9A;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:11px;"
        );

        Label value = new Label(valueText);

        value.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-family:Montserrat;-fx-font-weight:bold;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
        );

        box.getChildren().addAll(
                label,
                value
        );

        return box;
    }

    private void showBid(String[] item) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle("Auctiz - Place Bid");
        alert.setHeaderText(
                "Place Bid — " + item[0]
        );

        alert.setContentText(
                "Current Bid: " + item[2] +
                "\nLocation: " + item[4]
        );

        alert.showAndWait();
    }
}
