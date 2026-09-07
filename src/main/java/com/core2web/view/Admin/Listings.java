package com.core2web.view.admin;

import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.ListingsController;
import com.core2web.model.ListingModel;

import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class Listings {

    private final String DARK = "#18051F";
    private final String CARD_BG = "#21102C";
    private final String FIELD = "#0D101C";
    private final String CARD_BORDER = "#4A2B58";

    private final String TEXT_PRIMARY = "#FFFFFF";
    private final String TEXT_MUTED = "#AFA5B9";
    private final String TEXT_DIM = "#64748B";

    private final ListingsController listingsController =
            new ListingsController();

    private List<ListingModel> allListings =
            new ArrayList<>();

    private List<ListingModel> filteredListings =
            new ArrayList<>();

    private TextField searchField;

    private ComboBox<String> verificationFilter;

    private ComboBox<String> categoryFilter;

    private GridPane cardsGrid;

    private ListingModel selectedListing;


    public BorderPane getlistingScene() {

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" +
                DARK +
                ";"
        );

        VBox main =
                new VBox(
                        22
                );

        main.setPadding(
                new Insets(
                        26,
                        30,
                        30,
                        30
                )
        );

        main.getChildren().addAll(
                createTopBar(),
                createFilterBar()
        );

        cardsGrid =
                new GridPane();

        cardsGrid.setAlignment(
                Pos.CENTER
        );

        cardsGrid.setHgap(
                16
        );

        cardsGrid.setVgap(
                16
        );

        cardsGrid.setPadding(
                new Insets(
                        10,
                        0,
                        20,
                        0
                )
        );

        ColumnConstraints c1 =
                new ColumnConstraints();

        c1.setPercentWidth(
                25
        );

        ColumnConstraints c2 =
                new ColumnConstraints();

        c2.setPercentWidth(
                25
        );

        ColumnConstraints c3 =
                new ColumnConstraints();

        c3.setPercentWidth(
                25
        );

        ColumnConstraints c4 =
                new ColumnConstraints();

        c4.setPercentWidth(
                25
        );

        cardsGrid.getColumnConstraints()
                .addAll(
                        c1,
                        c2,
                        c3,
                        c4
                );

        VBox cardContainer =
                new VBox(
                        cardsGrid
                );

        cardContainer.setPadding(
                new Insets(
                        10,
                        0,
                        20,
                        0
                )
        );

        cardContainer.setStyle(
                "-fx-background-color:" +
                CARD_BG +
                ";" +
                "-fx-border-color:" +
                CARD_BORDER +
                ";" +
                "-fx-border-radius:15;" +
                "-fx-background-radius:15;"
        );

        main.getChildren().add(
                cardContainer
        );

        ScrollPane scroll =
                new ScrollPane(
                        main
                );

        scroll.setFitToWidth(
                true
        );

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setStyle(
                "-fx-background-color:" +
                DARK +
                ";" +
                "-fx-background:" +
                DARK +
                ";" +
                "-fx-border-color:transparent;"
        );

        root.setCenter(
                scroll
        );

        loadListings();

        return root;
    }


    private HBox createTopBar() {

        Label title =
                new Label(
                        "Listings"
                );

        title.setStyle(
                "-fx-text-fill:" +
                TEXT_PRIMARY +
                ";" +
                "-fx-font-size:27px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle =
                new Label(
                        "Review and manage dealer listings"
                );

        subtitle.setStyle(
                "-fx-text-fill:" +
                TEXT_MUTED +
                ";" +
                "-fx-font-size:13px;"
        );

        VBox heading =
                new VBox(
                        3,
                        title,
                        subtitle
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button accept =
                button(
                        "✓ Accept",
                        "#205C3B"
                );

        Button reject =
                button(
                        "✕ Reject",
                        "#bd1b1b"
                );

        Button delete =
                button(
                        "Delete",
                        "#bd1b1b"
                );

        Button refresh =
                button(
                        "↻ Refresh",
                        "#242033"
                );

        accept.setOnAction(
                e -> acceptSelected()
        );

        reject.setOnAction(
                e -> rejectSelected()
        );

        delete.setOnAction(
                e -> deleteSelected()
        );

        refresh.setOnAction(
                e -> loadListings()
        );

        HBox bar =
                new HBox(
                        10,
                        heading,
                        spacer,
                        accept,
                        reject,
                        delete,
                        refresh
                );

        bar.setAlignment(
                Pos.CENTER_LEFT
        );

        return bar;
    }


    private HBox createFilterBar() {

        searchField =
                new TextField();

        searchField.setPromptText(
                "Search asset, dealer, ID, city..."
        );

        styleField(
                searchField
        );

        searchField.setPrefHeight(
                42
        );

        HBox.setHgrow(
                searchField,
                Priority.ALWAYS
        );

        verificationFilter =
                combo(
                        "All Verification"
                );

        verificationFilter.getItems().addAll(
                "Pending",
                "Approved",
                "Rejected"
        );

        categoryFilter =
                combo(
                        "All Categories"
                );

        categoryFilter.getItems().addAll(
                "Housing",
                "Electronics",
                "Vehicle",
                "Land"
        );

        searchField.textProperty()
                .addListener(
                        (o, a, b) ->
                                applyFilters()
                );

        verificationFilter.valueProperty()
                .addListener(
                        (o, a, b) ->
                                applyFilters()
                );

        categoryFilter.valueProperty()
                .addListener(
                        (o, a, b) ->
                                applyFilters()
                );

        return new HBox(
                10,
                searchField,
                verificationFilter,
                categoryFilter
        );
    }


    private ComboBox<String> combo(
            String first) {

        ComboBox<String> combo =
                new ComboBox<>();

        combo.getItems().add(
                first
        );

        combo.setValue(
                first
        );

        combo.setPrefWidth(
                180
        );

        combo.setPrefHeight(
                42
        );

        combo.setStyle(
               "-fx-background-color: #2B0E38;" +
                "-fx-border-color: #4C1D6B;" +
                "-fx-border-radius: 10;" +
                "-fx-background-radius: 10;" +
                "-fx-mark-color: #FFFFFF;"
        );
        combo.setButtonCell(
                new ListCell<String>() {

                    @Override
                    protected void updateItem(
                            String item,
                            boolean empty) {

                        super.updateItem(
                                item,
                                empty
                        );

                        if (empty ||
                                item == null) {

                            setText(null);

                        } else {

                            setText(item);

                            setStyle(
                                    "-fx-text-fill: #FFFFFF;" +
                                    "-fx-font-size: 13px;" +
                                    "-fx-font-weight: bold;"
                            );
                        }
                    }
                }
        );


        combo.setCellFactory(
                lv ->
                        new ListCell<String>() {

                            @Override
                            protected void updateItem(
                                    String item,
                                    boolean empty) {

                                super.updateItem(
                                        item,
                                        empty
                                );

                                if (empty ||
                                        item == null) {

                                    setText(null);

                                    setStyle(
                                            "-fx-background-color: #21092B;"
                                    );

                                } else {

                                    setText(item);

                                    setStyle(
                                            "-fx-background-color: #21092B;" +
                                            "-fx-text-fill: #FFFFFF;" +
                                            "-fx-font-size: 13px;" +
                                            "-fx-padding: 8 12;"
                                    );
                                }
                            }
                        }
        );


        return combo;
    }


    private void loadListings() {

        List<ListingModel> result =
                listingsController
                        .getAllListings();

        allListings =
                result == null
                        ? new ArrayList<>()
                        : result;

        selectedListing =
                null;

        applyFilters();
    }


    private void applyFilters() {

        String search =
                safe(
                        searchField == null
                                ? ""
                                : searchField.getText()
                ).toLowerCase();

        String verification =
                verificationFilter == null
                        ? "All Verification"
                        : verificationFilter.getValue();

        String category =
                categoryFilter == null
                        ? "All Categories"
                        : categoryFilter.getValue();

        filteredListings =
                new ArrayList<>();

        for (
                ListingModel listing :
                allListings
        ) {

            if (!matchesSearch(
                    listing,
                    search
            )) {

                continue;
            }

            if (!"All Verification".equals(
                    verification
            )) {

                if (!verification.equalsIgnoreCase(
                        safe(
                                listing.getVerificationStatus()
                        )
                )) {

                    continue;
                }
            }

            if (!"All Categories".equals(
                    category
            )) {

                if (!category.equalsIgnoreCase(
                        safe(
                                listing.getCategory()
                        )
                )) {

                    continue;
                }
            }

            filteredListings.add(
                    listing
            );
        }

        refreshCards();
    }


    private void refreshCards() {

        if (cardsGrid == null) {
            return;
        }

        cardsGrid.getChildren().clear();

        if (filteredListings.isEmpty()) {

            VBox empty =
                    new VBox(
                            12
                    );

            empty.setAlignment(
                    Pos.CENTER
            );

            empty.setPadding(
                    new Insets(
                            80
                    )
            );

            Label icon =
                    new Label(
                            "⌂"
                    );

            icon.setStyle(
                    "-fx-text-fill:#8B5CF6;" +
                    "-fx-font-size:48px;"
            );

            Label title =
                    new Label(
                            "No listings found"
                    );

            title.setStyle(
                    "-fx-text-fill:" +
                    TEXT_PRIMARY +
                    ";" +
                    "-fx-font-size:20px;" +
                    "-fx-font-weight:bold;"
            );

            empty.getChildren().addAll(
                    icon,
                    title
            );

            cardsGrid.add(
                    empty,
                    0,
                    0,
                    4,
                    1
            );

            return;
        }

        for (
                int i = 0;
                i < filteredListings.size();
                i++
        ) {

            ListingModel listing =
                    filteredListings.get(i);

            int column =
                    i % 4;

            int row =
                    i / 4;

            VBox card =
                    createListingCard(
                            listing
                    );

            GridPane.setHalignment(
                    card,
                    javafx.geometry.HPos.CENTER
            );

            cardsGrid.add(
                    card,
                    column,
                    row
            );
        }
    }


    private VBox createListingCard(
            ListingModel listing) {

        VBox card =
                new VBox(
                        14
                );

        card.setPrefWidth(
                300
        );

        card.setMaxWidth(
                300
        );


        String normal =
                "-fx-background-color:" +
                CARD_BG +
                ";" +
                "-fx-background-radius:15;" +
                "-fx-border-color:" +
                CARD_BORDER +
                ";" +
                "-fx-border-radius:15;" +
                "-fx-border-width:1px;";


      
        String glowColor =
                getListingGlowColor(
                        listing.getCategory()
                );


        String hover =
                "-fx-background-color:#2B1635;" +
                "-fx-background-radius:15;" +
                "-fx-border-color:#63367A;" +
                "-fx-border-radius:15;" +
                "-fx-border-width:1px;";


        card.setStyle(
                normal
        );


        DropShadow normalShadow =
                new DropShadow(
                        18,
                        Color.web(
                                "#000000",
                                0.40
                        )
                );

        normalShadow.setOffsetY(
                4
        );


        DropShadow hoverShadow =
                new DropShadow(
                        22,
                        Color.web(
                                "#A855F7",
                                0.30
                        )
                );

        hoverShadow.setOffsetY(
                4
        );


        card.setEffect(
                normalShadow
        );


        ScaleTransition transition =
                new ScaleTransition(
                        Duration.millis(
                                140
                        ),
                        card
                );


        card.setOnMouseEntered(
                e -> {

                    if (isSelected(
                            listing
                    )) {

                        return;
                    }

                    transition.stop();

                    transition.setToX(
                            1.018
                    );

                    transition.setToY(
                            1.018
                    );

                    transition.play();

                    card.setStyle(
                            hover
                    );

                    card.setEffect(
                            hoverShadow
                    );
                }
        );


        card.setOnMouseExited(
                e -> {

                    if (isSelected(
                            listing
                    )) {

                        return;
                    }

                    transition.stop();

                    transition.setToX(
                            1
                    );

                    transition.setToY(
                            1
                    );

                    transition.play();

                    card.setStyle(
                            normal
                    );

                    card.setEffect(
                            normalShadow
                    );
                }
        );


        StackPane image =
                createImagePreview(
                        listing
                );


        HBox badge =
                new HBox(
                        createStatusBadge(
                                listing.getStatus()
                        )
                );

        badge.setAlignment(
                Pos.TOP_RIGHT
        );

        badge.setPadding(
                new Insets(
                        8
                )
        );

        image.getChildren()
                .add(
                        badge
                );


        Label asset =
                new Label(
                        safe(
                                listing.getAssetName()
                        )
                );

        asset.setWrapText(
                true
        );

        asset.setStyle(
                "-fx-text-fill:" +
                TEXT_PRIMARY +
                ";" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:700;"
        );


        Label category =
                createCategoryBadge(
                        safe(
                                listing.getCategory()
                        )
                );


        HBox titleRow =
                new HBox(
                        8,
                        asset,
                        category
                );

        titleRow.setAlignment(
                Pos.CENTER_LEFT
        );

        titleRow.setMaxWidth(
                Double.MAX_VALUE
        );

        HBox.setHgrow(
                asset,
                Priority.ALWAYS
        );


        Label id =
                new Label(
                        "ID: #" +
                        safe(
                                listing.getListingId()
                        )
                );

        id.setStyle(
                "-fx-text-fill:" +
                TEXT_DIM +
                ";" +
                "-fx-font-size:13px;"
        );


        VBox priceBox =
                new VBox(
                        4
                );

        priceBox.setMaxWidth(
                Double.MAX_VALUE
        );

        priceBox.setPadding(
                new Insets(
                        10,
                        12,
                        10,
                        12
                )
        );

        priceBox.setStyle(
                "-fx-background-color:#261A2C;" +
                "-fx-background-radius:10;" +
                "-fx-border-color:#39263F;" +
                "-fx-border-radius:10;"
        );


        Label priceTitle =
                new Label(
                        "LISTING PRICE"
                );

        priceTitle.setStyle(
                "-fx-text-fill:" +
                TEXT_MUTED +
                ";" +
                "-fx-font-size:13px;"
        );


        Label price =
                new Label(
                        "₹" +
                        safe(
                                listing.getStartingPrice()
                        )
                );

        price.setStyle(
                "-fx-text-fill:#B77BFF;" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:800;"
        );


        priceBox.getChildren().addAll(
                priceTitle,
                price
        );


        Label dealer =
                new Label(
                        "Dealer: " +
                        safe(
                                listing.getDealerId()
                        )
                );

        dealer.setStyle(
                "-fx-text-fill:" +
                TEXT_MUTED +
                ";" +
                "-fx-font-size:10.5px;"
        );


        Label location =
                new Label(
                        "📍  " +
                        getLocation(
                                listing
                        )
                );

        location.setStyle(
                "-fx-text-fill:" +
                TEXT_MUTED +
                ";" +
                "-fx-font-size:10.5px;"
        );


        Label verification =
                new Label(
                        "Verification: " +
                        safe(
                                listing.getVerificationStatus()
                        )
                );

        verification.setStyle(
                "-fx-text-fill:" +
                getVerificationColor(
                        listing.getVerificationStatus()
                ) +
                ";" +
                "-fx-font-size:10.5px;" +
                "-fx-font-weight:bold;"
        );


        Label views =
                new Label(
                        "Views: " +
                        listing.getViewCount()
                );

        views.setStyle(
                "-fx-text-fill:" +
                TEXT_DIM +
                ";" +
                "-fx-font-size:10px;"
        );


        VBox content =
                new VBox(
                        12
                );

        content.setPadding(
                new Insets(
                        0,
                        14,
                        10,
                        14
                )
        );

        content.setMaxWidth(
                Double.MAX_VALUE
        );

        content.getChildren().addAll(
                titleRow,
                id,
                priceBox,
                dealer,
                location,
                verification,
                views
        );


        card.getChildren().addAll(
                image,
                content
        );


        /*
         * EXISTING CARD SELECTION
         */
        card.setOnMouseClicked(
                e -> {

                    if (selectedListing != null &&
                            selectedListing
                                    .getListingId()
                                    .equals(
                                            listing.getListingId()
                                    )) {

                        selectedListing =
                                null;

                        card.setStyle(
                                normal
                        );

                        card.setEffect(
                                normalShadow
                        );

                    } else {

                        selectedListing =
                                listing;

                        selectCard(
                                card
                        );
                    }
                }
        );


        if (isSelected(
                listing
        )) {

            selectCard(
                    card
            );
        }


        return card;
    }


    /*
     * DIFFERENT GLOW COLORS
     */
    private String getListingGlowColor(
            String category) {

        if (category == null) {

            return "#38BDF8";
        }


        if ("Housing".equalsIgnoreCase(
                category
        )) {

            return "#38BDF8";
        }


        if ("Electronics".equalsIgnoreCase(
                category
        )) {

            return "#A855F7";
        }


        if ("Vehicle".equalsIgnoreCase(
                category
        )) {

            return "#F59E0B";
        }


        if ("Land".equalsIgnoreCase(
                category
        )) {

            return "#22C55E";
        }


        return "#38BDF8";
    }


    private void selectCard(
            VBox card) {

        card.setStyle(
                "-fx-background-color:#2B1635;" +
                "-fx-background-radius:15;" +
                "-fx-border-color:#B77BFF;" +
                "-fx-border-radius:15;" +
                "-fx-border-width:2px;"
        );


        DropShadow selectedShadow =
                new DropShadow(
                        24,
                        Color.web(
                                "#A855F7",
                                0.30
                        )
                );

        selectedShadow.setOffsetY(
                5
        );

        card.setEffect(
                selectedShadow
        );
    }


    private boolean isSelected(
            ListingModel listing) {

        return selectedListing != null &&
                listing != null &&
                selectedListing
                        .getListingId()
                        .equals(
                                listing.getListingId()
                        );
    }


    private StackPane createImagePreview(
            ListingModel listing) {

        StackPane container =
                new StackPane();

        container.setPrefHeight(
                170
        );

        container.setMinHeight(
                170
        );

        container.setMaxHeight(
                170
        );

        container.setStyle(
                "-fx-background-color:#111524;" +
                "-fx-background-radius:12;"
        );


        List<String> images =
                listing.getImageUrls();


        if (images != null &&
                !images.isEmpty() &&
                images.get(0) != null &&
                !images.get(0).isBlank()) {

            try {

                Image img =
                        new Image(
                                images.get(0),
                                270,
                                155,
                                true,
                                true,
                                true
                        );

                if (!img.isError()) {

                    ImageView imageView =
                            new ImageView(
                                    img
                            );

                    imageView.setFitWidth(
                            270
                    );

                    imageView.setFitHeight(
                            155
                    );

                    imageView.setPreserveRatio(
                            true
                    );

                    imageView.setSmooth(
                            true
                    );

                    container.getChildren()
                            .add(
                                    imageView
                            );

                    return container;
                }

            } catch (Exception ignored) {
            }
        }


        Label fallback =
                new Label(
                        safe(
                                listing.getAssetName()
                        )
                );

        fallback.setWrapText(
                true
        );

        fallback.setMaxWidth(
                240
        );

        fallback.setAlignment(
                Pos.CENTER
        );

        fallback.setStyle(
                "-fx-text-fill:#A56BFF;" +
                "-fx-font-size:17px;" +
                "-fx-font-weight:bold;"
        );

        container.getChildren()
                .add(
                        fallback
                );

        return container;
    }


    private Label createStatusBadge(
            String status) {

        Label label =
                new Label(
                        safe(
                                status
                        )
                );

        label.setPadding(
                new Insets(
                        7,
                        11,
                        7,
                        11
                )
        );

        label.setStyle(
                "-fx-background-color:" +
                getStatusColor(
                        status
                ) +
                ";" +
                "-fx-background-radius:9;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
        );

        return label;
    }


    private Label createCategoryBadge(
            String category) {

        Label label =
                new Label(
                        category
                );

        label.setPadding(
                new Insets(
                        5,
                        8,
                        5,
                        8
                )
        );

        label.setStyle(
                "-fx-background-color:#26162F;" +
                "-fx-border-color:#4C2A5C;" +
                "-fx-border-radius:7;" +
                "-fx-background-radius:7;" +
                "-fx-text-fill:#B77BFF;" +
                "-fx-font-size:9px;" +
                "-fx-font-weight:bold;"
        );

        return label;
    }


    private String getStatusColor(
            String status) {

        if ("Active".equalsIgnoreCase(
                status
        )) {

            return "#2A5B42";
        }

        if ("Inactive".equalsIgnoreCase(
                status
        )) {

            return "#63313D";
        }

        return "#5A3975";
    }


    private String getVerificationColor(
            String verification) {

        if ("Approved".equalsIgnoreCase(
                verification
        )) {

            return "#64D69A";
        }

        if ("Pending".equalsIgnoreCase(
                verification
        )) {

            return "#F5BE55";
        }

        if ("Rejected".equalsIgnoreCase(
                verification
        )) {

            return "#EF6CA7";
        }

        return TEXT_MUTED;
    }


    private String getLocation(
            ListingModel listing) {

        String city =
                safe(
                        listing.getCity()
                );

        String state =
                safe(
                        listing.getState()
                );


        if (!city.isBlank() &&
                !state.isBlank()) {

            return city +
                    ", " +
                    state;
        }


        if (!city.isBlank()) {

            return city;
        }


        return state;
    }


    private boolean matchesSearch(
            ListingModel listing,
            String search) {

        if (search.isBlank()) {

            return true;
        }


        return contains(
                        listing.getListingId(),
                        search
                )
                || contains(
                        listing.getAssetName(),
                        search
                )
                || contains(
                        listing.getCategory(),
                        search
                )
                || contains(
                        listing.getDealerId(),
                        search
                )
                || contains(
                        listing.getCity(),
                        search
                )
                || contains(
                        listing.getState(),
                        search
                );
    }


    private boolean contains(
            String value,
            String search) {

        return value != null &&
                value.toLowerCase()
                        .contains(search);
    }


    private void acceptSelected() {

        if (selectedListing == null) {

            show(
                    "Select Listing",
                    "Select a listing first."
            );

            return;
        }


        if ("Approved".equalsIgnoreCase(
                safe(
                        selectedListing
                                .getVerificationStatus()
                )
        )) {

            show(
                    "Already Approved",
                    "This listing is already approved."
            );

            return;
        }


        boolean success =
                listingsController
                        .updateVerificationStatus(
                                selectedListing
                                        .getListingId(),
                                "Approved"
                        );


        if (success) {

            selectedListing =
                    null;

            loadListings();

            show(
                    "Listing Approved",
                    "The listing has been approved successfully."
            );

        } else {

            show(
                    "Failed",
                    "Could not approve the listing."
            );
        }
    }


    private void rejectSelected() {

        if (selectedListing == null) {

            show(
                    "Select Listing",
                    "Select a listing first."
            );

            return;
        }


        if ("Rejected".equalsIgnoreCase(
                safe(
                        selectedListing
                                .getVerificationStatus()
                )
        )) {

            show(
                    "Already Rejected",
                    "This listing is already rejected."
            );

            return;
        }


        ListingModel listing =
                selectedListing;


        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Reject Listing"
        );

        alert.setHeaderText(
                "Reject " +
                safe(
                        listing.getAssetName()
                ) +
                "?"
        );

        alert.setContentText(
                "The listing will be marked as rejected."
        );


        alert.showAndWait()
                .ifPresent(
                        result -> {

                            if (result ==
                                    ButtonType.OK) {

                                boolean success =
                                        listingsController
                                                .updateVerificationStatus(
                                                        listing.getListingId(),
                                                        "Rejected"
                                                );


                                if (success) {

                                    selectedListing =
                                            null;

                                    loadListings();

                                    show(
                                            "Listing Rejected",
                                            "The listing has been rejected."
                                    );

                                } else {

                                    show(
                                            "Failed",
                                            "Could not reject the listing."
                                    );
                                }
                            }
                        }
                );
    }


    private void deleteSelected() {

        if (selectedListing == null) {

            show(
                    "Select Listing",
                    "Select a listing first."
            );

            return;
        }


        ListingModel listing =
                selectedListing;


        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Delete Listing"
        );

        alert.setHeaderText(
                "Delete " +
                safe(
                        listing.getAssetName()
                ) +
                "?"
        );

        alert.setContentText(
                "This action cannot be undone."
        );


        alert.showAndWait()
                .ifPresent(
                        result -> {

                            if (result ==
                                    ButtonType.OK) {

                                boolean success =
                                        listingsController
                                                .deleteListing(
                                                        listing.getDealerId(),
                                                        listing.getListingId()
                                                );


                                if (success) {

                                    selectedListing =
                                            null;

                                    loadListings();

                                    show(
                                            "Success",
                                            "Listing deleted successfully."
                                    );

                                } else {

                                    show(
                                            "Failed",
                                            "Could not delete listing."
                                    );
                                }
                            }
                        }
                );
    }


    private void styleField(
            TextField field) {

        field.setStyle(
                "-fx-background-color:" +
                FIELD +
                ";" +
                "-fx-text-fill:#FFFFFF;" +
                "-fx-prompt-text-fill:#FFFFFF;" +
                "-fx-border-color:" +
                CARD_BORDER +
                ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:13px;"
        );
    }


    private Button button(
            String text,
            String background) {

        Button button =
                new Button(
                        text
                );

        button.setPrefHeight(
                38
        );

        button.setPadding(
                new Insets(
                        0,
                        16,
                        0,
                        16
                )
        );

        String normal =
                "-fx-background-color: " +
                background +
                ";" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 10;" +
                "-fx-border-radius: 10;" +
                "-fx-font-size: 12.5px;" +
                "-fx-font-weight: 600;" +
                "-fx-cursor: hand;";

        String hover="-fx-background-color:derive(" +
                background +
                ",25%);" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:10;" +
                "-fx-font-size:12.5px;" +
                "-fx-font-weight:700;" +
                "-fx-cursor:hand;";

        button.setStyle(
                normal
        );

        button.setOnMouseEntered(
                e -> button.setStyle(
                        hover
                )
        );

        button.setOnMouseExited(
                e -> button.setStyle(
                        normal
                )
        );

        return button;
    }


    private String safe(
            String value) {

        return value == null
                ? ""
                : value;
    }


    private void show(
            String title,
            String message) {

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

        alert.showAndWait();
    }
}