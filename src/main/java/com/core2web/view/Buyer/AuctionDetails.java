package com.core2web.view.Buyer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.controller.BidController;
import com.core2web.model.AuctionModel;
import com.core2web.model.BidModel;
import com.core2web.model.UserModel;
import com.core2web.view.SplashScreen;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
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
import javafx.scene.shape.Rectangle;

public class AuctionDetails {

    private static final String BG = "#18051F";
    private static final String DARK = "#0A0D18";
    private static final String CARD = "#111524";
    private static final String BORDER = "#292338";
    private static final String PURPLE = "#7020D5";
    private static final String PURPLE_LIGHT = "#C084FC";
    private static final String WHITE = "#FFFFFF";
    private static final String MUTED = "#AAA6B8";
    private static final String GREEN = "#5EE08C";
    private static final String RED = "#FF6478";

    private final String auctionId;
    private final String buyerId;
    private final UserModel user;

    private final AuctionController auctionController =
            new AuctionController();

    private final BidController bidController =
            new BidController();

    private AuctionModel auction;

    private Label statusLabel;
    private Label currentBidLabel;
    private Label bidCountLabel;
    private VBox bidHistoryBox;

    public AuctionDetails(
            String auctionId,
            String buyerId,
            UserModel user) {

        this.auctionId = auctionId;
        this.buyerId = buyerId;
        this.user = user;
    }

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getScene() {

        auction =
                auctionController.getAuction(
                        auctionId
                );

        if (auction == null) {

            showError(
                    "Auction not found."
            );

            return null;
        }

        if (!"Approved".equalsIgnoreCase(
                auction.getVerificationStatus())) {

            showError(
                    "This auction is not available for buyers."
            );

            return null;
        }

        /*
         * Synchronize Scheduled -> Live -> Completed.
         */
        auctionController.synchronizeStatus(
                auctionId
        );

        /*
         * Fetch latest version after synchronization.
         */
        AuctionModel updated =
                auctionController.getAuction(
                        auctionId
                );

        if (updated != null) {

            auction = updated;
        }

        /*
         * Check approval again after fetching latest data.
         */
        if (!"Approved".equalsIgnoreCase(
                auction.getVerificationStatus())) {

            showError(
                    "This auction is no longer available."
            );

            return null;
        }

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" +
                BG +
                ";"
        );

        root.setTop(
                createTopBar()
        );

        VBox content =
                createContent();

        ScrollPane scroll =
                new ScrollPane(
                        content
                );

        scroll.setFitToWidth(true);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setStyle(
                "-fx-background-color:" +
                BG +
                ";" +
                "-fx-background:" +
                BG +
                ";" +
                "-fx-border-color:transparent;"
        );

        root.setCenter(scroll);

