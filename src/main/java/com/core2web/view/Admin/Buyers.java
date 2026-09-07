package com.core2web.view.admin;

import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;

import com.core2web.controller.AuctionController;
import com.core2web.controller.BidController;
import com.core2web.controller.BuyerController;
import com.core2web.model.AuctionModel;
import com.core2web.model.BidModel;
import com.core2web.model.BuyerModel;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class Buyers {

    private final String DARK = "#18051F";
    private final String CARD = "#21102C";
    private final String FIELD = "#0D101C";
    private final String BORDER = "#4A2B58";

    private final BuyerController buyerController =
            new BuyerController();

    private final AuctionController auctionController =
            new AuctionController();

    private final BidController bidController =
            new BidController();

    private TableView<BuyerModel> tableView;

    private ObservableList<BuyerModel> buyers =
            FXCollections.observableArrayList();

    private TextField searchField;

    private ComboBox<String> viewFilter;

    private ComboBox<AuctionItem> auctionFilter;

    private List<BuyerModel> allBuyers =
            new ArrayList<>();

    private List<AuctionModel> allAuctions =
            new ArrayList<>();


    public BorderPane getBuyerScene() {

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" +
                        DARK + ";"
        );


        VBox main =
                new VBox(16);

        main.setPadding(
                new Insets(24)
        );


        Label title =
                new Label("Buyers");

        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:27px;" +
                "-fx-font-weight:bold;"
        );


        Label subtitle =
                new Label(
                        "Manage registered buyers and auction participants"
                );

        subtitle.setStyle(
                "-fx-text-fill:#AAA6B8;" +
                "-fx-font-size:13px;"
        );


        main.getChildren().add(
                new VBox(
                        4,
                        title,
                        subtitle
                )
        );


        // =====================================================
        // SEARCH
        // =====================================================

        searchField =
                new TextField();

        searchField.setPromptText(
                "Search buyer, name, email or phone..."
        );

        searchField.setPrefHeight(42);

        searchField.setStyle(
                "-fx-background-color:" +
                        FIELD + ";" +
                "-fx-text-fill:white;" +
                "-fx-prompt-text-fill:#AAA6B8;" +
                "-fx-border-color:" +
                        BORDER + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:13px;"
        );

        HBox.setHgrow(
                searchField,
                Priority.ALWAYS
        );


        // =====================================================
        // BUYER VIEW FILTER
        // =====================================================

        viewFilter =
                new ComboBox<>();

        viewFilter.getItems().addAll(
                "All Buyers",
                "Auction Participants"
        );

        viewFilter.setValue(
                "All Buyers"
        );

        viewFilter.setPrefWidth(180);
        viewFilter.setPrefHeight(42);

        styleCombo(
                viewFilter
        );


        // =====================================================
        // AUCTION FILTER
        // =====================================================

        auctionFilter =
                new ComboBox<>();

        auctionFilter.setPromptText(
                "Select Auction"
        );

        auctionFilter.setPrefWidth(220);
        auctionFilter.setPrefHeight(42);

        styleCombo(
                auctionFilter
        );

        /*
         * IMPORTANT:
         * Do NOT disable this ComboBox.
         *
         * The previous code had:
         *
         * auctionFilter.setDisable(true);
         *
         * which made the Select Auction field impossible
         * to click.
         *
         * It is intentionally removed.
         */


        // =====================================================
        // DELETE BUTTON
        // =====================================================

        Button delete =
                button(
                        "Delete",
                        "#b90e0e"
                );


        // =====================================================
        // REFRESH BUTTON
        // =====================================================

        Button refresh =
                button(
                        "↻",
                        FIELD
                );

        refresh.setPrefWidth(
                42
        );


        // =====================================================
        // TABLE
        // =====================================================

        tableView =
                createTable();


        // =====================================================
        // SEARCH LISTENER
        // =====================================================

        searchField.textProperty()
                .addListener(
                        (o, a, b) ->
                                applyFilters()
                );


        // =====================================================
        // VIEW FILTER LISTENER
        // =====================================================

        viewFilter.valueProperty()
                .addListener(
                        (o, a, b) ->
                                handleViewFilter()
                );


        // =====================================================
        // AUCTION FILTER LISTENER
        // =====================================================

        auctionFilter.valueProperty()
                .addListener(
                        (o, a, b) ->
                                applyFilters()
                );


        // =====================================================
        // DELETE ACTION
        // =====================================================

        delete.setOnAction(
                e ->
                        deleteSelected()
        );


        // =====================================================
        // REFRESH ACTION
        // =====================================================

        refresh.setOnAction(
                e ->
                        loadData()
        );


        // =====================================================
        // TOOLBAR
        // =====================================================

        HBox toolbar =
                new HBox(
                        10,
                        searchField,
                        viewFilter,
                        auctionFilter,
                        delete,
                        refresh
                );

        toolbar.setAlignment(
                Pos.CENTER_LEFT
        );


        main.getChildren().add(
                toolbar
        );


        // =====================================================
        // TABLE CARD
        // =====================================================

        VBox tableCard =
                new VBox(
                        tableView
                );

        tableCard.setPadding(
                new Insets(10)
        );

        tableCard.setStyle(
                "-fx-background-color:" +
                        CARD + ";" +
                "-fx-border-color:" +
                        BORDER + ";" +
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


        root.setCenter(
                main
        );


        // =====================================================
        // LOAD DATA
        // =====================================================

        loadData();


        return root;
    }


    // =========================================================
    // TABLE
    // =========================================================

    private TableView<BuyerModel> createTable() {

        TableView<BuyerModel> table =
                new TableView<>();

        table.setPlaceholder(
                new Label(
                        "No buyers found"
                )
        );

        table.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        table.getColumns().addAll(

                column(
                        "BUYER ID",
                        "buyerId"
                ),

                column(
                        "NAME",
                        "fullName"
                ),

                column(
                        "EMAIL",
                        "email"
                ),

                column(
                        "PHONE",
                        "phone"
                ),

                statusColumn()
        );


        table.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-control-inner-background:" +
                        CARD + ";" +
                "-fx-table-cell-border-color:#211D2A;" +
                "-fx-border-color:transparent;" +
                "-fx-font-size:13px;"
        );


        return table;
    }


    // =========================================================
    // TABLE COLUMN
    // =========================================================

    private TableColumn<BuyerModel, String> column(
            String title,
            String property) {

        TableColumn<BuyerModel, String> column =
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


    // =========================================================
    // STATUS COLUMN
    // =========================================================

    private TableColumn<BuyerModel, String>
            statusColumn() {

        TableColumn<BuyerModel, String> column =
                column(
                        "STATUS",
                        "status"
                );


        column.setCellFactory(
                col ->
                        new TableCell<>() {

                            @Override
                            protected void updateItem(
                                    String value,
                                    boolean empty) {

                                super.updateItem(
                                        value,
                                        empty
                                );


                                if (
                                        empty ||
                                        value == null
                                ) {

                                    setText(null);

                                    setStyle("");

                                    return;
                                }


                                setText(
                                        value
                                );


                                if (
                                        "Active"
                                                .equalsIgnoreCase(
                                                        value
                                                )
                                ) {

                                    setStyle(
                                            "-fx-text-fill:#35D978;" +
                                            "-fx-font-weight:bold;"
                                    );

                                } else if (
                                        "Pending"
                                                .equalsIgnoreCase(
                                                        value
                                                )
                                ) {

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


    // =========================================================
    // LOAD DATA
    // =========================================================

    private void loadData() {

        loadBuyers();

        loadAuctions();

        handleViewFilter();
    }


    // =========================================================
    // LOAD BUYERS
    // =========================================================

    private void loadBuyers() {

        List<BuyerModel> result =
                buyerController.getAllBuyers();


        allBuyers =
                result == null
                        ? new ArrayList<>()
                        : new ArrayList<>(
                                result
                        );


        buyers =
                FXCollections.observableArrayList(
                        allBuyers
                );


        tableView.setItems(
                buyers
        );
    }


    // =========================================================
    // LOAD AUCTIONS
    // =========================================================

    private void loadAuctions() {

        List<AuctionModel> result =
                auctionController
                        .getAllAuctions();


        allAuctions =
                result == null
                        ? new ArrayList<>()
                        : new ArrayList<>(
                                result
                        );


        auctionFilter.getItems()
                .clear();


        for (
                AuctionModel auction :
                allAuctions
        ) {

            if (auction == null) {
                continue;
            }


            auctionFilter.getItems().add(
                    new AuctionItem(
                            auction.getAuctionId(),
                            auction.getAssetName(),
                            auction.getStatus()
                    )
            );
        }
    }


    // =========================================================
    // VIEW FILTER
    // =========================================================

    private void handleViewFilter() {

        String selected =
                viewFilter.getValue();


        boolean participants =
                "Auction Participants"
                        .equalsIgnoreCase(
                                selected
                        );


        /*
         * IMPORTANT:
         *
         * Select Auction is ALWAYS enabled.
         *
         * Previously this was:
         *
         * auctionFilter.setDisable(!participants);
         *
         * That made the field look disabled when
         * "All Buyers" was selected.
         *
         * We are keeping it enabled so the user can
         * open the dropdown normally.
         */

        auctionFilter.setDisable(false);


        if (!participants) {

            auctionFilter.setValue(
                    null
            );

            applyFilters();

            return;
        }


        applyFilters();
    }


    // =========================================================
    // APPLY FILTERS
    // =========================================================

    private void applyFilters() {

        if (
                searchField == null ||
                viewFilter == null
        ) {
            return;
        }


        String search =
                safe(
                        searchField.getText()
                ).toLowerCase();


        String selectedView =
                viewFilter.getValue();


        boolean participantMode =
                "Auction Participants"
                        .equalsIgnoreCase(
                                selectedView
                        );


        TreeSet<String> participantIds =
                new TreeSet<>();


        if (participantMode) {

            AuctionItem selectedAuction =
                    auctionFilter.getValue();


            if (
                    selectedAuction == null
            ) {

                tableView.setItems(
                        FXCollections.observableArrayList()
                );

                return;
            }


            /*
             * BACKEND CALL - UNCHANGED
             */

            participantIds =
                    bidController
                            .getUniqueBuyerIds(
                                    selectedAuction
                                            .getAuctionId()
                            );
        }


        ObservableList<BuyerModel>
                filtered =
                FXCollections.observableArrayList();


        for (
                BuyerModel buyer :
                allBuyers
        ) {

            if (buyer == null) {
                continue;
            }


            if (participantMode) {

                if (
                        !participantIds.contains(
                                buyer.getBuyerId()
                        )
                ) {

                    continue;
                }
            }


            boolean matchesSearch =
                    search.isBlank()

                    || contains(
                            buyer.getBuyerId(),
                            search
                    )

                    || contains(
                            buyer.getFullName(),
                            search
                    )

                    || contains(
                            buyer.getEmail(),
                            search
                    )

                    || contains(
                            buyer.getPhone(),
                            search
                    );


            if (matchesSearch) {

                filtered.add(
                        buyer
                );
            }
        }


        tableView.setItems(
                filtered
        );
    }


    // =========================================================
    // CONTAINS
    // =========================================================

    private boolean contains(
            String value,
            String search) {

        return value != null &&
                value.toLowerCase()
                        .contains(search);
    }


    // =========================================================
    // DELETE BUYER
    // =========================================================

    private void deleteSelected() {

        BuyerModel selected =
                tableView
                        .getSelectionModel()
                        .getSelectedItem();


        if (
                selected == null
        ) {

            show(
                    "Select Buyer",
                    "Select a buyer first."
            );

            return;
        }


        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );


        alert.setTitle(
                "Delete Buyer"
        );


        alert.setHeaderText(
                "Delete " +
                        safe(
                                selected.getBuyerId()
                        ) +
                        "?"
        );


        alert.setContentText(
                "This will remove the buyer account."
        );


        alert.showAndWait()
                .ifPresent(
                        result -> {

                            if (
                                    result ==
                                            ButtonType.OK
                            ) {


                                /*
                                 * BACKEND CALL - UNCHANGED
                                 */

                                boolean deleted =
                                        buyerController
                                                .deleteBuyer(
                                                        selected
                                                                .getBuyerId()
                                                );


                                if (deleted) {

                                    loadData();

                                    show(
                                            "Success",
                                            "Buyer deleted."
                                    );

                                } else {

                                    show(
                                            "Failed",
                                            "Buyer could not be deleted."
                                    );
                                }
                            }
                        }
                );
    }


    // =========================================================
    // COMBO BOX STYLE
    // =========================================================

    private <T> void styleCombo(
            ComboBox<T> combo) {


        /*
         * MAIN COMBO BOX
         */

        combo.setStyle(
                "-fx-background-color:" +
                        FIELD + ";" +
                "-fx-border-color:" +
                        BORDER + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:13px;"
        );


        /*
         * DISPLAYED VALUE / BUTTON CELL
         *
         * This fixes the problem where:
         *
         * All Buyers
         *
         * and
         *
         * Select Auction
         *
         * were too dark / invisible.
         */

        combo.setButtonCell(
                new ListCell<T>() {

                    @Override
                    protected void updateItem(
                            T item,
                            boolean empty) {

                        super.updateItem(
                                item,
                                empty
                        );


                        if (
                                empty ||
                                item == null
                        ) {

                            setText(
                                    combo.getPromptText()
                            );

                        } else {

                            setText(
                                    item.toString()
                            );
                        }


                        setStyle(
                                "-fx-background-color:" +
                                        FIELD + ";" +
                                "-fx-text-fill:white;" +
                                "-fx-font-size:13px;" +
                                "-fx-padding:0 8 0 8;"
                        );
                    }
                }
        );


        /*
         * DROPDOWN LIST CELLS
         */

        combo.setCellFactory(
                cb ->
                        new ListCell<T>() {

                            @Override
                            protected void updateItem(
                                    T item,
                                    boolean empty) {

                                super.updateItem(
                                        item,
                                        empty
                                );


                                if (
                                        empty ||
                                        item == null
                                ) {

                                    setText(null);

                                } else {

                                    setText(
                                            item.toString()
                                    );
                                }


                                setStyle(
                                        "-fx-background-color:" +
                                                CARD + ";" +
                                        "-fx-text-fill:white;" +
                                        "-fx-font-size:13px;" +
                                        "-fx-padding:8 10 8 10;"
                                );


                                /*
                                 * Hover effect for dropdown item
                                 */

                                setOnMouseEntered(
                                        e ->
                                                setStyle(
                                                        "-fx-background-color:#3A0750;" +
                                                        "-fx-text-fill:white;" +
                                                        "-fx-font-size:13px;" +
                                                        "-fx-padding:8 10 8 10;"
                                                )
                                );


                                setOnMouseExited(
                                        e ->
                                                setStyle(
                                                        "-fx-background-color:" +
                                                                CARD + ";" +
                                                        "-fx-text-fill:white;" +
                                                        "-fx-font-size:13px;" +
                                                        "-fx-padding:8 10 8 10;"
                                                )
                                );
                            }
                        }
        );
    }


    // =========================================================
    // BUTTON
    // =========================================================

    private Button button(
            String text,
            String background) {


        Button button =
                new Button(
                        text
                );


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
                        background + ";" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:7;" +
                "-fx-cursor:hand;" +
                "-fx-font-size:13px;"
        );


        /*
         * BUTTON HOVER
         */

        button.setOnMouseEntered(
                e ->
                        button.setStyle(
                                "-fx-background-color:#3A0750;" +
                                "-fx-text-fill:white;" +
                                "-fx-background-radius:7;" +
                                "-fx-cursor:hand;" +
                                "-fx-font-size:13px;"
                        )
        );


        button.setOnMouseExited(
                e ->
                        button.setStyle(
                                "-fx-background-color:" +
                                        background + ";" +
                                "-fx-text-fill:white;" +
                                "-fx-background-radius:7;" +
                                "-fx-cursor:hand;" +
                                "-fx-font-size:13px;"
                        )
        );


        return button;
    }


    // =========================================================
    // SAFE
    // =========================================================

    private String safe(
            String value) {

        return value == null
                ? ""
                : value;
    }


    // =========================================================
    // ALERT
    // =========================================================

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


    // =========================================================
    // AUCTION ITEM
    // =========================================================

    private static class AuctionItem {

        private final String auctionId;

        private final String assetName;

        private final String status;


        AuctionItem(
                String auctionId,
                String assetName,
                String status) {

            this.auctionId =
                    auctionId;

            this.assetName =
                    assetName;

            this.status =
                    status;
        }


        public String getAuctionId() {

            return auctionId;
        }


        @Override
        public String toString() {

            return safeStatic(
                    auctionId
            ) +
                    "  •  " +
                    safeStatic(
                            assetName
                    ) +
                    "  (" +
                    safeStatic(
                            status
                    ) +
                    ")";
        }


        private static String safeStatic(
                String value) {

            return value == null
                    ? ""
                    : value;
        }
    }
}