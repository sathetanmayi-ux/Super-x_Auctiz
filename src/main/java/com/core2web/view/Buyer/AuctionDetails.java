package com.core2web.view.buyer;

import java.io.InputStream;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Comparator;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.controller.BidController;
import com.core2web.controller.PaymentController;
import com.core2web.controller.WalletController;
import com.core2web.model.AuctionModel;
import com.core2web.model.BidModel;
import com.core2web.model.UserModel;
import com.core2web.view.SplashScreen;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

public class AuctionDetails {

 
    private static final String BG = "#18051F";
    private static final String CARD_BG = "#151122";
    private static final String CARD_INNER = "#1D172E";
    private static final String BORDER_COLOR = "#2D2444";

    private static final String ACCENT_PURPLE = "#7C3AED";
    private static final String ACCENT_PURPLE_HOVER = "#6D28D9";
    private static final String ACCENT_LIGHT = "#C4B5FD";

    private static final String TEXT_WHITE = "#FFFFFF";
    private static final String TEXT_MUTED = "#9CA3AF";

    private static final String GREEN_LIVE = "#10B981";
    private static final String RED_BADGE = "#EF4444";

 
    private final String auctionId;
    private final String buyerId;
    private final UserModel user;

    private final AuctionController auctionController =
            new AuctionController();

    private final BidController bidController =
            new BidController();

        private final WalletController walletController = new WalletController();

        private final PaymentController paymentController = new PaymentController();

    private AuctionModel auction;

    private Label statusLabel;
    private Label countdownLabel;
    private Label currentBidLabel;
    private Label bidCountLabel;

    private Button bidActionButton;

    private VBox bidHistoryBox;