        return new Scene(
                root,
                1366,
                768
        );
    }

    // =========================================================
    // TOP BAR
    // =========================================================

    private HBox createTopBar() {

        HBox top =
                new HBox();

        top.setPrefHeight(70);

        top.setPadding(
                new Insets(
                        0,
                        25,
                        0,
                        25
                )
        );

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        top.setStyle(
                "-fx-background-color:" +
                "linear-gradient(" +
                "to bottom," +
                "#2D1E36 0%," +
                "#18051F 55%," +
                "#02060E 100%);" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-width:0 0 1 0;"
        );

        Button back =
                new Button(
                        "← Back"
                );

        back.setStyle(
                "-fx-background-color:#131728;" +
                "-fx-border-color:#343A58;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:12px;" +
                "-fx-cursor:hand;"
        );

        back.setOnAction(
                e -> goBack()
        );

        Label logo =
                new Label(
                        "◢ AUCTIZ"
                );

        logo.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:22px;" +
                "-fx-font-weight:bold;"
        );

        HBox.setMargin(
                logo,
                new Insets(
                        0,
                        0,
                        0,
                        25
                )
        );

        top.getChildren().addAll(
                back,
                logo
        );

        return top;
    }

    // =========================================================
    // MAIN CONTENT
    // =========================================================

    private VBox createContent() {

        VBox content =
                new VBox(20);

        content.setPadding(
                new Insets(
                        30,
                        55,
                        40,
                        55
                )
        );

        content.setStyle(
                "-fx-background-color:" +
                BG +
                ";"
        );

        Label title =
                new Label(
                        safe(
                                auction.getAssetName(),
                                "Auction"
                        )
                );

        title.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        Label id =
                new Label(
                        "Auction ID: " +
                        safe(
                                auction.getAuctionId(),
                                "-"
                        )
                );

        id.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:11px;"
        );

        HBox main =
                new HBox(25);

        VBox left =
                createLeftSection();

        VBox right =
                createRightSection();

        HBox.setHgrow(
                left,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                right,
                Priority.ALWAYS
        );

        main.getChildren().addAll(
                left,
                right
        );

        VBox description =
                createDescriptionSection();

        VBox bidHistory =
                createBidHistorySection();

        content.getChildren().addAll(
                title,
                id,
                main,
                description,
                bidHistory
        );

        return content;
    }

    // =========================================================
    // LEFT SECTION
    // =========================================================

    private VBox createLeftSection() {

        VBox box =
                new VBox(12);

        box.setPrefWidth(
                650
        );

        StackPane image =
                createMainImage();

        Label imageCount =
                new Label(
                        getImageCountText()
                );

        imageCount.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:11px;"
        );

        box.getChildren().addAll(
                image,
                imageCount
        );

        return box;
    }

    private StackPane createMainImage() {

        StackPane container =
                new StackPane();

        container.setPrefHeight(
                380
        );

        container.setMinHeight(
                380
        );

        container.setStyle(
                "-fx-background-color:" +
                DARK +
                ";" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:14;"
        );

        List<String> images =
                auction.getImageUrls();

        if (images != null &&
                !images.isEmpty()) {

            String imageUrl =
                    images.get(0);

            if (imageUrl != null &&
                    !imageUrl.isBlank()) {

                try {

                    Image image =
                            new Image(
                                    imageUrl,
                                    620,
                                    360,
                                    true,
                                    true,
                                    true
                            );

                    ImageView imageView =
                            new ImageView(
                                    image
                            );

                    imageView.setFitWidth(
                            620
                    );

                    imageView.setFitHeight(
                            360
                    );

                    imageView.setPreserveRatio(
                            true
                    );

                    Rectangle clip =
                            new Rectangle(
                                    620,
                                    360
                            );

                    clip.setArcWidth(
                            25
                    );

                    clip.setArcHeight(
                            25
                    );

                    imageView.setClip(
                            clip
                    );

                    container
                            .getChildren()
                            .add(
                                    imageView
                            );

                    return container;

                } catch (Exception e) {

                    e.printStackTrace();
                }
            }
        }

        Label placeholder =
                new Label(
                        "▣"
                );

        placeholder.setStyle(
                "-fx-text-fill:#4A4160;" +
                "-fx-font-size:60px;"
        );

        container
                .getChildren()
                .add(
                        placeholder
                );

        return container;
    }

    private String getImageCountText() {

        int count =
                auction.getImageUrls() == null
                        ? 0
                        : auction.getImageUrls().size();

        return count +
                " image(s)";
    }

    // =========================================================
    // RIGHT SECTION
    // =========================================================

    private VBox createRightSection() {

        VBox box =
                new VBox(14);

        box.setPrefWidth(
                500
        );

        box.setPadding(
                new Insets(20)
        );

        box.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:14;"
        );

        statusLabel =
                createStatusLabel();

        Label category =
                detailLabel(
                        "Category",
                        auction.getCategory()
                );

        Label dealer =
                detailLabel(
                        "Posted By Dealer",
                        auction.getDealerId()
                );

        Label location =
                detailLabel(
                        "Location",
                        location(
                                auction.getCity(),
                                auction.getState()
                        )
                );

        Label type =
                detailLabel(
                        "Auction Type",
                        auction.getAuctionType()
                );

        Label start =
                detailLabel(
                        "Start Time",
                        formatDateTime(
                                auction.getStartTime()
                        )
                );

        Label end =
                detailLabel(
                        "End Time",
                        formatDateTime(
                                auction.getEndTime()
                        )
                );

        Label startingPrice =
                detailLabel(
                        "Starting Price",
                        "₹ " +
                        safe(
                                auction.getStartingPrice(),
                                "0"
                        )
                );

        Label currentTitle =
                new Label(
                        "Current Bid"
                );

        currentTitle.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:11px;"
        );

        currentBidLabel =
                new Label(
                        "₹ " +
                        safe(
                                auction.getCurrentBid(),
                                auction.getStartingPrice()
                        )
                );

        currentBidLabel.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        bidCountLabel =
                new Label(
                        "Bids: " +
                        auction.getBidCount()
                );

        bidCountLabel.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:11px;"
        );

        Button bid =
                new Button(
                        "Place Bid"
                );

        bid.setMaxWidth(
                Double.MAX_VALUE
        );

        bid.setPrefHeight(
                45
        );

        bid.setStyle(
                "-fx-background-color:" +
                PURPLE +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;" +
                "-fx-cursor:hand;"
        );

        if (!"Live".equalsIgnoreCase(
                auction.getStatus())) {

            bid.setDisable(
                    true
            );

            bid.setText(
                    "Bidding Not Live"
            );
        }

        bid.setOnAction(
                e -> showBidDialog()
        );

        box.getChildren().addAll(
                statusLabel,
                category,
                dealer,
                location,
                type,
                start,
                end,
                startingPrice,
                currentTitle,
                currentBidLabel,
                bidCountLabel,
                bid
        );

        return box;
    }

    // =========================================================
    // STATUS
    // =========================================================

    private Label createStatusLabel() {

        statusLabel =
                new Label();

        updateStatusLabel();

        return statusLabel;
    }

    private void updateStatusLabel() {

        boolean live =
                "Live".equalsIgnoreCase(
                        auction.getStatus()
                );

        boolean completed =
                "Completed".equalsIgnoreCase(
                        auction.getStatus()
                );

        if (live) {

            statusLabel.setText(
                    "● LIVE"
            );

            statusLabel.setStyle(
                    "-fx-background-color:#31111A;" +
                    "-fx-text-fill:" +
                    RED +
                    ";" +
                    "-fx-font-size:12px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:7;" +
                    "-fx-padding:7 12 7 12;"
            );

        } else if (completed) {

            statusLabel.setText(
                    "● COMPLETED"
            );

            statusLabel.setStyle(
                    "-fx-background-color:#25252D;" +
                    "-fx-text-fill:" +
                    MUTED +
                    ";" +
                    "-fx-font-size:12px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:7;" +
                    "-fx-padding:7 12 7 12;"
            );

        } else {

            statusLabel.setText(
                    "● UPCOMING"
            );

            statusLabel.setStyle(
                    "-fx-background-color:#2D2140;" +
                    "-fx-text-fill:" +
                    PURPLE_LIGHT +
                    ";" +
                    "-fx-font-size:12px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:7;" +
                    "-fx-padding:7 12 7 12;"
            );
        }
    }

    // =========================================================
    // DESCRIPTION
    // =========================================================

    private VBox createDescriptionSection() {

        VBox box =
                new VBox(8);

        box.setPadding(
                new Insets(20)
        );

        box.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:14;"
        );

        Label title =
                new Label(
                        "Description"
                );

        title.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        Label description =
                new Label(
                        safe(
                                auction.getDescription(),
                                "No description available."
                        )
                );

        description.setWrapText(
                true
        );

        description.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:13px;"
        );

        box.getChildren().addAll(
                title,
                description
        );

        return box;
    }

    // =========================================================
    // BID HISTORY
    // =========================================================

    private VBox createBidHistorySection() {

        VBox box =
                new VBox(10);

        box.setPadding(
                new Insets(20)
        );

        box.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:14;"
        );

        Label title =
                new Label(
                        "Bid History"
                );

        title.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        bidHistoryBox =
                new VBox(7);

        loadBidHistory();

        box.getChildren().addAll(
                title,
                bidHistoryBox
        );

        return box;
    }

    private void loadBidHistory() {

        if (bidHistoryBox == null) {
            return;
        }

        bidHistoryBox
                .getChildren()
                .clear();

        List<BidModel> bids =
                bidController.getAuctionBids(
                        auctionId
                );

        if (bids == null ||
                bids.isEmpty()) {

            Label empty =
                    new Label(
                            "No bids have been placed yet."
                    );

            empty.setStyle(
                    "-fx-text-fill:" +
                    MUTED +
                    ";" +
                    "-fx-font-size:11px;"
            );

            bidHistoryBox
                    .getChildren()
                    .add(
                            empty
                    );

            return;
        }

        /*
         * Latest bids first.
         */
        bids.sort(
                Comparator.comparing(
                        BidModel::getBidTime,
                        Comparator.nullsLast(
                                Comparator.reverseOrder()
                        )
                )
        );

        for (BidModel bid : bids) {

            bidHistoryBox
                    .getChildren()
                    .add(
                            createBidRow(
                                    bid
                            )
                    );
        }
    }

    private HBox createBidRow(
            BidModel bid) {

        HBox row =
                new HBox(10);

        row.setPadding(
                new Insets(10)
        );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setStyle(
                "-fx-background-color:" +
                DARK +
                ";" +
                "-fx-background-radius:8;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:8;"
        );

        Label buyer =
                new Label(
                        "Buyer " +
                        maskBuyerId(
                                bid.getBuyerId()
                        )
                );

        buyer.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:11px;"
        );

        Label time =
                new Label(
                        formatDateTime(
                                bid.getBidTime()
                        )
                );

        time.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:9px;"
        );

        VBox details =
                new VBox(
                        2,
                        buyer,
                        time
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label amount =
                new Label(
                        "₹ " +
                        safe(
                                bid.getBidAmount(),
                                "0"
                        )
                );

        amount.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );

        row.getChildren().addAll(
                details,
                spacer,
                amount
        );

        return row;
    }

    private String maskBuyerId(
            String buyerId) {

        if (buyerId == null ||
                buyerId.isBlank()) {

            return "Unknown";
        }

        if (buyerId.length() <= 4) {

            return "****";
        }

        return buyerId.substring(
                        0,
                        2
                ) +
                "****" +
                buyerId.substring(
                        buyerId.length() - 2
                );
    }

    // =========================================================
    // PLACE BID
    // =========================================================

    private void showBidDialog() {

        /*
         * Fetch latest auction before opening
         * the bidding dialog.
         */
        AuctionModel latest =
                auctionController.getAuction(
                        auctionId
                );

        if (latest == null) {

            showError(
                    "Unable to load auction."
            );

            return;
        }

        auction = latest;

        auctionController.synchronizeStatus(
                auctionId
        );

        latest =
                auctionController.getAuction(
                        auctionId
                );

        if (latest != null) {

            auction = latest;
        }

        if (!"Approved".equalsIgnoreCase(
                auction.getVerificationStatus())) {

            showError(
                    "This auction is no longer available."
            );

            return;
        }

        if (!"Live".equalsIgnoreCase(
                auction.getStatus())) {

            showError(
                    "Bidding is currently not live."
            );

            return;
        }

        TextField bidField =
                new TextField();

        bidField.setPromptText(
                "Enter your bid amount"
        );

        bidField.setPrefHeight(
                40
        );

        bidField.setStyle(
                "-fx-background-color:" +
                BG +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-prompt-text-fill:" +
                MUTED +
                ";" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;"
        );

        Label current =
                new Label(
                        "Current Bid: ₹" +
                        safe(
                                auction.getCurrentBid(),
                                auction.getStartingPrice()
                        )
                );

        current.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
        );

        Label instruction =
                new Label(
                        "Your bid must be higher than the current bid."
                );

        instruction.setWrapText(
                true
        );

        instruction.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:11px;"
        );

        VBox content =
                new VBox(
                        10,
                        current,
                        instruction,
                        bidField
                );

        content.setPadding(
                new Insets(15)
        );

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Place Bid"
        );

        dialog.getDialogPane()
                .setContent(
                        content
                );

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        ButtonType.OK,
                        ButtonType.CANCEL
                );

        dialog.showAndWait()
                .ifPresent(
                        result -> {

                            if (result ==
                                    ButtonType.OK) {

                                processBid(
                                        bidField.getText()
                                );
                            }
                        }
                );
    }

    private void processBid(
            String amount) {

        if (amount == null ||
                amount.isBlank()) {

            showError(
                    "Please enter a bid amount."
            );

            return;
        }

        try {

            double bidAmount =
                    Double.parseDouble(
                            amount.trim()
                    );

            if (bidAmount <= 0) {

                showError(
                        "Bid amount must be greater than ₹0."
                );

                return;
            }

            double currentBid =
                    Double.parseDouble(
                            safe(
                                    auction.getCurrentBid(),
                                    auction.getStartingPrice()
                            )
                    );

            if (bidAmount <= currentBid) {

                showError(
                        "Your bid must be higher than ₹" +
                        currentBid +
                        "."
                );

                return;
            }

            /*
             * ACTUAL BACKEND CALL.
             */
            boolean success =
                    bidController.placeBid(
                            auctionId,
                            buyerId,
                            amount.trim()
                    );

            if (success) {

                /*
                 * Fetch latest auction from Firestore.
                 */
                AuctionModel updated =
                        auctionController.getAuction(
                                auctionId
                        );

                if (updated != null) {

                    auction = updated;
                }

                refreshPageData();

                showSuccess(
                        "Your bid of ₹" +
                        amount.trim() +
                        " was placed successfully."
                );

            } else {

                /*
                 * Another buyer may have placed
                 * a higher bid or the auction may
                 * have ended.
                 */
                AuctionModel latest =
                        auctionController.getAuction(
                                auctionId
                        );

                if (latest != null) {

                    auction = latest;
                }

                refreshPageData();

                showError(
                        "Bid could not be placed. " +
                        "The auction may have ended, " +
                        "or another buyer may have placed " +
                        "a higher bid."
                );
            }

        } catch (NumberFormatException e) {

            showError(
                    "Please enter a valid numeric bid amount."
            );
        }
    }

    // =========================================================
    // REFRESH
    // =========================================================

    private void refreshPageData() {

        AuctionModel latest =
                auctionController.getAuction(
                        auctionId
                );

        if (latest != null) {

            auction = latest;
        }

        if (currentBidLabel != null) {

            currentBidLabel.setText(
                    "₹ " +
                    safe(
                            auction.getCurrentBid(),
                            auction.getStartingPrice()
                    )
            );
        }

        if (bidCountLabel != null) {

            bidCountLabel.setText(
                    "Bids: " +
                    auction.getBidCount()
            );
        }

        if (statusLabel != null) {

            updateStatusLabel();
        }

        loadBidHistory();
    }

    // =========================================================
    // BACK
    // =========================================================

    private void goBack() {

        if (user == null) {

            showError(
                    "Unable to return to buyer homepage."
            );

            return;
        }

        BuyerHomePage home =
                new BuyerHomePage(
                        user
                );

        Scene scene =
                home.getScene();

        if (scene != null) {

            SplashScreen
                    .splashStage
                    .setScene(
                            scene
                    );
        }
    }

    // =========================================================
    // DATE FORMAT
    // =========================================================

    private String formatDateTime(
            String value) {

        if (value == null ||
                value.isBlank()) {

            return "-";
        }

        try {

            LocalDateTime dateTime =
                    LocalDateTime.parse(
                            value
                    );

            DateTimeFormatter formatter =
                    DateTimeFormatter.ofPattern(
                            "dd MMM yyyy, hh:mm a"
                    );

            return dateTime.format(
                    formatter
            );

        } catch (DateTimeParseException e) {

            return value;
        }
    }

    // =========================================================
    // HELPERS
    // =========================================================

    private Label detailLabel(
            String title,
            String value) {

        Label label =
                new Label(
                        title +
                        "\n" +
                        safe(
                                value,
                                "-"
                        )
                );

        label.setWrapText(
                true
        );

        label.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:12px;"
        );

        return label;
    }

    private String location(
            String city,
            String state) {

        if (city == null ||
                city.isBlank()) {

            return safe(
                    state,
                    "Location unavailable"
            );
        }

        if (state == null ||
                state.isBlank()) {

            return city;
        }

        return city +
                ", " +
                state;
    }

    private String safe(
            String value,
            String fallback) {

        return value == null ||
                value.isBlank()
                ? fallback
                : value;
    }

    private void showSuccess(
            String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Success"
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }

    private void showError(
            String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alert.setTitle(
                "Auction"
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }
}