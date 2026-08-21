package com.core2web.view.Admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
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

public class AdminHomePage {

    private final String DARK = "#18051F";
    private final String BORDER = "#242033";
    private final String PURPLE = "#3A0750";
    private String headings;

    private StackPane contentArea;
    private Scene adminHomePageScene;

    public Scene getadminScene() {

        BorderPane borderPane = new BorderPane();
        borderPane.setStyle("-fx-background-color: " + DARK + ";");

        VBox sidebar = new VBox();

        HBox logoBox = createLogoSection();
        HBox hb1 = createNavItem("/assets/icons/dashboard.png", "Dashboard");
        hb1.setOnMouseEntered(e->{
             hb1.setStyle("-fx-background-color: " + PURPLE + ";"+"-fx-cursor: hand;");
            
        });
        hb1.setOnMouseExited(e->{
                       hb1.setStyle("-fx-background-color: transparent;");

        });
        HBox hb2 = createNavItem("/assets/icons/users-dealers.png", "Users");
         hb2.setOnMouseEntered(e->{
            hb2.setStyle("-fx-background-color: " + PURPLE + ";"+"-fx-cursor: hand;");
        });
        hb2.setOnMouseExited(e->{
             hb2.setStyle("-fx-background-color: transparent;");            
           

        });
         HBox hb6 = createNavItem("/assets/icons/users-dealers.png", "Dealers");
         hb6.setOnMouseEntered(e->{
            hb6.setStyle("-fx-background-color: " + PURPLE + ";"+"-fx-cursor: hand;");
        });
        hb6.setOnMouseExited(e->{
             hb6.setStyle("-fx-background-color: transparent;");            
           

        });
        HBox hb3 = createNavItem("/assets/icons/listings.png", "Listings");
         hb3.setOnMouseEntered(e->{
            hb3.setStyle("-fx-background-color: " + PURPLE + ";"+"-fx-cursor: hand;");

        });
        hb3.setOnMouseExited(e->{
             hb3.setStyle("-fx-background-color: transparent;");           
           
        });
        HBox hb4 = createNavItem("/assets/icons/reports-disputes.png", "Reports & Disputes");
         hb4.setOnMouseEntered(e->{
            hb4.setStyle("-fx-background-color: " + PURPLE + ";"+"-fx-cursor: hand;");
        });
        hb4.setOnMouseExited(e->{
             hb4.setStyle("-fx-background-color: transparent;");            
           

        });
        HBox hb5 = createNavItem("/assets/icons/analytics.png", "Analytics");
         hb5.setOnMouseEntered(e->{
            hb5.setStyle("-fx-background-color: " + PURPLE + ";"+"-fx-cursor: hand;");

        });
        hb5.setOnMouseExited(e->{
             hb5.setStyle("-fx-background-color: transparent;");           
           
        });

        ListView<HBox> listView = new ListView<>();
        listView.getItems().addAll(hb1, hb2,hb6, hb3, hb4, hb5);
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
        sideBarStackPane.setStyle("""
                -fx-background-color: linear-gradient(
                    to bottom,
                    #02060E 0%,
                    #18051F 45%,
                    #2D1E36 100%
                );
                -fx-border-color: #3A0750;
                -fx-border-width: 0 1 0 0;
                """);
        VBox bottomMenu = new VBox(8);

        

        HBox settings = createNavItem("/assets/icons/settings.png", "Settings");
         settings.setOnMouseEntered(e->{
            settings.setStyle("-fx-background-color: " + PURPLE + ";"+"-fx-cursor: hand;");

        });
        settings.setOnMouseExited(e->{
             settings.setStyle("-fx-background-color: transparent;");           
           
        });
        HBox logout = createNavItem("/assets/icons/logout.png", "Logout");
         logout.setOnMouseEntered(e->{
            logout.setStyle("-fx-background-color: " + PURPLE + ";"+"-fx-cursor: hand;");

        });
        logout.setOnMouseExited(e->{
             logout.setStyle("-fx-background-color: transparent;");           
           
        });
        bottomMenu.getChildren().addAll(settings, logout);
        sidebar.getChildren().addAll(logoBox, listView);

        VBox.setVgrow(listView, Priority.ALWAYS);
        sidebar.getChildren().add(bottomMenu);
        sideBarStackPane.getChildren().add(sidebar);
        borderPane.setLeft(sideBarStackPane);
        contentArea = new StackPane();
        contentArea.setStyle("-fx-background-color: " + DARK + ";");
        HBox topBar = createTopBar(headings);
        topBar.setPadding(new Insets(20, 0, 20, 0));
        topBar.setStyle("""
        -fx-background-color: linear-gradient(
            to bottom,
            #2D1E36 0%,
            #18051F 55%,
            #02060E 100%
        );
        -fx-border-color: #3A0750;
        -fx-border-width: 0 0 1 0;
        """);
        BorderPane centerPane = new BorderPane();
        centerPane.setTop(topBar);
        centerPane.setCenter(contentArea);
        centerPane.setStyle("-fx-background-color: " + DARK + ";");

        borderPane.setCenter(centerPane);

        listView.setOnMouseClicked(e -> {

            if (listView.getSelectionModel().getSelectedItem() == hb1) {
                headings="DashBoard";
                Dashboard dashboard = new Dashboard();
                contentArea.getChildren().setAll(dashboard.getadminDashBoardScene());

            } else if (listView.getSelectionModel().getSelectedItem() == hb2) {
                headings="Dealers";
                Dealers Dealers = new Dealers();
                contentArea.getChildren().setAll(Dealers.getDealerScene());

            } else if (listView.getSelectionModel().getSelectedItem() == hb3) {
                headings="Listings";
                Listings listings = new Listings();
                contentArea.getChildren().setAll(listings.getlistingScene());

            } else if (listView.getSelectionModel().getSelectedItem() == hb4) {
                headings="Reports";
                Reports reports = new Reports();
                contentArea.getChildren().setAll(reports.getReportScene());

            } else if (listView.getSelectionModel().getSelectedItem() == hb5) {
                headings="Analytics";
                Analytics analytics = new Analytics();
                contentArea.getChildren().setAll(analytics.getAnalyticsScene());
            }
        });

        listView.getSelectionModel().select(0);
        headings="DashBoard";
        Dashboard dashboard = new Dashboard();
        contentArea.getChildren().setAll(dashboard.getadminDashBoardScene());

        Scene scene = new Scene(borderPane, 1500, 700);
        adminHomePageScene = scene;

        return adminHomePageScene;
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

    public String getadminEmail() {
        return "sathetanmayi@gmail.com";
    }

    public String getadminPassword() {

        return "Tanmayi@123";
    }
     private Label createPageHeading(String heading) {

        Label title =new Label(heading);
        title.setStyle("-fx-text-fill: white;-fx-font-size: 30px;-fx-font-weight: bold;");

        return title;
    }
     private HBox createTopBar(String heading) {
         Label pageHeading = createPageHeading(heading);
        TextField search = new TextField();

        search.setPromptText(
                "Search anything..."
        );

        search.setPrefWidth(340);
        search.setPrefHeight(44);
        search.setStyle("-fx-background-color: #080B14; -fx-text-fill: white;-fx-prompt-text-fill: #777384;-fx-border-color: #30283D; -fx-border-radius: 9;-fx-background-radius: 9;-fx-padding: 0 15;-fx-font-size: 13px;");

        Region spacer = new Region();

        HBox.setHgrow( spacer,Priority.ALWAYS);

        Label notification =new Label("♧");
        notification.setStyle("-fx-text-fill: white;-fx-font-size: 25px;");

        Label count =new Label("4");
        count.setStyle("-fx-background-color: #8B2CFF; -fx-text-fill: white;  -fx-font-size: 10px; -fx-font-weight: bold;-fx-background-radius: 20;-fx-padding: 3 6;");

        StackPane notificationBox = new StackPane(notification,count);
        StackPane.setAlignment(count,Pos.TOP_RIGHT);

        Label avatar =new Label("A");
        avatar.setAlignment(  Pos.CENTER);
        avatar.setPrefSize(44,44);
        avatar.setStyle("-fx-background-color: #39245A; -fx-text-fill: white;-fx-background-radius: 50;-fx-font-size: 18px;");

        Label admin =new Label("Admin");
        admin.setStyle(" -fx-text-fill: white;-fx-font-size: 14px; -fx-font-weight: bold;");

        Label role =new Label("Super Administrator");
        role.setStyle("-fx-text-fill: #AAA6B8;-fx-font-size: 11px;");

        VBox adminInfo =new VBox(2, admin, role);
        HBox adminBox =new HBox(10,avatar,adminInfo);
        adminBox.setAlignment(Pos.CENTER_LEFT);

        Label arrow =new Label("⌄");
        arrow.setStyle("-fx-text-fill: #AAA6B8;-fx-font-size: 18px;");

        HBox right =new HBox(22,search,notificationBox,adminBox, arrow);
        right.setAlignment(Pos.CENTER_RIGHT);

        HBox top =new HBox( pageHeading, spacer,  right);
        top.setAlignment(Pos.CENTER_LEFT);

        return top;
    }

}