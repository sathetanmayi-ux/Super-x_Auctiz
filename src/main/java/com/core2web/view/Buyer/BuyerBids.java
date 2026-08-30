package com.core2web.view.Buyer;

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
import com.core2web.controller.UserController;

import com.core2web.model.AuctionModel;
import com.core2web.model.BidModel;
import com.core2web.model.BuyerModel;
import com.core2web.model.UserModel;

import javafx.animation.ScaleTransition;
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

    // =====================================================
    // COLORS
    // =====================================================

    private static final String BG = "#18051F";
    private static final String CARD = "#21172C";
    private static final String CARD_HOVER = "#2D183E";
    private static final String CARD_DARK = "#171321";
    private static final String BORDER = "#4D2871";
    private static final String BORDER_HOVER = "#8B3DFF";

    private static final String WHITE = "#F3EEF7";
    private static final String MUTED = "#AAA1B5";

    private static final String PURPLE = "#7C3AED";
    private static final String PURPLE_LIGHT = "#C084FC";

    private static final String GREEN = "#5EE08C";
    private static final String RED = "#FF6478";
    private static final String ORANGE = "#F5A65B";

    // =====================================================
    // CONTROLLERS
    // =====================================================

    private final AuctionController auctionController = new AuctionController();
    private final BidController bidController = new BidController();
    private final BuyerController buyerController = new BuyerController();
    private final UserController userController = new UserController();

    // =====================================================
    // DATA
    // =====================================================

    private final String buyerId;
    private UserModel user;
    private final List<BidRowData> allBidRows = new ArrayList<>();
    private String selectedFilter = "All";
    private String searchText = "";

    // =====================================================
    // UI
    // =====================================================

    private VBox root;
    private VBox bidListBox;

    private Label totalBidsValue;
    private Label activeBidsValue;
    private Label wonAuctionsValue;
    private Label totalSpentValue;

    private Label resultLabel;
    private TextField searchField;

    private final Map<String, Button> filterButtons = new HashMap<>();

    // =====================================================
    // CONSTRUCTOR
    // =====================================================

    public BuyerBids(String buyerId) {
        this.buyerId = buyerId;
        loadUser();
    }

    // =====================================================
    // GET CONTENT
    // =====================================================

    public Node getContent() {
        root = new VBox(18);
        root.setPadding(new Insets(30, 28, 35, 28));
        root.setFillWidth(true);
        root.setStyle("-fx-background-color:" + BG + ";");

        loadBidData();

        root.getChildren().addAll(
                createHeader(),
                createSummaryCards(),
                createFilterSection(),
                createBidListSection()
        );

        return root;
    }

    // =====================================================
    // LOAD USER
    // =====================================================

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

    // =====================================================
    // LOAD ALL BID DATA
    // =====================================================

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
                // Continue with available data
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

    // =====================================================
    // HEADER
    // =====================================================

    private HBox createHeader() {
        VBox textBox = new VBox(5);

        Label title = new Label("My Bids");
        title.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:26px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle = new Label("Track and manage all your active and past auction bids");
        subtitle.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:13px;"
        );

        textBox.getChildren().addAll(title, subtitle);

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
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );
        refresh.setOnAction(e -> refreshPage());

        String buyerDisplayId = buyerId == null ? "BUYER" : buyerId;

        Label buyerTag = new Label("BUYER");
        buyerTag.setStyle(
                "-fx-background-color:#51258A;" +
                "-fx-text-fill:#D5A7FF;" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:5 9 5 9;" +
                "-fx-background-radius:10;"
        );

        Label idLabel = new Label(buyerDisplayId);
        idLabel.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:11px;"
        );

        HBox buyerBox = new HBox(8, buyerTag, idLabel);
        buyerBox.setAlignment(Pos.CENTER);
        buyerBox.setPadding(new Insets(10, 16, 10, 16));
        buyerBox.setStyle(
                "-fx-background-color:#21172C;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:18;" +
                "-fx-background-radius:18;"
        );

        HBox header = new HBox(12, textBox, spacer, refresh, buyerBox);
        header.setAlignment(Pos.CENTER_LEFT);
        return header;
    }

    // =====================================================
    // SUMMARY CARDS WITH ZOOM & DARK PURPLE HOVER EFFECT
    // =====================================================

    private HBox createSummaryCards() {
        totalBidsValue = new Label();
        activeBidsValue = new Label();
        wonAuctionsValue = new Label();
        totalSpentValue = new Label();

        updateSummaryValues();

        VBox totalCard = createSummaryCard("⚒", "#3A2457", "Total Bids Placed", totalBidsValue, "All time");
        VBox activeCard = createSummaryCard("ϟ", "#183B36", "Active Bids", activeBidsValue, "Currently live");
        VBox wonCard = createSummaryCard("⚖", "#173455", "Won Auctions", wonAuctionsValue, "Successfully won");
        VBox spentCard = createSummaryCard("₹", "#4A321C", "Total Spent", totalSpentValue, "In won auctions");

        HBox cards = new HBox(12, totalCard, activeCard, wonCard, spentCard);

        HBox.setHgrow(totalCard, Priority.ALWAYS);
        HBox.setHgrow(activeCard, Priority.ALWAYS);
        HBox.setHgrow(wonCard, Priority.ALWAYS);
        HBox.setHgrow(spentCard, Priority.ALWAYS);

        return cards;
    }

    private VBox createSummaryCard(
            String icon,
            String iconBackground,
            String title,
            Label value,
            String subtitle) {

        Label iconLabel = new Label(icon);
        iconLabel.setAlignment(Pos.CENTER);
        iconLabel.setPrefSize(58, 58);
        iconLabel.setStyle(
                "-fx-background-color:" + iconBackground + ";" +
                "-fx-text-fill:" + PURPLE_LIGHT + ";" +
                "-fx-font-size:26px;" +
                "-fx-background-radius:11;"
        );

        VBox text = new VBox(6);

        Label titleLabel = new Label(title);
        titleLabel.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:12px;"
        );

        value.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:23px;" +
                "-fx-font-weight:bold;"
        );

        Label subLabel = new Label(subtitle);
        subLabel.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:11px;"
        );

        text.getChildren().addAll(titleLabel, value, subLabel);

        HBox row = new HBox(14, iconLabel, text);
        row.setAlignment(Pos.CENTER_LEFT);

        VBox card = new VBox(row);
        card.setPadding(new Insets(18));
        card.setPrefHeight(102);
        card.setMaxWidth(Double.MAX_VALUE);

        String defaultStyle =
                "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;" +
                "-fx-cursor:hand;";

        String hoverStyle =
                "-fx-background-color:" + CARD_HOVER + ";" +
                "-fx-border-color:" + BORDER_HOVER + ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;" +
                "-fx-cursor:hand;";

        card.setStyle(defaultStyle);

        // Purple Glow Effect
        DropShadow glow = new DropShadow(18, Color.web(BORDER_HOVER, 0.4));

        // Smooth Zoom In/Zoom Out Scale Animation
        ScaleTransition zoomIn = new ScaleTransition(javafx.util.Duration.millis(180), card);
        zoomIn.setToX(1.035);
        zoomIn.setToY(1.035);

        ScaleTransition zoomOut = new ScaleTransition(javafx.util.Duration.millis(180), card);
        zoomOut.setToX(1.0);
        zoomOut.setToY(1.0);

        card.setOnMouseEntered(e -> {
            card.setStyle(hoverStyle);
            card.setEffect(glow);
            zoomOut.stop();
            zoomIn.playFromStart();
        });

        card.setOnMouseExited(e -> {
            card.setStyle(defaultStyle);
            card.setEffect(null);
            zoomIn.stop();
            zoomOut.playFromStart();
        });

        return card;
    }

    // =====================================================
    // FILTER SECTION
    // =====================================================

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
        searchField.setPrefHeight(42);
        searchField.setStyle(
                "-fx-background-color:#11111B;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-prompt-text-fill:#756D80;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;" +
                "-fx-padding:0 14 0 14;"
        );

        searchField.textProperty().addListener((observable, oldValue, newValue) -> {
            searchText = newValue == null ? "" : newValue.trim().toLowerCase();
            renderBidList();
        });

        HBox row = new HBox(12, filterRow, spacer, searchField);
        row.setAlignment(Pos.CENTER_LEFT);

        VBox box = new VBox(row);
        box.setPadding(new Insets(8, 0, 0, 0));
        return box;
    }

    private Button createFilterButton(String text, String filter) {
        Button button = new Button(text);
        button.setPrefHeight(40);
        button.setStyle(filter.equals(selectedFilter) ? activeFilterStyle() : normalFilterStyle());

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
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:0 16 0 16;" +
                "-fx-cursor:hand;";
    }

    private String normalFilterStyle() {
        return "-fx-background-color:#21172C;" +
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-border-color:transparent;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:12px;" +
                "-fx-padding:0 16 0 16;" +
                "-fx-cursor:hand;";
    }

    // =====================================================
    // BID LIST
    // =====================================================

    private VBox createBidListSection() {
        bidListBox = new VBox(10);
        resultLabel = new Label();
        resultLabel.setStyle("-fx-text-fill:" + MUTED + "; -fx-font-size:12px;");

        VBox box = new VBox(10);
        box.getChildren().addAll(bidListBox, resultLabel);

        renderBidList();
        return box;
    }

    // =====================================================
    // RENDER BID LIST (REMOVED UNWANTED TEXT WHEN EMPTY)
    // =====================================================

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
                // Cleared the bottom duplicate "No matching bids found." text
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

    // =====================================================
    // BID CARD
    // =====================================================

    private HBox createBidCard(BidRowData data) {
        AuctionModel auction = data.auction;

        ImageView image = createAuctionImage(auction);
        VBox leftInfo = createAuctionInfo(data);
        VBox middleInfo = createStatusInfo(data);
        VBox bidInfo = createBidInfo(data);
        VBox rightInfo = createRightStatus(data);

        HBox card = new HBox(16, image, leftInfo, middleInfo, bidInfo, rightInfo);
        card.setAlignment(Pos.CENTER_LEFT);
        card.setPadding(new Insets(12));
        card.setPrefHeight(145);
        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle(
                "-fx-background-color:" + CARD_DARK + ";" +
                "-fx-border-color:#382747;" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;"
        );

        HBox.setHgrow(leftInfo, Priority.ALWAYS);
        return card;
    }

    // =====================================================
    // IMAGE
    // =====================================================

    private ImageView createAuctionImage(AuctionModel auction) {
        ImageView imageView = new ImageView();
        imageView.setFitWidth(145);
        imageView.setFitHeight(118);
        imageView.setPreserveRatio(false);
        imageView.setSmooth(true);

        try {
            if (auction.getImageUrls() != null &&
                    !auction.getImageUrls().isEmpty() &&
                    auction.getImageUrls().get(0) != null &&
                    !auction.getImageUrls().get(0).isBlank()) {

                Image image = new Image(
                        auction.getImageUrls().get(0),
                        145,
                        118,
                        false,
                        true,
                        true
                );
                imageView.setImage(image);
            }
        } catch (Exception e) {
            // Keep empty on error
        }

        imageView.setStyle("-fx-background-color:#0F0C17;");
        return imageView;
    }

    // =====================================================
    // AUCTION INFO
    // =====================================================

    private VBox createAuctionInfo(BidRowData data) {
        AuctionModel auction = data.auction;

        Label name = new Label(safe(auction.getAssetName(), "Unnamed Auction"));
        name.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        Label auctionId = new Label(safe(auction.getAuctionId(), ""));
        auctionId.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:10px;"
        );

        Label category = new Label(safe(auction.getCategory(), "Other"));
        category.setStyle(
                "-fx-background-color:#382453;" +
                "-fx-text-fill:#C9A1FF;" +
                "-fx-padding:5 9 5 9;" +
                "-fx-background-radius:6;" +
                "-fx-font-size:10px;"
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
                "-fx-font-size:11px;"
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
            timeLabel.setStyle("-fx-text-fill:" + GREEN + "; -fx-font-size:11px;");

            dateLabel.setText("▣ " + formatDateTime(data.auction.getEndTime()));
        } else if ("Won".equals(status)) {
            statusLabel.setText("● Auction Ended");
            statusLabel.setTextFill(javafx.scene.paint.Color.web(GREEN));

            timeLabel.setText("✓ You won this auction");
            timeLabel.setStyle("-fx-text-fill:" + GREEN + "; -fx-font-size:11px;");

            dateLabel.setText("▣ " + formatDateTime(data.auction.getEndTime()));
        } else if ("Outbid".equals(status)) {
            statusLabel.setText("● Live Auction");
            statusLabel.setTextFill(javafx.scene.paint.Color.web(ORANGE));

            timeLabel.setText("⚠ You have been outbid");
            timeLabel.setStyle("-fx-text-fill:" + ORANGE + "; -fx-font-size:11px;");

            dateLabel.setText("▣ " + formatDateTime(data.auction.getEndTime()));
        } else if ("Lost".equals(status)) {
            statusLabel.setText("● Auction Ended");
            statusLabel.setTextFill(javafx.scene.paint.Color.web(MUTED));

            timeLabel.setText("Auction completed");
            timeLabel.setStyle("-fx-text-fill:" + MUTED + "; -fx-font-size:11px;");

            dateLabel.setText("▣ " + formatDateTime(data.auction.getEndTime()));
        } else {
            statusLabel.setText("● Cancelled");
            statusLabel.setTextFill(javafx.scene.paint.Color.web(RED));

            timeLabel.setText("Auction was cancelled");
            timeLabel.setStyle("-fx-text-fill:" + RED + "; -fx-font-size:11px;");

            dateLabel.setText("▣ " + formatDateTime(data.auction.getEndTime()));
        }

        statusLabel.setStyle("-fx-font-size:12px; -fx-font-weight:bold;");
        dateLabel.setStyle("-fx-text-fill:" + MUTED + "; -fx-font-size:11px;");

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

        Label totalBidsTitle = smallLabel("Your Total Bids");
        Label totalBids = new Label(String.valueOf(data.buyerBidCount));
        totalBids.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:17px;" +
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
        badge.setPrefHeight(36);
        badge.setStyle(
                "-fx-background-color:#1E1B28;" +
                "-fx-border-color:" + color + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:" + color + ";" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;"
        );

        Button details = new Button("◉  View Details");
        details.setPrefWidth(150);
        details.setPrefHeight(36);
        details.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:" + PURPLE_LIGHT + ";" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );
        details.setOnAction(e -> openAuctionDetails(data.auction));

        VBox box = new VBox(10, badge, details);
        box.setAlignment(Pos.CENTER_RIGHT);
        box.setMinWidth(155);
        return box;
    }

    // =====================================================
    // OPEN DETAILS
    // =====================================================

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

            javafx.stage.Stage stage = new javafx.stage.Stage();
            stage.setTitle("Auction Details");
            stage.setScene(details.getScene());
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =====================================================
    // FILTER LOGIC
    // =====================================================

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

    // =====================================================
    // STATUS CALCULATION
    // =====================================================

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

    // =====================================================
    // SUMMARY UPDATE
    // =====================================================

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

    // =====================================================
    // REFRESH
    // =====================================================

    private void refreshPage() {
        loadBidData();
        updateSummaryValues();
        renderBidList();
    }

    // =====================================================
    // EMPTY STATE
    // =====================================================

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
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;"
        );

        Label text = new Label("When you participate and place bids in auctions, they will appear here.");
        text.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:12px;"
        );

        VBox box = new VBox(12, icon, title, text);
        box.setAlignment(Pos.CENTER);
        box.setPadding(new Insets(80, 20, 80, 20));
        return box;
    }

    // =====================================================
    // HELPERS
    // =====================================================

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
                "-fx-font-size:10px;"
        );
        return label;
    }

    private Label bigPurpleLabel(String text) {
        Label label = new Label(text);
        label.setStyle(
                "-fx-text-fill:" + PURPLE_LIGHT + ";" +
                "-fx-font-size:18px;" +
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

    // =====================================================
    // INNER DATA CLASS
    // =====================================================

    private static class BidRowData {
        private AuctionModel auction;
        private BidModel latestBid;
        private int buyerBidCount;
        private int totalAuctionBids;
        private double highestBuyerBid;
    }
}