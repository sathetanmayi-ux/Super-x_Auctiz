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
    private Runnable callBack;
    private final UserModel user;
    private  DealerController dealerController= new DealerController();
    private DealerModel dealerModel; 
private final String PURPLE = "#3A0750";
    private final String DARK = "#18051F";

    private StackPane contentArea;

    private final HBox dashboardItem =createNavItem("\\assets\\icons\\DealerDashboard.png", "Dashboard");

    private final HBox inventoryItem =createNavItem("\\assets\\icons\\DealerInventory.png", "Manage Inventory");

    private final HBox auctionsItem =createNavItem("\\assets\\icons\\DealerAuction.png", "Manage Auctions");

    private final HBox analyticsItem =  createNavItem("\\assets\\icons\\analytics.png", "Analytics");

    private final HBox profileItem =createNavItem("\\assets\\icons\\Profile.png", "Manage Profile");

    private final HBox logoutItem = createNavItem("\\assets\\icons\\logout.png", "Logout");
   

    public DealerHomePage(UserModel user) {
        this.user = user;
        dealerModel = dealerController.getDealerByEmail(user.getEmail());
        
    }

    public Scene getDealerScene() {

        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color: " + DARK + ";");
        root.setLeft(createSidebar());
        contentArea = new StackPane();
        contentArea.setStyle("-fx-background-color: " + DARK + ";");
        root.setCenter(contentArea);
        contentArea.setPadding(new Insets(2, 2, 2, 2));
        root.setTop(createTopBar());
        setupNavigation();
        showDashboard();

        return new Scene(root,1500,800);
    }

    private void showDashboard() {

        DealerDashboard dashboard = new DealerDashboard(user.getEmail());

        contentArea.getChildren().setAll(dashboard.getDashboardScene());
    }

    private VBox createSidebar() {

        VBox sidebar = new VBox(8);
        sidebar.setPrefWidth(240);
        sidebar.setPadding(new Insets(20, 12, 20, 12));
        sidebar.setStyle("-fx-background-color: #080B14;" +"-fx-border-color: #292338;");

        sidebar.getChildren().addAll(dashboardItem,inventoryItem,auctionsItem, analyticsItem,profileItem,logoutItem);
        sidebar.setStyle("-fx-background-color: linear-gradient(to bottom, #02060E 0%, #18051F 45%, #2D1E36 100%);-fx-border-color: #B85CFF;-fx-border-width: 0 1 0 0;");
        return sidebar;
    }

    private HBox createTopBar() {

        String name = "Dealer";

        if (user != null &&dealerModel.getOwnerName() != null ) {

            name = dealerModel.getOwnerName();
        }
        HBox logoBox = createLogoSection();
        Label welcome =new Label("Welcome, " + name);
        welcome.setStyle("-fx-text-fill: white;" +"-fx-font-size: 18px;" +"-fx-font-weight: bold;");
        Region spacer = new Region();
        HBox.setHgrow( spacer,Priority.ALWAYS);
        HBox bar = new HBox(logoBox,spacer,welcome);
        bar.setAlignment( Pos.CENTER_LEFT );
        bar.setPadding(new Insets(15, 22, 15, 22));
        bar.setStyle("-fx-background-color: linear-gradient(to bottom, #2D1E36 0%, #18051F 55%, #02060E 100%);-fx-border-color: #B85CFF; -fx-border-width: 0 0 1 0;");

        return bar;
    }

    private HBox createNavItem(
            String imagePath,
            String text) {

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

    private void setupNavigation() {

        dashboardItem.setOnMouseClicked(e -> {

            showDashboard();

        });

        inventoryItem.setOnMouseClicked(e -> {

            DealerInventory inventory =
                    new DealerInventory(
                            dealerModel.getDealerId()
                    );

            contentArea.getChildren().setAll(
                    inventory.getInventoryScene()
            );

        });

        auctionsItem.setOnMouseClicked(e -> {

            DealerAuctions auctions =
                    new DealerAuctions(
                            dealerModel.getDealerId()
                    );

            contentArea.getChildren().setAll(
                    auctions.getAuctionScene()
            );

        });

        analyticsItem.setOnMouseClicked(e -> {

            DealerAnalytics analytics =
                    new DealerAnalytics(
                            dealerModel.getDealerId()
                    );

            contentArea.getChildren().setAll(
                    analytics.getAnalyticsScene()
            );

        });

        profileItem.setOnMouseClicked(e -> {

            DealerProfile profile =
                    new DealerProfile(
                            dealerModel.getDealerId()
                    );

            contentArea.getChildren().setAll(
                    profile.getProfileScene()
            );

        });

        logoutItem.setOnMouseClicked(e->{

            Login login = new Login();
            SplashScreen.splashStage.setScene(login.getLoginScene("welcomePage"));


        });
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

    public void setRegisterCallBack(Runnable callBack){

        this.callBack=callBack;

    }
}