    private Timeline countdownTimeline;

  
    public AuctionDetails(
            String auctionId,
            String buyerId,
            UserModel user
    ) {

        this.auctionId = auctionId;
        this.buyerId = buyerId;
        this.user = user;
    }

    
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
                auction.getVerificationStatus()
        )) {

            showError(
                    "This auction is not available for buyers."
            );

            return null;
        }
       auctionController.synchronizeStatus(
                auctionId
        );

        AuctionModel updated =
                auctionController.getAuction(
                        auctionId
                );

        if (updated != null) {
            auction = updated;
        }

        if (!"Approved".equalsIgnoreCase(
                auction.getVerificationStatus()
        )) {

            showError(
                    "This auction is no longer available."
            );

            return null;
        }

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color: " +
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
                "-fx-background-color: transparent;" +
                "-fx-background: " +
                BG +
                ";" +
                "-fx-border-color: transparent;"
        );

        root.setCenter(scroll);

        startCountdownTimer();

        return new Scene(
                root,
                1366,
                768
        );
    }

 
    private HBox createTopBar() {

        HBox top =
                new HBox();

        top.setPrefHeight(70);

        top.setPadding(
                new Insets(
                        0,
                        50,
                        0,
                        50
                )
        );

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        top.setStyle(
                "-fx-background-color: rgba(18, 14, 29, 0.95);" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-width: 0 0 1 0;"
        );

        Node logoNode =
                createLogoNode();

        top.getChildren().add(
                logoNode
        );

        return top;
    }

    private Node createLogoNode() {

        try {

            InputStream stream =
                    getClass()
                            .getResourceAsStream(
                                    "/assets/images/logoImage.png"
                            );

            if (stream != null) {

                Image logoImg =
                        new Image(stream);

                ImageView logoView =
                        new ImageView(
                                logoImg
                        );

                logoView.setFitHeight(34);

                logoView.setPreserveRatio(
                        true
                );

                logoView.setSmooth(
                        true
                );

                return logoView;
            }

        } catch (Exception ignored) {
        }

        Label fallbackLogo =
                new Label(
                        "AUCTIZ"
                );

        fallbackLogo.setStyle(
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 20px;" +
                "-fx-font-weight: 900;"
        );

        return fallbackLogo;
    }

  
    private VBox createContent() {

        VBox content =
                new VBox(20);

        content.setPadding(
                new Insets(
                        30,
                        60,
                        50,
                        60
                )
        );

        content.setStyle(
                "-fx-background-color: " +
                BG +
                ";"
        );

          Button backBtn =
                new Button(
                        "←  Back"
                );

        backBtn.setStyle(
                "-fx-background-color: " +
                CARD_BG +
                ";" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-radius: 20;" +
                "-fx-background-radius: 20;" +
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 7 20;" +
                "-fx-cursor: hand;"
        );

        backBtn.setOnAction(
                e -> goBack()
        );

  
        VBox header =
                new VBox(6);

        Label title =
                new Label(
                        safe(
                                auction.getAssetName(),
                                "Untitled Asset"
                        )
                );

        title.setStyle(
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 32px;" +
                "-fx-font-weight: 800;"
        );

        HBox metaRow =
                new HBox(12);

        metaRow.setAlignment(
                Pos.CENTER_LEFT
        );

        Label idLabel =
                new Label(
                        "ID: " +
                        safe(
                                auction.getAuctionId(),
                                "-"
                        )
                );

        idLabel.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 13px;"
        );

        Label catBadge =
                new Label(
                        safe(
                                auction.getCategory(),
                                "General"
                        ).toUpperCase()
                );

        catBadge.setStyle(
                "-fx-background-color: " +
                CARD_INNER +
                ";" +
                "-fx-text-fill: " +
                ACCENT_LIGHT +
                ";" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 4 10;" +
                "-fx-background-radius: 6;" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-radius: 6;"
        );

        metaRow.getChildren().addAll(
                idLabel,
                catBadge
        );

        header.getChildren().addAll(
                title,
                metaRow
        );

   
        HBox main =
                new HBox(28);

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
                backBtn,
                header,
                main,
                description,
                bidHistory
        );

        return content;
    }

  
    private VBox createLeftSection() {

        VBox box =
                new VBox(12);

        StackPane imageContainer =
                createMainImage();

        Label imageCount =
                new Label(
                        getImageCountText()
                );

        imageCount.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 12px;" +
                "-fx-padding: 0 4;"
        );

        box.getChildren().addAll(
                imageContainer,
                imageCount
        );

        return box;
    }

 
    private StackPane createMainImage() {

        StackPane container =
                new StackPane();

        container.setPrefHeight(420);

        container.setMinHeight(420);

        container.setStyle(
                "-fx-background-color: #21172C;" +
                "-fx-background-radius: 16;" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-radius: 16;"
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
                                    680,
                                    420,
                                    true,
                                    true,
                                    true
                            );

                    ImageView imageView =
                            new ImageView(
                                    image
                            );

                    imageView.setFitWidth(
                            680
                    );

                    imageView.setFitHeight(
                            420
                    );

                    imageView.setPreserveRatio(
                            true
                    );

                    Rectangle clip =
                            new Rectangle(
                                    680,
                                    420
                            );

                    clip.setArcWidth(
                            32
                    );

                    clip.setArcHeight(
                            32
                    );

                    imageView.setClip(
                            clip
                    );

                    container.getChildren().add(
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
                        "🖼\nNo Image Preview"
                );

        placeholder.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 16px;" +
                "-fx-text-alignment: center;"
        );

        container.getChildren().add(
                placeholder
        );

        return container;
    }

 
    private String getImageCountText() {

        int count =
                auction.getImageUrls() == null
                        ? 0
                        : auction.getImageUrls().size();

        return "📁 " +
                count +
                " photo" +
                (count == 1 ? "" : "s") +
                " attached";
    }

 
    private VBox createRightSection() {

        VBox box =
                new VBox(18);

        box.setPadding(
                new Insets(24)
        );

        box.setStyle(
                "-fx-background-color: " +
                CARD_BG +
                ";" +
                "-fx-background-radius: 16;" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-radius: 16;"
        );

  
        HBox topStatus =
                new HBox(12);

        topStatus.setAlignment(
                Pos.CENTER_LEFT
        );

        statusLabel =
                createStatusLabel();

        countdownLabel =
                new Label(
                        "⏳ Calculating..."
                );

        countdownLabel.setStyle(
                "-fx-background-color: " +
                CARD_INNER +
                ";" +
                "-fx-text-fill: " +
                ACCENT_LIGHT +
                ";" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 6 12;" +
                "-fx-background-radius: 6;" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-radius: 6;"
        );

        Region statusSpacer =
                new Region();

        HBox.setHgrow(
                statusSpacer,
                Priority.ALWAYS
        );

        topStatus.getChildren().addAll(
                statusLabel,
                statusSpacer,
                countdownLabel
        );

  
        GridPane grid =
                new GridPane();

        grid.setHgap(16);

        grid.setVgap(12);

        grid.add(
                createInfoCard(
                        "Seller / Dealer",
                        auction.getDealerId()
                ),
                0,
                0
        );

        grid.add(
                createInfoCard(
                        "Location",
                        location(
                                auction.getCity(),
                                auction.getState()
                        )
                ),
                1,
                0
        );

        grid.add(
                createInfoCard(
                        "Auction Format",
                        safe(
                                auction.getAuctionType(),
                                "Standard"
                        )
                ),
                0,
                1
        );

        grid.add(
                createInfoCard(
                        "Starting Price",
                        "₹ " +
                        safe(
                                auction.getStartingPrice(),
                                "0"
                        )
                ),
                1,
                1
        );

        grid.add(
                createInfoCard(
                        "Start Time",
                        formatDateTime(
                                auction.getStartTime()
                        )
                ),
                0,
                2
        );

        grid.add(
                createInfoCard(
                        "End Time",
                        formatDateTime(
                                auction.getEndTime()
                        )
                ),
                1,
                2
        );

  
        VBox priceCard =
                new VBox(8);

        priceCard.setPadding(
                new Insets(18)
        );

        priceCard.setStyle(
                "-fx-background-color: " +
                CARD_INNER +
                ";" +
                "-fx-background-radius: 12;" +
                "-fx-border-color: " +
                ACCENT_PURPLE +
                "44;" +
                "-fx-border-radius: 12;"
        );

        HBox bidLabels =
                new HBox();

        bidLabels.setAlignment(
                Pos.CENTER_LEFT
        );

        Label currentTitle =
                new Label(
                        "CURRENT HIGHEST BID"
                );

        currentTitle.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: 700;"
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        bidCountLabel =
                new Label(
                        auction.getBidCount() +
                        " Total Bids"
                );

        bidCountLabel.setStyle(
                "-fx-background-color: #21172C;" +
                "-fx-text-fill: " +
                ACCENT_LIGHT +
                ";" +
                "-fx-padding: 3 8;" +
                "-fx-background-radius: 6;" +
                "-fx-font-size: 11px;"
        );

        bidLabels.getChildren().addAll(
                currentTitle,
                spacer,
                bidCountLabel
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
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 34px;" +
                "-fx-font-weight: 900;"
        );

        priceCard.getChildren().addAll(
                bidLabels,
                currentBidLabel
        );

     
        bidActionButton =
                new Button(
                        "Bid Now"
                );

        bidActionButton.setMaxWidth(
                Double.MAX_VALUE
        );

        bidActionButton.setPrefHeight(
                48
        );

        bidActionButton.setOnAction(
                e -> handleMainAction()
        );

        Button storefrontButton =
        new Button("🏪  View Storefront");

storefrontButton.setMaxWidth(
        Double.MAX_VALUE
);

storefrontButton.setPrefHeight(44);

storefrontButton.setStyle(
        "-fx-background-color:" + CARD_INNER + ";" +
        "-fx-border-color:" + ACCENT_PURPLE + ";" +
        "-fx-border-radius:8;" +
        "-fx-background-radius:8;" +
        "-fx-text-fill:" + ACCENT_LIGHT + ";" +
        "-fx-font-size:13px;" +
        "-fx-font-weight:bold;" +
        "-fx-cursor:hand;"
);

storefrontButton.setOnMouseEntered(
        e -> storefrontButton.setStyle(
                "-fx-background-color:#302040;" +
                "-fx-border-color:" + ACCENT_LIGHT + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        )
);

storefrontButton.setOnMouseExited(
        e -> storefrontButton.setStyle(
                "-fx-background-color:" + CARD_INNER + ";" +
                "-fx-border-color:" + ACCENT_PURPLE + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:" + ACCENT_LIGHT + ";" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        )
);

storefrontButton.setOnAction(
        e -> openDealerStorefront()
);

       box.getChildren().addAll(
        topStatus,
        grid,
        priceCard,
        bidActionButton,
        storefrontButton
);

        updateBidButtonState();

        return box;
    }

    private void openDealerStorefront() {

    String dealerId =
            auction.getDealerId();

    if (dealerId == null ||
            dealerId.isBlank()) {

        showError(
                "Dealer information is unavailable."
        );

        return;
    }

    try {
        
        DealerStorefront storefront =
                new DealerStorefront(
                        dealerId,
                        buyerId,
                        user
                );

        Scene scene =
                storefront.getScene();

        if (scene != null) {

            if (countdownTimeline != null) {
                countdownTimeline.stop();
            }

            SplashScreen
                    .splashStage
                    .setScene(scene);
        }

    } catch (Exception e) {

        e.printStackTrace();

        showError(
                "Unable to open dealer storefront."
        );
    }
}

  
    private void handleMainAction() {

        String status =
                getEffectiveAuctionStatus();

        if ("Live".equalsIgnoreCase(status)) {

            showBidDialog();

            return;
        }

        if ("Completed".equalsIgnoreCase(status)) {

            if (isWinner()) {

                if (isPaymentCompleted()) {

                    showContactDealerDialog();

                } else {

                    showPaymentDialog();
                }

            } else {

                showInfo(
                        "Auction Completed",
                        "This auction has already ended. " +
                        "The highest bidder has been selected as the winner."
                );
            }

            return;
        }

        showInfo(
                "Auction Not Live",
                "Bidding is not currently available."
        );
    }

 
    private void updateBidButtonState() {

        if (bidActionButton == null) {
            return;
        }

        String status =
                getEffectiveAuctionStatus();

        if ("Live".equalsIgnoreCase(status)) {

            bidActionButton.setDisable(false);

            bidActionButton.setText(
                    "Bid Now"
            );

            stylePrimaryButton();

            return;
        }

        if ("Upcoming".equalsIgnoreCase(status)) {

            bidActionButton.setDisable(true);

            bidActionButton.setText(
                    "Bidding Not Live"
            );

            styleDisabledButton();

            return;
        }

        if (isWinner()) {

            if (isPaymentCompleted()) {

                bidActionButton.setDisable(false);

                bidActionButton.setText(
                        "Contact Dealer"
                );

                stylePrimaryButton();

            } else {

                bidActionButton.setDisable(false);

                bidActionButton.setText(
                        "Pay Now"
                );

                stylePrimaryButton();
            }

        } else {

            bidActionButton.setDisable(true);

            bidActionButton.setText(
                    "Auction Ended"
            );

            styleDisabledButton();
        }
    }

    private void stylePrimaryButton() {

        bidActionButton.setStyle(
                "-fx-background-color: " +
                ACCENT_PURPLE +
                ";" +
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 15px;" +
                "-fx-font-weight: 800;" +
                "-fx-background-radius: 10;" +
                "-fx-cursor: hand;"
        );
    }

    private void styleDisabledButton() {

        bidActionButton.setStyle(
                "-fx-background-color: #262035;" +
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 14px;" +
                "-fx-background-radius: 10;"
        );
    }

  
    private VBox createInfoCard(
            String label,
            String value
    ) {

        VBox cell =
                new VBox(3);

        cell.setPrefWidth(220);

        cell.setPadding(
                new Insets(
                        10,
                        12,
                        10,
                        12
                )
        );

        cell.setStyle(
                "-fx-background-color: " +
                CARD_INNER +
                ";" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-radius: 8;"
        );

        Label lbl =
                new Label(
                        label.toUpperCase()
                );

        lbl.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;"
        );

        Label val =
                new Label(
                        safe(
                                value,
                                "-"
                        )
                );

        val.setWrapText(true);

        val.setStyle(
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: 600;"
        );

        cell.getChildren().addAll(
                lbl,
                val
        );

        return cell;
    }

  
    private Label createStatusLabel() {

        statusLabel =
                new Label();

        updateStatusLabel();

        return statusLabel;
    }

    private void updateStatusLabel() {

        String status =
                getEffectiveAuctionStatus();

        if ("Live".equalsIgnoreCase(status)) {

            statusLabel.setText(
                    "● LIVE NOW"
            );

            statusLabel.setStyle(
                    "-fx-background-color: rgba(239, 68, 68, 0.15);" +
                    "-fx-text-fill: " +
                    RED_BADGE +
                    ";" +
                    "-fx-font-size: 12px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-background-radius: 6;" +
                    "-fx-padding: 6 12;" +
                    "-fx-border-color: " +
                    RED_BADGE +
                    "44;" +
                    "-fx-border-radius: 6;"
            );

        } else if (
                "Completed".equalsIgnoreCase(status)
        ) {

            statusLabel.setText(
                    "● COMPLETED"
            );

            statusLabel.setStyle(
                    "-fx-background-color: " +
                    CARD_INNER +
                    ";" +
                    "-fx-text-fill: " +
                    TEXT_MUTED +
                    ";" +
                    "-fx-font-size: 12px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-background-radius: 6;" +
                    "-fx-padding: 6 12;"
            );

        } else {

            statusLabel.setText(
                    "● UPCOMING"
            );

            statusLabel.setStyle(
                    "-fx-background-color: rgba(124, 58, 237, 0.15);" +
                    "-fx-text-fill: " +
                    ACCENT_LIGHT +
                    ";" +
                    "-fx-font-size: 12px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-background-radius: 6;" +
                    "-fx-padding: 6 12;"
            );
        }
    }

 
    private String getEffectiveAuctionStatus() {

        if (auction == null) {
            return "Upcoming";
        }

        LocalDateTime now =
                LocalDateTime.now();

        LocalDateTime startTime =
                parseDateTime(
                        auction.getStartTime()
                );

        LocalDateTime endTime =
                parseDateTime(
                        auction.getEndTime()
                );

        if (endTime != null &&
                !now.isBefore(endTime)) {

            return "Completed";
        }

        if (startTime != null &&
                !now.isBefore(startTime)) {

            if (endTime == null ||
                    now.isBefore(endTime)) {

                return "Live";
            }
        }

        if (startTime != null &&
                now.isBefore(startTime)) {

            return "Upcoming";
        }

        return safe(
                auction.getStatus(),
                "Upcoming"
        );
    }

   
    private void startCountdownTimer() {

        if (countdownTimeline != null) {
            countdownTimeline.stop();
        }

        countdownTimeline =
                new Timeline(
                        new KeyFrame(
                                javafx.util.Duration.seconds(1),
                                e -> updateCountdown()
                        )
                );

        countdownTimeline.setCycleCount(
                Timeline.INDEFINITE
        );

        countdownTimeline.play();

        updateCountdown();
    }

    private void updateCountdown() {

        if (countdownLabel == null ||
                auction == null) {

            return;
        }

        LocalDateTime now =
                LocalDateTime.now();

        LocalDateTime startTime =
                parseDateTime(
                        auction.getStartTime()
                );

        LocalDateTime endTime =
                parseDateTime(
                        auction.getEndTime()
                );

        String status =
                getEffectiveAuctionStatus();

      
        if ("Completed".equalsIgnoreCase(status)) {

            countdownLabel.setText(
                    "🏁 Auction Closed"
            );

            updateStatusLabel();

            completeAuctionIfRequired();

            updateBidButtonState();

            return;
        }

       
        if (startTime != null &&
                now.isBefore(startTime)) {

            Duration diff =
                    Duration.between(
                            now,
                            startTime
                    );

            countdownLabel.setText(
                    "⏱ Starts in: " +
                    formatDuration(diff)
            );

            updateStatusLabel();

            updateBidButtonState();

            return;
        }

       
        if (endTime != null &&
                now.isBefore(endTime)) {

            Duration diff =
                    Duration.between(
                            now,
                            endTime
                    );

            countdownLabel.setText(
                    "🔥 Ends in: " +
                    formatDuration(diff)
            );

            updateStatusLabel();

            updateBidButtonState();

            return;
        }

        countdownLabel.setText(
                "🏁 Auction Ended"
        );

        completeAuctionIfRequired();

        updateStatusLabel();

        updateBidButtonState();
    }

 
    private void completeAuctionIfRequired() {

        if (auction == null) {
            return;
        }

        if (!"Completed".equalsIgnoreCase(
                auction.getStatus()
        )) {

            boolean completed =
                    auctionController.completeAuction(
                            auctionId
                    );

            if (!completed) {
                return;
            }
        }

        AuctionModel updated =
                auctionController.getAuction(
                        auctionId
                );

        if (updated != null) {
            auction = updated;
        }

       refreshPageData();
    }

   
    private void showBidDialog() {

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
                auction.getVerificationStatus()
        )) {

            showError(
                    "This auction is no longer available."
            );

            return;
        }

        if (!"Live".equalsIgnoreCase(
                getEffectiveAuctionStatus()
        )) {

            showError(
                    "Bidding is currently not live."
            );

            updateCountdown();

            return;
        }

     
        List<BidModel> bids =
                bidController.getAuctionBids(
                        auctionId
                );

        boolean firstBid =
                bids == null ||
                bids.isEmpty();

        double startingPrice =
                parseAmount(
                        auction.getStartingPrice()
                );

        double currentBid =
                parseAmount(
                        safe(
                                auction.getCurrentBid(),
                                auction.getStartingPrice()
                        )
                );

      
        final double minimumBid =
                firstBid
                        ? startingPrice
                        : currentBid;

    
        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Place Your Bid"
        );

        DialogPane dialogPane =
                dialog.getDialogPane();

        VBox content =
                new VBox(18);

        content.setPrefWidth(
                480
        );

        content.setPadding(
                new Insets(24)
        );

        content.setStyle(
                "-fx-background-color: #21172C;" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-radius: 12;" +
                "-fx-background-radius: 12;"
        );

        Label headerTitle =
                new Label(
                        "⚡ Enter Bid Amount"
                );

        headerTitle.setStyle(
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;"
        );

     
        HBox baseInfoBox =
                new HBox();

        baseInfoBox.setAlignment(
                Pos.CENTER_LEFT
        );

        baseInfoBox.setPadding(
                new Insets(
                        12,
                        16,
                        12,
                        16
                )
        );

        baseInfoBox.setStyle(
                "-fx-background-color: " +
                CARD_INNER +
                ";" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-radius: 8;"
        );

        Label minLbl =
                new Label(
                        firstBid
                                ? "Starting Price:"
                                : "Current Highest:"
                );

        minLbl.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 13px;"
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label minVal =
                new Label(
                        "₹ " +
                        String.format(
                                "%.0f",
                                minimumBid
                        )
                );

        minVal.setStyle(
                "-fx-text-fill: " +
                ACCENT_LIGHT +
                ";" +
                "-fx-font-size: 16px;" +
                "-fx-font-weight: 800;"
        );

        baseInfoBox.getChildren().addAll(
                minLbl,
                spacer,
                minVal
        );

       
        TextField bidField =
                new TextField();

        bidField.setPromptText(
                "Enter bid amount"
        );

     
        bidField.setText(
                String.format(
                        "%.0f",
                        minimumBid
                )
        );

        bidField.setPrefHeight(
                50
        );

        bidField.setStyle(
                "-fx-background-color: " +
                BG +
                ";" +
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-prompt-text-fill: #5B5274;" +
                "-fx-border-color: " +
                ACCENT_PURPLE +
                ";" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-font-size: 16px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 0 16;"
        );

    
        VBox incrementSection =
                new VBox(8);

        Label incLabel =
                new Label(
                        "Quick Add Increments:"
                );

        incLabel.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: 600;"
        );

        HBox buttonPills =
                new HBox(10);

        buttonPills.getChildren().addAll(

                createIncrementPill(
                        "+ ₹1,000",
                        1000,
                        minimumBid,
                        bidField
                ),

                createIncrementPill(
                        "+ ₹5,000",
                        5000,
                        minimumBid,
                        bidField
                ),

                createIncrementPill(
                        "+ ₹10,000",
                        10000,
                        minimumBid,
                        bidField
                )
        );

        incrementSection.getChildren().addAll(
                incLabel,
                buttonPills
        );

        content.getChildren().addAll(
                headerTitle,
                baseInfoBox,
                incrementSection,
                bidField
        );

        dialogPane.setContent(
                content
        );

        dialogPane.setStyle(
                "-fx-background-color: " +
                CARD_BG +
                ";"
        );

     
        ButtonType confirmButtonType =
                new ButtonType(
                        "Confirm Bid",
                        ButtonBar.ButtonData.OK_DONE
                );

        ButtonType cancelButtonType =
                new ButtonType(
                        "Cancel",
                        ButtonBar.ButtonData.CANCEL_CLOSE
                );

        dialogPane.getButtonTypes().addAll(
                confirmButtonType,
                cancelButtonType
        );

        Button confirmBtn =
                (Button) dialogPane.lookupButton(
                        confirmButtonType
                );

        confirmBtn.setStyle(
                "-fx-background-color: " +
                ACCENT_PURPLE +
                ";" +
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 24;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );

        Button cancelBtn =
                (Button) dialogPane.lookupButton(
                        cancelButtonType
                );

        cancelBtn.setStyle(
                "-fx-background-color: " +
                CARD_INNER +
                ";" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 8;" +
                "-fx-border-radius: 8;" +
                "-fx-cursor: hand;"
        );

    
        dialog.showAndWait().ifPresent(
                result -> {

                    if (result ==
                            confirmButtonType) {

                        processBid(
                                bidField.getText()
                        );
                    }
                }
        );
    }

  
    private Button createIncrementPill(
            String title,
            double increment,
            double currentMin,
            TextField targetField
    ) {

        Button pill =
                new Button(
                        title
                );

        pill.setMaxWidth(
                Double.MAX_VALUE
        );

        HBox.setHgrow(
                pill,
                Priority.ALWAYS
        );

        pill.setPrefHeight(
                38
        );

        pill.setStyle(
                "-fx-background-color: " +
                CARD_INNER +
                ";" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-text-fill: " +
                ACCENT_LIGHT +
                ";" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: bold;" +
                "-fx-cursor: hand;"
        );

        pill.setOnAction(
                e -> {

                    double currentValue;

                    try {

                        currentValue =
                                Double.parseDouble(
                                        targetField
                                                .getText()
                                                .replace(",", "")
                                                .trim()
                                );

                    } catch (Exception ex) {

                        currentValue =
                                currentMin;
                    }

                    targetField.setText(
                            String.format(
                                    "%.0f",
                                    currentValue +
                                    increment
                            )
                    );
                }
        );

        return pill;
    }

   
    private void processBid(
            String amount
    ) {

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
                            amount.replace(",", "")
                                    .trim()
                    );

            if (Double.isNaN(bidAmount) ||
                    Double.isInfinite(bidAmount)) {

                showError(
                        "Please enter a valid numeric bid amount."
                );

                return;
            }

            if (bidAmount <= 0) {

                showError(
                        "Bid amount must be greater than ₹0."
                );

                return;
            }

      
            auctionController.synchronizeStatus(
                    auctionId
            );

            AuctionModel latest =
                    auctionController.getAuction(
                            auctionId
                    );

            if (latest != null) {
                auction = latest;
            }

         
            if (!"Live".equalsIgnoreCase(
                    getEffectiveAuctionStatus()
            )) {

                showError(
                        "Bidding is currently not live."
                );

                updateCountdown();

                return;
            }

       
            List<BidModel> bids =
                    bidController.getAuctionBids(
                            auctionId
                    );

            boolean firstBid =
                    bids == null ||
                    bids.isEmpty();

            double startingPrice =
                    parseAmount(
                            auction.getStartingPrice()
                    );

            double currentBid =
                    parseAmount(
                            safe(
                                    auction.getCurrentBid(),
                                    auction.getStartingPrice()
                            )
                    );

            if (firstBid) {

                if (bidAmount < startingPrice) {

                    showError(
                            "The first bid cannot be below " +
                            "the starting price of ₹" +
                            formatMoney(startingPrice) +
                            "."
                    );

                    return;
                }

            }

    
            else {

                if (bidAmount <= currentBid) {

                    showError(
                            "Your bid must be strictly higher " +
                            "than the current highest bid of ₹" +
                            formatMoney(currentBid) +
                            "."
                    );

                    return;
                }
            }

      
            boolean success =
                    bidController.placeBid(
                            auctionId,
                            buyerId,
                            String.valueOf(bidAmount)
                    );

            if (success) {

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
                        formatMoney(bidAmount) +
                        " was placed successfully!"
                );

            } else {

                AuctionModel refreshed =
                        auctionController.getAuction(
                                auctionId
                        );

                if (refreshed != null) {
                    auction = refreshed;
                }

                refreshPageData();

                showError(
                        "Bid could not be placed. " +
                        "The auction state may have changed."
                );
            }

        } catch (NumberFormatException e) {

            showError(
                    "Please enter a valid numeric bid amount."
            );
        }
    }

  
    private boolean isWinner() {

        if (auction == null) {
            return false;
        }

        String winnerId =
                auction.getWinnerId();

        if (winnerId == null ||
                winnerId.isBlank()) {

           winnerId =
                    auction.getHighestBidderId();
        }

        return buyerId != null &&
                !buyerId.isBlank() &&
                buyerId.equals(winnerId);
    }

    private boolean isPaymentCompleted() {

        if (auction == null) {
            return false;
        }

        return "PAID".equalsIgnoreCase(
                auction.getPaymentStatus()
        );
    }

   
    private void showPaymentDialog() {

        if (!isWinner()) {

            showError(
                    "Only the auction winner can make the payment."
            );

            return;
        }

        if (!"Completed".equalsIgnoreCase(
                getEffectiveAuctionStatus()
        )) {

            showError(
                    "Payment is available only after the auction ends."
            );

            return;
        }

        double winningAmount =
                parseAmount(
                        safe(
                                auction.getWinningAmount(),
                                auction.getCurrentBid()
                        )
                );

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Auction Payment"
        );

        DialogPane pane =
                dialog.getDialogPane();

        VBox content =
                new VBox(18);

        content.setPrefWidth(
                480
        );

        content.setPadding(
                new Insets(24)
        );

        content.setStyle(
                "-fx-background-color: #21172C;" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-radius: 12;" +
                "-fx-background-radius: 12;"
        );

        Label title =
                new Label(
                        "💳 Complete Auction Payment"
                );

        title.setStyle(
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;"
        );

        Label winner =
                new Label(
                        "🏆 You are the winning bidder"
                );

        winner.setStyle(
                "-fx-text-fill: " +
                GREEN_LIVE +
                ";" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;"
        );

        VBox amountBox =
                new VBox(5);

        amountBox.setPadding(
                new Insets(16)
        );

        amountBox.setStyle(
                "-fx-background-color: " +
                CARD_INNER +
                ";" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: " +
                ACCENT_PURPLE +
                "55;" +
                "-fx-border-radius: 10;"
        );

        Label amountTitle =
                new Label(
                        "WINNING AMOUNT"
                );

        amountTitle.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;"
        );

        Label amount =
                new Label(
                        "₹ " +
                        formatMoney(
                                winningAmount
                        )
                );

        amount.setStyle(
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 30px;" +
                "-fx-font-weight: 900;"
        );

        amountBox.getChildren().addAll(
                amountTitle,
                amount
        );

        Label note =
                new Label(
                        "Your wallet will be checked only when " +
                        "you confirm this payment."
                );

        note.setWrapText(
                true
        );

        note.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 12px;"
        );

        content.getChildren().addAll(
                title,
                winner,
                amountBox,
                note
        );

        pane.setContent(
                content
        );

        pane.setStyle(
                "-fx-background-color: " +
                CARD_BG +
                ";"
        );

        ButtonType payType =
                new ButtonType(
                        "Pay Now",
                        ButtonBar.ButtonData.OK_DONE
                );

        ButtonType cancelType =
                new ButtonType(
                        "Cancel",
                        ButtonBar.ButtonData.CANCEL_CLOSE
                );

        pane.getButtonTypes().addAll(
                payType,
                cancelType
        );

        Button payButton =
                (Button) pane.lookupButton(
                        payType
                );

        payButton.setStyle(
                "-fx-background-color: " +
                ACCENT_PURPLE +
                ";" +
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 24;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;"
        );

        Button cancelButton =
                (Button) pane.lookupButton(
                        cancelType
                );

        cancelButton.setStyle(
                "-fx-background-color: " +
                CARD_INNER +
                ";" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 20;" +
                "-fx-background-radius: 8;" +
                "-fx-border-radius: 8;"
        );

        dialog.showAndWait().ifPresent(
                result -> {

                    if (result == payType) {

                        processAuctionPayment(
                                winningAmount
                        );
                    }
                }
        );
    }

   private void processAuctionPayment(
        double winningAmount
) {

    if (!isWinner()) {

        showError(
                "Only the winner can make this payment."
        );

        return;
    }

    if (!"Completed".equalsIgnoreCase(
            getEffectiveAuctionStatus()
    )) {

        showError(
                "Auction is not completed yet."
        );

        return;
    }

    if (isPaymentCompleted()) {

        showInfo(
                "Payment Already Completed",
                "The auction payment has already been completed."
        );

        return;
    }

  
    boolean success =
            paymentController.payForAuction(
                    buyerId,
                    auctionId
            );

    if (success) {

        AuctionModel updated =
                auctionController.getAuction(
                        auctionId
                );

        if (updated != null) {
            auction = updated;
        }

        refreshPageData();

        showSuccess(
                "Payment of ₹" +
                formatMoney(
                        winningAmount
                ) +
                " was completed successfully."
        );

        showContactDealerDialog();

        return;
    }

  

    double balance =
            getBuyerWalletBalance();

    if (balance < winningAmount) {

        showInsufficientBalance(
                winningAmount,
                balance
        );

    } else {

        showError(
                "Auction payment could not be completed.\n\n" +
                "Please try again."
        );
    }
}


