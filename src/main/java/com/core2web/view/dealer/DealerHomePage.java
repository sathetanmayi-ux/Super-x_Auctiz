package com.core2web.view.dealer;

import com.core2web.controller.DealerController;
import com.core2web.model.DealerModel;
import com.core2web.model.UserModel;
import com.core2web.view.Login;
import com.core2web.view.SplashScreen;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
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

public class DealerHomePage {

    private final UserModel user;

    private final DealerController dealerController =
            new DealerController();

    private DealerModel dealerModel;

    private StackPane contentArea;

    private static final String PURPLE = "#3A0750";
    private static final String DARK = "#18051F";

    /*
     * Sidebar navigation items
     *
     * UI is kept exactly as provided by the team.
     */

    private final HBox dashboardItem =
            createNavItem(
                    "\\assets\\icons\\DealerDashboard.png",
                    "Dashboard"
            );

    private final HBox inventoryItem =
            createNavItem(
                    "\\assets\\icons\\Inventory.png",
                    "Manage Inventory"
            );

    private final HBox auctionsItem =
            createNavItem(
                    "\\assets\\icons\\DealerAuction.png",
                    "Manage Auctions"
            );

    private final HBox analyticsItem =
            createNavItem(
                    "\\assets\\icons\\analytics.png",
                    "Analytics"
            );

    private final HBox profileItem =
            createNavItem(
                    "\\assets\\icons\\Profile.png",
                    "Manage Profile"
            );

    private final HBox logoutItem =
            createNavItem(
                    "\\assets\\icons\\logout.png",
                    "Logout"
            );


    /*
     * Constructor
     *
     * User comes from Login.
     * Dealer information is then fetched from Firebase
     * using the user's email.
     */

    public DealerHomePage(UserModel user) {

        this.user = user;

        loadDealer();
    }


    /*
     * Fetch dealer information from backend.
     */

    private void loadDealer() {

        if (user == null) {
            return;
        }

        String email =
                user.getEmail();

        if (email == null ||
                email.isBlank()) {

            return;
        }

        try {

            dealerModel =
                    dealerController
                            .getDealerByEmail(
                                    email
                            );

        } catch (Exception e) {

            e.printStackTrace();

            dealerModel = null;
        }
    }


    /*
     * Main Dealer Scene
     */

    public Scene getDealerScene() {

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" +
                        DARK +
                        ";"
        );


        /*
         * Sidebar
         */

        root.setLeft(
                createSidebar()
        );


        /*
         * Main content area
         */

        contentArea =
                new StackPane();

        contentArea.setStyle(
                "-fx-background-color:" +
                        DARK +
                        ";"
        );

        contentArea.setPadding(
                new Insets(2)
        );

        root.setCenter(
                contentArea
        );


        /*
         * Top bar
         */

        root.setTop(
                createTopBar()
        );


        /*
         * Setup navigation
         */

        setupNavigation();


        /*
         * Open dashboard by default
         */

        showDashboard();


