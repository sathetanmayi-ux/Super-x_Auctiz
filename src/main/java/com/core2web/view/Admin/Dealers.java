package com.core2web.view.admin;

import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.DealerController;
import com.core2web.model.DealerModel;
import java.awt.Desktop;
import java.net.URI;

import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;

import com.core2web.controller.DealerBankDetailsController;
import com.core2web.controller.DealerDocumentController;
import com.core2web.model.DealerBankDetails;
import com.core2web.model.DealerDocument;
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
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Window;

public class Dealers {

    private final String DARK = "#18051F";
    private final String CARD = "#21102C";
    private final String FIELD = "#0D101C";
    private final String BORDER = "#4A2B58";

    private final DealerController dealerController = new DealerController();
    private final DealerBankDetailsController bankDetailsController = new DealerBankDetailsController();

    private final DealerDocumentController documentController = new DealerDocumentController();

    private TableView<DealerModel> tableView;
    private ObservableList<DealerModel> dealers = FXCollections.observableArrayList();

    public BorderPane getDealerScene() {
        BorderPane root = new BorderPane();
        root.setStyle("-fx-background-color:" + DARK + ";");

        VBox main = new VBox(16);
        main.setPadding(new Insets(24));

        main.getChildren().addAll(
                createHeader(),
                createToolbar());

        tableView = createTable();

        VBox tableCard = new VBox(tableView);
        tableCard.setPadding(new Insets(10));
        tableCard.setStyle(
                "-fx-background-color:" + CARD + ";" +
                        "-fx-border-color:" + BORDER + ";" +
                        "-fx-border-radius:10;" +
                        "-fx-background-radius:10;");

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

        search.setPromptText(
                "Search dealer, business, owner, email...");

        search.setPrefHeight(42);

        search.setStyle(
                "-fx-background-color:" + FIELD + ";" +
                        "-fx-text-fill:white;" +
                        "-fx-prompt-text-fill:#AAA6B8;" +
                        "-fx-border-color:" + BORDER + ";" +
                        "-fx-border-radius:8;" +
                        "-fx-background-radius:8;");

        HBox.setHgrow(
                search,
                Priority.ALWAYS);

        search.textProperty().addListener(
                (o, a, b) -> filter(b));

        Button review = button("Review", "#7020D5");

        review.setOnAction(e -> {

            DealerModel selected = tableView
                    .getSelectionModel()
                    .getSelectedItem();

            if (selected == null) {

                show(
                        "Select Dealer",
                        "Please select a dealer first.");

                return;
            }

            openDealerVerificationDialog(
                    selected);
        });

        Button delete = button("Delete", "#881414");

        delete.setOnAction(
                e -> deleteSelected());

        Button refresh = button("↻", FIELD);

        refresh.setPrefWidth(42);

        refresh.setOnAction(
                e -> loadDealers());

        HBox bar = new HBox(
                10,
                search,
                review,
                delete,
                refresh);

        bar.setAlignment(
                Pos.CENTER_LEFT);

        return bar;
    }

