package com.core2web.view.Buyer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.controller.BidController;
import com.core2web.model.AuctionModel;
import com.core2web.model.BidModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;

public class BuyerBids {

    private static final String BG = "#3A0750";
    private static final String CARD = "#191522";
    private static final String BORDER = "#7136A0";
    private static final String WHITE = "#F4F1F6";
    private static final String MUTED = "#B8AEC0";
    private static final String LIGHT_PURPLE = "#A56BFF";

    private final String buyerId;

    private final BidController bidController =
            new BidController();

    private final AuctionController auctionController =
            new AuctionController();

    private VBox bidsContainer;

    private Label totalLabel;
    private Label liveLabel;
    private Label highestLabel;

    public BuyerBids(String buyerId) {
        this.buyerId = buyerId;
    }

    public VBox getContent() {

        VBox root =
                new VBox(18);

        root.setPadding(
                new Insets(
                        30,
                        30,
                        28,
                        30
                )
        );

        root.setStyle(
                "-fx-background-color: " +
                        BG + ";"
        );

        HBox header =
                createHeader();

        HBox statistics =
                createStatistics();

        bidsContainer =
                new VBox(14);

        refreshBids();

        ScrollPane scrollPane =
                new ScrollPane(
                        bidsContainer
                );

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scrollPane.setStyle(
                "-fx-background-color: " +
                        BG + ";" +
                "-fx-background: " +
                        BG + ";" +
                "-fx-border-color: transparent;"
        );

        VBox.setVgrow(
                scrollPane,
                Priority.ALWAYS
        );

        root.getChildren().addAll(
                header,
                statistics,
                scrollPane
        );

        return root;
    }

    private HBox createHeader() {

        VBox left =
                new VBox(6);

        Label title =
                new Label(
                        "My Bids"
                );

        title.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 32px;" +
                "-fx-font-weight: bold;"
        );

        Label subtitle =
                new Label(
                        "Track all your auction bids"
                );

