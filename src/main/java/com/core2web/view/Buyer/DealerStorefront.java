package com.core2web.view.buyer;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.controller.BuyerController;
import com.core2web.controller.DealerController;
import com.core2web.controller.DealerReviewController;
import com.core2web.controller.ListingsController;
import com.core2web.model.AuctionModel;
import com.core2web.model.BuyerModel;
import com.core2web.model.DealerModel;
import com.core2web.model.DealerReview;
import com.core2web.model.ListingModel;
import com.core2web.model.UserModel;
import com.core2web.view.SplashScreen;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;


public class DealerStorefront {

    private static final String BG = "#18051F";
    private static final String CARD = "#21172C";
    private static final String CARD_INNER = "#151122";
    private static final String BORDER = "#3A2B49";

    private static final String PURPLE = "#7C3AED";
    private static final String PURPLE_LIGHT = "#C084FC";

    private static final String WHITE = "#FFFFFF";
    private static final String MUTED = "#AAA6B8";

    private static final String GREEN = "#5EE08C";
    private static final String RED = "#FF6478";
    private static final String GOLD = "#F6BE55";


    private final String dealerId;
    private final String buyerId;
    private final UserModel user;

    private final DealerController dealerController =
            new DealerController();

    private final ListingsController listingsController =
            new ListingsController();

    private final AuctionController auctionController =
            new AuctionController();

    private final DealerReviewController reviewController =
            new DealerReviewController();

private final BuyerModel buyer;
private final BuyerController buyerController = new BuyerController();

    private DealerModel dealer;

    private List<ListingModel> listings =
            new ArrayList<>();

    private List<AuctionModel> auctions =
            new ArrayList<>();

    private List<DealerReview> reviews =
            new ArrayList<>();


    public DealerStorefront(
            String dealerId,
            String buyerId,
            UserModel user) {

        this.dealerId = dealerId;
        this.buyerId = buyerId;
        buyer = buyerController.getBuyerById(buyerId);
        this.user = user;
    }


    public Scene getScene() {

        loadDealerData();

        if (dealer == null) {

            showSimpleDialog(
                    "Dealer Not Found",
                    "Unable to find this dealer."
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


    private void loadDealerData() {

        dealer =
                dealerController.getDealer(
                        dealerId
                );


        if (dealer == null) {
            return;
        }


        listings =
                listingsController.getByDealerId(
                        dealerId
                );

        if (listings == null) {

            listings =
                    new ArrayList<>();
        }


        auctions =
                auctionController.getByDealerId(
                        dealerId
                );

        if (auctions == null) {

            auctions =
                    new ArrayList<>();
        }


        try {

            reviews =
                    reviewController.getReviewsByDealer(
                            dealerId
                    );

        } catch (Exception e) {

            reviews =
                    new ArrayList<>();

            e.printStackTrace();
        }
    }


    private HBox createTopBar() {

        HBox top =
                new HBox();

        top.setPrefHeight(70);

        top.setPadding(
                new Insets(
                        0,
                        45,
                        0,
                        45
                )
        );

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        top.setStyle(
                "-fx-background-color:" +
                "linear-gradient(to bottom,#2D1E36 0%,#18051F 100%);" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-width:0 0 1 0;"
        );


        NodeWrapper logo =
                createLogoNode();

        top.getChildren().add(
                logo.node
        );


        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );


        Button back =
                new Button("← Back");

        styleSecondaryButton(back);

        back.setOnAction(
                e -> goBack()
        );


        top.getChildren().addAll(
                spacer,
                back
        );


        return top;
    }


    private NodeWrapper createLogoNode() {

        try {

            InputStream stream =
                    getClass()
                            .getResourceAsStream(
                                    "/assets/images/logoImage.png"
                            );

            if (stream != null) {

                Image image =
                        new Image(stream);

                ImageView imageView =
                        new ImageView(image);

                imageView.setFitHeight(35);

                imageView.setPreserveRatio(
                        true
                );

                return new NodeWrapper(
                        imageView
                );
            }

        } catch (Exception ignored) {
        }


        Label logo =
                new Label("AUCTIZ");

        logo.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:20px;" +
                "-fx-font-weight:900;"
        );


        return new NodeWrapper(logo);
    }


    private VBox createContent() {

        VBox content =
                new VBox(24);

        content.setPadding(
                new Insets(
                        30,
                        60,
                        50,
                        60
                )
        );

        content.setStyle(
                "-fx-background-color:" +
                BG +
                ";"
        );


        content.getChildren().addAll(

                createDealerHero(),

                createStatistics(),

                createSectionHeader(
                        "Listings",
                        "Items currently offered by this dealer"
                ),

                createListingsSection(),

                createSectionHeader(
                        "Auctions",
                        "Auctions hosted by this dealer"
                ),

                createAuctionsSection(),

                createReviewsSection()
        );


        return content;
    }


    private VBox createDealerHero() {

        VBox card =
                new VBox(20);

        card.setPadding(
                new Insets(25)
        );

        card.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:16;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:16;"
        );


        HBox row =
                new HBox(22);

        row.setAlignment(
                Pos.CENTER_LEFT
        );


        StackPane avatar =
                createDealerAvatar();


        VBox information =
                new VBox(7);

        HBox nameRow =
                new HBox(10);

        nameRow.setAlignment(
                Pos.CENTER_LEFT
        );


        Label name =
                new Label(
                        safe(
                                dealer.getBusinessName(),
                                "Dealer"
                        )
                );

        name.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:27px;" +
                "-fx-font-weight:900;"
        );


