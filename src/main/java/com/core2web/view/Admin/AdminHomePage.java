package com.core2web.view.Admin;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Background;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class AdminHomePage extends Application {

    private final String PURPLE = "#8B2CFF";
    private final String DARK = "#050711";
    private final String CARD = "#0A0D18";
    private final String BORDER = "#242033";
    private final String TEXT = "#F5F5F5";
    private final String SECONDARY = "#9A97A8";

    private StackPane contentArea;
    private Scene adminHomePageScene;

    public static Stage adminHomePageStage;

    @Override
    public void start(Stage stage) {

        adminHomePageStage = stage;

        BorderPane borderPane = new BorderPane();

        borderPane.setStyle("-fx-background-color: " + DARK + ";");

        VBox sidebar = new VBox();

        HBox logoBox = createLogoSection();
        HBox hb1 = createNavItem("/assets/icons/dashboard.png", "Dashboard");
        HBox hb2 = createNavItem("/assets/icons/users-dealers.png", "Users & Dealers");
        HBox hb3 = createNavItem("/assets/icons/listings.png", "Listings");
        HBox hb4 = createNavItem("/assets/icons/reports-disputes.png", "Reports & Disputes");
        HBox hb5 = createNavItem("/assets/icons/analytics.png", "Analytics");

        ListView<HBox> listView = new ListView<>();
        listView.getItems().addAll(hb1, hb2, hb3, hb4, hb5);
        listView.setPrefWidth(250);
        listView.setFocusTraversable(false);
        listView.setStyle("-fx-background-color: transparent;" + "-fx-border-color: transparent;");

        listView.setCellFactory(lv -> new ListCell<HBox>() {

            @Override
            protected void updateItem(HBox item, boolean empty) {

                super.updateItem(item, empty);

                if (empty || item == null) {

                    setGraphic(null);
                    setStyle("-fx-background-color: transparent;");
                } else {

                    setGraphic(item);
                    setStyle("-fx-background-color: transparent;" + "-fx-padding: 3 0 3 0;");
                }
            }
        });

        StackPane sideBarStackPane = new StackPane();
        sideBarStackPane.setPrefWidth(250);
        sideBarStackPane.setMinWidth(250);
        sideBarStackPane.setMaxWidth(250);
        sideBarStackPane.setStyle(
                "-fx-background-color: #070A12;" + "-fx-border-color: " + BORDER + ";" + "-fx-border-width: 0 1 0 0;");

        ImageView sideBarImageView = new ImageView("\\assets\\images\\sidepanel.png");

        // sideBarImageView.setOpacity(0.65);
        sideBarImageView.setPreserveRatio(true);
        sideBarImageView.setSmooth(true);
        // sideBarImageView.setFitHeight(1000);
        sideBarImageView.fitWidthProperty().bind(sideBarStackPane.widthProperty());
        sideBarImageView.fitHeightProperty().bind(sideBarStackPane.heightProperty());
            

        VBox bottomMenu = new VBox(8);

        bottomMenu.setPadding(new Insets(10, 10, 20, 10));

        HBox settings = createNavItem("/assets/icons/settings.png", "Settings");
        HBox logout = createNavItem("/assets/icons/logout.png", "Logout");
        bottomMenu.getChildren().addAll(settings, logout);
        sidebar.getChildren().addAll(logoBox, listView);

        VBox.setVgrow(listView, Priority.ALWAYS);
        sidebar.getChildren().add(bottomMenu);
        sideBarStackPane.getChildren().add(sideBarImageView);
        sideBarStackPane.getChildren().add(sidebar);
        borderPane.setLeft(sideBarStackPane);

        contentArea = new StackPane();
        contentArea.setStyle("-fx-background-color: " + DARK + ";");

        BorderPane centerPane = new BorderPane();

        centerPane.setCenter(contentArea);
        centerPane.setStyle("-fx-background-color: " + DARK + ";");

        borderPane.setCenter(centerPane);

        listView.setOnMouseClicked(e -> {

            if (listView.getSelectionModel().getSelectedItem() == hb1) {

                Dashboard dashboard = new Dashboard();
                contentArea.getChildren().setAll(dashboard.getadminDashBoardScene());

            } else if (listView.getSelectionModel().getSelectedItem() == hb2) {

                UsersDealers usersDealers = new UsersDealers();
                contentArea.getChildren().setAll(usersDealers.getUserDealerScene());

            } else if (listView.getSelectionModel().getSelectedItem() == hb3) {

                Listings listings = new Listings();
                contentArea.getChildren().setAll(listings.getlistingScene());

            } else if (listView.getSelectionModel().getSelectedItem() == hb4) {

                Reports reports = new Reports();
                contentArea.getChildren().setAll(reports.getReportScene());

            } else if (listView.getSelectionModel().getSelectedItem() == hb5) {

                Analytics analytics = new Analytics();
                contentArea.getChildren().setAll(analytics.getAnalyticsScene());
            }
        });

        listView.getSelectionModel().select(0);
        Dashboard dashboard = new Dashboard();
        contentArea.getChildren().setAll(dashboard.getadminDashBoardScene());

        Scene scene = new Scene(borderPane, 1500, 700);

        adminHomePageScene = scene;

        stage.setScene(scene);

        stage.setTitle("Auctiz Admin Panel");

        stage.show();
    }

    private HBox createLogoSection() {

        HBox box = new HBox(12);

        box.setAlignment(Pos.CENTER_LEFT);

        box.setPadding(new Insets(25, 15, 20, 22));

        ImageView logo = new ImageView("\\assets\\images\\logoImage.png");
        logo.setFitWidth(60);
        logo.setFitHeight(40);
        VBox titleBox = new VBox(2);

        Text title = new Text("AUCTIZ");
        title.setFill(Color.WHITE);
        title.setStyle("-fx-font-size: 20px;" + "-fx-font-weight: bold;" + "-fx-letter-spacing: 3px;");

        Text subtitle = new Text("Admin Panel");
        subtitle.setFill(Color.web("#A855F7"));
        subtitle.setStyle("-fx-font-size: 14px;");

        titleBox.getChildren().addAll(title, subtitle);
        box.getChildren().addAll(logo, titleBox);

        return box;
    }

    private HBox createNavItem(String imagePath, String text) {

        Image image = new Image(imagePath);
        ImageView imageView = new ImageView(image);
        imageView.setFitWidth(21);
        imageView.setFitHeight(21);
        imageView.setPreserveRatio(true);

        Text label = new Text(text);
        label.setFill(Color.web("#C8C5D3"));
        label.setStyle("-fx-font-size: 14px;");

        HBox box = new HBox(14, imageView, label);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPrefHeight(48);
        box.setMaxWidth(Double.MAX_VALUE);
        box.setPadding(new Insets(0, 15, 0, 15));
        box.setStyle("-fx-background-color: transparent;" + "-fx-background-radius: 8;" + "-fx-cursor: hand;");

        return box;
    }

}