        subtitle.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 16px;"
        );

        left.getChildren().addAll(
                title,
                subtitle
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label buyerLabel =
                new Label(
                        "BUYER ID  " +
                                buyerId
                );

        buyerLabel.setPadding(
                new Insets(
                        12,
                        16,
                        12,
                        16
                )
        );

        buyerLabel.setStyle(
                "-fx-background-color: #211425;" +
                "-fx-border-color: " +
                        BORDER + ";" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 10px;"
        );

        HBox header =
                new HBox(
                        left,
                        spacer,
                        buyerLabel
                );

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        return header;
    }

    private HBox createStatistics() {

        totalLabel =
                new Label("0");

        liveLabel =
                new Label("0");

        highestLabel =
                new Label("₹0");

        HBox box =
                new HBox(14);

        box.getChildren().addAll(
                createStatCard(
                        "Total Bids",
                        totalLabel,
                        "◉"
                ),
                createStatCard(
                        "Live Auctions",
                        liveLabel,
                        "ϟ"
                ),
                createStatCard(
                        "Highest Bid",
                        highestLabel,
                        "₹"
                )
        );

        return box;
    }

    private VBox createStatCard(
            String title,
            Label value,
            String icon) {

        VBox card =
                new VBox(7);

        card.setPrefWidth(210);

        card.setPadding(
                new Insets(17)
        );

        card.setStyle(
                "-fx-background-color: " +
                        CARD + ";" +
                "-fx-border-color: " +
                        BORDER + ";" +
                "-fx-border-radius: 14;" +
                "-fx-background-radius: 14;"
        );

        Label iconLabel =
                new Label(icon);

        iconLabel.setStyle(
                "-fx-text-fill: " +
                        LIGHT_PURPLE + ";" +
                "-fx-font-size: 18px;"
        );

        Label titleLabel =
                new Label(
                        title
                );

        titleLabel.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 10px;"
        );

        value.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 23px;" +
                "-fx-font-weight: bold;"
        );

        card.getChildren().addAll(
                iconLabel,
                titleLabel,
                value
        );

        return card;
    }

    private void refreshBids() {

        bidsContainer
                .getChildren()
                .clear();

        List<BidModel> bids =
                bidController.getBuyerBids(
                        buyerId
                );

        if (bids == null) {

            showEmptyState();

            return;
        }

        int total =
                bids.size();

        int live =
                0;

        double highest =
                0;

        for (BidModel bid :
                bids) {

            if (bid == null) {
                continue;
            }

            try {

                double amount =
                        Double.parseDouble(
                                bid.getBidAmount()
                        );

                if (amount > highest) {
                    highest = amount;
                }

            } catch (Exception ignored) {
            }

            AuctionModel auction =
                    auctionController.getAuction(
                            bid.getAuctionId()
                    );

            if (auction != null &&
                    "Live".equalsIgnoreCase(
                            auction.getStatus()
                    )) {

                live++;
            }
        }

        totalLabel.setText(
                String.valueOf(total)
        );

        liveLabel.setText(
                String.valueOf(live)
        );

        highestLabel.setText(
                "₹" +
                        formatAmount(
                                highest
                        )
        );

        if (bids.isEmpty()) {

            showEmptyState();

            return;
        }

        for (BidModel bid :
                bids) {

            if (bid == null) {
                continue;
            }

            AuctionModel auction =
                    auctionController.getAuction(
                            bid.getAuctionId()
                    );

            bidsContainer
                    .getChildren()
                    .add(
                            createBidCard(
                                    bid,
                                    auction
                            )
                    );
        }
    }

    private void showEmptyState() {

        VBox empty =
                new VBox(10);

        empty.setAlignment(
                Pos.CENTER
        );

        empty.setPadding(
                new Insets(
                        100,
                        20,
                        100,
                        20
                )
        );

        Label icon =
                new Label("ϟ");

        icon.setStyle(
                "-fx-text-fill: " +
                        LIGHT_PURPLE + ";" +
                "-fx-font-size: 55px;"
        );

        Label title =
                new Label(
                        "No bids yet"
                );

        title.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 22px;" +
                "-fx-font-weight: bold;"
        );

        Label description =
                new Label(
                        "Your bids on auctions will appear here."
                );

        description.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 14px;"
        );

        empty.getChildren().addAll(
                icon,
                title,
                description
        );

        bidsContainer
                .getChildren()
                .add(
                        empty
                );
    }

    private VBox createBidCard(
            BidModel bid,
            AuctionModel auction) {

        VBox card =
                new VBox(14);

        card.setPadding(
                new Insets(18)
        );

        card.setStyle(
                "-fx-background-color: " +
                        CARD + ";" +
                "-fx-border-color: " +
                        BORDER + ";" +
                "-fx-border-width: 1.1;" +
                "-fx-border-radius: 15;" +
                "-fx-background-radius: 15;"
        );

        HBox top =
                new HBox(12);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox auctionInfo =
                new VBox(4);

        String auctionName =
                auction == null
                        ? "Auction " +
                                bid.getAuctionId()
                        : safe(
                                auction.getAssetName()
                        );

        Label title =
                new Label(
                        auctionName
                );

        title.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 17px;" +
                "-fx-font-weight: bold;"
        );

        Label auctionId =
                new Label(
                        "Auction ID: " +
                                safe(
                                        bid.getAuctionId()
                                )
        );

        auctionId.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 10px;"
        );

        auctionInfo.getChildren().addAll(
                title,
                auctionId
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        String statusText =
                auction == null
                        ? "Unavailable"
                        : safe(
                                auction.getStatus()
                        );

        Label status =
                new Label(
                        statusText
                );

        status.setPadding(
                new Insets(
                        6,
                        12,
                        6,
                        12
                )
        );

        status.setStyle(
                "-fx-background-color: " +
                        getStatusColor(
                                statusText
                        ) +
                        ";" +
                "-fx-background-radius: 8;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;"
        );

        top.getChildren().addAll(
                auctionInfo,
                spacer,
                status
        );

        HBox divider =
                new HBox();

        divider.setPrefHeight(1);

        divider.setStyle(
                "-fx-background-color: #4B4551;"
        );

        HBox details =
                new HBox(30);

        details.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox bidAmount =
                createDetail(
                        "YOUR BID",
                        "₹" +
                                safe(
                                        bid.getBidAmount()
                                )
                );

        VBox currentBid =
                createDetail(
                        "CURRENT BID",
                        getCurrentBid(
                                auction
                        )
                );

        VBox bidTime =
                createDetail(
                        "BID TIME",
                        formatDate(
                                bid.getBidTime()
                        )
                );

        VBox category =
                createDetail(
                        "CATEGORY",
                        auction == null
                                ? "N/A"
                                : safe(
                                        auction.getCategory()
                                )
                );

        details.getChildren().addAll(
                bidAmount,
                currentBid,
                bidTime,
                category
        );

        HBox bottom =
                new HBox();

        bottom.setAlignment(
                Pos.CENTER_LEFT
        );

        Label bidId =
                new Label(
                        "Bid ID: " +
                                safe(
                                        bid.getBidId()
                                )
                );

        bidId.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 10px;"
        );

        bottom.getChildren().add(
                bidId
        );

        card.getChildren().addAll(
                top,
                divider,
                details,
                bottom
        );

        card.setOnMouseEntered(
                e ->
                        card.setStyle(
                                "-fx-background-color: #201928;" +
                                "-fx-border-color: #A05AE0;" +
                                "-fx-border-width: 1.5;" +
                                "-fx-border-radius: 15;" +
                                "-fx-background-radius: 15;" +
                                "-fx-effect: dropshadow(" +
                                "gaussian, rgba(141,73,210,0.30)," +
                                "15, 0, 0, 4);"
                        )
        );

        card.setOnMouseExited(
                e ->
                        card.setStyle(
                                "-fx-background-color: " +
                                        CARD + ";" +
                                "-fx-border-color: " +
                                        BORDER + ";" +
                                "-fx-border-width: 1.1;" +
                                "-fx-border-radius: 15;" +
                                "-fx-background-radius: 15;"
                        )
        );

        return card;
    }

    private VBox createDetail(
            String title,
            String value) {

        VBox box =
                new VBox(4);

        Label titleLabel =
                new Label(
                        title
                );

        titleLabel.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 9px;"
        );

        Label valueLabel =
                new Label(
                        value
                );

        valueLabel.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: bold;"
        );

        box.getChildren().addAll(
                titleLabel,
                valueLabel
        );

        return box;
    }

    private String getCurrentBid(
            AuctionModel auction) {

        if (auction == null) {
            return "N/A";
        }

        String current =
                safe(
                        auction.getCurrentBid()
                );

        if (!current.isBlank()) {

            return "₹" +
                    current;
        }

        String starting =
                safe(
                        auction.getStartingPrice()
                );

        if (!starting.isBlank()) {

            return "₹" +
                    starting;
        }

        return "₹0";
    }

    private String getStatusColor(
            String status) {

        if ("Live".equalsIgnoreCase(
                status
        )) {

            return "#7136A0";
        }

        if ("Scheduled".equalsIgnoreCase(
                status
        )) {

            return "#70551F";
        }

        if ("Completed".equalsIgnoreCase(
                status
        )) {

            return "#28563E";
        }

        if ("Cancelled".equalsIgnoreCase(
                status
        )) {

            return "#71343D";
        }

        return "#7136A0";
    }

    private String formatDate(
            String value) {

        if (value == null ||
                value.isBlank()) {

            return "N/A";
        }

        try {

            LocalDateTime date =
                    LocalDateTime.parse(
                            value
                    );

            return date.format(
                    DateTimeFormatter.ofPattern(
                            "dd MMM yyyy, hh:mm a"
                    )
            );

        } catch (Exception e) {

            return value;
        }
    }

    private String formatAmount(
            double amount) {

        if (amount ==
                Math.floor(amount)) {

            return String.format(
                    "%.0f",
                    amount
            );
        }

        return String.format(
                "%.2f",
                amount
        );
    }

    private String safe(
            String value) {

        return value == null
                ? ""
                : value;
    }
}