    private void openDealerVerificationDialog(
            DealerModel dealer) {

        Dialog<Void> dialog = new Dialog<>();

        dialog.setTitle(
                "Dealer Verification");

        DialogPane pane = dialog.getDialogPane();

        pane.getButtonTypes().clear();

        pane.setStyle(
                "-fx-background-color:" + DARK + ";" +
                        "-fx-padding:0;");

        VBox root = new VBox(18);

        root.setPadding(
                new Insets(24));

        root.setStyle(
                "-fx-background-color:" + DARK + ";");

        Label title = new Label("Dealer Verification");

        title.setStyle(
                "-fx-text-fill:white;" +
                        "-fx-font-size:23px;" +
                        "-fx-font-weight:bold;");

        Label subtitle = new Label(
                safe(dealer.getBusinessName()) +
                        "  •  " +
                        safe(dealer.getDealerId()));

        subtitle.setStyle(
                "-fx-text-fill:#AAA6B8;" +
                        "-fx-font-size:12px;");

        VBox header = new VBox(
                4,
                title,
                subtitle);

        VBox dealerCard = createDealerDetailsCard(
                dealer);

        VBox bankCard = createAdminBankDetailsCard(
                dealer.getDealerId());

        VBox documentsCard = createAdminDocumentsCard(
                dealer.getDealerId());

        Label statusLabel = new Label(
                "Current Status: " +
                        safe(dealer.getVerificationStatus()));

        statusLabel.setStyle(
                "-fx-text-fill:#F2B51D;" +
                        "-fx-font-size:13px;" +
                        "-fx-font-weight:bold;");

        Button reject = new Button("Reject");

        reject.setStyle(
                "-fx-background-color:#35121B;" +
                        "-fx-text-fill:#FF6B81;" +
                        "-fx-border-color:#6B2636;" +
                        "-fx-border-radius:8;" +
                        "-fx-background-radius:8;" +
                        "-fx-padding:10 22;" +
                        "-fx-cursor:hand;");

        Button verify = new Button("Verify ✓");

        verify.setStyle(
                "-fx-background-color:#7020D5;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-weight:bold;" +
                        "-fx-border-radius:8;" +
                        "-fx-background-radius:8;" +
                        "-fx-padding:10 22;" +
                        "-fx-cursor:hand;");

        reject.setOnAction(e -> {

            boolean updated = dealerController
                    .updateVerificationStatus(
                            dealer.getDealerId(),
                            "Rejected");

            if (updated) {

                statusLabel.setText(
                        "Current Status: Rejected");

                loadDealers();

            } else {

                show(
                        "Failed",
                        "Could not reject dealer.");
            }
            Window window =
                        dialog.getDialogPane()
                                .getScene()
                                .getWindow();
                if(window != null) {
                    window.hide();
                }
        });

        verify.setOnAction(e -> {

            boolean updated = dealerController
                    .updateVerificationStatus(
                            dealer.getDealerId(),
                            "Verified");

            if (updated) {

                statusLabel.setText(
                        "Current Status: Verified");

                loadDealers();

            } else {

                show(
                        "Failed",
                        "Could not verify dealer.");
            }
            Window window =
                        dialog.getDialogPane()
                                .getScene()
                                .getWindow();
                if(window != null) {
                    window.hide();
                }
        });

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS);

        HBox actions = new HBox(
                10,
                statusLabel,
                spacer,
                reject,
                verify);

        actions.setAlignment(
                Pos.CENTER_RIGHT);

        VBox content = new VBox(
                18,
                header,
                dealerCard,
                bankCard,
                documentsCard,
                actions);

        ScrollPane scroll = new ScrollPane(content);

        scroll.setFitToWidth(true);

        scroll.setStyle(
                "-fx-background-color:" + DARK + ";" +
                        "-fx-background:" + DARK + ";" +
                        "-fx-border-color:transparent;");

        root.getChildren().add(scroll);

        pane.setContent(root);

        pane.setPrefSize(
                900,
                700);

