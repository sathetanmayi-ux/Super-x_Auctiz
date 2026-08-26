package com.core2web.view.admin;

import com.core2web.view.Login;
import com.core2web.view.SplashScreen;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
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
    Runnable callBackRegister;
    private final String DARK = "#18051F";
    private final String PURPLE = "#3A0750";
    private StackPane contentArea;

    private Scene adminHomePageScene;

    public Scene getadminScene() {

        BorderPane borderPane = new BorderPane();
        borderPane.setStyle("-fx-background-color: " + DARK + ";");

        VBox sidebar = new VBox();

        
        HBox hb1 = createNavItem("/assets/icons/dashboard.png", "Dashboard");
        HBox hb2 = createNavItem("/assets/icons/users-dealers.png", "Buyers");
        HBox hb6 = createNavItem("/assets/icons/users-dealers.png", "Dealers");
        HBox hb3 = createNavItem("/assets/icons/listings.png", "Listings");
        HBox hb4 = createNavItem("/assets/icons/reports-disputes.png", "Reports & Disputes");
        HBox hb5 = createNavItem("/assets/icons/analytics.png", "Analytics");
        HBox settings = createNavItem("/assets/icons/settings.png", "Settings");
        HBox logout = createNavItem("/assets/icons/logout.png", "Logout");
        Region spacer = new Region();
        VBox.setVgrow( spacer,Priority.ALWAYS);
        ListView<Node> listView = new ListView<>();

        listView.getItems().addAll(hb1, hb2,hb6, hb3, hb4, hb5,settings,logout);
        listView.setPrefWidth(250);
        listView.setFocusTraversable(false);
        listView.setStyle("-fx-background-color: transparent;" + "-fx-border-color: transparent;");

        listView.setCellFactory(lv -> new ListCell<Node>() {

            @Override
            protected void updateItem(Node item, boolean empty) {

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
        sideBarStackPane.setStyle("-fx-background-color: linear-gradient(to bottom, #02060E 0%, #18051F 45%, #2D1E36 100%);-fx-border-color: #B85CFF;-fx-border-width: 0 1 0 0;");
        
       
        sidebar.setPadding(new Insets(10,0,0,0));
        sidebar.getChildren().add(listView);
        VBox.setVgrow(listView, Priority.ALWAYS);
        sideBarStackPane.getChildren().add(sidebar);
        borderPane.setLeft(sideBarStackPane);
        contentArea = new StackPane();
        contentArea.setStyle("-fx-background-color: " + DARK + ";");
        contentArea.setPadding(new Insets(2, 2, 2, 2));
        
        HBox topBar = createTopBar();
        topBar.setPadding(new Insets(20, 20, 20, 20));
        topBar.setStyle("-fx-background-color: linear-gradient(to bottom, #2D1E36 0%, #18051F 55%, #02060E 100%);-fx-border-color: #B85CFF; -fx-border-width: 0 0 1 0;");  
        borderPane.setTop(topBar);
        borderPane.setCenter(contentArea);
        borderPane.setStyle("-fx-background-color: " + DARK + ";");
       
        

        listView.setOnMouseClicked(e -> {

            if (listView.getSelectionModel().getSelectedItem() == hb1) {
               
                Dashboard dashboard = new Dashboard();
                contentArea.getChildren().setAll(dashboard.getadminDashBoardScene());

            } else if (listView.getSelectionModel().getSelectedItem() == hb6) {
             
                Dealers Dealers = new Dealers();
                contentArea.getChildren().setAll(Dealers.getDealerScene());

            } else if (listView.getSelectionModel().getSelectedItem() == hb2) {
               
                Buyers buyers = new Buyers();
                contentArea.getChildren().setAll(buyers.getBuyerScene());

            }else if (listView.getSelectionModel().getSelectedItem() == hb3) {
               
                Listings listings = new Listings();
                contentArea.getChildren().setAll(listings.getlistingScene());

            } else if (listView.getSelectionModel().getSelectedItem() == hb4) {
               
                Reports reports = new Reports();
                contentArea.getChildren().setAll(reports.getReportScene());

            } else if (listView.getSelectionModel().getSelectedItem() == hb5) {
              
                Analytics analytics = new Analytics();
                contentArea.getChildren().setAll(analytics.getAnalyticsScene());
            }else if (listView.getSelectionModel().getSelectedItem()==logout){
               
                Login loginPage = new Login();
                SplashScreen.splashStage.setScene(loginPage.getLoginScene("welcomePage"));
            }
        });

        listView.getSelectionModel().select(0);
        Dashboard dashboard = new Dashboard();
        contentArea.getChildren().setAll(dashboard.getadminDashBoardScene());

        Scene scene = new Scene(borderPane, 1500, 700);
        adminHomePageScene = scene;
        scene.setFill(Color.web(DARK));

        return adminHomePageScene;
    }

    private HBox createLogoSection() {

        HBox box = new HBox(12);

        box.setAlignment(Pos.CENTER_LEFT);

      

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
         box.setOnMouseEntered(e->{
             box.setStyle("-fx-background-color: " + PURPLE + ";"+"-fx-cursor: hand;-fx-font-weight:bold");
            
        });
        box.setOnMouseExited(e->{
                       box.setStyle("-fx-background-color: transparent;");

        });
        return box;
    }

    
     private HBox createTopBar() {
        HBox logoBox = createLogoSection();
        
        TextField search = new TextField();

        search.setPromptText("Search anything...");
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

        HBox right =new HBox(15,search,notificationBox,adminBox, arrow);
        right.setAlignment(Pos.CENTER_RIGHT);

        HBox top =new HBox(logoBox,spacer,  right);
        top.setAlignment(Pos.CENTER_LEFT);

        return top;
    }

    public void setRegisterRunnable(Runnable callback){
        this.callBackRegister=callback;
    }

}