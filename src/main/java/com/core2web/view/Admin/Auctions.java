package com.core2web.view.admin;

import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.model.AuctionModel;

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

public class Auctions {

    private final String DARK = "#18051F";
    private final String CARD = "#0A0D18";
    private final String FIELD = "#080B14";
    private final String BORDER = "#292338";
    private final String PURPLE = "#7020D5";
    private final String GREY = "#AAA6B8";

    private final AuctionController auctionController =
            new AuctionController();

    private final TableView<AuctionModel> tableView =
            new TableView<>();

    private List<AuctionModel> allAuctions =
            new ArrayList<>();

    private TextField searchField;

    private ComboBox<String> verificationFilter;

    private ComboBox<String> categoryFilter;

    private ComboBox<String> statusFilter;

    public BorderPane getAuctionScene() {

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

        loadAuctions();

        return root;
    }

    private HBox createTopBar() {

        Label title =
                new Label("Auctions");

        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:22px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle =
                new Label(
                        "Review and approve dealer auctions"
                );

        subtitle.setStyle(
                "-fx-text-fill:" + GREY + ";" +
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
                e -> loadAuctions()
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
                "Search auction, asset, dealer, city..."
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

        statusFilter =
                combo(
                        "All Status"
                );

        statusFilter.getItems().addAll(
                "Scheduled",
                "Live",
                "Completed",
                "Cancelled"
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

        statusFilter.valueProperty()
                .addListener(
                        (o, a, b) ->
                                applyFilters()
                );

        return new HBox(
                10,
                searchField,
                verificationFilter,
                categoryFilter,
                statusFilter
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
                170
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

    private void configureTable() {

        tableView.setPlaceholder(
                new Label(
                        "No auctions found"
                )
        );

        tableView.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        /*
         * IMPORTANT:
         *
         * imageUrls is List<String>, not String.
         *
         * Therefore this column MUST use:
         *
         * TableColumn<AuctionModel, List<String>>
         *
         * Otherwise JavaFX can throw:
         *
         * ArrayList cannot be cast to String
         */

        TableColumn<AuctionModel, List<String>> image =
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
                                    List<String> images,
                                    boolean empty) {

                                super.updateItem(
                                        images,
                                        empty
                                );

                                setGraphic(null);

                                if (empty ||
                                        images == null ||
                                        images.isEmpty()) {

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

                                    return;
                                }

                                String imageUrl =
                                        images.get(0);

                                if (imageUrl == null ||
                                        imageUrl.isBlank()) {

                                    setGraphic(
                                            new Label(
                                                    "No Image"
                                            )
                                    );

                                    return;
                                }

                                try {

                                    Image img =
                                            new Image(
                                                    imageUrl,
                                                    70,
                                                    50,
                                                    true,
                                                    true,
                                                    true
                                            );

                                    imageView.setImage(
                                            img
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

                                } catch (Exception e) {

                                    Label error =
                                            new Label(
                                                    "Image Error"
                                            );

                                    error.setStyle(
                                            "-fx-text-fill:#777384;" +
                                            "-fx-font-size:10px;"
                                    );

                                    setGraphic(
                                            error
                                    );
                                }
                            }
                        }
        );

        TableColumn<AuctionModel, String> id =
                column(
                        "AUCTION ID",
                        "auctionId"
                );

        TableColumn<AuctionModel, String> asset =
                column(
                        "ASSET",
                        "assetName"
                );

        TableColumn<AuctionModel, String> category =
                column(
                        "CATEGORY",
                        "category"
                );

        TableColumn<AuctionModel, String> dealer =
                column(
                        "DEALER ID",
                        "dealerId"
                );

        TableColumn<AuctionModel, String> price =
                column(
                        "STARTING PRICE",
                        "startingPrice"
                );

        TableColumn<AuctionModel, String> start =
                column(
                        "START TIME",
                        "startTime"
                );

        TableColumn<AuctionModel, String> end =
                column(
                        "END TIME",
                        "endTime"
                );

        TableColumn<AuctionModel, String> status =
                statusColumn();

        TableColumn<AuctionModel, String> verification =
                verificationColumn();

        tableView.getColumns().addAll(
                image,
                id,
                asset,
                category,
                dealer,
                price,
                start,
                end,
                status,
                verification
        );

        tableView.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-control-inner-background:" + CARD + ";" +
                "-fx-table-cell-border-color:#211D2A;" +
                "-fx-border-color:transparent;"
        );
    }

    private <T> TableColumn<AuctionModel, T> column(
            String title,
            String property) {

        TableColumn<AuctionModel, T> column =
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

    private TableColumn<AuctionModel, String>
            statusColumn() {

        TableColumn<AuctionModel, String> column =
                column(
                        "STATUS",
                        "status"
                );

        column.setCellFactory(
                ignored ->
                        new TableCell<>() {

                            @Override
                            protected void updateItem(
                                    String value,
                                    boolean empty) {

                                super.updateItem(
                                        value,
                                        empty
                                );

                                if (empty ||
                                        value == null) {

                                    setText(null);
                                    setStyle("");
                                    return;
                                }

                                setText(value);

                                if ("Live".equalsIgnoreCase(
                                        value)) {

                                    setStyle(
                                            "-fx-text-fill:#35D978;" +
                                            "-fx-font-weight:bold;"
                                    );

                                } else if (
                                        "Scheduled".equalsIgnoreCase(
                                                value)) {

                                    setStyle(
                                            "-fx-text-fill:#F2B51D;" +
                                            "-fx-font-weight:bold;"
                                    );

                                } else if (
                                        "Completed".equalsIgnoreCase(
                                                value)) {

                                    setStyle(
                                            "-fx-text-fill:#6CB6FF;" +
                                            "-fx-font-weight:bold;"
                                    );

                                } else {

                                    setStyle(
                                            "-fx-text-fill:#FF4B68;" +
                                            "-fx-font-weight:bold;"
                                    );
                                }
                            }
                        }
        );

        return column;
    }

    private TableColumn<AuctionModel, String>
            verificationColumn() {

        TableColumn<AuctionModel, String> column =
                column(
                        "VERIFICATION",
                        "verificationStatus"
                );

        column.setCellFactory(
                ignored ->
                        new TableCell<>() {

                            @Override
                            protected void updateItem(
                                    String value,
                                    boolean empty) {

                                super.updateItem(
                                        value,
                                        empty
                                );

                                if (empty ||
                                        value == null) {

                                    setText(null);
                                    setStyle("");
                                    return;
                                }

                                setText(value);

                                if ("Approved".equalsIgnoreCase(
                                        value)) {

                                    setStyle(
                                            "-fx-text-fill:#35D978;" +
                                            "-fx-font-weight:bold;"
                                    );

                                } else if (
                                        "Pending".equalsIgnoreCase(
                                                value)) {

                                    setStyle(
                                            "-fx-text-fill:#F2B51D;" +
                                            "-fx-font-weight:bold;"
                                    );

                                } else {

                                    setStyle(
                                            "-fx-text-fill:#FF4B68;" +
                                            "-fx-font-weight:bold;"
                                    );
                                }
                            }
                        }
        );

        return column;
    }

    private void loadAuctions() {

        List<AuctionModel> result =
                auctionController
                        .getAllAuctions();

        allAuctions =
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

        String status =
                statusFilter == null
                        ? "All Status"
                        : statusFilter.getValue();

        List<AuctionModel> filtered =
                new ArrayList<>();

        for (AuctionModel auction :
                allAuctions) {

            if (!matchesSearch(
                    auction,
                    search)) {

                continue;
            }

            if (!"All Verification".equals(
                    verification)) {

                if (!verification.equalsIgnoreCase(
                        safe(
                                auction
                                        .getVerificationStatus()
                        ))) {

                    continue;
                }
            }

            if (!"All Categories".equals(
                    category)) {

                if (!category.equalsIgnoreCase(
                        safe(
                                auction.getCategory()
                        ))) {

                    continue;
                }
            }

            if (!"All Status".equals(
                    status)) {

                if (!status.equalsIgnoreCase(
                        safe(
                                auction.getStatus()
                        ))) {

                    continue;
                }
            }

            filtered.add(
                    auction
            );
        }

        tableView.setItems(
                FXCollections.observableArrayList(
                        filtered
                )
        );
    }

    private boolean matchesSearch(
            AuctionModel auction,
            String search) {

        if (search.isBlank()) {

            return true;
        }

        return contains(
                        auction.getAuctionId(),
                        search
                )
                || contains(
                        auction.getAssetName(),
                        search
                )
                || contains(
                        auction.getCategory(),
                        search
                )
                || contains(
                        auction.getDealerId(),
                        search
                )
                || contains(
                        auction.getCity(),
                        search
                )
                || contains(
                        auction.getState(),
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

        AuctionModel selected =
                tableView
                        .getSelectionModel()
                        .getSelectedItem();

        if (selected == null) {

            show(
                    "Select Auction",
                    "Select an auction first."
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
                    "This auction is already approved."
            );

            return;
        }

        boolean success =
                auctionController
                        .updateVerificationStatus(
                                selected.getAuctionId(),
                                "Approved"
                        );

        if (success) {

            loadAuctions();

            show(
                    "Auction Approved",
                    "The auction has been approved successfully."
            );

        } else {

            show(
                    "Failed",
                    "Could not approve the auction."
            );
        }
    }

    private void rejectSelected() {

        AuctionModel selected =
                tableView
                        .getSelectionModel()
                        .getSelectedItem();

        if (selected == null) {

            show(
                    "Select Auction",
                    "Select an auction first."
            );

            return;
        }

        if ("Rejected".equalsIgnoreCase(
                safe(
                        selected
                                .getVerificationStatus()
                ))) {

            show(
                    "Already Rejected",
                    "This auction is already rejected."
            );

            return;
        }

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Reject Auction"
        );

        alert.setHeaderText(
                "Reject " +
                safe(
                        selected.getAssetName()
                ) +
                "?"
        );

        alert.setContentText(
                "The auction will be marked as rejected."
        );

        alert.showAndWait()
                .ifPresent(
                        result -> {

                            if (result ==
                                    ButtonType.OK) {

                                boolean success =
                                        auctionController
                                                .updateVerificationStatus(
                                                        selected.getAuctionId(),
                                                        "Rejected"
                                                );

                                if (success) {

                                    loadAuctions();

                                    show(
                                            "Auction Rejected",
                                            "The auction has been rejected."
                                    );

                                } else {

                                    show(
                                            "Failed",
                                            "Could not reject the auction."
                                    );
                                }
                            }
                        }
                );
    }

    private void deleteSelected() {

        AuctionModel selected =
                tableView
                        .getSelectionModel()
                        .getSelectedItem();

        if (selected == null) {

            show(
                    "Select Auction",
                    "Select an auction first."
            );

            return;
        }

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Delete Auction"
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
                                        auctionController
                                                .deleteAuction(
                                                        selected.getAuctionId()
                                                );

                                if (success) {

                                    loadAuctions();

                                    show(
                                            "Success",
                                            "Auction deleted successfully."
                                    );

                                } else {

                                    show(
                                            "Failed",
                                            "Could not delete auction."
                                    );
                                }
                            }
                        }
                );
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