        dialog.showAndWait();
    }

    private VBox createDealerDetailsCard(
            DealerModel dealer) {

        VBox card = new VBox(10);

        card.setPadding(
                new Insets(16));

        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                        "-fx-background-radius:12;" +
                        "-fx-border-color:" + BORDER + ";" +
                        "-fx-border-radius:12;");

        Label heading = new Label("Dealer Information");

        heading.setStyle(
                "-fx-text-fill:#C38AFF;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;");

        HBox row1 = infoRow(
                "Business Name",
                dealer.getBusinessName(),
                "Owner Name",
                dealer.getOwnerName());

        HBox row2 = infoRow(
                "Business Type",
                dealer.getBusinessType(),
                "GST Number",
                dealer.getGstNumber());

        HBox row3 = infoRow(
                "Email",
                dealer.getEmail(),
                "Phone",
                dealer.getPhone());

        HBox row4 = infoRow(
                "Address",
                dealer.getAddress(),
                "City",
                dealer.getCity());

        card.getChildren().addAll(
                heading,
                row1,
                row2,
                row3,
                row4);

        return card;
    }

    private HBox infoRow(
            String title1,
            String value1,
            String title2,
            String value2) {

        VBox left = infoField(
                title1,
                value1);

        VBox right = infoField(
                title2,
                value2);

        HBox row = new HBox(
                25,
                left,
                right);

        HBox.setHgrow(
                left,
                Priority.ALWAYS);

        HBox.setHgrow(
                right,
                Priority.ALWAYS);

        return row;
    }

    private VBox infoField(
            String title,
            String value) {

        Label titleLabel = new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill:#8F789B;" +
                        "-fx-font-size:10px;");

        Label valueLabel = new Label(safe(value));

        valueLabel.setStyle(
                "-fx-text-fill:white;" +
                        "-fx-font-size:13px;" +
                        "-fx-font-weight:bold;");

        valueLabel.setWrapText(true);

        return new VBox(
                3,
                titleLabel,
                valueLabel);
    }

    private VBox createAdminBankDetailsCard(
            String dealerId) {

        VBox card = new VBox(10);

        card.setPadding(
                new Insets(16));

        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                        "-fx-background-radius:12;" +
                        "-fx-border-color:" + BORDER + ";" +
                        "-fx-border-radius:12;");

        Label heading = new Label("Bank Details");

        heading.setStyle(
                "-fx-text-fill:#C38AFF;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;");

        DealerBankDetails details = bankDetailsController
                .getBankDetails(dealerId);

        if (details == null) {

            Label empty = new Label(
                    "Bank details have not been submitted.");

            empty.setStyle(
                    "-fx-text-fill:#AAA6B8;" +
                            "-fx-font-size:12px;");

            card.getChildren().addAll(
                    heading,
                    empty);

            return card;
        }

        HBox row1 = infoRow(
                "Account Holder",
                details.getAccountHolderName(),
                "Bank Name",
                details.getBankName());

        HBox row2 = infoRow(
                "Account Number",
                details.getAccountNumber(),
                "IFSC Code",
                details.getIfscCode());

        card.getChildren().addAll(
                heading,
                row1,
                row2);

        return card;
    }

    private VBox createAdminDocumentsCard(
            String dealerId) {

        VBox card = new VBox(12);

        card.setPadding(
                new Insets(16));

        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                        "-fx-background-radius:12;" +
                        "-fx-border-color:" + BORDER + ";" +
                        "-fx-border-radius:12;");

        Label heading = new Label(
                "Verification Documents");

        heading.setStyle(
                "-fx-text-fill:#C38AFF;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;");

        List<DealerDocument> documents = documentController
                .getAllDocuments(dealerId);

        VBox list = new VBox(8);

        if (documents == null ||
                documents.isEmpty()) {

            Label empty = new Label(
                    "No verification documents uploaded.");

            empty.setStyle(
                    "-fx-text-fill:#AAA6B8;" +
                            "-fx-font-size:12px;");

            list.getChildren().add(empty);

        } else {

            for (DealerDocument document : documents) {

                list.getChildren().add(
                        createDocumentRow(
                                document));
            }
        }

        card.getChildren().addAll(
                heading,
                list);

        return card;
    }

    private HBox createDocumentRow(
            DealerDocument document) {

        Label icon = new Label("▣");

        icon.setStyle(
                "-fx-text-fill:#B47CFF;" +
                        "-fx-font-size:20px;");

        VBox info = new VBox(3);

        Label type = new Label(
                safe(document.getDocumentType()));

        type.setStyle(
                "-fx-text-fill:white;" +
                        "-fx-font-size:13px;" +
                        "-fx-font-weight:bold;");

        Label file = new Label(
                safe(document.getDocumentName()));

        file.setStyle(
                "-fx-text-fill:#AAA6B8;" +
                        "-fx-font-size:10px;");

        Label status = new Label(
                safe(document.getStatus()));

        applyDocumentStatusStyle(status);

        info.getChildren().addAll(
                type,
                file,
                status);

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS);

        Button view = new Button("View");

        view.setStyle(
                "-fx-background-color:#302040;" +
                        "-fx-text-fill:#C38AFF;" +
                        "-fx-background-radius:7;" +
                        "-fx-border-color:#63367A;" +
                        "-fx-border-radius:7;" +
                        "-fx-cursor:hand;");

        view.setOnAction(e -> openDocument(
                document.getCloudinaryUrl()));

        Button approve = new Button("Approve");

        approve.setStyle(
                "-fx-background-color:#164A32;" +
                        "-fx-text-fill:#66D596;" +
                        "-fx-background-radius:7;" +
                        "-fx-cursor:hand;");

        Button reject = new Button("Reject");

        reject.setStyle(
                "-fx-background-color:#351C23;" +
                        "-fx-text-fill:#FF7380;" +
                        "-fx-background-radius:7;" +
                        "-fx-cursor:hand;");

        approve.setOnAction(e -> {

            boolean updated = documentController
                    .updateDocumentStatus(
                            document.getDealerId(),
                            document.getDocumentType(),
                            "Approved");

            if (updated) {

                status.setText("Approved");

                applyDocumentStatusStyle(
                        status);

            } else {

                show(
                        "Failed",
                        "Could not approve document.");
            }
        });

        reject.setOnAction(e -> {

            boolean updated = documentController
                    .updateDocumentStatus(
                            document.getDealerId(),
                            document.getDocumentType(),
                            "Rejected");

            if (updated) {

                status.setText("Rejected");

                applyDocumentStatusStyle(
                        status);

            } else {

                show(
                        "Failed",
                        "Could not reject document.");
            }
        });

        HBox actions = new HBox(
                7,
                view,
                approve,
                reject);

        HBox row = new HBox(
                12,
                icon,
                info,
                spacer,
                actions);

        row.setAlignment(
                Pos.CENTER_LEFT);

        row.setPadding(
                new Insets(10));

        row.setStyle(
                "-fx-background-color:#180D24;" +
                        "-fx-background-radius:8;" +
                        "-fx-border-color:#34213F;" +
                        "-fx-border-radius:8;");

        return row;
    }

    private void applyDocumentStatusStyle(
            Label status) {

        String value = status.getText();

        if ("Approved".equalsIgnoreCase(value)) {

            status.setStyle(
                    "-fx-text-fill:#66D596;" +
                            "-fx-font-size:10px;" +
                            "-fx-font-weight:bold;");

        } else if ("Rejected".equalsIgnoreCase(value)) {

            status.setStyle(
                    "-fx-text-fill:#FF7380;" +
                            "-fx-font-size:10px;" +
                            "-fx-font-weight:bold;");

        } else {

            status.setStyle(
                    "-fx-text-fill:#F2B51D;" +
                            "-fx-font-size:10px;" +
                            "-fx-font-weight:bold;");
        }
    }

    private void openDocument(
            String url) {

        if (url == null ||
                url.isBlank()) {

            show(
                    "Document Unavailable",
                    "No document URL is available.");

            return;
        }

        try {

            Desktop.getDesktop().browse(
                    new URI(url));

        } catch (Exception e) {

            e.printStackTrace();

            show(
                    "Unable to Open",
                    "The document could not be opened.");
        }
    }

    private TableView<DealerModel> createTable() {

        TableView<DealerModel> table = new TableView<>();

        Label noDealers = new Label("No dealers found");
        noDealers.setStyle(
                "-fx-text-fill:#AAA6B8;" +
                        "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;");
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
                verificationColumn());

        table.setStyle(
                "-fx-background-color:transparent;" +
                        "-fx-control-inner-background:" + CARD + ";" +
                        "-fx-table-cell-border-color:#211D2A;" +
                        "-fx-border-color:transparent;");

        return table;
    }

    private <T> TableColumn<DealerModel, T> column(String title, String property) {

        TableColumn<DealerModel, T> c = new TableColumn<>(title);
        c.getStyleClass().add("-fx-text-fill:" + BORDER + ";");
        c.setCellValueFactory(new PropertyValueFactory<>(property));
        return c;
    }

    private TableColumn<DealerModel, String> verificationColumn() {
        TableColumn<DealerModel, String> c = new TableColumn<>("VERIFICATION");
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
                result == null ? new ArrayList<>() : result);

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
                status);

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
                        "-fx-cursor:hand;");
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
