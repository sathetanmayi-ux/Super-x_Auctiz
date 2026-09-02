package com.core2web.view.admin;

import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.DealerController;
import com.core2web.model.DealerModel;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

public class Dealers {

    private final String DARK = "#18051F";
    private final String CARD = "#0A0D18";
    private final String FIELD = "#080B14";
    private final String BORDER = "#292338";

    private final DealerController dealerController = new DealerController();

    private TableView<DealerModel> tableView;
    private ObservableList<DealerModel> dealers = FXCollections.observableArrayList();

    public BorderPane getDealerScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + DARK + ";");

        VBox main = new VBox(16);
        main.setPadding(new Insets(24));

        main.getChildren().addAll(
            createHeader(),
            createToolbar()
        );

        tableView = createTable();

        VBox tableCard = new VBox(tableView);
        tableCard.setPadding(new Insets(10));
        tableCard.setStyle(
            "-fx-background-color:" + CARD + ";" +
            "-fx-border-color:" + BORDER + ";" +
            "-fx-border-radius:10;" +
            "-fx-background-radius:10;"
        );

        VBox.setVgrow(tableCard, Priority.ALWAYS);
        main.getChildren().add(tableCard);

        root.setCenter(main);

        loadDealers();
        return root;
    }

    private HBox createHeader() {
        Label title = new Label("Dealers");
        title.setStyle("-fx-text-fill:white;-fx-font-size:27px;-fx-font-weight:bold;");

        Label subtitle = new Label("Manage dealer accounts and verification status");
        subtitle.setStyle("-fx-text-fill:#AAA6B8;-fx-font-size:13px;");

        return new HBox(new VBox(4, title, subtitle));
    }

    private HBox createToolbar() {
        TextField search = new TextField();
        search.setPromptText("Search dealer, business, owner, email...");
        search.setPrefHeight(42);
        search.setStyle(
            "-fx-background-color:" + FIELD + ";" +
            "-fx-text-fill:white;-fx-prompt-text-fill:#AAA6B8;" +
            "-fx-border-color:" + BORDER + ";-fx-border-radius:8;" +
            "-fx-background-radius:8;"
        );
        HBox.setHgrow(search, Priority.ALWAYS);
        search.textProperty().addListener((o,a,b) -> filter(b));

        Button verify = button("Verify", "#22860e");
        verify.setOnAction(e -> changeVerification("Verified"));

        Button reject = button("Reject", "#881414");
        reject.setStyle(
            "-fx-background-color:#35121B;-fx-text-fill:#FF6B81;" +
            "-fx-border-color:#6B2636;-fx-border-radius:7;-fx-background-radius:7;"
        );
        reject.setOnAction(e -> changeVerification("Rejected"));

        Button delete = button("Delete", "#881414");
        delete.setOnAction(e -> deleteSelected());

        Button refresh = button("↻", FIELD);
        refresh.setPrefWidth(42);
        refresh.setOnAction(e -> loadDealers());

        HBox bar = new HBox(10, search, verify, reject, delete, refresh);
        bar.setAlignment(Pos.CENTER_LEFT);
        return bar;
    }

    private TableView<DealerModel> createTable() {

    TableView<DealerModel> table = new TableView<>();

    Label noDealers = new Label("No dealers found");
    noDealers.setStyle(
        "-fx-text-fill:#AAA6B8;" +
        "-fx-font-size:15px;" +
        "-fx-font-weight:bold;"
    );
    table.setPlaceholder(noDealers);

    table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

    table.getColumns().addAll(
        column("DEALER ID", "dealerId"),
        column("BUSINESS", "businessName"),
        column("OWNER", "ownerName"),
        column("TYPE", "businessType"),
        column("EMAIL", "email"),
        column("PHONE", "phone"),
        column("CITY", "city"),
        column("RATING", "rating"),
        verificationColumn()
    );

    table.setStyle(
        "-fx-background-color:transparent;" +
        "-fx-control-inner-background:" + CARD + ";" +
        "-fx-table-cell-border-color:#211D2A;" +
        "-fx-border-color:transparent;"
    );

    return table;
}

    private <T> TableColumn<DealerModel,T> column(String title, String property) {
        
        TableColumn<DealerModel,T> c = new TableColumn<>(title);
        c.getStyleClass().add("-fx-text-fill:"+BORDER+";");
        c.setCellValueFactory(new PropertyValueFactory<>(property));
        return c;
    }

    private TableColumn<DealerModel,String> verificationColumn() {
        TableColumn<DealerModel,String> c = new TableColumn<>("VERIFICATION");
        c.setCellValueFactory(new PropertyValueFactory<>("verificationStatus"));

        c.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(String value, boolean empty) {
                super.updateItem(value, empty);

                if (empty || value == null) {
                    setText(null);
                    setStyle("");
                    return;
                }

                setText(value);

                if ("Verified".equalsIgnoreCase(value))
                    setStyle("-fx-text-fill:#35D978;-fx-font-weight:bold;");
                else if ("Pending".equalsIgnoreCase(value))
                    setStyle("-fx-text-fill:#F2B51D;-fx-font-weight:bold;");
                else
                    setStyle("-fx-text-fill:#FF4B68;-fx-font-weight:bold;");
            }
        });

        return c;
    }

    private void loadDealers() {
        List<DealerModel> result = dealerController.getAllDealers();

        dealers = FXCollections.observableArrayList(
            result == null ? new ArrayList<>() : result
        );

        if (tableView != null)
            tableView.setItems(dealers);
    }

    private void filter(String value) {
        if (value == null || value.isBlank()) {
            tableView.setItems(dealers);
            return;
        }

        String search = value.toLowerCase();
        ObservableList<DealerModel> filtered = FXCollections.observableArrayList();

        for (DealerModel d : dealers) {
            if (contains(d.getDealerId(), search) ||
                contains(d.getBusinessName(), search) ||
                contains(d.getOwnerName(), search) ||
                contains(d.getEmail(), search) ||
                contains(d.getPhone(), search) ||
                contains(d.getCity(), search)) {
                filtered.add(d);
            }
        }

        tableView.setItems(filtered);
    }

    private boolean contains(String value, String search) {
        return value != null && value.toLowerCase().contains(search);
    }

    private void changeVerification(String status) {
        DealerModel selected = tableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            show("Select Dealer", "Select a dealer first.");
            return;
        }

        boolean updated = dealerController.updateVerificationStatus(
            selected.getDealerId(),
            status
        );

        if (updated) {
            loadDealers();
            show("Success", "Dealer verification status updated to " + status + ".");
        } else {
            show("Failed", "Could not update dealer verification status.");
        }
    }

    private void deleteSelected() {
        DealerModel selected = tableView.getSelectionModel().getSelectedItem();

        if (selected == null) {
            show("Select Dealer", "Select a dealer first.");
            return;
        }

        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Delete Dealer");
        alert.setHeaderText("Delete " + safe(selected.getBusinessName()) + "?");
        alert.setContentText("This will remove the dealer account.");

        alert.showAndWait().ifPresent(result -> {
            if (result == ButtonType.OK) {
                boolean deleted = dealerController.deleteDealer(selected.getDealerId());

                if (deleted) {
                    loadDealers();
                    show("Success", "Dealer deleted.");
                } else {
                    show("Failed", "Dealer could not be deleted.");
                }
            }
        });
    }

    private Button button(String text, String background) {
        Button b = new Button(text);
        b.setPrefHeight(40);
        b.setPadding(new Insets(0, 14, 0, 14));
        b.setStyle(
            "-fx-background-color:" + background + ";" +
            "-fx-text-fill:white;" +
            "-fx-background-radius:7;" +
            "-fx-cursor:hand;"
        );
        return b;
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }

    private void show(String title, String message) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(message);
        a.showAndWait();
    }
}
