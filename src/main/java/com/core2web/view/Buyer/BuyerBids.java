package com.core2web.view.buyer;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.core2web.controller.AuctionController;
import com.core2web.controller.BidController;
import com.core2web.controller.BuyerController;
import com.core2web.controller.ListingsController;
import com.core2web.controller.PaymentController;
import com.core2web.controller.UserController;

import com.core2web.model.AuctionModel;
import com.core2web.model.BidModel;
import com.core2web.model.BuyerModel;
import com.core2web.model.ListingModel;
import com.core2web.model.UserModel;
import com.core2web.view.SplashScreen;

import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.TranslateTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

public class BuyerBids {

  
    private static final String BG = "#18051F";
  
    private static final String CARD_DARK = "#171321";
    private static final String BORDER = "#4D2871";


    private static final String WHITE = "#F3EEF7";
    private static final String MUTED = "#AAA1B5";

  
    private static final String PURPLE_LIGHT = "#C084FC";

    private static final String GREEN = "#5EE08C";
    private static final String RED = "#FF6478";
    private static final String ORANGE = "#F5A65B";

   
    private final AuctionController auctionController = new AuctionController();
    private final BidController bidController = new BidController();
    private final BuyerController buyerController = new BuyerController();
    private final UserController userController = new UserController();

  private final ListingsController listingsController =
        new ListingsController();

private final PaymentController paymentController =
        new PaymentController();

private final List<ListingModel> bookedListings =
        new ArrayList<>();
    private final String buyerId;
    private UserModel user;
    private final List<BidRowData> allBidRows = new ArrayList<>();
    private String selectedFilter = "All";
    private String searchText = "";

    
    private VBox root;
    private VBox bidListBox;

    private Label totalBidsValue;
    private Label activeBidsValue;
    private Label wonAuctionsValue;
    private Label totalSpentValue;

    private Label resultLabel;
    private TextField searchField;

    private final Map<String, Button> filterButtons = new HashMap<>();

   
    public BuyerBids(String buyerId) {
        this.buyerId = buyerId;
        loadUser();
    }

   
    public Node getContent() {
        root = new VBox(18);
        root.setPadding(new Insets(30, 28, 35, 28));
        root.setFillWidth(true);
        root.setStyle("-fx-background-color:" + BG + ";");

       loadBidData();
loadBookedListings();

        root.getChildren().addAll(
                createHeader(),
                createSummaryCards(),
                createFilterSection(),
                createBidListSection()
        );
        root.getChildren().add(
        createListingSection()
);

        return root;
    }

    
    private void loadUser() {
        try {
            BuyerModel buyer = buyerController.getBuyerById(buyerId);
            if (buyer != null && buyer.getEmail() != null && !buyer.getEmail().isBlank()) {
                user = userController.getUser(buyer.getEmail());
            }
        } catch (Exception e) {
            user = null;
        }
    }

    private void loadBidData() {
        allBidRows.clear();
        List<AuctionModel> auctions;

        try {
            auctions = auctionController.getAllAuctions();
        } catch (Exception e) {
            auctions = new ArrayList<>();
        }

        if (auctions == null) {
            auctions = new ArrayList<>();
        }

        for (AuctionModel auction : auctions) {
            if (auction == null || auction.getAuctionId() == null || auction.getAuctionId().isBlank()) {
                continue;
            }

            try {
                auctionController.synchronizeStatus(auction.getAuctionId());
                AuctionModel updated = auctionController.getAuction(auction.getAuctionId());
                if (updated != null) {
                    auction = updated;
                }
            } catch (Exception e) {
               
            }

            List<BidModel> auctionBids;
            try {
                auctionBids = bidController.getAuctionBids(auction.getAuctionId());
            } catch (Exception e) {
                auctionBids = new ArrayList<>();
            }

            if (auctionBids == null || auctionBids.isEmpty()) {
                continue;
            }

            List<BidModel> buyerBids = auctionBids.stream()
                    .filter(bid -> bid != null && buyerId.equals(bid.getBuyerId()))
                    .collect(Collectors.toList());

            if (buyerBids.isEmpty()) {
                continue;
            }

            BidModel latestBid = buyerBids.stream()
                    .max(Comparator.comparing(
                            BidModel::getBidTime,
                            Comparator.nullsLast(Comparator.naturalOrder())
                    ))
                    .orElse(buyerBids.get(0));

            BidRowData row = new BidRowData();
            row.auction = auction;
            row.latestBid = latestBid;
            row.buyerBidCount = buyerBids.size();
            row.highestBuyerBid = getHighestBid(buyerBids);
            row.totalAuctionBids = auctionBids.size();

            allBidRows.add(row);
        }
    }

    private VBox createListingSection() {

    VBox section = new VBox(10);

    Label title =
            new Label("Booked Listings");

    title.setStyle(
            "-fx-text-fill:" + WHITE + ";" +
            "-fx-font-size:22px;" +
            "-fx-font-weight:bold;"
    );

    VBox list = new VBox(10);

    if (bookedListings.isEmpty()) {

        Label empty =
                new Label(
                        "No booked listings yet."
                );

        empty.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:15px;"
        );

        list.getChildren().add(empty);

    } else {

        for (ListingModel listing : bookedListings) {

            list.getChildren().add(
                    createListingCard(listing)
            );
        }
    }

