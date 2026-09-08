
package com.core2web.view.admin;

import com.core2web.view.Login;
import com.core2web.view.SplashScreen;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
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

public class AdminHomePage {

    Runnable callBackRegister;

    private final String DARK = "#100516";
    private final String PURPLE = "#3A0750";
    private final String BRIGHT_PURPLE = "#A855F7";
    private final String TEXT = "#E8E3EE";

    private StackPane contentArea;
    private Scene adminHomePageScene;

   
    private HBox activeNavItem;


    public Scene getadminScene() {

        BorderPane borderPane = new BorderPane();

        borderPane.setStyle(
                "-fx-background-color:" + DARK + ";"
        );

        contentArea = new StackPane();

        contentArea.setStyle(
                "-fx-background-color:" + DARK + ";"
        );

        contentArea.setPadding(new Insets(2));

        borderPane.setCenter(contentArea);


        HBox hb1 = createNavItem(
                "/assets/icons/dashboard.png",
                "Dashboard"
        );

        HBox hb2 = createNavItem(
                "/assets/icons/Profile.png",
                "Buyers"
        );

        HBox hb6 = createNavItem(
                "/assets/icons/dealer.png",
                "Dealers"
        );

        HBox hb3 = createNavItem(
                "/assets/icons/listings.png",
                "Listings"
        );

        HBox hb7 = createNavItem(
                "/assets/icons/DealerAuction.png",
                "Auctions"
        );

        HBox hb4 = createNavItem(
                "/assets/icons/reports-disputes.png",
                "Reports & Disputes"
        );

        HBox hb5 = createNavItem(
                "/assets/icons/analytics.png",
                "Analytics"
        );

        HBox logout = createNavItem(
                "/assets/icons/logout.png",
                "Logout"
        );

        HBox aboutUs = createNavItem("/assets/icons/AboutUs.png","About Us");


        HBox navigation = new HBox(
                5,
                hb1,
                hb2,
                hb6,
                hb3,
                hb7,
                hb4,
                hb5,
                aboutUs,
                logout
        );

        navigation.setAlignment(Pos.CENTER);
        navigation.setMinHeight(46);
        navigation.setPrefHeight(46);
        navigation.setMaxHeight(46);


        HBox topBar = createTopBar(navigation);

        borderPane.setTop(topBar);


     
        navigation.setOnMouseClicked(e -> {

            Node target = (Node) e.getTarget();

            Node selected = null;

            for (Node item : navigation.getChildren()) {

                if (item == target || isInside(item, target)) {

                    selected = item;

                    break;
                }
            }


            if (selected == null) {
                return;
            }


           
            if (selected == hb1) {

                
                setActiveNavItem(hb1);

                Dashboard dashboard =
                        new Dashboard();

                contentArea.getChildren().setAll(
                        dashboard.getadminDashBoardScene()
                );
            }


           
            else if (selected == hb6) {

                
                setActiveNavItem(hb6);

                Dealers Dealers =
                        new Dealers();

                contentArea.getChildren().setAll(
                        Dealers.getDealerScene()
                );
            }


           
            else if (selected == hb2) {

              
                setActiveNavItem(hb2);

                Buyers buyers =
                        new Buyers();

                contentArea.getChildren().setAll(
                        buyers.getBuyerScene()
                );
            }


            
            else if (selected == hb3) {

                setActiveNavItem(hb3);

                Listings listings =
                        new Listings();

                contentArea.getChildren().setAll(
                        listings.getlistingScene()
                );
            }


           
            else if (selected == hb4) {

               
                setActiveNavItem(hb4);

                Reports reports =
                        new Reports();

                contentArea.getChildren().setAll(
                        reports.getReportScene()
                );
            }


            else if (selected == hb5) {

                setActiveNavItem(hb5);

                Analytics analytics =
                        new Analytics();

                contentArea.getChildren().setAll(
                        analytics.getAnalyticsScene()
                );
            }


          
            else if (selected == logout) {

                Login loginPage =
                        new Login();

                SplashScreen.splashStage.setScene(
                        loginPage.getLoginScene("welcomePage")
                );
            }


         
            else if (selected == hb7) {

                setActiveNavItem(hb7);

                Auctions auctions =
                        new Auctions();

                contentArea.getChildren().setAll(
                        auctions.getAuctionScene()
                );
            }else if (selected == aboutUs) {

                setActiveNavItem(aboutUs);

               KeyFeatures keyFeatures =
                        new KeyFeatures();

                contentArea.getChildren().setAll(
                        keyFeatures.createPage()
                );
            }
        });


        Dashboard dashboard =
                new Dashboard();

        contentArea.getChildren().setAll(
                dashboard.getadminDashBoardScene()
        );


        setActiveNavItem(hb1);


        Scene scene = new Scene(
                borderPane,
                1500,
                700
        );

        adminHomePageScene = scene;

        scene.setFill(
                Color.web(DARK)
        );

        return adminHomePageScene;
    }