        return new Scene(
                root,
                1500,
                800
        );
    }


    /*
     * Dashboard
     */

    private void showDashboard() {

        if (dealerModel == null) {

            showDealerNotFound();

            return;
        }

        String dealerId =
                dealerModel.getDealerId();

        if (dealerId == null ||
                dealerId.isBlank()) {

            showDealerNotFound();

            return;
        }

        DealerDashboard dashboard =
                new DealerDashboard(
                        dealerId
                );

        contentArea
                .getChildren()
                .setAll(
                        dashboard
                                .getDashboardScene()
                );
    }


    /*
     * Dealer not found screen
     */

    private void showDealerNotFound() {

        VBox box =
                new VBox(10);

        box.setAlignment(
                Pos.CENTER
        );

        Label title =
                new Label(
                        "Dealer information not found"
                );

        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:20px;" +
                "-fx-font-weight:bold;"
        );

        Label message =
                new Label(
                        "Unable to load your dealer profile."
                );

        message.setStyle(
                "-fx-text-fill:#AAA6B8;" +
                "-fx-font-size:13px;"
        );

        box.getChildren().addAll(
                title,
                message
        );

        contentArea
                .getChildren()
                .setAll(
                        box
                );
    }


    /*
     * Sidebar
     */

    private VBox createSidebar() {

        VBox sidebar =
                new VBox(8);

        sidebar.setPrefWidth(
                240
        );

        sidebar.setPadding(
                new Insets(
                        20,
                        12,
                        20,
                        12
                )
        );

        sidebar.setStyle(
                "-fx-background-color:" +
                        "linear-gradient(" +
                        "to bottom," +
                        "#02060E 0%," +
                        "#18051F 45%," +
                        "#2D1E36 100%);" +
                        "-fx-border-color:#B85CFF;" +
                        "-fx-border-width:0 1 0 0;"
        );

        sidebar.getChildren().addAll(
                dashboardItem,
                inventoryItem,
                auctionsItem,
                analyticsItem,
                profileItem,
                logoutItem
        );

        return sidebar;
    }


    /*
     * Top bar
     *
     * Dealer name comes from DealerModel.
     */

    private HBox createTopBar() {

        String name =
                "Dealer";

        if (dealerModel != null) {

            String ownerName =
                    dealerModel.getOwnerName();

            if (ownerName != null &&
                    !ownerName.isBlank()) {

                name =
                        ownerName;
            }
        }

        HBox logoBox =
                createLogoSection();

        Label welcome =
                new Label(
                        "Welcome, " +
                                name
                );

        welcome.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;"
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        HBox bar =
                new HBox(
                        logoBox,
                        spacer,
                        welcome
                );

        bar.setAlignment(
                Pos.CENTER_LEFT
        );

        bar.setPadding(
                new Insets(
                        15,
                        22,
                        15,
                        22
                )
        );

        bar.setStyle(
                "-fx-background-color:" +
                        "linear-gradient(" +
                        "to bottom," +
                        "#2D1E36 0%," +
                        "#18051F 55%," +
                        "#02060E 100%);" +
                        "-fx-border-color:#B85CFF;" +
                        "-fx-border-width:0 0 1 0;"
        );

        return bar;
    }


    /*
     * Navigation item
     */

    private HBox createNavItem(
            String imagePath,
            String text) {

        Image image =
                new Image(
                        imagePath
                );

        ImageView imageView =
                new ImageView(
                        image
                );

        imageView.setFitWidth(
                21
        );

        imageView.setFitHeight(
                21
        );

        imageView.setPreserveRatio(
                true
        );

        Text label =
                new Text(
                        text
                );

        label.setFill(
                Color.web(
                        "#C8C5D3"
                )
        );

        label.setStyle(
                "-fx-font-size:14px;"
        );

        HBox box =
                new HBox(
                        14,
                        imageView,
                        label
                );

        box.setAlignment(
                Pos.CENTER_LEFT
        );

        box.setPrefHeight(
                48
        );

        box.setMaxWidth(
                Double.MAX_VALUE
        );

        box.setPadding(
                new Insets(
                        0,
                        15,
                        0,
                        15
                )
        );

        box.setStyle(
                "-fx-background-color:transparent;" +
                        "-fx-background-radius:8;" +
                        "-fx-cursor:hand;"
        );

        box.setOnMouseEntered(
                e -> {

                    box.setStyle(
                            "-fx-background-color:" +
                                    PURPLE +
                                    ";" +
                                    "-fx-background-radius:8;" +
                                    "-fx-cursor:hand;"
                    );
                }
        );

        box.setOnMouseExited(
                e -> {

                    box.setStyle(
                            "-fx-background-color:transparent;" +
                                    "-fx-background-radius:8;" +
                                    "-fx-cursor:hand;"
                    );
                }
        );

        return box;
    }


    /*
     * Navigation
     */

    private void setupNavigation() {

        /*
         * Dashboard
         */

        dashboardItem.setOnMouseClicked(
                e -> showDashboard()
        );


        /*
         * Inventory
         */

        inventoryItem.setOnMouseClicked(
                e -> {

                    if (!hasDealer()) {
                        return;
                    }

                    DealerInventory inventory =
                            new DealerInventory(
                                    dealerModel
                                            .getDealerId()
                            );

                    contentArea
                            .getChildren()
                            .setAll(
                                    inventory
                                            .getInventoryScene()
                            );
                }
        );


        /*
         * Auctions
         */

        auctionsItem.setOnMouseClicked(
                e -> {

                    if (!hasDealer()) {
                        return;
                    }

                    DealerAuctions auctions =
                            new DealerAuctions(
                                    dealerModel
                                            .getDealerId()
                            );

                    contentArea
                            .getChildren()
                            .setAll(
                                    auctions
                                            .getAuctionScene()
                            );
                }
        );


        /*
         * Analytics
         */

        analyticsItem.setOnMouseClicked(
                e -> {

                    if (!hasDealer()) {
                        return;
                    }

                    DealerAnalytics analytics =
                            new DealerAnalytics(
                                    dealerModel
                                            .getDealerId()
                            );

                    contentArea
                            .getChildren()
                            .setAll(
                                    analytics
                                            .getAnalyticsScene()
                            );
                }
        );


        /*
         * Profile
         */

        profileItem.setOnMouseClicked(
                e -> {

                    if (!hasDealer()) {
                        return;
                    }

                    DealerProfile profile =
                            new DealerProfile(
                                    dealerModel
                                            .getDealerId()
                            );

                    contentArea
                            .getChildren()
                            .setAll(
                                    profile
                                            .getProfileScene()
                            );
                }
        );


        /*
         * Logout
         */

        logoutItem.setOnMouseClicked(
                e -> logout()
        );
    }


    /*
     * Check whether dealer data is available.
     */

    private boolean hasDealer() {

        return dealerModel != null &&
                dealerModel.getDealerId() != null &&
                !dealerModel
                        .getDealerId()
                        .isBlank();
    }


    /*
     * Logout
     */

    private void logout() {

        Login login =
                new Login();

        SplashScreen
                .splashStage
                .setScene(
                        login.getLoginScene(
                                "welcomePage"
                        )
                );
    }


    /*
     * Logo
     */

    private HBox createLogoSection() {

        HBox box =
                new HBox(12);

        box.setAlignment(
                Pos.CENTER_LEFT
        );

        ImageView logo =
                new ImageView(
                        "\\assets\\images\\logoImage.png"
                );

        logo.setFitWidth(
                60
        );

        logo.setFitHeight(
                40
        );

        logo.setPreserveRatio(
                true
        );

        VBox titleBox =
                new VBox(2);

        Text title =
                new Text(
                        "AUCTIZ"
                );

        title.setFill(
                Color.WHITE
        );

        title.setStyle(
                "-fx-font-size:20px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-letter-spacing:3px;"
        );

        Text subtitle =
                new Text(
                        "Dealer Panel"
                );

        subtitle.setFill(
                Color.web(
                        "#A855F7"
                )
        );

        subtitle.setStyle(
                "-fx-font-size:14px;"
        );

        titleBox
                .getChildren()
                .addAll(
                        title,
                        subtitle
                );

        box.getChildren()
                .addAll(
                        logo,
                        titleBox
                );

        return box;
    }
}