    section.getChildren().addAll(
            title,
            list
    );

    return section;
}
  
    private HBox createHeader() {
        VBox textBox = new VBox(5);

        Label title = new Label("My Bag");
        title.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:30px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle = new Label("Track your auction bids and booked listings");
        subtitle.setMinHeight(22);
        subtitle.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:15px;"
        );

        Region titleAccent = new Region();
        titleAccent.setPrefSize(48, 3);
        titleAccent.setMaxWidth(48);
        titleAccent.setStyle(
                "-fx-background-color:linear-gradient(to right,#8B3DFF,#C084FC);" +
                "-fx-background-radius:3;"
        );

        textBox.getChildren().addAll(title, titleAccent, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button refresh = new Button("↻ Refresh");
        refresh.setPrefHeight(36);
        refresh.setStyle(
                "-fx-background-color:#241A31;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );
        String refreshNormal =
                "-fx-background-color:#241A31;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;";

        String refreshHover =
                "-fx-background-color:#38204D;" +
                "-fx-text-fill:#FFFFFF;" +
                "-fx-border-color:#A855F7;" +
                "-fx-border-width:1.3;" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;";

        refresh.setStyle(refreshNormal);

        DropShadow refreshGlow =
                new DropShadow(16, Color.web("#A855F7", 0.48));

        refresh.setOnMouseEntered(e -> {
            refresh.setStyle(refreshHover);
            refresh.setEffect(refreshGlow);
        });

        refresh.setOnMouseExited(e -> {
            refresh.setStyle(refreshNormal);
            refresh.setEffect(null);
        });

        refresh.setOnAction(e -> refreshPage());

      

       

        HBox header = new HBox(12, textBox, spacer, refresh);
        header.setAlignment(Pos.CENTER_LEFT);
        return header;
    }

    private void loadBookedListings() {

    bookedListings.clear();

    try {

        List<ListingModel> listings =
                listingsController.getAllListings();

        if (listings == null) {
            return;
        }

        for (ListingModel listing : listings) {

            if (listing == null
                    || listing.getListingId() == null
                    || listing.getListingId().isBlank()) {
                continue;
            }

           

            if (paymentController.isListingBookingPaid(
                    buyerId,
                    listing.getListingId())) {

                bookedListings.add(listing);
            }
        }

    } catch (Exception e) {
        e.printStackTrace();
    }
}
   private HBox createListingCard(ListingModel listing) {

    ImageView image = new ImageView();

    image.setFitWidth(145);
    image.setFitHeight(128);
    image.setPreserveRatio(false);
    image.setSmooth(true);

    try {

        if (listing.getImageUrls() != null
                && !listing.getImageUrls().isEmpty()
                && listing.getImageUrls().get(0) != null
                && !listing.getImageUrls().get(0).isBlank()) {

            image.setImage(
                    new Image(
                            listing.getImageUrls().get(0),
                            150,
                            128,
                            false,
                            true,
                            true
                    )
            );
        }

    } catch (Exception e) {
      
    }


    VBox leftInfo = new VBox(7);

    Label name =
            new Label(
                    safe(
                            listing.getAssetName(),
                            "Unnamed Listing"
                    )
            );

    name.setStyle(
            "-fx-text-fill:" + WHITE + ";" +
            "-fx-font-size:20px;" +
            "-fx-font-weight:bold;"
    );

    Label listingId =
            new Label(
                    safe(
                            listing.getListingId(),
                            ""
                    )
            );

    listingId.setStyle(
            "-fx-text-fill:" + MUTED + ";" +
            "-fx-font-size:15px;"
    );

    Label category =
            new Label(
                    safe(
                            listing.getCategory(),
                            "Other"
                    )
            );

    category.setStyle(
            "-fx-background-color:#382453;" +
            "-fx-text-fill:#C9A1FF;" +
            "-fx-padding:5 9 5 9;" +
            "-fx-background-radius:6;" +
            "-fx-font-size:15px;"
    );

    String location =
            safe(listing.getCity(), "");

    if (listing.getState() != null
            && !listing.getState().isBlank()) {

        if (!location.isBlank()) {
            location += ", ";
        }

        location += listing.getState();
    }

    Label locationLabel =
            new Label(
                    "⌖ " +
                    (
                            location.isBlank()
                                    ? "Location not available"
                                    : location
                    )
            );

    locationLabel.setStyle(
            "-fx-text-fill:" + MUTED + ";" +
            "-fx-font-size:15px;"
    );

    leftInfo.getChildren().addAll(
            name,
            listingId,
            category,
            locationLabel
    );

    leftInfo.setMinWidth(230);

    HBox.setHgrow(
            leftInfo,
            Priority.ALWAYS
    );


    VBox statusInfo = new VBox(9);

    Label status =
            new Label("● Listing Booked");

    status.setStyle(
            "-fx-text-fill:" + GREEN + ";" +
            "-fx-font-size:15px;" +
            "-fx-font-weight:bold;"
    );

    Label booking =
            new Label("✓ Booking confirmed");

    booking.setStyle(
            "-fx-text-fill:" + GREEN + ";" +
            "-fx-font-size:15px;"
    );

    Label active =
            new Label("Listing remains Active");

    active.setStyle(
            "-fx-text-fill:" + MUTED + ";" +
            "-fx-font-size:15px;"
    );

    statusInfo.getChildren().addAll(
            status,
            booking,
            active
    );

    statusInfo.setMinWidth(180);


    VBox paymentInfo = new VBox(4);

    double listingPrice =
            parseAmount(
                    listing.getStartingPrice()
            );

    double bookingAmount =
            listingPrice * 0.10;

    double remainingAmount =
            Math.max(
                    0,
                    listingPrice - bookingAmount
            );

    Label priceTitle =
            smallLabel("Listing Price");

    Label price =
            bigPurpleLabel(
                    formatMoney(listingPrice)
            );

    Label paid =
            new Label(
                    "Booking Paid  " +
                    formatMoney(bookingAmount)
            );

    paid.setStyle(
            "-fx-text-fill:" + GREEN + ";" +
            "-fx-font-size:15px;" +
            "-fx-font-weight:bold;"
    );

    Label remaining =
            new Label(
                    "Remaining  " +
                    formatMoney(remainingAmount)
            );

    remaining.setStyle(
            "-fx-text-fill:" + MUTED + ";" +
            "-fx-font-size:14px;"
    );

    paymentInfo.getChildren().addAll(
            priceTitle,
            price,
            paid,
            remaining
    );

    paymentInfo.setMinWidth(190);


    
    VBox rightInfo = new VBox(10);

    Label badge =
            new Label("● Booking Paid");

    badge.setAlignment(Pos.CENTER);
    badge.setPrefWidth(150);
    badge.setPrefHeight(40);

    badge.setStyle(
            "-fx-background-color:#1E1B28;" +
            "-fx-border-color:" + GREEN + ";" +
            "-fx-border-radius:8;" +
            "-fx-background-radius:8;" +
            "-fx-text-fill:" + GREEN + ";" +
            "-fx-font-size:15px;" +
            "-fx-font-weight:bold;"
    );


    Button details =
            new Button("◉  View Details");

    details.setPrefWidth(150);
    details.setPrefHeight(40);

    details.setStyle(
            "-fx-background-color:transparent;" +
            "-fx-border-color:" + BORDER + ";" +
            "-fx-border-radius:8;" +
            "-fx-background-radius:8;" +
            "-fx-text-fill:" + PURPLE_LIGHT + ";" +
            "-fx-font-size:15px;" +
            "-fx-font-weight:bold;" +
            "-fx-cursor:hand;"
    );

    details.setOnAction(
            e -> openListingDetails(listing)
    );

    rightInfo.setAlignment(
            Pos.CENTER_RIGHT
    );

    rightInfo.getChildren().addAll(
            badge,
            details
    );


  
    HBox card =
            new HBox(
                    16,
                    image,
                    leftInfo,
                    statusInfo,
                    paymentInfo,
                    rightInfo
            );

    card.setAlignment(
            Pos.CENTER_LEFT
    );

    card.setPadding(
            new Insets(12)
    );

    card.setPrefHeight(155);
    card.setMaxWidth(
            Double.MAX_VALUE
    );

    card.setStyle(
            "-fx-background-color:" + CARD_DARK + ";" +
            "-fx-border-color:#382747;" +
            "-fx-border-width:1;" +
            "-fx-border-radius:14;" +
            "-fx-background-radius:14;" +
            "-fx-cursor:hand;"
    );

    return card;
}

private void openListingDetails(
        ListingModel listing) {

    if (listing == null
            || listing.getListingId() == null) {
        return;
    }

    try {

        ListingDetails details =
                new ListingDetails(
                        listing.getListingId(),
                        buyerId,
                        user
                );

        SplashScreen.splashStage.setScene(
                details.getScene()
        );

    } catch (Exception e) {
        e.printStackTrace();
    }
}

    private HBox createSummaryCards() {
        totalBidsValue = new Label();
        activeBidsValue = new Label();
        wonAuctionsValue = new Label();
        totalSpentValue = new Label();

        updateSummaryValues();

        VBox totalCard = createSummaryCard(
                "⚒", "#3A2457", PURPLE_LIGHT,
                "Total Bids Placed", totalBidsValue, "All time");

        VBox activeCard = createSummaryCard(
                "ϟ", "#183B36", GREEN,
                "Active Bids", activeBidsValue, "Currently live");

        VBox wonCard = createSummaryCard(
                "⚖", "#173455", "#60A5FA",
                "Won Auctions", wonAuctionsValue, "Successfully won");

        VBox spentCard = createSummaryCard(
                "₹", "#4A321C", ORANGE,
                "Total Spent", totalSpentValue, "In won auctions");

        HBox cards = new HBox(14, totalCard, activeCard, wonCard, spentCard);
        cards.setFillHeight(true);

        HBox.setHgrow(totalCard, Priority.ALWAYS);
        HBox.setHgrow(activeCard, Priority.ALWAYS);
        HBox.setHgrow(wonCard, Priority.ALWAYS);
        HBox.setHgrow(spentCard, Priority.ALWAYS);

        return cards;
    }

    private VBox createSummaryCard(
            String icon,
            String iconBackground,
            String accent,
            String title,
            Label value,
            String subtitle) {

        Label iconLabel = new Label(icon);
        iconLabel.setAlignment(Pos.CENTER);
        iconLabel.setPrefSize(54, 54);
        iconLabel.setMinSize(54, 54);
        iconLabel.setTextFill(Color.web(accent));
        iconLabel.setStyle(
                "-fx-background-color:" + iconBackground + ";" +
                "-fx-font-size:27px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" + accent + ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:14;"
        );

        Label titleLabel = new Label(title);
        titleLabel.setTextFill(Color.web("#AFA5BB"));
        titleLabel.setStyle(
                "-fx-font-size:15px;" +
                "-fx-font-weight:600;"
        );

        value.setOpacity(1.0);
        titleLabel.setOpacity(1.0);
        value.setTextFill(Color.web(WHITE));
        value.setStyle(
                "-fx-font-size:30px;" +
                "-fx-font-weight:900;"
        );

        Label subLabel = new Label(subtitle);
        subLabel.setTextFill(Color.web(accent));
        subLabel.setOpacity(1.0);
        subLabel.setStyle(
                "-fx-font-size:15px;" +
                "-fx-font-weight:600;"
        );

        VBox text = new VBox(3, titleLabel, value, subLabel);
        text.setAlignment(Pos.CENTER_LEFT);
        text.setMinWidth(120);
        HBox.setHgrow(text, Priority.ALWAYS);

        HBox row = new HBox(13, iconLabel, text);
        row.setAlignment(Pos.CENTER_LEFT);

        Region accentLine = new Region();
        accentLine.setPrefHeight(2);
        accentLine.setMaxWidth(Double.MAX_VALUE);
        accentLine.setStyle(
                "-fx-background-color:linear-gradient(to right," +
                accent + ",transparent);" +
                "-fx-background-radius:2;"
        );

        VBox card = new VBox(12, row, accentLine);
        card.setPadding(new Insets(16));
        card.setPrefHeight(122);
        card.setMinHeight(122);
        card.setMaxWidth(Double.MAX_VALUE);
        card.setMinWidth(220);

        String normalStyle =
                "-fx-background-color:#21172C;" +
                "-fx-border-color:#4D2871;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:14;" +
                "-fx-background-radius:14;" +
                "-fx-cursor:hand;";

        String hoverStyle =
                "-fx-background-color:linear-gradient(to bottom right,#2D183E,#21142F);" +
                "-fx-border-color:" + accent + ";" +
                "-fx-border-width:1.5;" +
                "-fx-border-radius:14;" +
                "-fx-background-radius:14;" +
                "-fx-cursor:hand;";

        card.setStyle(normalStyle);

        DropShadow glow = new DropShadow();
        glow.setRadius(25);
        glow.setSpread(0.16);
        glow.setOffsetX(0);
        glow.setOffsetY(3);

        ScaleTransition zoomIn =
                new ScaleTransition(javafx.util.Duration.millis(170), card);
        zoomIn.setToX(1.035);
        zoomIn.setToY(1.035);

        ScaleTransition zoomOut =
                new ScaleTransition(javafx.util.Duration.millis(140), card);
        zoomOut.setToX(1.0);
        zoomOut.setToY(1.0);

        FadeTransition iconPulse =
                new FadeTransition(javafx.util.Duration.millis(170), iconLabel);
        iconPulse.setToValue(0.88);

        card.setOnMouseEntered(e -> {
            zoomOut.stop();
            zoomIn.playFromStart();

            glow.setColor(Color.web(accent, 0.68));
            card.setEffect(glow);
            card.setStyle(hoverStyle);

            iconLabel.setTextFill(Color.web(accent));
            iconLabel.setStyle(
                    "-fx-background-color:" + iconBackground + ";" +
                    "-fx-font-size:28px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:14;" +
                    "-fx-border-color:" + accent + ";" +
                    "-fx-border-width:1.4;" +
                    "-fx-border-radius:14;"
            );

            value.setTextFill(Color.web(accent));
            value.setStyle(
                    "-fx-font-size:30px;" +
                    "-fx-font-weight:900;"
            );

            iconPulse.stop();
            iconPulse.setFromValue(1.0);
            iconPulse.playFromStart();
        });

        card.setOnMouseExited(e -> {
            zoomIn.stop();
            zoomOut.playFromStart();

            card.setEffect(null);
            card.setStyle(normalStyle);

            iconLabel.setTextFill(Color.web(accent));
            iconLabel.setStyle(
                    "-fx-background-color:" + iconBackground + ";" +
                    "-fx-font-size:27px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:14;" +
                    "-fx-border-color:" + accent + ";" +
                    "-fx-border-width:1;" +
                    "-fx-border-radius:14;"
            );

            value.setOpacity(1.0);
            titleLabel.setOpacity(1.0);
            subLabel.setOpacity(1.0);
            value.setTextFill(Color.web(WHITE));
            value.setStyle(
                    "-fx-font-size:30px;" +
                    "-fx-font-weight:900;"
            );
        });

        return card;
    }


   

    private VBox createFilterSection() {
        HBox filterRow = new HBox(8);
        filterRow.setAlignment(Pos.CENTER_LEFT);

        Button all = createFilterButton("All Bids", "All");
        Button active = createFilterButton("Active", "Active");
        Button won = createFilterButton("Won", "Won");
        Button outbid = createFilterButton("Outbid", "Outbid");
        Button lost = createFilterButton("Lost", "Lost");
        Button cancelled = createFilterButton("Cancelled", "Cancelled");

        filterRow.getChildren().addAll(all, active, won, outbid, lost, cancelled);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        searchField = new TextField();
        searchField.setPromptText("Search by auction name or ID...");
        searchField.setPrefWidth(320);
        searchField.setPrefHeight(44);
        String searchNormalStyle =
                "-fx-background-color:#11111B;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-prompt-text-fill:#756D80;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-padding:0 14 0 14;";

        String searchFocusStyle =
                "-fx-background-color:#15111D;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-prompt-text-fill:#756D80;" +
                "-fx-border-color:#A855F7;" +
                "-fx-border-width:1.5;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-padding:0 14 0 14;";

        searchField.setStyle(searchNormalStyle);

        searchField.focusedProperty().addListener((obs, oldFocus, focused) -> {
            searchField.setStyle(focused ? searchFocusStyle : searchNormalStyle);
        });

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            searchText = newValue == null ? "" : newValue.trim().toLowerCase();
            renderBidList();
        });

        HBox row = new HBox(14, filterRow, spacer, searchField);
        row.setAlignment(Pos.CENTER_LEFT);

        VBox box = new VBox(row);
        box.setPadding(new Insets(8, 0, 0, 0));
        return box;
    }

    private Button createFilterButton(String text, String filter) {
        Button button = new Button(text);
        button.setPrefHeight(44);
        button.setStyle(filter.equals(selectedFilter) ? activeFilterStyle() : normalFilterStyle());

        button.setOnMouseEntered(e -> {
            if (!filter.equals(selectedFilter)) {
                button.setStyle(hoverFilterStyle());
            }
        });

        button.setOnMouseExited(e -> {
            button.setStyle(
                    filter.equals(selectedFilter)
                            ? activeFilterStyle()
                            : normalFilterStyle()
            );
        });

        button.setOnAction(e -> {
            selectedFilter = filter;
            updateFilterButtons();
            renderBidList();
        });

        filterButtons.put(filter, button);
        return button;
    }

    private void updateFilterButtons() {
        for (Map.Entry<String, Button> entry : filterButtons.entrySet()) {
            if (entry.getKey().equals(selectedFilter)) {
                entry.getValue().setStyle(activeFilterStyle());
            } else {
                entry.getValue().setStyle(normalFilterStyle());
            }
        }
    }

    private String activeFilterStyle() {
        return "-fx-background-color:#3B1E60;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-border-color:#8B3DFF;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:0 16 0 16;" +
                "-fx-cursor:hand;";
    }

    private String hoverFilterStyle() {
        return "-fx-background-color:#302044;" +
                "-fx-text-fill:#E8D8FF;" +
                "-fx-border-color:#8B3DFF;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:15px;" +
                "-fx-padding:0 16 0 16;" +
                "-fx-cursor:hand;";
    }

    private String normalFilterStyle() {
        return "-fx-background-color:#21172C;" +
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-border-color:transparent;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:15px;" +
                "-fx-padding:0 16 0 16;" +
                "-fx-cursor:hand;";
    }

    
    private VBox createBidListSection() {
        bidListBox = new VBox(10);
        resultLabel = new Label();
        resultLabel.setStyle(
                "-fx-text-fill:#9E93AA;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:600;" +
                "-fx-padding:2 0 0 2;"
        );

        VBox box = new VBox(10);
        box.getChildren().addAll(bidListBox, resultLabel);

        renderBidList();
        return box;
    }

  

    private void renderBidList() {
        if (bidListBox == null) {
            return;
        }

        bidListBox.getChildren().clear();

        List<BidRowData> filtered = allBidRows.stream()
                .filter(this::matchesFilter)
                .filter(this::matchesSearch)
                .collect(Collectors.toList());

        if (filtered.isEmpty()) {
            bidListBox.getChildren().add(createEmptyState());
            if (resultLabel != null) {
             
                resultLabel.setText("");
            }
            return;
        }

        for (BidRowData row : filtered) {
            bidListBox.getChildren().add(createBidCard(row));
        }

        if (resultLabel != null) {
            resultLabel.setText(
                    "Showing " + filtered.size() +
                    " auction" + (filtered.size() == 1 ? "" : "s")
            );
        }
    }

   
    private HBox createBidCard(BidRowData data) {
        AuctionModel auction = data.auction;

        ImageView image = createAuctionImage(auction);
        VBox leftInfo = createAuctionInfo(data);
        VBox middleInfo = createStatusInfo(data);
        VBox bidInfo = createBidInfo(data);
        VBox rightInfo = createRightStatus(data);

        Region dividerOne = new Region();
        dividerOne.setPrefWidth(1);
        dividerOne.setMinWidth(1);
        dividerOne.setMaxHeight(86);
        dividerOne.setStyle("-fx-background-color:#35263F;");

        Region dividerTwo = new Region();
        dividerTwo.setPrefWidth(1);
        dividerTwo.setMinWidth(1);
        dividerTwo.setMaxHeight(86);
        dividerTwo.setStyle("-fx-background-color:#35263F;");

        HBox card = new HBox(
                16, image, leftInfo, middleInfo, dividerOne, bidInfo, dividerTwo, rightInfo
        );
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(12));
        card.setPrefHeight(155);
        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle(
                "-fx-background-color:" + CARD_DARK + ";" +
                "-fx-border-color:#382747;" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;"
        );

        HBox.setHgrow(leftInfo, Priority.ALWAYS);

        String normalCardStyle =
                "-fx-background-color:" + CARD_DARK + ";" +
                "-fx-border-color:#382747;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:14;" +
                "-fx-background-radius:14;" +
                "-fx-cursor:hand;";

        String hoverCardStyle =
                "-fx-background-color:#1D1728;" +
                "-fx-border-color:#8B3DFF;" +
                "-fx-border-width:1.3;" +
                "-fx-border-radius:14;" +
                "-fx-background-radius:14;" +
                "-fx-cursor:hand;";

        card.setStyle(normalCardStyle);

        DropShadow bidGlow = new DropShadow();
        bidGlow.setRadius(22);
        bidGlow.setSpread(0.12);
        bidGlow.setColor(Color.web("#8B3DFF", 0.55));

        ScaleTransition cardIn =
                new ScaleTransition(javafx.util.Duration.millis(150), card);
        cardIn.setToX(1.012);
        cardIn.setToY(1.012);

        ScaleTransition cardOut =
                new ScaleTransition(javafx.util.Duration.millis(130), card);
        cardOut.setToX(1.0);
        cardOut.setToY(1.0);

        card.setOnMouseEntered(e -> {
            cardOut.stop();
            cardIn.playFromStart();
            card.setEffect(bidGlow);
            card.setStyle(hoverCardStyle);
        });

        card.setOnMouseExited(e -> {
            cardIn.stop();
            cardOut.playFromStart();
            card.setEffect(null);
            card.setStyle(normalCardStyle);
        });

        return card;
    }

    // =====================================================
    // IMAGE
    // =====================================================

    private ImageView createAuctionImage(AuctionModel auction) {
        ImageView imageView = new ImageView();
        imageView.setFitWidth(145);
        imageView.setFitHeight(128);
        imageView.setPreserveRatio(false);
        imageView.setSmooth(true);

        try {
            if (auction.getImageUrls() != null &&
                    !auction.getImageUrls().isEmpty() &&
                    auction.getImageUrls().get(0) != null &&
                    !auction.getImageUrls().get(0).isBlank()) {

                Image image = new Image(
                        auction.getImageUrls().get(0),
                        150,
                        128,
                        false,
                        true,
                        true
                );
                imageView.setImage(image);
            }
        } catch (Exception e) {
            // Keep empty on error
        }

        imageView.setStyle(
                "-fx-background-color:#0F0C17;" +
                "-fx-border-color:#4D2871;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;"
        );
        return imageView;
    }

    // =====================================================
    // AUCTION INFO
    // =====================================================

    private VBox createAuctionInfo(BidRowData data) {
        AuctionModel auction = data.auction;

        Label name = new Label(safe(auction.getAssetName(), "Unnamed Auction"));
        name.setTextFill(Color.web(WHITE));
        name.setStyle(
                "-fx-font-size:20px;" +
                "-fx-font-weight:bold;"
        );

        Label auctionId = new Label(safe(auction.getAuctionId(), ""));
        auctionId.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:15px;"
        );

        Label category = new Label(safe(auction.getCategory(), "Other"));
        category.setStyle(
                "-fx-background-color:#382453;" +
                "-fx-text-fill:#C9A1FF;" +
                "-fx-padding:5 9 5 9;" +
                "-fx-background-radius:6;" +
                "-fx-font-size:15px;"
        );

        String location = safe(auction.getCity(), "");
        if (auction.getState() != null && !auction.getState().isBlank()) {
            if (!location.isBlank()) {
                location += ", ";
            }
            location += auction.getState();
        }

        Label locationLabel = new Label("⌖ " + (location.isBlank() ? "Location not available" : location));
        locationLabel.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:15px;"
        );

        VBox box = new VBox(7, name, auctionId, category, locationLabel);
        box.setMinWidth(230);
        return box;
    }

    // =====================================================
    // STATUS INFO
    // =====================================================

    private VBox createStatusInfo(BidRowData data) {
        String status = getBidStatus(data);

        Label statusLabel = new Label();
        Label timeLabel = new Label();
        Label dateLabel = new Label();

        if ("Active".equals(status)) {
            statusLabel.setText("● Live Auction");
            statusLabel.setTextFill(javafx.scene.paint.Color.web(GREEN));

            timeLabel.setText("◷ " + getRemainingTime(data.auction));
            timeLabel.setStyle("-fx-text-fill:" + GREEN + "; -fx-font-size:15px;");

            dateLabel.setText("▣ " + formatDateTime(data.auction.getEndTime()));
        } else if ("Won".equals(status)) {
            statusLabel.setText("● Auction Ended");
            statusLabel.setTextFill(javafx.scene.paint.Color.web(GREEN));

            timeLabel.setText("✓ You won this auction");
            timeLabel.setStyle("-fx-text-fill:" + GREEN + "; -fx-font-size:15px;");

            dateLabel.setText("▣ " + formatDateTime(data.auction.getEndTime()));
        } else if ("Outbid".equals(status)) {
            statusLabel.setText("● Live Auction");
            statusLabel.setTextFill(javafx.scene.paint.Color.web(ORANGE));

            timeLabel.setText("⚠ You have been outbid");
            timeLabel.setStyle("-fx-text-fill:" + ORANGE + "; -fx-font-size:15px;");

            dateLabel.setText("▣ " + formatDateTime(data.auction.getEndTime()));
        } else if ("Lost".equals(status)) {
            statusLabel.setText("● Auction Ended");
            statusLabel.setTextFill(javafx.scene.paint.Color.web(MUTED));

            timeLabel.setText("Auction completed");
            timeLabel.setStyle("-fx-text-fill:" + MUTED + "; -fx-font-size:15px;");

            dateLabel.setText("▣ " + formatDateTime(data.auction.getEndTime()));
        } else {
            statusLabel.setText("● Cancelled");
            statusLabel.setTextFill(javafx.scene.paint.Color.web(RED));

            timeLabel.setText("Auction was cancelled");
            timeLabel.setStyle("-fx-text-fill:" + RED + "; -fx-font-size:15px;");

            dateLabel.setText("▣ " + formatDateTime(data.auction.getEndTime()));
        }

        statusLabel.setStyle("-fx-font-size:15px; -fx-font-weight:bold;");
        dateLabel.setStyle("-fx-text-fill:" + MUTED + "; -fx-font-size:15px;");

        VBox box = new VBox(9, statusLabel, timeLabel, dateLabel);
        box.setMinWidth(180);
        return box;
    }

    // =====================================================
    // BID INFO
    // =====================================================

    private VBox createBidInfo(BidRowData data) {
        Label yourBidTitle = smallLabel("Your Bid");
        Label yourBid = bigPurpleLabel(formatMoney(data.highestBuyerBid));

        DropShadow bidAmountGlow =
                new DropShadow(10, Color.web("#C084FC", 0.28));
        yourBid.setEffect(bidAmountGlow);

        Label totalBidsTitle = smallLabel("Your Total Bids");
        Label totalBids = new Label(String.valueOf(data.buyerBidCount));
        totalBids.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:19px;" +
                "-fx-font-weight:bold;"
        );

        Label auctionBids = smallLabel(data.totalAuctionBids + " total bids in auction");

        VBox box = new VBox(4, yourBidTitle, yourBid, totalBidsTitle, totalBids, auctionBids);
        box.setMinWidth(160);
        return box;
    }

    // =====================================================
    // RIGHT STATUS
    // =====================================================

    private VBox createRightStatus(BidRowData data) {
        String status = getBidStatus(data);
        Label badge = new Label();
        badge.setOpacity(1.0);
        String color;

        if ("Active".equals(status)) {
            badge.setText("● Active Bid");
            color = GREEN;
        } else if ("Won".equals(status)) {
            badge.setText("🏆 Won");
            color = GREEN;
        } else if ("Outbid".equals(status)) {
            badge.setText("✕ Outbid");
            color = RED;
        } else if ("Lost".equals(status)) {
            badge.setText("Lost");
            color = MUTED;
        } else {
            badge.setText("Cancelled");
            color = RED;
        }

        badge.setAlignment(Pos.CENTER);
        badge.setPrefWidth(150);
        badge.setPrefHeight(40);
        String badgeStyle =
                "-fx-background-color:#1E1B28;" +
                "-fx-border-color:" + color + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:" + color + ";" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;";

        badge.setStyle(
                badgeStyle +
                "-fx-background-insets:0;" +
                "-fx-padding:0 12 0 12;"
        );

        DropShadow badgeGlow =
                new DropShadow(14, Color.web(color, 0.38));

        badge.setOnMouseEntered(e -> badge.setEffect(badgeGlow));
        badge.setOnMouseExited(e -> badge.setEffect(null));

        Button details = new Button("◉  View Details");
        details.setPrefWidth(150);
        details.setPrefHeight(40);
        String detailsNormal =
                "-fx-background-color:transparent;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:" + PURPLE_LIGHT + ";" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;";

        String detailsHover =
                "-fx-background-color:#32184A;" +
                "-fx-border-color:#A855F7;" +
                "-fx-border-width:1.3;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:#E9D5FF;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;";

        details.setStyle(detailsNormal);

        DropShadow detailsGlow =
                new DropShadow(15, Color.web("#A855F7", 0.48));

        details.setOnMouseEntered(e -> {
            details.setStyle(detailsHover);
            details.setEffect(detailsGlow);
        });

        details.setOnMouseExited(e -> {
            details.setStyle(detailsNormal);
            details.setEffect(null);
        });

        details.setOnAction(e -> openAuctionDetails(data.auction));

        VBox box = new VBox(10, badge, details);
        box.setAlignment(Pos.CENTER_RIGHT);
        box.setMinWidth(155);

     
        box.setPadding(new Insets(2, 0, 2, 0));

        return box;
    }

   
    private void openAuctionDetails(AuctionModel auction) {
        if (auction == null || auction.getAuctionId() == null) {
            return;
        }

        try {
            AuctionDetails details = new AuctionDetails(
                    auction.getAuctionId(),
                    buyerId,
                    user
            );

            SplashScreen.splashStage.setScene(details.getScene());
           
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean matchesFilter(BidRowData data) {
        if ("All".equals(selectedFilter)) {
            return true;
        }
        return getBidStatus(data).equalsIgnoreCase(selectedFilter);
    }

    private boolean matchesSearch(BidRowData data) {
        if (searchText == null || searchText.isBlank()) {
            return true;
        }

        String name = safe(data.auction.getAssetName(), "").toLowerCase();
        String auctionId = safe(data.auction.getAuctionId(), "").toLowerCase();

        return name.contains(searchText) || auctionId.contains(searchText);
    }

    private String getBidStatus(BidRowData data) {
        AuctionModel auction = data.auction;
        String auctionStatus = safe(auction.getStatus(), "");

        if ("Cancelled".equalsIgnoreCase(auctionStatus)) {
            return "Cancelled";
        }

        if ("Live".equalsIgnoreCase(auctionStatus)) {
            if (buyerId.equals(safe(auction.getHighestBidderId(), ""))) {
                return "Active";
            }
            return "Outbid";
        }

        if ("Completed".equalsIgnoreCase(auctionStatus)) {
            if (buyerId.equals(safe(auction.getHighestBidderId(), ""))) {
                return "Won";
            }
            return "Lost";
        }

        return "Lost";
    }

  
    private void updateSummaryValues() {
        if (totalBidsValue == null) {
            return;
        }

        int totalBidCount = allBidRows.stream()
                .mapToInt(row -> row.buyerBidCount)
                .sum();

        int activeCount = (int) allBidRows.stream()
                .filter(row -> "Active".equals(getBidStatus(row)))
                .count();

        int wonCount = (int) allBidRows.stream()
                .filter(row -> "Won".equals(getBidStatus(row)))
                .count();

        double totalSpent = allBidRows.stream()
                .filter(row -> "Won".equals(getBidStatus(row)))
                .mapToDouble(row -> parseAmount(row.auction.getCurrentBid()))
                .sum();

        totalBidsValue.setText(String.valueOf(totalBidCount));
        activeBidsValue.setText(String.valueOf(activeCount));
        wonAuctionsValue.setText(String.valueOf(wonCount));
        totalSpentValue.setText(formatMoney(totalSpent));
    }

   
    private void refreshPage() {
        loadBidData();
        updateSummaryValues();
        renderBidList();
    }

   
    private VBox createEmptyState() {
        Label icon = new Label("ϟ");
        icon.setAlignment(Pos.CENTER);
        icon.setPrefSize(62, 62);
        icon.setStyle(
                "-fx-background-color:#2A1A3B;" +
                "-fx-text-fill:" + PURPLE_LIGHT + ";" +
                "-fx-font-size:28px;" +
                "-fx-background-radius:50%;"
        );

        Label title = new Label("No Bids Found");
        title.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:20px;" +
                "-fx-font-weight:bold;"
        );

        Label text = new Label("When you participate and place bids in auctions, they will appear here.");
        text.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:15px;"
        );

        VBox box = new VBox(12, icon, title, text);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(80, 20, 80, 20));
        return box;
    }

   
    private double getHighestBid(List<BidModel> bids) {
        if (bids == null || bids.isEmpty()) {
            return 0;
        }

        return bids.stream()
                .mapToDouble(bid -> parseAmount(bid.getBidAmount()))
                .max()
                .orElse(0);
    }

    private double parseAmount(String value) {
        if (value == null || value.isBlank()) {
            return 0;
        }

        try {
            String cleaned = value.replaceAll("[^0-9.]", "");
            if (cleaned.isBlank()) {
                return 0;
            }
            return Double.parseDouble(cleaned);
        } catch (Exception e) {
            return 0;
        }
    }

    private String formatMoney(double amount) {
        if (amount >= 10000000) {
            return "₹ " + String.format("%.2f Cr", amount / 10000000.0);
        }
        if (amount >= 100000) {
            return "₹ " + String.format("%.2f L", amount / 100000.0);
        }
        return "₹ " + String.format("%,.0f", amount);
    }

    private String formatDateTime(String value) {
        if (value == null || value.isBlank()) {
            return "Date unavailable";
        }

        try {
            LocalDateTime dateTime = LocalDateTime.parse(value);
            return dateTime.format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"));
        } catch (DateTimeParseException e) {
            return value;
        }
    }

    private String getRemainingTime(AuctionModel auction) {
        if (auction == null || auction.getEndTime() == null || auction.getEndTime().isBlank()) {
            return "Live";
        }

        try {
            LocalDateTime end = LocalDateTime.parse(auction.getEndTime());
            LocalDateTime now = LocalDateTime.now();

            if (!end.isAfter(now)) {
                return "Ending now";
            }

            Duration duration = Duration.between(now, end);
            long days = duration.toDays();
            long hours = duration.toHours() % 24;
            long minutes = duration.toMinutes() % 60;

            if (days > 0) {
                return "Ends in " + days + "d " + hours + "h";
            }
            if (hours > 0) {
                return "Ends in " + hours + "h " + minutes + "m";
            }
            return "Ends in " + Math.max(1, minutes) + "m";
        } catch (Exception e) {
            return "Live";
        }
    }

    private Label smallLabel(String text) {
        Label label = new Label(text);
        label.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:15px;"
        );
        return label;
    }

    private Label bigPurpleLabel(String text) {
        Label label = new Label(text);
        label.setStyle(
                "-fx-text-fill:" + PURPLE_LIGHT + ";" +
                "-fx-font-size:20px;" +
                "-fx-font-weight:bold;"
        );
        return label;
    }

    private String safe(String value, String defaultValue) {
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        return value;
    }

   
    private static class BidRowData {
        private AuctionModel auction;
        private BidModel latestBid;
        private int buyerBidCount;
        private int totalAuctionBids;
        private double highestBuyerBid;
    }
}