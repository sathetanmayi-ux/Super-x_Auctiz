package com.core2web.view.dealer;

import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.controller.DealerController;
import com.core2web.controller.ListingsController;
import com.core2web.model.AuctionModel;
import com.core2web.model.DealerModel;
import com.core2web.model.ListingModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class DealerDashboard {

    private final String DARK = "#18051F";

    private final DealerController dealerController =
            new DealerController();

    private final ListingsController listingsController =
            new ListingsController();

    private final AuctionController auctionController =
            new AuctionController();

    private final String dealerId;

    private DealerModel dealer;

    private List<ListingModel> listings =
            new ArrayList<>();

    private List<AuctionModel> auctions =
            new ArrayList<>();

    private GridPane statistics;

    public DealerDashboard(String dealerId) {

        this.dealerId = dealerId;
    }

    public StackPane getDashboardScene() {

        StackPane root =
                new StackPane();

        root.setStyle(
                "-fx-background-color: " + DARK + ";"
        );

        VBox mainContent =
                new VBox(18);

        mainContent.setPadding(
                new Insets(25)
        );

        mainContent.setStyle(
                "-fx-background-color: " + DARK + ";"
        );

        Button refresh =
                new Button("Refresh");

        refresh.setPrefHeight(40);

        refresh.setPadding(
                new Insets(0, 15, 0, 15)
        );

        refresh.setStyle(
                "-fx-background-color: #7020D5;" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 7;" +
                "-fx-cursor: hand;" +
                "-fx-font-weight: bold;"
        );

        refresh.setOnAction(
                e -> loadDashboardData()
        );

        statistics =
                new GridPane();

        statistics.setHgap(15);
        statistics.setVgap(15);

        HBox header =
                createHeader(refresh);

        mainContent.getChildren().addAll(
                header,
                statistics
        );

        ScrollPane scrollPane =
                new ScrollPane(mainContent);

        scrollPane.setFitToWidth(true);
        scrollPane.setFitToHeight(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setStyle(
                "-fx-background-color: " + DARK + ";" +
                "-fx-background: " + DARK + ";" +
                "-fx-border-color: transparent;"
        );

        root.getChildren().add(scrollPane);

        loadDashboardData();

        return root;
    }

    private HBox createHeader(
            Button refresh) {

        Label title =
                new Label("Dealer Dashboard");

        title.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 25px;" +
                "-fx-font-weight: bold;"
        );

        String name = "Dealer";

        if (dealer != null &&
                dealer.getBusinessName() != null &&
                !dealer.getBusinessName().isBlank()) {

            name =
                    dealer.getBusinessName();
        }

        Label subtitle =
                new Label(
                        "Welcome, " + name
                );

        subtitle.setStyle(
                "-fx-text-fill: #AAA6B8;" +
                "-fx-font-size: 12px;"
        );

        VBox heading =
                new VBox(
                        4,
                        title,
                        subtitle
                );

        HBox.setHgrow(
                heading,
                Priority.ALWAYS
        );

        HBox header =
                new HBox(
                        15,
                        heading,
                        refresh
                );

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        return header;
    }

    private void loadDashboardData() {

        dealer =
                dealerController.getDealer(
                        dealerId
                );

        listings =
                listingsController.getByDealerId(
                        dealerId
                );

        auctions =
                auctionController.getByDealerId(
                        dealerId
                );

        if (listings == null) {

            listings =
                    new ArrayList<>();
        }

        if (auctions == null) {

            auctions =
                    new ArrayList<>();
        }

        updateDashboard();
    }

    private void updateDashboard() {

        statistics.getChildren().clear();

        int totalListings =
                listings.size();

        int activeListings =
                countListingStatus("Active");

        int activeAuctions =
                countAuctionStatus("Active");

        int completedAuctions =
                countAuctionStatus("Completed");

        int totalBids =
                countTotalBids();

        int totalViews =
                countTotalViews();

        int totalSales =
                completedAuctions;

        String rating =
                "0.0";

        if (dealer != null) {

            rating =
                    String.format(
                            "%.1f",
                            dealer.getRating()
                    );
        }

        statistics.add(
                createStatCard(
                        "Inventory",
                        String.valueOf(
                                totalListings
                        ),
                        "Total Listings"
                ),
                0,
                0
        );

        statistics.add(
                createStatCard(
                        "Active Listings",
                        String.valueOf(
                                activeListings
                        ),
                        "Currently Active"
                ),
                1,
                0
        );

        statistics.add(
                createStatCard(
                        "Active Auctions",
                        String.valueOf(
                                activeAuctions
                        ),
                        "Live Auctions"
                ),
                2,
                0
        );

        statistics.add(
                createStatCard(
                        "Sold",
                        String.valueOf(
                                totalSales
                        ),
                        "Completed Auctions"
                ),
                3,
                0
        );

        statistics.add(
                createStatCard(
                        "Bids",
                        String.valueOf(
                                totalBids
                        ),
                        "Total Bids"
                ),
                0,
                1
        );

        statistics.add(
                createStatCard(
                        "Views",
                        String.valueOf(
                                totalViews
                        ),
                        "Total Listing Views"
                ),
                1,
                1
        );

        statistics.add(
                createStatCard(
                        "Rating",
                        rating,
                        "Dealer Rating"
                ),
                2,
                1
        );

        statistics.add(
                createStatCard(
                        "Sales",
                        String.valueOf(
                                totalSales
                        ),
                        "Completed Sales"
                ),
                3,
                1
        );
    }

    private int countListingStatus(
            String status) {

        int count = 0;

        for (ListingModel listing :
                listings) {

            if (listing == null) {
                continue;
            }

            if (status.equalsIgnoreCase(
                    listing.getStatus()
            )) {

                count++;
            }
        }

        return count;
    }

    private int countAuctionStatus(
            String status) {

        int count = 0;

        for (AuctionModel auction :
                auctions) {

            if (auction == null) {
                continue;
            }

            if (status.equalsIgnoreCase(
                    auction.getStatus()
            )) {

                count++;
            }
        }

        return count;
    }

    private int countTotalBids() {

        int count = 0;

        for (AuctionModel auction :
                auctions) {

            if (auction != null) {

                count +=
                        auction.getBidCount();
            }
        }

        return count;
    }

    private int countTotalViews() {

        int count = 0;

        for (ListingModel listing :
                listings) {

            if (listing != null) {

                count +=
                        listing.getViewCount();
            }
        }

        return count;
    }

    private VBox createStatCard(
            String title,
            String value,
            String subtitle) {

        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill: #AAA6B8;" +
                "-fx-font-size: 12px;"
        );

        Label valueLabel =
                new Label(value);

        valueLabel.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 28px;" +
                "-fx-font-weight: bold;"
        );

        Label subtitleLabel =
                new Label(subtitle);

        subtitleLabel.setStyle(
                "-fx-text-fill: #C05CFF;" +
                "-fx-font-size: 10px;"
        );

        VBox card =
                new VBox(
                        6,
                        titleLabel,
                        valueLabel,
                        subtitleLabel
                );

        card.setPadding(
                new Insets(18)
        );

        card.setPrefHeight(120);

        card.setStyle(
                "-fx-background-color: #0A0D18;" +
                "-fx-background-radius: 10;" +
                "-fx-border-color: #292338;" +
                "-fx-border-radius: 10;"
        );

        GridPane.setHgrow(
                card,
                Priority.ALWAYS
        );

        return card;
    }
}