    private boolean isInside(
            Node parent,
            Node target
    ) {

        Node current = target;

        while (current != null) {

            if (current == parent) {
                return true;
            }

            current = current.getParent();
        }

        return false;
    }


    /*
     * Sets the navigation item representing
     * the currently open page.
     */
    private void setActiveNavItem(
            HBox selected
    ) {

        /*
         * Reset the previously active item.
         */
        if (activeNavItem != null &&
                activeNavItem != selected) {

            resetNavItem(activeNavItem);
        }


        /*
         * Store the newly selected item.
         */
        activeNavItem = selected;


        /*
         * Apply the same purple style
         * that is currently used for hover.
         */
        applyActiveStyle(activeNavItem);
    }


    /*
     * Applies the existing purple hover style
     * permanently to the selected navigation item.
     */
    private void applyActiveStyle(
            HBox box
    ) {

        if (box == null) {
            return;
        }


        box.setStyle(
                "-fx-background-color:" +
                        PURPLE +
                        ";" +
                        "-fx-background-radius:10;" +
                        "-fx-cursor:hand;" +
                        "-fx-effect:dropshadow(gaussian, rgba(168,107,232,0.28), 12, 0.2, 0, 2);"
        );

        box.setScaleX(1);
        box.setScaleY(1);
    }


    /*
     * Returns a navigation item to its
     * original normal state.
     */
    private void resetNavItem(
            HBox box
    ) {

        if (box == null) {
            return;
        }


        box.setStyle(
                "-fx-background-color:transparent;" +
                        "-fx-background-radius:10;" +
                        "-fx-cursor:hand;"
        );

        box.setScaleX(1);
        box.setScaleY(1);
    }


