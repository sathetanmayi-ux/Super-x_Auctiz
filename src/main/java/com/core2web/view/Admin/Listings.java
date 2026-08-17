package com.core2web.view.Admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class Listings {

   

    private final String DARK = "#050711";
    private final String CARD = "#0A0D18";
    private final String BORDER = "#292338";
    private final String PURPLE = "#8B2CFF";
    private final String LIGHT_PURPLE = "#B85CFF";
    private final String WHITE = "#FFFFFF";
    private final String GREY = "#AAA6B8";

    public BorderPane getlistingScene() {

        BorderPane root = new BorderPane();

        root.setStyle(
                "-fx-background-color: " + DARK + ";"
        );

        VBox mainContent = new VBox(15);

        mainContent.setPadding(
                new Insets(22)
        );

        mainContent.setStyle(
                "-fx-background-color: " + DARK + ";"
        );

        
        HBox topBar = createTopBar();

        
        

        
        HBox tabs = createTabs();

        
        HBox filterBar = createFilterBar();

        
        VBox listingTable = createListingTable();

        mainContent.getChildren().addAll(
                topBar,
                tabs,
                filterBar,
                listingTable
        );

        ScrollPane scrollPane =
                new ScrollPane(mainContent);

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setStyle("""
                -fx-background-color: #050711;
                -fx-background: #050711;
                -fx-border-color: transparent;
                """);

        root.setCenter(scrollPane);

        return root;
    }

  

    private HBox createTopBar() {
        VBox pageHeading = createPageHeading();
        TextField search =
                new TextField();

        search.setPromptText(
                "Search assets, dealer, or ID..."
        );

        search.setPrefWidth(340);
        search.setPrefHeight(44);

        search.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: white;
                -fx-prompt-text-fill: #777384;
                -fx-border-color: #30283D;
                -fx-border-radius: 9;
                -fx-background-radius: 9;
                -fx-padding: 0 15;
                -fx-font-size: 13px;
                """);

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label notification =
                new Label("♧");

        notification.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 25px;
                """);

        Label count =
                new Label("4");

        count.setStyle("""
                -fx-background-color: #8B2CFF;
                -fx-text-fill: white;
                -fx-font-size: 10px;
                -fx-font-weight: bold;
                -fx-background-radius: 20;
                -fx-padding: 3 6;
                """);

        HBox notificationBox =
                new HBox(notification, count);

        notificationBox.setAlignment(
                Pos.TOP_RIGHT
        );

        Label avatar =
                new Label("A");

        avatar.setPrefSize(44, 44);

        avatar.setAlignment(
                Pos.CENTER
        );

        avatar.setStyle("""
                -fx-background-color: #39245A;
                -fx-text-fill: white;
                -fx-background-radius: 50;
                -fx-font-size: 18px;
                """);

        Label admin =
                new Label("Admin");

        admin.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-font-weight: bold;
                """);

        Label role =
                new Label("Super Administrator");

        role.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 11px;
                """);

        VBox adminInfo =
                new VBox(
                        2,
                        admin,
                        role
                );

        HBox adminBox =
                new HBox(
                        10,
                        avatar,
                        adminInfo
                );

        adminBox.setAlignment(
                Pos.CENTER_LEFT
        );

        Label arrow =
                new Label("⌄");

        arrow.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 18px;
                """);

        HBox right =
                new HBox(
                        22,
                        search,
                        notificationBox,
                        adminBox,
                        arrow
                );

        right.setAlignment(
                Pos.CENTER_RIGHT
        );

        HBox top =
                new HBox(
                        pageHeading,
                        spacer,
                        right
                );

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        return top;
    }

    

    private VBox createPageHeading() {

        Label title =
                new Label("Listings Management");

        title.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 30px;
                -fx-font-weight: bold;
                """);

        Label subtitle =
                new Label(
                        "Manage all platform listings and assets"
                );

        subtitle.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 15px;
                """);

        return new VBox(
                4,
                title,
                subtitle
        );
    }

   

    private HBox createTabs() {

        HBox tabs =
                new HBox();

        tabs.setPrefHeight(48);

        tabs.setAlignment(
                Pos.CENTER_LEFT
        );

        tabs.setStyle("""
                -fx-background-color: #0A0D18;
                -fx-border-color: #292338;
                -fx-border-radius: 10 10 0 0;
                -fx-background-radius: 10 10 0 0;
                """);

        Label all =
                createTab("All Listings", true);

        Label auctions =
                createTab("Auctions", false);

        Label fixed =
                createTab("Fixed Price", false);

        Label bestOffer =
                createTab("Best Offer", false);

        Label reported =
                createTab("Reported", false);

        all.setOnMouseClicked(e ->
                selectTab(
                        all,
                        auctions,
                        fixed,
                        bestOffer,
                        reported
                )
        );

        auctions.setOnMouseClicked(e ->
                selectTab(
                        auctions,
                        all,
                        fixed,
                        bestOffer,
                        reported
                )
        );

        fixed.setOnMouseClicked(e ->
                selectTab(
                        fixed,
                        all,
                        auctions,
                        bestOffer,
                        reported
                )
        );

        bestOffer.setOnMouseClicked(e ->
                selectTab(
                        bestOffer,
                        all,
                        auctions,
                        fixed,
                        reported
                )
        );

        reported.setOnMouseClicked(e ->
                selectTab(
                        reported,
                        all,
                        auctions,
                        fixed,
                        bestOffer
                )
        );

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label addListing =
                new Label("+  Add Listing");

        addListing.setAlignment(
                Pos.CENTER
        );

        addListing.setPrefHeight(38);

        addListing.setPadding(
                new Insets(0, 18, 0, 18)
        );

        addListing.setStyle("""
                -fx-background-color: #7020D5;
                -fx-text-fill: white;
                -fx-background-radius: 7;
                -fx-font-size: 13px;
                -fx-font-weight: bold;
                -fx-cursor: hand;
                """);

        tabs.setPadding(
                new Insets(0, 10, 0, 10)
        );

        tabs.getChildren().addAll(
                all,
                auctions,
                fixed,
                bestOffer,
                reported,
                spacer,
                addListing
        );

        return tabs;
    }

    private Label createTab(
            String text,
            boolean selected) {

        Label tab =
                new Label(text);

        tab.setAlignment(
                Pos.CENTER
        );

        tab.setPrefHeight(48);

        if (selected) {

            tab.setStyle("""
                    -fx-text-fill: #C05CFF;
                    -fx-font-size: 13px;
                    -fx-padding: 0 18;
                    -fx-border-color: #B52CFF;
                    -fx-border-width: 0 0 2 0;
                    """);

        } else {

            tab.setStyle(
                    getNormalTabStyle()
            );
        }

        return tab;
    }

    private void selectTab(
            Label selected,
            Label... others) {

        selected.setStyle("""
                -fx-text-fill: #C05CFF;
                -fx-font-size: 13px;
                -fx-padding: 0 18;
                -fx-border-color: #B52CFF;
                -fx-border-width: 0 0 2 0;
                """);

        for (Label tab : others) {

            tab.setStyle(
                    getNormalTabStyle()
            );
        }
    }

    private String getNormalTabStyle() {

        return """
                -fx-text-fill: white;
                -fx-font-size: 13px;
                -fx-padding: 0 18;
                -fx-border-color: transparent;
                """;
    }

   

    private HBox createFilterBar() {

        TextField search =
                new TextField();

        search.setPromptText(
                "Search by asset name, dealer or ID..."
        );

        search.setPrefHeight(48);

        search.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: white;
                -fx-prompt-text-fill: #777384;
                -fx-border-color: #30283D;
                -fx-border-radius: 8;
                -fx-background-radius: 8;
                -fx-padding: 0 14;
                """);

        HBox.setHgrow(
                search,
                Priority.ALWAYS
        );

        Label listingType =
                createFilterBox(
                        "Listing Type",
                        "All Types"
                );

        Label status =
                createFilterBox(
                        "Status",
                        "All Status"
                );

        Label category =
                createFilterBox(
                        "Category",
                        "All Categories"
                );

        Label filter =
                new Label("☷  Filter");

        filter.setPrefWidth(105);

        filter.setPrefHeight(48);

        filter.setAlignment(
                Pos.CENTER
        );

        filter.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: white;
                -fx-border-color: #30283D;
                -fx-border-radius: 8;
                -fx-background-radius: 8;
                -fx-font-size: 13px;
                """);

        Label refresh =
                new Label("↻");

        refresh.setPrefWidth(55);

        refresh.setPrefHeight(48);

        refresh.setAlignment(
                Pos.CENTER
        );

        refresh.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: white;
                -fx-border-color: #30283D;
                -fx-border-radius: 8;
                -fx-background-radius: 8;
                -fx-font-size: 19px;
                """);

        HBox bar =
                new HBox(
                        14,
                        search,
                        listingType,
                        status,
                        category,
                        filter,
                        refresh
                );

        bar.setAlignment(
                Pos.CENTER_LEFT
        );

        return bar;
    }

    private Label createFilterBox(
            String title,
            String value) {

        Label label =
                new Label(
                        title + "\n" +
                        value + "                       ▾"
                );

        label.setPrefWidth(200);

        label.setPrefHeight(48);

        label.setPadding(
                new Insets(5, 12, 5, 12)
        );

        label.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: white;
                -fx-border-color: #30283D;
                -fx-border-radius: 8;
                -fx-background-radius: 8;
                -fx-font-size: 11px;
                """);

        return label;
    }

   

    private VBox createListingTable() {

        VBox table =
                new VBox(0);

        table.setStyle("""
                -fx-background-color: #0A0D18;
                -fx-background-radius: 10;
                -fx-border-color: #292338;
                -fx-border-radius: 10;
                """);

        HBox header =
                createTableHeader();

        table.getChildren().add(header);

        table.getChildren().add(
                createListingRow(
                        "/assets/listings/fortuner.png",
                        "Toyota Fortuner 2021",
                        "AST-1001",
                        "Dealer ABC",
                        "ABC Motors",
                        "Auction",
                        "SUV",
                        "₹28,50,000",
                        "Current Bid: ₹27,00,000",
                        "Active",
                        "18 May 2025",
                        "10:30 AM"
                )
        );

        table.getChildren().add(
                createListingRow(
                        "/assets/listings/royal-enfield.png",
                        "Royal Enfield Classic 350",
                        "AST-1002",
                        "Speed Wheels",
                        "Speed Wheels Pvt. Ltd.",
                        "Fixed Price",
                        "Bike",
                        "₹1,85,000",
                        "Fixed Price",
                        "Active",
                        "18 May 2025",
                        "09:15 AM"
                )
        );

        table.getChildren().add(
                createListingRow(
                        "/assets/listings/iphone.png",
                        "iPhone 14 Pro Max",
                        "AST-1003",
                        "Mobile Hub",
                        "Mobile Hub India",
                        "Best Offer",
                        "Electronics",
                        "₹95,000",
                        "Best Offer",
                        "Pending",
                        "17 May 2025",
                        "04:45 PM"
                )
        );

        table.getChildren().add(
                createListingRow(
                        "/assets/listings/honda-city.png",
                        "Honda City 2020",
                        "AST-1004",
                        "Dealer XYZ",
                        "XYZ Autos",
                        "Auction",
                        "Sedan",
                        "₹9,75,000",
                        "Current Bid: ₹9,10,000",
                        "Active",
                        "17 May 2025",
                        "02:20 PM"
                )
        );

        table.getChildren().add(
                createListingRow(
                        "/assets/listings/gold-necklace.png",
                        "Gold Necklace 22K",
                        "AST-1005",
                        "Jewels World",
                        "Jewels World Pvt. Ltd.",
                        "Fixed Price",
                        "Jewelry",
                        "₹1,25,000",
                        "Fixed Price",
                        "Active",
                        "16 May 2025",
                        "11:10 AM"
                )
        );

        table.getChildren().add(
                createListingRow(
                        "/assets/listings/macbook.png",
                        "MacBook Air M2",
                        "AST-1006",
                        "Tech Bazaar",
                        "Tech Bazaar India",
                        "Best Offer",
                        "Electronics",
                        "₹1,10,000",
                        "Best Offer",
                        "Disabled",
                        "16 May 2025",
                        "09:30 AM"
                )
        );

        table.getChildren().add(
                createListingRow(
                        "/assets/listings/swift.png",
                        "Maruti Swift 2019",
                        "AST-1007",
                        "Car Planet",
                        "Car Planet India",
                        "Auction",
                        "Hatchback",
                        "₹4,25,000",
                        "Current Bid: ₹4,00,000",
                        "Disabled",
                        "15 May 2025",
                        "05:40 PM"
                )
        );

        table.getChildren().add(
                createPagination()
        );

        return table;
    }

   

    private HBox createTableHeader() {

        Label asset =
                createHeaderLabel("Asset");

        Label dealer =
                createHeaderLabel("Dealer / Seller");

        Label type =
                createHeaderLabel("Type");

        Label category =
                createHeaderLabel("Category");

        Label price =
                createHeaderLabel(
                        "Price / Current Bid"
                );

        Label status =
                createHeaderLabel("Status");

        Label listed =
                createHeaderLabel("Listed On");

        Label actions =
                createHeaderLabel("Actions");

        HBox header =
                new HBox(
                        asset,
                        dealer,
                        type,
                        category,
                        price,
                        status,
                        listed,
                        actions
                );

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        header.setPadding(
                new Insets(12, 15, 12, 15)
        );

        asset.setPrefWidth(260);
        dealer.setPrefWidth(170);
        type.setPrefWidth(120);
        category.setPrefWidth(100);
        price.setPrefWidth(190);
        status.setPrefWidth(100);
        listed.setPrefWidth(120);
        actions.setPrefWidth(170);

        return header;
    }

    private Label createHeaderLabel(
            String text) {

        Label label =
                new Label(text);

        label.setStyle("""
                -fx-text-fill: #D6D2DE;
                -fx-font-size: 11px;
                """);

        return label;
    }

   

    private HBox createListingRow(
            String imagePath,
            String assetName,
            String id,
            String dealerName,
            String dealerCompany,
            String listingType,
            String categoryName,
            String price,
            String bid,
            String statusValue,
            String date,
            String time) {

       

        StackPane imageBox =
                new StackPane();

        imageBox.setPrefSize(
                85,
                65
        );

        try {

            Image image =
                    new Image(
                            getClass()
                                    .getResourceAsStream(
                                            imagePath
                                    )
                    );

            ImageView imageView =
                    new ImageView(image);

            imageView.setFitWidth(85);
            imageView.setFitHeight(65);
            imageView.setPreserveRatio(true);

            imageBox.getChildren().add(
                    imageView
            );

        } catch (Exception e) {

            Label placeholder =
                    new Label("IMG");

            placeholder.setStyle("""
                    -fx-text-fill: #777384;
                    -fx-font-size: 10px;
                    """);

            imageBox.getChildren().add(
                    placeholder
            );
        }

       

        Label assetLabel =
                new Label(
                        assetName + "\n" +
                        "ID: " + id
                );

        assetLabel.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 12px;
                """);

        VBox assetBox =
                new VBox(
                        7,
                        imageBox,
                        assetLabel
                );

        assetBox.setAlignment(
                Pos.CENTER_LEFT
        );

       

        Label dealerLabel =
                new Label(
                        dealerName + "\n" +
                        dealerCompany
                );

        dealerLabel.setStyle("""
                -fx-text-fill: #E3DFE8;
                -fx-font-size: 11px;
                """);

        Label verified =
                new Label("Verified");

        verified.setStyle("""
                -fx-background-color: #251044;
                -fx-text-fill: #C47CFF;
                -fx-background-radius: 5;
                -fx-padding: 4 7;
                -fx-font-size: 9px;
                """);

        HBox dealerBox =
                new HBox(
                        8,
                        new VBox(
                                5,
                                dealerLabel,
                                verified
                        )
                );

        dealerBox.setAlignment(
                Pos.CENTER_LEFT
        );

        

        Label typeIcon =
                new Label(
                        listingType.equals("Auction")
                                ? "♞"
                                : listingType.equals("Best Offer")
                                ? "⌁"
                                : "◆"
                );

        typeIcon.setStyle("""
                -fx-text-fill: #B52CFF;
                -fx-font-size: 17px;
                """);

        Label typeLabel =
                new Label(listingType);

        typeLabel.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 11px;
                """);

        HBox typeBox =
                new HBox(
                        8,
                        typeIcon,
                        typeLabel
                );

        typeBox.setAlignment(
                Pos.CENTER_LEFT
        );

       
        Label category =
                new Label(categoryName);

        category.setStyle("""
                -fx-text-fill: #D6D2DE;
                -fx-font-size: 11px;
                """);

        
        Label priceLabel =
                new Label(price);

        priceLabel.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 12px;
                -fx-font-weight: bold;
                """);

        Label bidLabel =
                new Label(bid);

        if (bid.startsWith("Current")) {

            bidLabel.setStyle("""
                    -fx-text-fill: #C05CFF;
                    -fx-font-size: 10px;
                    """);

        } else {

            bidLabel.setStyle("""
                    -fx-text-fill: #AAA6B8;
                    -fx-font-size: 10px;
                    """);
        }

        VBox priceBox =
                new VBox(
                        5,
                        priceLabel,
                        bidLabel
                );

        

        Label status =
                new Label(statusValue);

        if (statusValue.equals("Active")) {

            status.setStyle("""
                    -fx-background-color: #082B1A;
                    -fx-text-fill: #21E87A;
                    -fx-background-radius: 6;
                    -fx-padding: 7 11;
                    -fx-font-size: 10px;
                    """);

        } else if (statusValue.equals("Pending")) {

            status.setStyle("""
                    -fx-background-color: #2B2108;
                    -fx-text-fill: #F6B817;
                    -fx-background-radius: 6;
                    -fx-padding: 7 11;
                    -fx-font-size: 10px;
                    """);

        } else {

            status.setStyle("""
                    -fx-background-color: #171A22;
                    -fx-text-fill: #B3B5C0;
                    -fx-background-radius: 6;
                    -fx-padding: 7 11;
                    -fx-font-size: 10px;
                    """);
        }

        
        Label dateLabel =
                new Label(
                        date + "\n" + time
                );

        dateLabel.setStyle("""
                -fx-text-fill: #D6D2DE;
                -fx-font-size: 10px;
                """);

        

        Label view =
                createActionButton(
                        "◉",
                        "#C47CFF"
                );

        Label edit =
                createActionButton(
                        "✎",
                        "#C47CFF"
                );

        Label toggle;

        if (statusValue.equals("Disabled")) {

            toggle =
                    createActionButton(
                            "✓",
                            "#22C55E"
                    );

        } else {

            toggle =
                    createActionButton(
                            "Ⅱ",
                            "#F59E0B"
                    );
        }

        Label delete =
                createActionButton(
                        "♜",
                        "#FF3048"
                );

        HBox actions =
                new HBox(
                        8,
                        view,
                        edit,
                        toggle,
                        delete
                );

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

       

        HBox row =
                new HBox(
                        assetBox,
                        dealerBox,
                        typeBox,
                        category,
                        priceBox,
                        status,
                        dateLabel,
                        actions
                );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setPadding(
                new Insets(10, 15, 10, 15)
        );

        row.setStyle("""
                -fx-background-color: #080B14;
                -fx-border-color: #242033;
                -fx-border-width: 1 0 0 0;
                """);

        assetBox.setPrefWidth(260);
        dealerBox.setPrefWidth(170);
        typeBox.setPrefWidth(120);
        category.setPrefWidth(100);
        priceBox.setPrefWidth(190);
        status.setPrefWidth(100);
        dateLabel.setPrefWidth(120);
        actions.setPrefWidth(170);

        return row;
    }

    
    private Label createActionButton(
            String text,
            String color) {

        Label button =
                new Label(text);

        button.setPrefSize(
                35,
                35
        );

        button.setAlignment(
                Pos.CENTER
        );

        button.setStyle(
                "-fx-background-color: #080B14;" +
                "-fx-text-fill: " + color + ";" +
                "-fx-border-color: #30283D;" +
                "-fx-border-radius: 7;" +
                "-fx-background-radius: 7;" +
                "-fx-font-size: 14px;" +
                "-fx-cursor: hand;"
        );

        return button;
    }


    private HBox createPagination() {

        Label showing =
                new Label(
                        "Showing 1 to 7 of 128 results"
                );

        showing.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 11px;
                """);

        Label previous =
                new Label("‹");

        Label page1 =
                new Label("1");

        Label page2 =
                new Label("2");

        Label page3 =
                new Label("3");

        Label page4 =
                new Label("4");

        Label dots =
                new Label("...");

        Label page18 =
                new Label("18");

        Label next =
                new Label("›");

        page1.setStyle("""
                -fx-background-color: #7020D5;
                -fx-text-fill: white;
                -fx-padding: 9 13;
                -fx-background-radius: 6;
                """);

        for (Label label :
                new Label[]{
                        previous,
                        page2,
                        page3,
                        page4,
                        dots,
                        page18,
                        next
                }) {

            label.setStyle("""
                    -fx-text-fill: #D6D2DE;
                    -fx-padding: 9 11;
                    """);
        }

        HBox pages =
                new HBox(
                        4,
                        previous,
                        page1,
                        page2,
                        page3,
                        page4,
                        dots,
                        page18,
                        next
                );

        pages.setAlignment(
                Pos.CENTER
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label rows =
                new Label(
                        "Rows per page:   10   ▾"
                );

        rows.setStyle("""
                -fx-text-fill: #D6D2DE;
                -fx-background-color: #080B14;
                -fx-border-color: #30283D;
                -fx-border-radius: 7;
                -fx-background-radius: 7;
                -fx-padding: 9 12;
                -fx-font-size: 11px;
                """);

        HBox bottom =
                new HBox(
                        showing,
                        spacer,
                        pages,
                        spacer = new Region(),
                        rows
                );

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        bottom.setAlignment(
                Pos.CENTER_LEFT
        );

        bottom.setPadding(
                new Insets(15)
        );

        return bottom;
    }
}