        Label verified =
                new Label();

        if ("Verified".equalsIgnoreCase(
                safe(
                        dealer.getVerificationStatus(),
                        ""
                ))) {

            verified.setText(
                    "✓ Verified"
            );

            verified.setStyle(
                    "-fx-background-color:#123629;" +
                    "-fx-text-fill:" +
                    GREEN +
                    ";" +
                    "-fx-font-size:11px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-padding:6 10;" +
                    "-fx-background-radius:7;"
            );

        } else {

            verified.setText(
                    "● " +
                    safe(
                            dealer.getVerificationStatus(),
                            "Pending"
                    )
            );

            verified.setStyle(
                    "-fx-background-color:#33223F;" +
                    "-fx-text-fill:" +
                    PURPLE_LIGHT +
                    ";" +
                    "-fx-font-size:11px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-padding:6 10;" +
                    "-fx-background-radius:7;"
            );
        }


        nameRow.getChildren().addAll(
                name,
                verified
        );


        Label type =
                new Label(
                        safe(
                                dealer.getBusinessType(),
                                "Business"
                        )
                );

        type.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
        );


        Label location =
                new Label(
                        "⌖ " +
                        location(
                                dealer.getCity(),
                                dealer.getState()
                        )
                );

        location.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:13px;"
        );


        information.getChildren().addAll(
                nameRow,
                type,
                location
        );


        HBox.setHgrow(
                information,
                Priority.ALWAYS
        );


        VBox ratingBox =
                createRatingSummary();


        row.getChildren().addAll(
                avatar,
                information,
                ratingBox
        );


        Button rateButton =
                new Button("★  Give Rating");

        stylePrimaryButton(rateButton);

        rateButton.setOnAction(
                e -> showRatingDialog()
        );


        card.getChildren().addAll(
                row,
                rateButton
        );


        return card;
    }


    private StackPane createDealerAvatar() {

        StackPane avatar =
                new StackPane();

        avatar.setPrefSize(
                82,
                82
        );

        avatar.setMinSize(
                82,
                82
        );

        avatar.setMaxSize(
                82,
                82
        );


        avatar.setStyle(
                "-fx-background-color:#32184A;" +
                "-fx-background-radius:41;" +
                "-fx-border-color:#7C3AED;" +
                "-fx-border-width:2;" +
                "-fx-border-radius:41;"
        );


        String imagePath =
                dealer.getProfileImagePath();


        if (imagePath != null &&
                !imagePath.isBlank()) {

            try {

                Image image =
                        new Image(
                                imagePath,
                                76,
                                76,
                                true,
                                true,
                                true
                        );

                ImageView imageView =
                        new ImageView(image);

                imageView.setFitWidth(76);
                imageView.setFitHeight(76);

                imageView.setPreserveRatio(true);


                Circle clip =
                        new Circle(
                                38,
                                38,
                                38
                        );

                imageView.setClip(clip);

                avatar.getChildren().add(
                        imageView
                );

                return avatar;

            } catch (Exception ignored) {
            }
        }


        Label initial =
                new Label(
                        getInitial(
                                dealer.getBusinessName()
                        )
                );

        initial.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:30px;" +
                "-fx-font-weight:900;"
        );


        avatar.getChildren().add(
                initial
        );


        return avatar;
    }


    private VBox createRatingSummary() {

        VBox box =
                new VBox(3);

        box.setAlignment(
                Pos.CENTER_RIGHT
        );


        Label rating =
                new Label(
                        String.format(
                                "%.1f ★",
                                dealer.getRating()
                        )
                );

        rating.setStyle(
                "-fx-text-fill:" +
                GOLD +
                ";" +
                "-fx-font-size:22px;" +
                "-fx-font-weight:900;"
        );


        Label reviewsLabel =
                new Label(
                        dealer.getTotalReviews() +
                        " Reviews"
                );

        reviewsLabel.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:12px;"
        );


        box.getChildren().addAll(
                rating,
                reviewsLabel
        );


        return box;
    }


    private HBox createStatistics() {

        HBox box =
                new HBox(15);

        box.setAlignment(
                Pos.CENTER
        );


        box.getChildren().addAll(

                createStatCard(
                        "Listings",
                        String.valueOf(
                                countActiveListings()
                        ),
                        "Available"
                ),

                createStatCard(
                        "Auctions",
                        String.valueOf(
                                countVisibleAuctions()
                        ),
                        "Hosted"
                ),

                createStatCard(
                        "Rating",
                        String.format(
                                "%.1f",
                                dealer.getRating()
                        ),
                        "Customer rating"
                ),

                createStatCard(
                        "Reviews",
                        String.valueOf(
                                dealer.getTotalReviews()
                        ),
                        "Customer feedback"
                )
        );


        return box;
    }


    private VBox createStatCard(
            String title,
            String value,
            String subtitle) {

        VBox card =
                new VBox(4);

        card.setAlignment(
                Pos.CENTER_LEFT
        );

        card.setPadding(
                new Insets(16)
        );

        card.setPrefWidth(220);

        card.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:12;"
        );


        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );


        Label valueLabel =
                new Label(value);

        valueLabel.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:24px;" +
                "-fx-font-weight:900;"
        );


        Label subtitleLabel =
                new Label(subtitle);

        subtitleLabel.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:11px;"
        );


        card.getChildren().addAll(
                titleLabel,
                valueLabel,
                subtitleLabel
        );


        return card;
    }


    private VBox createSectionHeader(
            String title,
            String subtitle) {

        VBox box =
                new VBox(3);


        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:21px;" +
                "-fx-font-weight:900;"
        );


        Label subtitleLabel =
                new Label(subtitle);

        subtitleLabel.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:12px;"
        );


        box.getChildren().addAll(
                titleLabel,
                subtitleLabel
        );


        return box;
    }


    private FlowPane createListingsSection() {

        FlowPane flow =
                new FlowPane();

        flow.setHgap(16);
        flow.setVgap(16);


        int count = 0;


        for (ListingModel listing :
                listings) {

            if (listing == null) {
                continue;
            }


            if (!"Approved".equalsIgnoreCase(
                    safe(
                            listing.getVerificationStatus(),
                            ""
                    ))) {
                continue;
            }


            if (!"Active".equalsIgnoreCase(
                    safe(
                            listing.getStatus(),
                            ""
                    ))) {
                continue;
            }


            flow.getChildren().add(
                    createListingCard(
                            listing
                    )
            );

            count++;
        }


        if (count == 0) {

            flow.getChildren().add(
                    createEmptyCard(
                            "No active listings available."
                    )
            );
        }


        return flow;
    }


    private VBox createListingCard(
            ListingModel listing) {

        VBox card =
                new VBox(10);

        card.setPrefWidth(285);

        card.setPadding(
                new Insets(14)
        );

        card.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:13;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:13;"
        );


        StackPane image =
                createListingImage(
                        listing
                );


        Label name =
                new Label(
                        safe(
                                listing.getAssetName(),
                                "Listing"
                        )
                );

        name.setWrapText(true);

        name.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;"
        );


        Label category =
                new Label(
                        safe(
                                listing.getCategory(),
                                "General"
                        )
                );

        category.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;"
        );


        Label location =
                new Label(
                        "⌖ " +
                        location(
                                listing.getCity(),
                                listing.getState()
                        )
                );

        location.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:11px;"
        );


        Label price =
                new Label(
                        "₹ " +
                        safe(
                                listing.getStartingPrice(),
                                "0"
                        )
                );

        price.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:19px;" +
                "-fx-font-weight:900;"
        );


        Button view =
                new Button(
                        "View Listing"
                );

        view.setMaxWidth(
                Double.MAX_VALUE
        );

        stylePrimaryButton(view);

        view.setOnAction(
                e -> openListing(
                        listing.getListingId()
                )
        );


        card.getChildren().addAll(
                image,
                name,
                category,
                location,
                price,
                view
        );


        return card;
    }


   
    private StackPane createListingImage(
            ListingModel listing) {

        StackPane container =
                new StackPane();

        container.setPrefHeight(160);

        container.setMinHeight(160);


        container.setStyle(
                "-fx-background-color:" +
                CARD_INNER +
                ";" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:10;"
        );


        if (listing.getImageUrls() != null &&
                !listing.getImageUrls().isEmpty()) {

            String url =
                    listing.getImageUrls()
                            .get(0);


            if (url != null &&
                    !url.isBlank()) {

                try {

                    Image image =
                            new Image(
                                    url,
                                    255,
                                    155,
                                    true,
                                    true,
                                    true
                            );


                    ImageView view =
                            new ImageView(image);

                    view.setFitWidth(255);
                    view.setFitHeight(155);

                    view.setPreserveRatio(true);


                    Rectangle clip =
                            new Rectangle(
                                    255,
                                    155
                            );

                    clip.setArcWidth(20);
                    clip.setArcHeight(20);

                    view.setClip(clip);


                    container.getChildren().add(
                            view
                    );

                    return container;

                } catch (Exception ignored) {
                }
            }
        }


        Label placeholder =
                new Label("▣");

        placeholder.setStyle(
                "-fx-text-fill:#4A4160;" +
                "-fx-font-size:45px;"
        );


        container.getChildren().add(
                placeholder
        );


        return container;
    }


    private FlowPane createAuctionsSection() {

        FlowPane flow =
                new FlowPane();

        flow.setHgap(16);
        flow.setVgap(16);


        int count = 0;


        for (AuctionModel auction :
                auctions) {

            if (auction == null) {
                continue;
            }


            if (!"Approved".equalsIgnoreCase(
                    safe(
                            auction.getVerificationStatus(),
                            ""
                    ))) {
                continue;
            }


            flow.getChildren().add(
                    createAuctionCard(
                            auction
                    )
            );

            count++;
        }


        if (count == 0) {

            flow.getChildren().add(
                    createEmptyCard(
                            "No auctions available."
                    )
            );
        }


        return flow;
    }


    private VBox createAuctionCard(
            AuctionModel auction) {

        VBox card =
                new VBox(10);

        card.setPrefWidth(285);

        card.setPadding(
                new Insets(16)
        );

        card.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:13;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:13;"
        );


        Label icon =
                new Label("⚒");

        icon.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:35px;"
        );


        Label name =
                new Label(
                        safe(
                                auction.getAssetName(),
                                "Auction"
                        )
                );

        name.setWrapText(true);

        name.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;"
        );


        Label category =
                new Label(
                        safe(
                                auction.getCategory(),
                                "General"
                        )
                );

        category.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;"
        );


        Label startingPrice =
                new Label(
                        "Starting Price  ₹ " +
                        safe(
                                auction.getStartingPrice(),
                                "0"
                        )
                );

        startingPrice.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:12px;"
        );


        Label currentBid =
                new Label(
                        "Current Bid  ₹ " +
                        safe(
                                auction.getCurrentBid(),
                                auction.getStartingPrice()
                        )
                );

        currentBid.setStyle(
                "-fx-text-fill:" +
                GOLD +
                ";" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;"
        );


        Button view =
                new Button(
                        "View Auction"
                );

        view.setMaxWidth(
                Double.MAX_VALUE
        );

        stylePrimaryButton(view);

        view.setOnAction(
                e -> openAuction(
                        auction.getAuctionId()
                )
        );


        card.getChildren().addAll(
                icon,
                name,
                category,
                startingPrice,
                currentBid,
                view
        );


        return card;
    }


    private VBox createReviewsSection() {

        VBox section =
                new VBox(14);


        HBox heading =
                new HBox();


        Label title =
                new Label("Customer Reviews");

        title.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:21px;" +
                "-fx-font-weight:900;"
        );


        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );


        Label count =
                new Label(
                        reviews.size() +
                        " review(s)"
                );

        count.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:12px;"
        );


        heading.getChildren().addAll(
                title,
                spacer,
                count
        );


        section.getChildren().add(
                heading
        );


        if (reviews.isEmpty()) {

            section.getChildren().add(
                    createEmptyCard(
                            "No reviews yet. Be the first to rate this dealer."
                    )
            );

            return section;
        }


        int shown = 0;

        for (DealerReview review :
                reviews) {

            if (review == null) {
                continue;
            }


            if (!"Active".equalsIgnoreCase(
                    safe(
                            review.getStatus(),
                            "Active"
                    )
            )) {
                continue;
            }


            section.getChildren().add(
                    createReviewCard(
                            review
                    )
            );

            shown++;


            if (shown >= 5) {
                break;
            }
        }


        return section;
    }


    private VBox createReviewCard(
            DealerReview review) {

        VBox card =
                new VBox(7);

        card.setPadding(
                new Insets(15)
        );

        card.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:11;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:11;"
        );


        HBox top =
                new HBox(10);

        top.setAlignment(
                Pos.CENTER_LEFT
        );


        Label buyer =
                new Label(
                        safe(
                                review.getBuyerName(),
                                "Buyer"
                        )
                );

        buyer.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
        );


        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );


        Label stars =
                new Label(
                        getStars(
                                review.getRating()
                        ) +
                        " " +
                        review.getRating() +
                        "/5"
                );

        stars.setStyle(
                "-fx-text-fill:" +
                GOLD +
                ";" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );


        top.getChildren().addAll(
                buyer,
                spacer,
                stars
        );


        Label text =
                new Label(
                        safe(
                                review.getReview(),
                                "No written review."
                        )
                );

        text.setWrapText(true);

        text.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:12px;"
        );


        card.getChildren().addAll(
                top,
                text
        );


        return card;
    }


    private void showRatingDialog() {

        Dialog<Void> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Rate Dealer"
        );


        DialogPane pane =
                dialog.getDialogPane();

        pane.getButtonTypes().clear();


        VBox content =
                new VBox(16);

        content.setPrefWidth(430);

        content.setPadding(
                new Insets(24)
        );

        content.setStyle(
                "-fx-background-color:" +
                CARD +
                ";"
        );


        Label title =
                new Label(
                        "Rate " +
                        safe(
                                dealer.getBusinessName(),
                                "Dealer"
                        )
                );

        title.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:21px;" +
                "-fx-font-weight:900;"
        );


        Label ratingValue =
                new Label("Select a rating");

        ratingValue.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:12px;"
        );


        HBox stars =
                new HBox(7);

        stars.setAlignment(
                Pos.CENTER
        );


        final int[] selectedRating =
                {0};


        for (int i = 1; i <= 5; i++) {

            final int rating =
                    i;

            Button star =
                    new Button("★");

            star.setStyle(
                    "-fx-background-color:transparent;" +
                    "-fx-text-fill:#5A5165;" +
                    "-fx-font-size:28px;" +
                    "-fx-cursor:hand;"
            );


            star.setOnAction(
                    e -> {

                        selectedRating[0] =
                                rating;

                        ratingValue.setText(
                                rating +
                                "/5  " +
                                getStars(rating)
                        );


                        for (
                                int j = 0;
                                j < stars.getChildren().size();
                                j++
                        ) {

                            Button b =
                                    (Button)
                                    stars.getChildren()
                                            .get(j);

                            if (j < rating) {

                                b.setStyle(
                                        "-fx-background-color:transparent;" +
                                        "-fx-text-fill:" +
                                        GOLD +
                                        ";" +
                                        "-fx-font-size:28px;" +
                                        "-fx-cursor:hand;"
                                );

                            } else {

                                b.setStyle(
                                        "-fx-background-color:transparent;" +
                                        "-fx-text-fill:#5A5165;" +
                                        "-fx-font-size:28px;" +
                                        "-fx-cursor:hand;"
                                );
                            }
                        }
                    }
            );


            stars.getChildren().add(
                    star
            );
        }


        TextField reviewField =
                new TextField();

        reviewField.setPromptText(
                "Write a short review..."
        );

        reviewField.setStyle(
                "-fx-background-color:#0D101C;" +
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-prompt-text-fill:" +
                MUTED +
                ";" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-padding:10;"
        );


        Button submit =
                new Button(
                        "Submit Rating"
                );

        stylePrimaryButton(
                submit
        );


        Button cancel =
                new Button(
                        "Cancel"
                );

        styleSecondaryButton(
                cancel
        );


        HBox buttons =
                new HBox(10);

        buttons.setAlignment(
                Pos.CENTER_RIGHT
        );

        buttons.getChildren().addAll(
                cancel,
                submit
        );


        content.getChildren().addAll(
                title,
                ratingValue,
                stars,
                reviewField,
                buttons
        );


        pane.setContent(
                content
        );


        cancel.setOnAction(
                e -> hideDialog(dialog)
        );


        submit.setOnAction(
                e -> {

                    if (selectedRating[0] < 1) {

                        showSimpleDialog(
                                "Rating Required",
                                "Please select a rating from 1 to 5."
                        );

                        return;
                    }


                    String text =
                            reviewField
                                    .getText()
                                    .trim();


                    if (text.isBlank()) {

                        showSimpleDialog(
                                "Review Required",
                                "Please write a short review."
                        );

                        return;
                    }


                   

                    boolean saved =
        submitRating(
                selectedRating[0],
                text
        );

if (saved) {
    hideDialog(dialog);

   
    Scene scene = getScene();

    if (scene != null) {
        SplashScreen
                .splashStage
                .setScene(scene);
    }

    showSimpleDialog(
            "Rating Submitted",
            "Thank you! Your rating has been submitted successfully."
    );
}
                }
        );


        dialog.show();
    }


   
  private boolean submitRating(
        int rating,
        String reviewText) {

    if (buyerId == null ||
            buyerId.isBlank()) {

        showSimpleDialog(
                "Unable to Rate",
                "Buyer information is unavailable."
        );

        return false;
    }

    String buyerName =
            buyer != null &&
            buyer.getFullName() != null
                    ? buyer.getFullName()
                    : "Buyer";

    boolean saved =
            reviewController.addReview(
                    dealerId,
                    buyerId,
                    buyerName,
                    rating,
                    reviewText,
                    null,
                    null
            );

    if (!saved) {

        showSimpleDialog(
                "Rating Failed",
                "Unable to save your rating. Please try again."
        );

        return false;
    }

    return true;
}


       




      


    private void openListing(
            String listingId) {

        if (listingId == null ||
                listingId.isBlank()) {

            return;
        }


        ListingDetails details =
                new ListingDetails(
                        listingId,
                        buyerId,
                        user
                );


        Scene scene =
                details.getScene();


        if (scene != null) {

            SplashScreen
                    .splashStage
                    .setScene(
                            scene
                    );
        }
    }


    private void openAuction(
            String auctionId) {

        if (auctionId == null ||
                auctionId.isBlank()) {

            return;
        }


        AuctionDetails details =
                new AuctionDetails(
                        auctionId,
                        buyerId,
                        user
                );


        Scene scene =
                details.getScene();


        if (scene != null) {

            SplashScreen
                    .splashStage
                    .setScene(
                            scene
                    );
        }
    }


    private void goBack() {

        if (user == null) {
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


    private int countActiveListings() {

        int count = 0;

        for (ListingModel listing :
                listings) {

            if (listing == null) {
                continue;
            }


            if ("Approved".equalsIgnoreCase(
                    safe(
                            listing.getVerificationStatus(),
                            ""
                    )
            ) &&
            "Active".equalsIgnoreCase(
                    safe(
                            listing.getStatus(),
                            ""
                    )
            )) {

                count++;
            }
        }


        return count;
    }


    private int countVisibleAuctions() {

        int count = 0;

        for (AuctionModel auction :
                auctions) {

            if (auction == null) {
                continue;
            }


            if ("Approved".equalsIgnoreCase(
                    safe(
                            auction.getVerificationStatus(),
                            ""
                    )
            )) {

                count++;
            }
        }


        return count;
    }


    private VBox createEmptyCard(
            String message) {

        VBox box =
                new VBox();

        box.setAlignment(
                Pos.CENTER
        );

        box.setPadding(
                new Insets(25)
        );

        box.setPrefWidth(600);

        box.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:12;"
        );


        Label label =
                new Label(message);

        label.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:13px;"
        );


        box.getChildren().add(
                label
        );


        return box;
    }


    private void stylePrimaryButton(
            Button button) {

        button.setStyle(
                "-fx-background-color:" +
                PURPLE +
                ";" +
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;" +
                "-fx-padding:9 18;" +
                "-fx-cursor:hand;"
        );
    }


    private void styleSecondaryButton(
            Button button) {

        button.setStyle(
                "-fx-background-color:#131728;" +
                "-fx-border-color:#343A58;" +
                "-fx-border-radius:18;" +
                "-fx-background-radius:18;" +
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:7 18;" +
                "-fx-cursor:hand;"
        );
    }


    private String getStars(
            double rating) {

        StringBuilder result =
                new StringBuilder();

        for (int i = 1; i <= 5; i++) {

            result.append(
                    i <= rating
                            ? "★"
                            : "☆"
            );
        }

        return result.toString();
    }


    private String getInitial(
            String name) {

        if (name == null ||
                name.isBlank()) {

            return "D";
        }


        return name
                .trim()
                .substring(0, 1)
                .toUpperCase();
    }


    private String location(
            String city,
            String state) {

        String c =
                safe(city, "");

        String s =
                safe(state, "");


        if (!c.isBlank() &&
                !s.isBlank()) {

            return c + ", " + s;
        }


        if (!c.isBlank()) {
            return c;
        }


        if (!s.isBlank()) {
            return s;
        }


        return "Location unavailable";
    }


    private String safe(
            String value,
            String fallback) {

        if (value == null ||
                value.isBlank()) {

            return fallback;
        }

        return value;
    }


   
    private void showSimpleDialog(
            String title,
            String message) {

        Dialog<Void> dialog =
                new Dialog<>();

        dialog.setTitle(title);


        DialogPane pane =
                dialog.getDialogPane();

        pane.getButtonTypes().clear();


        VBox content =
                new VBox(15);

        content.setPadding(
                new Insets(22)
        );

        content.setPrefWidth(380);

        content.setStyle(
                "-fx-background-color:" +
                CARD +
                ";"
        );


        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;"
        );


        Label messageLabel =
                new Label(message);

        messageLabel.setWrapText(true);

        messageLabel.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:13px;"
        );


        Button close =
                new Button("Close");

        stylePrimaryButton(close);


        content.getChildren().addAll(
                titleLabel,
                messageLabel,
                close
        );


        pane.setContent(
                content
        );


        close.setOnAction(
                e -> hideDialog(dialog)
        );


        dialog.show();
    }


    private void hideDialog(
            Dialog<?> dialog) {

        if (dialog == null) {
            return;
        }


        if (dialog.getDialogPane()
                .getScene() == null) {

            return;
        }


        javafx.stage.Window window =
                dialog.getDialogPane()
                        .getScene()
                        .getWindow();


        if (window != null) {
            window.hide();
        }
    }


    private static class NodeWrapper {

        javafx.scene.Node node;

        NodeWrapper(
                javafx.scene.Node node) {

            this.node = node;
        }
    }
    
}