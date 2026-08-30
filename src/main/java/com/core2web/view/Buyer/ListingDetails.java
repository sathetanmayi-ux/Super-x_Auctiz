package com.core2web.view.Buyer;

import java.util.Map;

import com.core2web.controller.ListingsController;
import com.core2web.model.ListingModel;
import com.core2web.model.UserModel;
import com.core2web.view.SplashScreen;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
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

public class ListingDetails {

    private static final String BG = "#18051F";
    private static final String DARK = "#0A0D18";
    private static final String CARD = "#111524";
    private static final String BORDER = "#292338";

    private static final String PURPLE = "#7020D5";
    private static final String PURPLE_LIGHT = "#C084FC";

    private static final String WHITE = "#FFFFFF";
    private static final String MUTED = "#AAA6B8";
    private static final String GREEN = "#5EE08C";

    private final String listingId;
    private final String buyerId;
    private final UserModel user;

    private final ListingsController listingsController =
            new ListingsController();

    private ListingModel listing;

    public ListingDetails(
            String listingId,
            String buyerId,
            UserModel user) {

        this.listingId = listingId;
        this.buyerId = buyerId;
        this.user = user;
    }

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getScene() {

        /*
         * Always fetch the latest listing from Firestore.
         */
        listing =
                listingsController.getByListingId(
                        listingId
                );

        if (listing == null) {

            showError(
                    "Listing not found."
            );

            return null;
        }

        /*
         * Only approved listings should be visible
         * to buyers.
         */
        if (!"Approved".equalsIgnoreCase(
                listing.getVerificationStatus())) {

            showError(
                    "This listing is not available for buyers."
            );

            return null;
        }

        /*
         * Only active listings should be displayed.
         */
        if (!"Active".equalsIgnoreCase(
                listing.getStatus())) {

            showError(
                    "This listing is no longer active."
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

        scroll.setFitToWidth(
                true
        );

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

        root.setCenter(
                scroll
        );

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

        top.setPrefHeight(
                70
        );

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
                new VBox(
                        20
                );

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
                                listing.getAssetName(),
                                "Listing"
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
                        "Listing ID: " +
                        safe(
                                listing.getListingId(),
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
                new HBox(
                        25
                );

        VBox left =
                createImageSection();

        VBox right =
                createInformationSection();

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

        VBox specifications =
                createSpecificationsSection();

        content.getChildren().addAll(
                title,
                id,
                main,
                description,
                specifications
        );

        return content;
    }

    // =========================================================
    // IMAGE
    // =========================================================

    private VBox createImageSection() {

        VBox box =
                new VBox(
                        10
                );

        box.setPrefWidth(
                650
        );

        StackPane image =
                createMainImage();

        Label count =
                new Label(
                        getImageCountText()
                );

        count.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:11px;"
        );

        box.getChildren().addAll(
                image,
                count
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

        if (listing.getImageUrls() != null &&
                !listing.getImageUrls().isEmpty()) {

            String imageUrl =
                    listing.getImageUrls()
                            .get(0);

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
                listing.getImageUrls() == null
                        ? 0
                        : listing.getImageUrls().size();

        return count +
                " image(s)";
    }

    // =========================================================
    // INFORMATION
    // =========================================================

    private VBox createInformationSection() {

        VBox box =
                new VBox(
                        15
                );

        box.setPrefWidth(
                500
        );

        box.setPadding(
                new Insets(
                        20
                )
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

        Label status =
                new Label(
                        "● ACTIVE"
                );

        status.setStyle(
                "-fx-background-color:#123629;" +
                "-fx-text-fill:" +
                GREEN +
                ";" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:7;" +
                "-fx-padding:7 12 7 12;"
        );

        Label category =
                detailLabel(
                        "Category",
                        listing.getCategory()
                );

        Label dealer =
                detailLabel(
                        "Posted By Dealer",
                        listing.getDealerId()
                );

        Label location =
                detailLabel(
                        "Location",
                        location(
                                listing.getCity(),
                                listing.getState()
                        )
                );

        Label type =
                detailLabel(
                        "Listing Type",
                        listing.getListingType()
                );

        Label priceTitle =
                new Label(
                        "Price"
                );

        priceTitle.setStyle(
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
                "-fx-font-size:29px;" +
                "-fx-font-weight:bold;"
        );

        Button buy =
                new Button(
                        "Buy Now"
                );

        buy.setMaxWidth(
                Double.MAX_VALUE
        );

        buy.setPrefHeight(
                46
        );

        buy.setStyle(
                "-fx-background-color:" +
                PURPLE +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;" +
                "-fx-cursor:hand;"
        );

        buy.setOnAction(
                e -> handleBuy()
        );

        box.getChildren().addAll(
                status,
                category,
                dealer,
                location,
                type,
                priceTitle,
                price,
                buy
        );

        return box;
    }

    // =========================================================
    // DESCRIPTION
    // =========================================================

    private VBox createDescriptionSection() {

        VBox box =
                new VBox(
                        8
                );

        box.setPadding(
                new Insets(
                        20
                )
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
                                listing.getDescription(),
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
    // SPECIFICATIONS
    // =========================================================

    private VBox createSpecificationsSection() {

        VBox box =
                new VBox(
                        12
                );

        box.setPadding(
                new Insets(
                        20
                )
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
                        "Specifications"
                );

        title.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        box.getChildren().add(
                title
        );

        Map<String, String> specifications =
                listing.getSpecifications();

        if (specifications == null ||
                specifications.isEmpty()) {

            Label empty =
                    new Label(
                            "No specifications available."
                    );

            empty.setStyle(
                    "-fx-text-fill:" +
                    MUTED +
                    ";" +
                    "-fx-font-size:12px;"
            );

            box.getChildren().add(
                    empty
            );

            return box;
        }

        GridPane grid =
                new GridPane();

        grid.setHgap(
                30
        );

        grid.setVgap(
                10
        );

        int row = 0;

        for (Map.Entry<String, String> entry :
                specifications.entrySet()) {

            Label key =
                    new Label(
                            safe(
                                    entry.getKey(),
                                    "-"
                            )
                    );

            key.setStyle(
                    "-fx-text-fill:" +
                    MUTED +
                    ";" +
                    "-fx-font-size:11px;"
            );

            Label value =
                    new Label(
                            safe(
                                    entry.getValue(),
                                    "-"
                            )
                    );

            value.setStyle(
                    "-fx-text-fill:" +
                    WHITE +
                    ";" +
                    "-fx-font-size:12px;"
            );

            grid.add(
                    key,
                    0,
                    row
            );

            grid.add(
                    value,
                    1,
                    row
            );

            row++;
        }

        box.getChildren().add(
                grid
        );

        return box;
    }

    // =========================================================
    // BUY
    // =========================================================

    private void handleBuy() {

        /*
         * Re-fetch before starting the purchase process.
         */
        ListingModel latest =
                listingsController.getByListingId(
                        listingId
                );

        if (latest == null) {

            showError(
                    "Listing is no longer available."
            );

            return;
        }

        listing = latest;

        if (!"Approved".equalsIgnoreCase(
                listing.getVerificationStatus())) {

            showError(
                    "This listing is no longer approved."
            );

            return;
        }

        if (!"Active".equalsIgnoreCase(
                listing.getStatus())) {

            showError(
                    "This listing is no longer active."
            );

            return;
        }

        /*
         * Payment integration will be connected here.
         *
         * For now we only confirm that the listing
         * is available for purchase.
         */
        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Buy Listing"
        );

        alert.setHeaderText(
                safe(
                        listing.getAssetName(),
                        "Listing"
                )
        );

        alert.setContentText(
                "Purchase process will be connected here."
        );

        alert.showAndWait();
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

    private void showError(
            String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alert.setTitle(
                "Listing"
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