    private HBox createLogoSection() {

        HBox box =
                new HBox(12);

        box.setAlignment(
                Pos.CENTER_LEFT
        );

        box.setPadding(
                new Insets(0, 12, 0, 4)
        );


        ImageView logo =
                new ImageView(
                        "\\assets\\images\\logoImage.png"
                );

        logo.setFitWidth(
                52
        );

        logo.setFitHeight(
                38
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
                "-fx-font-size:19px;" +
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
                "-fx-font-size:12px;"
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


        /*
         * Compact size for the horizontal navigation bar.
         */
        box.setPrefHeight(
                42
        );

        box.setMinHeight(
                42
        );

        box.setPrefWidth(
                Region.USE_COMPUTED_SIZE
        );


        box.setPadding(
                new Insets(
                        0,
                        10,
                        0,
                        10
                )
        );


        /*
         * Normal state.
         */
        box.setStyle(
                "-fx-background-color:transparent;" +
                        "-fx-background-radius:10;" +
                        "-fx-cursor:hand;"
        );


        /*
         * Hover effect.
         */
        box.setOnMouseEntered(
                e -> {

                    /*
                     * If this is already the selected page,
                     * keep the active appearance.
                     */
                    if (box == activeNavItem) {

                        applyActiveStyle(box);

                        return;
                    }


                    box.setStyle(
                            "-fx-background-color:" +
                                    PURPLE +
                                    ";" +
                                    "-fx-background-radius:10;" +
                                    "-fx-cursor:hand;" +
                                    "-fx-effect:dropshadow(gaussian, rgba(168,107,232,0.28), 12, 0.2, 0, 2);"
                    );

                    box.setScaleX(1.02);
                    box.setScaleY(1.02);
                }
        );


        /*
         * Mouse leaves navigation item.
         */
        box.setOnMouseExited(
                e -> {

                    /*
                     * IMPORTANT:
                     * Do not remove the highlight from
                     * the currently selected page.
                     */
                    if (box == activeNavItem) {

                        applyActiveStyle(box);

                        return;
                    }


                    /*
                     * Non-selected item returns
                     * to normal state.
                     */
                    resetNavItem(box);
                }
        );


        return box;
    }


    private HBox createTopBar(
            HBox navigation
    ) {


        HBox logoBox =
                createLogoSection();


        StackPane avatarContainer =
                new StackPane();

        avatarContainer.setPrefSize(
                38,
                38
        );

        avatarContainer.setMinSize(
                38,
                38
        );

        avatarContainer.setMaxSize(
                38,
                38
        );


        avatarContainer.setStyle(
                "-fx-background-color:linear-gradient("
                        + "to bottom right,"
                        + "#8B3FC7,"
                        + "#3A0750"
                        + ");"
                        + "-fx-background-radius:50%;"
                        + "-fx-border-color:#B85CFF;"
                        + "-fx-border-width:1;"
                        + "-fx-border-radius:50%;"
                        + "-fx-effect:dropshadow("
                        + "gaussian,"
                        + "#A855F7,"
                        + "10,"
                        + "0.25,"
                        + "0,"
                        + "0);"
        );


        Label avatar =
                new Label(
                        "A"
                );

        avatar.setAlignment(
                Pos.CENTER
        );

        avatar.setStyle(
                "-fx-text-fill:white;"
                        + "-fx-font-size:15px;"
                        + "-fx-font-weight:bold;"
        );


        avatarContainer.getChildren().add(
                avatar
        );


        Label admin =
                new Label(
                        "Admin"
                );

        admin.setStyle(
                "-fx-text-fill:white;"
                        + "-fx-font-size:12px;"
                        + "-fx-font-weight:bold;"
        );


        VBox adminInfo =
                new VBox(
                        1,
                        admin
                );

        adminInfo.setAlignment(
                Pos.CENTER_LEFT
        );


        HBox adminBox =
                new HBox(
                        9,
                        avatarContainer,
                        adminInfo
                );

        adminBox.setAlignment(
                Pos.CENTER_LEFT
        );


        adminBox.setPadding(
                new Insets(
                        4,
                        9,
                        4,
                        7
                )
        );


        adminBox.setStyle(
                "-fx-background-color:"
                        + "rgba(255,255,255,0.035);"
                        + "-fx-background-radius:12;"
                        + "-fx-border-color:"
                        + "rgba(184,92,255,0.20);"
                        + "-fx-border-width:1;"
                        + "-fx-border-radius:12;"
        );


        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );


        HBox top =
                new HBox(
                        10,
                        logoBox,
                        navigation,
                        spacer,
                        adminBox
                );

        top.setAlignment(
                Pos.CENTER_LEFT
        );


        top.setPadding(
                new Insets(
                        10,
                        22,
                        10,
                        22
                )
        );


        top.setMinHeight(76);
        top.setPrefHeight(76);
        top.setMaxHeight(76);


        top.setStyle(
                "-fx-background-color:" +
                        "linear-gradient(" +
                        "to bottom," +
                        "#2D1E36 0%," +
                        "#18051F 55%," +
                        "#02060E 100%);" +
                        "-fx-border-color:#B85CFF;" +
                        "-fx-border-width:0 0 1 0;"
        );


        return top;
    }


    public void setRegisterRunnable(
            Runnable callback
    ) {

        this.callBackRegister = callback;
    }
}

