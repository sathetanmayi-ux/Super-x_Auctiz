package com.core2web.view.dealer;

import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.controller.DealerController;
import com.core2web.controller.ListingsController;
import com.core2web.model.AuctionModel;
import com.core2web.model.DealerModel;
import com.core2web.model.ListingModel;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class DealerAnalytics {

    private final String DARK = "#18051F";

    private final ListingsController listingsController =
            new ListingsController();

    private final DealerController dealerController =
            new DealerController();

    private final AuctionController auctionController =
            new AuctionController();

    private final String dealerId;

    private DealerModel dealer;

    private List<ListingModel> listings =
            new ArrayList<>();

    private List<AuctionModel> auctions =
            new ArrayList<>();

    private VBox mainContent;

    public DealerAnalytics(String dealerId) {

        this.dealerId = dealerId;
    }

    public StackPane getAnalyticsScene() {

        StackPane root =
                new StackPane();

        root.setStyle(
                "-fx-background-color: " + DARK + ";"
        );

        mainContent =
                new VBox(16);

        mainContent.setPadding(
                new Insets(22)
        );

        mainContent.setStyle(
                "-fx-background-color: " + DARK + ";"
        );

        ScrollPane scrollPane =
                new ScrollPane(
                        mainContent
                );

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setStyle(
                "-fx-background-color: #050711;" +
                "-fx-background: #050711;" +
                "-fx-border-color: transparent;"
        );

        root.getChildren().add(
                scrollPane
        );

        loadAnalyticsData();

        return root;
    }

    private void loadAnalyticsData() {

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

        refreshAnalytics();
    }

    public void refreshAnalytics() {

        mainContent.getChildren().clear();

        Button refresh =
                new Button(
                        "↻  Refresh Analytics"
                );

      refresh.setPrefHeight(38);

        refresh.setPadding(
                new Insets(
                        0,
                        12,
                        0,
                        12
                )
        );

        refresh.setStyle(
                "-fx-background-color:#7020D5" +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:7;" +
                "-fx-cursor:hand;"+  
                "-fx-font-weight: bold;"
        );

        refresh.setOnAction(
                e -> loadAnalyticsData()
        );

        HBox refreshBox =
                new HBox(refresh);

        refreshBox.setAlignment(
                Pos.CENTER_RIGHT
        );

        mainContent.getChildren().add(
                refreshBox
        );

        mainContent.getChildren().add(
                createStatistics()
        );

        mainContent.getChildren().add(
                createCategoryDistribution()
        );

        mainContent.getChildren().add(
                createAuctionStatusDistribution()
        );

        mainContent.getChildren().add(
                createInfoBar()
        );
    }

    private GridPane createStatistics() {

        GridPane grid =
                new GridPane();

        grid.setHgap(12);
        grid.setVgap(12);

        grid.add(
                createStatCard(
                        "Total Listings",
                        String.valueOf(
                                listings.size()
                        ),
                        "Inventory"
                ),
                0,
                0
        );

        grid.add(
                createStatCard(
                        "Active Listings",
                        String.valueOf(
                                countListingStatus(
                                        "Active"
                                )
                        ),
                        "Currently Active"
                ),
                1,
                0
        );

        grid.add(
                createStatCard(
                        "Active Auctions",
                        String.valueOf(
                                countAuctionStatus(
                                        "Active"
                                )
                        ),
                        "Live Auctions"
                ),
                2,
                0
        );

        grid.add(
                createStatCard(
                        "Completed",
                        String.valueOf(
                                countAuctionStatus(
                                        "Completed"
                                )
                        ),
                        "Completed Auctions"
                ),
                3,
                0
        );

        grid.add(
                createStatCard(
                        "Total Bids",
                        String.valueOf(
                                countBids()
                        ),
                        "Across Auctions"
                ),
                0,
                1
        );

        grid.add(
                createStatCard(
                        "Total Views",
                        String.valueOf(
                                countViews()
                        ),
                        "Listing Views"
                ),
                1,
                1
        );

        grid.add(
                createStatCard(
                        "Total Sales",
                        String.valueOf(
                                countAuctionStatus(
                                        "Completed"
                                )
                        ),
                        "Completed Auctions"
                ),
                2,
                1
        );

        grid.add(
                createStatCard(
                        "Rating",
                        dealer == null
                                ? "0.0"
                                : String.format(
                                        "%.1f",
                                        dealer.getRating()
                                ),
                        "Dealer Rating"
                ),
                3,
                1
        );

        return grid;
    }

    private VBox createStatCard(
            String title,
            String value,
            String description) {

        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill: #D6D2DE;" +
                "-fx-font-size: 11px;"
        );

        Label valueLabel =
                new Label(value);

        valueLabel.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 23px;" +
                "-fx-font-weight: bold;"
        );

        Label descriptionLabel =
                new Label(description);

        descriptionLabel.setStyle(
                "-fx-text-fill: #C05CFF;" +
                "-fx-font-size: 9px;"
        );

        VBox card =
                new VBox(
                        4,
                        titleLabel,
                        valueLabel,
                        descriptionLabel
                );

        card.setPadding(
                new Insets(14)
        );

        card.setPrefHeight(105);

        card.setStyle(
                "-fx-background-color: #0A0D18;" +
                "-fx-border-color: #292338;" +
                "-fx-border-radius: 9;" +
                "-fx-background-radius: 9;"
        );

        GridPane.setHgrow(
                card,
                Priority.ALWAYS
        );

        return card;
    }

    private VBox createCategoryDistribution() {

        Label title =
                new Label(
                        "Inventory by Category"
                );

        title.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;"
        );

        List<String> categories =
                new ArrayList<>();

        for (ListingModel listing :
                listings) {

            if (listing == null) {
                continue;
            }

            String category =
                    listing.getCategory();

            if (category != null &&
                    !category.isBlank() &&
                    !categories.contains(
                            category
                    )) {

                categories.add(
                        category
                );
            }
        }

        PieChart chart =
                new PieChart();

        List<PieChart.Data> data =
                new ArrayList<>();

        for (String category :
                categories) {

            int count = 0;

            for (ListingModel listing :
                    listings) {

                if (listing != null &&
                        category.equalsIgnoreCase(
                                listing.getCategory()
                        )) {

                    count++;
                }
            }

            data.add(
                    new PieChart.Data(
                            category,
                            count
                    )
            );
        }

        chart.setData(
                FXCollections.observableArrayList(
                        data
                )
        );

        chart.setLabelsVisible(true);

        chart.setLegendVisible(true);

        chart.setPrefHeight(300);

        VBox card =
                new VBox(
                        10,
                        title,
                        chart
                );

        card.setPadding(
                new Insets(15)
        );

        card.setStyle(
                "-fx-background-color: #0A0D18;" +
                "-fx-background-radius: 9;" +
                "-fx-border-color: #292338;" +
                "-fx-border-radius: 9;"
        );

        return card;
    }

    private VBox createAuctionStatusDistribution() {

        Label title =
                new Label(
                        "Auction Status"
                );

        title.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;"
        );

        int active =
                countAuctionStatus("Active");

        int completed =
                countAuctionStatus("Completed");

        int inactive =
                countAuctionStatus("Inactive");

        int cancelled =
                countAuctionStatus("Cancelled");

        PieChart chart =
                new PieChart();

        List<PieChart.Data> data =
                new ArrayList<>();

        if (active > 0) {

            data.add(
                    new PieChart.Data(
                            "Active",
                            active
                    )
            );
        }

        if (completed > 0) {

            data.add(
                    new PieChart.Data(
                            "Completed",
                            completed
                    )
            );
        }

        if (inactive > 0) {

            data.add(
                    new PieChart.Data(
                            "Inactive",
                            inactive
                    )
            );
        }

        if (cancelled > 0) {

            data.add(
                    new PieChart.Data(
                            "Cancelled",
                            cancelled
                    )
            );
        }

        chart.setData(
                FXCollections.observableArrayList(
                        data
                )
        );

        chart.setLabelsVisible(true);

        chart.setLegendVisible(true);

        chart.setPrefHeight(300);

        VBox card =
                new VBox(
                        10,
                        title,
                        chart
                );

        card.setPadding(
                new Insets(15)
        );

        card.setStyle(
                "-fx-background-color: #0A0D18;" +
                "-fx-background-radius: 9;" +
                "-fx-border-color: #292338;" +
                "-fx-border-radius: 9;"
        );

        return card;
    }

    private HBox createInfoBar() {

        Label icon =
                new Label("ⓘ");

        icon.setStyle(
                "-fx-text-fill: #C05CFF;" +
                "-fx-font-size: 15px;"
        );

        Label text =
                new Label(
                        "Analytics are calculated from " +
                        "your current Firestore listings " +
                        "and auctions."
                );

        text.setStyle(
                "-fx-text-fill: #AAA6B8;" +
                "-fx-font-size: 10px;"
        );

        HBox bar =
                new HBox(
                        10,
                        icon,
                        text
                );

        bar.setAlignment(
                Pos.CENTER_LEFT
        );

        bar.setPadding(
                new Insets(
                        10,
                        15,
                        10,
                        15
                )
        );

        bar.setStyle(
                "-fx-background-color: #0A0D18;" +
                "-fx-border-color: #292338;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;"
        );

        return bar;
    }

    private int countListingStatus(
            String status) {

        int count = 0;

        for (ListingModel listing :
                listings) {

            if (listing != null &&
                    status.equalsIgnoreCase(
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

            if (auction != null &&
                    status.equalsIgnoreCase(
                            auction.getStatus()
                    )) {

                count++;
            }
        }

        return count;
    }

    private int countBids() {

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

    private int countViews() {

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
}