private void showInsufficientBalance(
        double amount,
        double balance) {

    double shortage =
            amount - balance;

    Dialog<ButtonType> dialog =
            new Dialog<>();

    dialog.setTitle(
            "Insufficient Wallet Balance"
    );

    DialogPane pane =
            dialog.getDialogPane();

    VBox content =
            new VBox(16);

    content.setPrefWidth(
            480
    );

    content.setPadding(
            new Insets(24)
    );

    content.setStyle(
            "-fx-background-color: " +
            CARD_BG +
            ";" +
            "-fx-border-color: " +
            RED_BADGE +
            "88;" +
            "-fx-border-width: 1.5;" +
            "-fx-border-radius: 12;" +
            "-fx-background-radius: 12;"
    );

  
    Label title =
            new Label(
                    "⚠  Insufficient Wallet Balance"
            );

    title.setStyle(
            "-fx-text-fill: " +
            TEXT_WHITE +
            ";" +
            "-fx-font-size: 18px;" +
            "-fx-font-weight: bold;"
    );

  
    Label message =
            new Label(
                    "You do not have enough balance " +
                    "to complete this auction payment."
            );

    message.setWrapText(
            true
    );

    message.setStyle(
            "-fx-text-fill: " +
            TEXT_MUTED +
            ";" +
            "-fx-font-size: 13px;"
    );

  
    VBox amountBox =
            new VBox(10);

    amountBox.setPadding(
            new Insets(16)
    );

    amountBox.setStyle(
            "-fx-background-color: " +
            CARD_INNER +
            ";" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: " +
            BORDER_COLOR +
            ";" +
            "-fx-border-radius: 10;"
    );

    HBox winningRow =
            createWalletAmountRow(
                    "Winning Amount",
                    amount,
                    TEXT_WHITE
            );

    HBox balanceRow =
            createWalletAmountRow(
                    "Wallet Balance",
                    balance,
                    ACCENT_LIGHT
            );

    HBox shortageRow =
            createWalletAmountRow(
                    "Amount Required",
                    shortage,
                    RED_BADGE
            );

    amountBox.getChildren().addAll(
            winningRow,
            balanceRow,
            shortageRow
    );

   
    Label footer =
            new Label(
                    "Please recharge your wallet before " +
                    "paying for this auction."
            );

    footer.setWrapText(
            true
    );

    footer.setStyle(
            "-fx-text-fill: " +
            TEXT_MUTED +
            ";" +
            "-fx-font-size: 12px;"
    );

    content.getChildren().addAll(
            title,
            message,
            amountBox,
            footer
    );

    pane.setContent(
            content
    );

    pane.setStyle(
            "-fx-background-color: " +
            CARD_BG +
            ";"
    );

  
    ButtonType closeType =
            new ButtonType(
                    "Close",
                    ButtonBar.ButtonData.CANCEL_CLOSE
            );

    pane.getButtonTypes().add(
            closeType
    );

    Button closeButton =
            (Button) pane.lookupButton(
                    closeType
            );

    closeButton.setStyle(
            "-fx-background-color: " +
            ACCENT_PURPLE +
            ";" +
            "-fx-text-fill: " +
            TEXT_WHITE +
            ";" +
            "-fx-font-size: 13px;" +
            "-fx-font-weight: bold;" +
            "-fx-padding: 10 24;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;"
    );

    dialog.showAndWait();
}
private HBox createWalletAmountRow(
        String labelText,
        double amount,
        String amountColor) {

    HBox row =
            new HBox();

    row.setAlignment(
            Pos.CENTER_LEFT
    );

    Label label =
            new Label(
                    labelText
            );

    label.setStyle(
            "-fx-text-fill: " +
            TEXT_MUTED +
            ";" +
            "-fx-font-size: 12px;"
    );

    Region spacer =
            new Region();

    HBox.setHgrow(
            spacer,
            Priority.ALWAYS
    );

    Label value =
            new Label(
                    "₹ " +
                    formatMoney(amount)
            );

    value.setStyle(
            "-fx-text-fill: " +
            amountColor +
            ";" +
            "-fx-font-size: 14px;" +
            "-fx-font-weight: bold;"
    );

    row.getChildren().addAll(
            label,
            spacer,
            value
    );

    return row;
}
private double getBuyerWalletBalance() {

    if (buyerId == null ||
            buyerId.isBlank()) {

        return 0.0;
    }

    return walletController.getBalance(
            buyerId
    );
}
   
   

    
    private void showContactDealerDialog() {

        if (!isWinner()) {

            showError(
                    "Only the winner can contact the dealer."
            );

            return;
        }

        if (!isPaymentCompleted()) {

            showError(
                    "Please complete payment before contacting the dealer."
            );

            return;
        }

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Contact Dealer"
        );

        DialogPane pane =
                dialog.getDialogPane();

        VBox content =
                new VBox(14);

        content.setPrefWidth(
                440
        );

        content.setPadding(
                new Insets(24)
        );

        content.setStyle(
                "-fx-background-color: " +
                CARD_BG +
                ";" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-radius: 12;" +
                "-fx-background-radius: 12;"
        );

        Label title =
                new Label(
                        "✓ Payment Completed"
                );

        title.setStyle(
                "-fx-text-fill: " +
                GREEN_LIVE +
                ";" +
                "-fx-font-size: 18px;" +
                "-fx-font-weight: bold;"
        );

        Label dealer =
                new Label(
                        "Dealer: " +
                        safe(
                                auction.getDealerId(),
                                "Dealer"
                        )
                );

        dealer.setStyle(
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;"
        );

        Label message =
                new Label(
                        "You can now contact the dealer regarding " +
                        "delivery and further transaction details."
                );

        message.setWrapText(
                true
        );

        message.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 12px;"
        );

        content.getChildren().addAll(
                title,
                dealer,
                message
        );

        pane.setContent(
                content
        );

        pane.setStyle(
                "-fx-background-color: " +
                CARD_BG +
                ";"
        );

        ButtonType contactType =
                new ButtonType(
                        "Contact Dealer",
                        ButtonBar.ButtonData.OK_DONE
                );

        ButtonType closeType =
                new ButtonType(
                        "Close",
                        ButtonBar.ButtonData.CANCEL_CLOSE
                );

        pane.getButtonTypes().addAll(
                contactType,
                closeType
        );

        Button contactButton =
                (Button) pane.lookupButton(
                        contactType
                );

        contactButton.setStyle(
                "-fx-background-color: " +
                ACCENT_PURPLE +
                ";" +
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 10 24;" +
                "-fx-background-radius: 8;"
        );

        dialog.showAndWait().ifPresent(
                result -> {

                    if (result == contactType) {

                        contactDealer();
                    }
                }
        );
    }

   
    private void contactDealer() {

       

        showInfo(
                "Contact Dealer",
                "You can now contact dealer " +
                safe(
                        auction.getDealerId(),
                        ""
                ) +
                " regarding this auction."
        );
    }

   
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
                    auction.getBidCount() +
                    " Total Bids"
            );
        }

        if (statusLabel != null) {
            updateStatusLabel();
        }

        loadBidHistory();

        updateBidButtonState();
    }

   
    private VBox createDescriptionSection() {

        VBox box =
                new VBox(10);

        box.setPadding(
                new Insets(24)
        );

        box.setStyle(
                "-fx-background-color: " +
                CARD_BG +
                ";" +
                "-fx-background-radius: 16;" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-radius: 16;"
        );

        Label title =
                new Label(
                        "Asset Overview & Details"
                );

        title.setStyle(
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 16px;" +
                "-fx-font-weight: 700;"
        );

        Label desc =
                new Label(
                        safe(
                                auction.getDescription(),
                                "No detailed description provided."
                        )
                );

        desc.setWrapText(
                true
        );

        desc.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 13px;" +
                "-fx-line-spacing: 4px;"
        );

        box.getChildren().addAll(
                title,
                desc
        );

        return box;
    }

    private VBox createBidHistorySection() {

        VBox box =
                new VBox(14);

        box.setPadding(
                new Insets(24)
        );

        box.setStyle(
                "-fx-background-color: " +
                CARD_BG +
                ";" +
                "-fx-background-radius: 16;" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-radius: 16;"
        );

        Label title =
                new Label(
                        "Recent Activity & Bid Logs"
                );

        title.setStyle(
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 16px;" +
                "-fx-font-weight: 700;"
        );

        bidHistoryBox =
                new VBox(10);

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
                            "No bids recorded yet. " +
                            "Be the first to place an offer!"
                    );

            empty.setStyle(
                    "-fx-text-fill: " +
                    TEXT_MUTED +
                    ";" +
                    "-fx-font-size: 13px;" +
                    "-fx-padding: 10 0;"
            );

            bidHistoryBox
                    .getChildren()
                    .add(
                            empty
                    );

            return;
        }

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
            BidModel bid
    ) {

        HBox row =
                new HBox(14);

        row.setPadding(
                new Insets(
                        12,
                        16,
                        12,
                        16
                )
        );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setStyle(
                "-fx-background-color: " +
                CARD_INNER +
                ";" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: " +
                BORDER_COLOR +
                ";" +
                "-fx-border-radius: 10;"
        );

        Label badge =
                new Label(
                        "👤"
                );

        badge.setStyle(
                "-fx-font-size: 14px;"
        );

        VBox details =
                new VBox(2);

        Label buyer =
                new Label(
                        "Buyer #" +
                        maskBuyerId(
                                bid.getBuyerId()
                        )
                );

        buyer.setStyle(
                "-fx-text-fill: " +
                TEXT_WHITE +
                ";" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: 600;"
        );

        Label time =
                new Label(
                        formatDateTime(
                                bid.getBidTime()
                        )
                );

        time.setStyle(
                "-fx-text-fill: " +
                TEXT_MUTED +
                ";" +
                "-fx-font-size: 11px;"
        );

        details.getChildren().addAll(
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
                "-fx-text-fill: " +
                ACCENT_LIGHT +
                ";" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;"
        );

        row.getChildren().addAll(
                badge,
                details,
                spacer,
                amount
        );

        return row;
    }

   
    private String maskBuyerId(
            String buyerId
    ) {

        if (buyerId == null ||
                buyerId.isBlank()) {

            return "Anonymous";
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

    private void goBack() {

        if (countdownTimeline != null) {
            countdownTimeline.stop();
        }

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

 
    private String formatDuration(
            Duration duration
    ) {

        long seconds =
                duration.getSeconds();

        if (seconds <= 0) {
            return "00:00:00";
        }

        long days =
                seconds / 86400;

        long hours =
                (seconds % 86400) / 3600;

        long minutes =
                (seconds % 3600) / 60;

        long secs =
                seconds % 60;

        if (days > 0) {

            return String.format(
                    "%dd %02dh %02dm %02ds",
                    days,
                    hours,
                    minutes,
                    secs
            );
        }

        return String.format(
                "%02d:%02d:%02d",
                hours,
                minutes,
                secs
        );
    }

 
    private LocalDateTime parseDateTime(
            String value
    ) {

        if (value == null ||
                value.isBlank()) {

            return null;
        }

        try {

            return LocalDateTime.parse(
                    value
            );

        } catch (Exception e) {

            return null;
        }
    }

  
    private String formatDateTime(
            String value
    ) {

        if (value == null ||
                value.isBlank()) {

            return "-";
        }

        try {

            LocalDateTime dateTime =
                    LocalDateTime.parse(
                            value
                    );

            return dateTime.format(
                    DateTimeFormatter.ofPattern(
                            "dd MMM yyyy, hh:mm a"
                    )
            );

        } catch (DateTimeParseException e) {

            return value;
        }
    }

  
    private String location(
            String city,
            String state
    ) {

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

  
    private double parseAmount(
            String value
    ) {

        if (value == null ||
                value.isBlank()) {

            return 0.0;
        }

        try {

            return Double.parseDouble(
                    value.replace(",", "")
                            .trim()
            );

        } catch (Exception e) {

            return 0.0;
        }
    }

   
    private String formatMoney(
            double amount
    ) {

        return String.format(
                "%.0f",
                amount
        );
    }

   
    private String safe(
            String value,
            String fallback
    ) {

        return value == null ||
                value.isBlank()
                ? fallback
                : value;
    }

    
    private void showSuccess(
            String message
    ) {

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

        stylePopupAlert(
                alert,
                GREEN_LIVE
        );

        alert.showAndWait();
    }

  
    private void showInfo(
            String title,
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                title
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        stylePopupAlert(
                alert,
                ACCENT_PURPLE
        );

        alert.showAndWait();
    }

    
    private void showError(
            String message
    ) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alert.setTitle(
                "Notice"
        );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        stylePopupAlert(
                alert,
                RED_BADGE
        );

        alert.showAndWait();
    }

   
    private void stylePopupAlert(
            Alert alert,
            String accentColor
    ) {

        DialogPane pane =
                alert.getDialogPane();

        pane.setStyle(
                "-fx-background-color: " +
                CARD_BG +
                ";" +
                "-fx-border-color: " +
                accentColor +
                "88;" +
                "-fx-border-width: 1.5;" +
                "-fx-border-radius: 12;" +
                "-fx-background-radius: 12;"
        );

        Label content =
                (Label) pane.lookup(
                        ".content"
                );

        if (content != null) {

            content.setStyle(
                    "-fx-text-fill: " +
                    TEXT_WHITE +
                    ";" +
                    "-fx-font-size: 14px;" +
                    "-fx-font-weight: 500;" +
                    "-fx-padding: 10 0 10 0;"
            );
        }

        Button okBtn =
                (Button) pane.lookupButton(
                        ButtonType.OK
                );

        if (okBtn != null) {

            okBtn.setStyle(
                    "-fx-background-color: " +
                    ACCENT_PURPLE +
                    ";" +
                    "-fx-text-fill: " +
                    TEXT_WHITE +
                    ";" +
                    "-fx-font-size: 13px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-padding: 8 20;" +
                    "-fx-background-radius: 8;" +
                    "-fx-cursor: hand;"
            );
        }
    }
}