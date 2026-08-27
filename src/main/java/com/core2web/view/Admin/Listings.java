package com.core2web.view.admin;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.ListingsController;
import com.core2web.model.ListingModel;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class Listings {

    private final String DARK = "#18051F";
    private final String CARD = "#0A0D18";
    private final String FIELD = "#080B14";
    private final String BORDER = "#292338";

    private final ListingsController listingsController =
            new ListingsController();

    private final TableView<ListingModel> tableView =
            new TableView<>();

    private List<ListingModel> allListings =
            new ArrayList<>();

    private TextField searchField;

    private ComboBox<String> verificationFilter;

    private ComboBox<String> categoryFilter;

    public BorderPane getlistingScene() {

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" + DARK + ";"
        );

        VBox main =
                new VBox(15);

        main.setPadding(
                new Insets(22)
        );

        main.getChildren().addAll(
                createTopBar(),
                createFilterBar()
        );

        configureTable();

        VBox tableCard =
                new VBox(tableView);

        tableCard.setPadding(
                new Insets(10)
        );

        tableCard.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;"
        );

        VBox.setVgrow(
                tableCard,
                Priority.ALWAYS
        );

        main.getChildren().add(
                tableCard
        );

        ScrollPane scroll =
                new ScrollPane(main);

        scroll.setFitToWidth(true);

        scroll.setStyle(
                "-fx-background-color:" + DARK + ";" +
                "-fx-background:" + DARK + ";" +
                "-fx-border-color:transparent;"
        );

        root.setCenter(scroll);

        loadListings();

        return root;
    }

  

    private HBox createTopBar() {

        Label title =
                new Label("Listings");

        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:22px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle =
                new Label(
                        "Review and manage dealer listings"
                );

        subtitle.setStyle(
                "-fx-text-fill:#AAA6B8;" +
                "-fx-font-size:11px;"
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
                        "#4A1825"
                );

        Button delete =
                button(
                        "Delete",
                        "#35121B"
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

        searchField.setPrefHeight(42);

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

  

    private void configureTable() {

        tableView.setPlaceholder(
                new Label(
                        "No listings found"
                )
        );

        tableView.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        TableColumn<ListingModel, String> image =
                new TableColumn<>(
                        "IMAGE"
                );

        image.setCellValueFactory(
                new PropertyValueFactory<>(
                        "imageUrls"
                )
        );

        image.setCellFactory(
                column ->
                        new TableCell<>() {

                            private final ImageView imageView =
                                    new ImageView();

                            @Override
                            protected void updateItem(
                                    String item,
                                    boolean empty) {

                                super.updateItem(
                                        item,
                                        empty
                                );

                                if (empty) {

                                    setGraphic(null);
                                    return;
                                }

                                ListingModel listing =
                                        getTableView()
                                                .getItems()
                                                .get(
                                                        getIndex()
                                                );

                                List<String> images =
                                        listing.getImageUrls();

                                if (images != null &&
                                        !images.isEmpty()) {

                                    File file =
                                            new File(
                                                    images.get(0)
                                            );

                                    if (file.exists()) {

                                        try {

                                            Image image =
                                                    new Image(
                                                            file.toURI()
                                                                    .toString(),
                                                            70,
                                                            50,
                                                            true,
                                                            true
                                                    );

                                            imageView.setImage(
                                                    image
                                            );

                                            imageView.setFitWidth(
                                                    70
                                            );

                                            imageView.setFitHeight(
                                                    50
                                            );

                                            imageView.setPreserveRatio(
                                                    true
                                            );

                                            setGraphic(
                                                    imageView
                                            );

                                            return;

                                        } catch (Exception e) {

                                            e.printStackTrace();
                                        }
                                    }
                                }

                                Label noImage =
                                        new Label(
                                                "No Image"
                                        );

                                noImage.setStyle(
                                        "-fx-text-fill:#777384;" +
                                        "-fx-font-size:10px;"
                                );

                                setGraphic(
                                        noImage
                                );
                            }
                        }
                );

        TableColumn<ListingModel, String> id =
                column(
                        "LISTING ID",
                        "listingId"
                );

        TableColumn<ListingModel, String> asset =
                column(
                        "ASSET",
                        "assetName"
                );

        TableColumn<ListingModel, String> category =
                column(
                        "CATEGORY",
                        "category"
                );

        TableColumn<ListingModel, String> dealer =
                column(
                        "DEALER ID",
                        "dealerId"
                );

        TableColumn<ListingModel, String> price =
                column(
                        "STARTING PRICE",
                        "startingPrice"
                );

        TableColumn<ListingModel, String> status =
                column(
                        "STATUS",
                        "status"
                );

        TableColumn<ListingModel, String> verification =
                column(
                        "VERIFICATION",
                        "verificationStatus"
                );

        TableColumn<ListingModel, String> city =
                column(
                        "CITY",
                        "city"
                );

        TableColumn<ListingModel, Integer> views =
                column(
                        "VIEWS",
                        "viewCount"
                );

        tableView.getColumns().addAll(
                image,
                id,
                asset,
                category,
                dealer,
                price,
                status,
                verification,
                city,
                views
        );

        tableView.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-control-inner-background:" + CARD + ";" +
                "-fx-table-cell-border-color:#211D2A;" +
                "-fx-border-color:transparent;"
        );

      
        tableView.lookupAll(
                ".column-header .label"
        ).forEach(
                node -> {

                    if (node instanceof Label label) {

                        label.setStyle(
                                "-fx-text-fill:#172033;" +
                                "-fx-font-weight:bold;" +
                                "-fx-font-size:13px;"
                        );
                    }
                }
        );
    }

    private <T> TableColumn<ListingModel, T> column(
            String title,
            String property) {

        TableColumn<ListingModel, T> column =
                new TableColumn<>(
                        title
                );

        column.setCellValueFactory(
                new PropertyValueFactory<>(
                        property
                )
        );

        return column;
    }

   

    private void loadListings() {

        List<ListingModel> result =
                listingsController
                        .getAllListings();

        allListings =
                result == null
                        ? new ArrayList<>()
                        : result;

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

        List<ListingModel> filtered =
                new ArrayList<>();

        for (ListingModel listing :
                allListings) {

            if (!matchesSearch(
                    listing,
                    search)) {

                continue;
            }

            if (!"All Verification".equals(
                    verification)) {

                if (!verification.equalsIgnoreCase(
                        safe(
                                listing
                                        .getVerificationStatus()
                        ))) {

                    continue;
                }
            }

            if (!"All Categories".equals(
                    category)) {

                if (!category.equalsIgnoreCase(
                        safe(
                                listing.getCategory()
                        ))) {

                    continue;
                }
            }

            filtered.add(
                    listing
            );
        }

        tableView.setItems(
                FXCollections.observableArrayList(
                        filtered
                )
        );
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

        ListingModel selected =
                tableView
                        .getSelectionModel()
                        .getSelectedItem();

        if (selected == null) {

            show(
                    "Select Listing",
                    "Select a listing first."
            );

            return;
        }

        if ("Approved".equalsIgnoreCase(
                safe(
                        selected
                                .getVerificationStatus()
                ))) {

            show(
                    "Already Approved",
                    "This listing is already approved."
            );

            return;
        }

        boolean success =
                listingsController
                        .updateVerificationStatus(
                                selected.getListingId(),
                                "Approved"
                        );

        if (success) {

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

        ListingModel selected =
                tableView
                        .getSelectionModel()
                        .getSelectedItem();

        if (selected == null) {

            show(
                    "Select Listing",
                    "Select a listing first."
            );

            return;
        }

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
                        selected.getAssetName()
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
                                                        selected.getListingId(),
                                                        "Rejected"
                                                );

                                if (success) {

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

        ListingModel selected =
                tableView
                        .getSelectionModel()
                        .getSelectedItem();

        if (selected == null) {

            show(
                    "Select Listing",
                    "Select a listing first."
            );

            return;
        }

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
                        selected.getAssetName()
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
                                                        selected.getListingId()
                                                );

                                if (success) {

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
                "-fx-background-color:" + FIELD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;"
        );

        return combo;
    }

    private void styleField(
            TextField field) {

        field.setStyle(
                "-fx-background-color:" + FIELD + ";" +
                "-fx-text-fill:white;" +
                "-fx-prompt-text-fill:#777384;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;"
        );
    }

    private Button button(
            String text,
            String background) {

        Button button =
                new Button(text);

        button.setPrefHeight(
                40
        );

        button.setPadding(
                new Insets(
                        0,
                        14,
                        0,
                        14
                )
        );

        button.setStyle(
                "-fx-background-color:" +
                background +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:7;" +
                "-fx-cursor:hand;"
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