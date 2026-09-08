package com.core2web.view.admin;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.ReportController;
import com.core2web.model.ReportModel;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Window;

public class Reports {

    private static final String DARK = "#18051F";
    private final String CARD = "#21102C";
    private final String FIELD = "#0D101C";
    private final String BORDER = "#4A2B58";
    private static final String PURPLE = "#7020D5";
    private static final String GREY = "#AAA6B8";

    private final ReportController reportController =
            new ReportController();

    private final TableView<ReportRow> reportTable =
            new TableView<>();

    private final List<ReportRow> allRows =
            new ArrayList<>();

    private TextField searchField;

    private ComboBox<String> typeFilter;

    private ComboBox<String> statusFilter;

    private Label totalLabel;

    private Label pendingLabel;

    private Label reviewLabel;

    private Label resolvedLabel;
    private ReportRow selectedReport;

    public BorderPane getReportScene() {

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" +
                        DARK + ";"
        );

        VBox content =
                new VBox(16);

        content.setPadding(
                new Insets(22)
        );

        content.getChildren().addAll(
                createHeader(),
                createSummaryCards(),
                createFilterBar(),
                createTableCard()
        );

        ScrollPane scrollPane =
                new ScrollPane(
                        content
                );

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setStyle(
                "-fx-background-color:" +
                        DARK + ";" +
                "-fx-background:" +
                        DARK + ";" +
                "-fx-border-color:transparent;"
        );

        root.setCenter(
                scrollPane
        );

        loadReports();

        return root;
    }

    private HBox createHeader() {

        Label title =
                new Label(
                        "Reports & Disputes"
                );

        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:27px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle =
                new Label(
                        "Review reports submitted on the platform"
                );

        subtitle.setStyle(
                "-fx-text-fill:" +
                        GREY + ";" +
                "-fx-font-size:13px;"
        );

        VBox text =
                new VBox(
                        4,
                        title,
                        subtitle
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button refresh =
                new Button("⟳  Refresh");

        refresh.setPrefHeight(42);
        refresh.setPadding(new Insets(0, 20, 0, 20));
        refresh.setStyle(
                "-fx-background-color:#8B4DE8;" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:10;" +
                "-fx-cursor:hand;" +
                "-fx-font-weight:bold;" +
                "-fx-font-size:13px;"
        );

        refresh.setOnMouseEntered(e -> {
            refresh.setStyle(
                    "-fx-background-color:#A86BE8;" +
                    "-fx-text-fill:white;" +
                    "-fx-background-radius:10;" +
                    "-fx-cursor:hand;" +
                    "-fx-font-weight:bold;" +
                    "-fx-font-size:13px;"
            );
            refresh.setScaleX(1.03);
            refresh.setScaleY(1.03);
        });

        refresh.setOnMouseExited(e -> {
            refresh.setStyle(
                    "-fx-background-color:#8B4DE8;" +
                    "-fx-text-fill:white;" +
                    "-fx-background-radius:10;" +
                    "-fx-cursor:hand;" +
                    "-fx-font-weight:bold;" +
                    "-fx-font-size:13px;"
            );
            refresh.setScaleX(1);
            refresh.setScaleY(1);
        });


        refresh.setOnAction(
                e -> loadReports()
        );

        HBox header =
                new HBox(
                        text,
                        spacer,
                        refresh
                );

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        return header;
    }

    private HBox createSummaryCards() {

        totalLabel =
                new Label("0");

        pendingLabel =
                new Label("0");

        reviewLabel =
                new Label("0");

        resolvedLabel =
                new Label("0");

        HBox row =
                new HBox(12);

        row.getChildren().addAll(
                createSummaryCard(
                        "Total Reports",
                        totalLabel
                ),
                createSummaryCard(
                        "Pending",
                        pendingLabel
                ),
                createSummaryCard(
                        "Under Review",
                        reviewLabel
                ),
                createSummaryCard(
                        "Resolved",
                        resolvedLabel
                )
        );

        return row;
    }

    private VBox createSummaryCard(
            String title,
            Label valueLabel) {

        valueLabel.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:23px;" +
                "-fx-font-weight:bold;"
        );

        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill:" +
                        GREY + ";" +
                "-fx-font-size:11px;"
        );

        String glowColor = "#A855F7";
        String hoverTextColor = "#D8A8FF";

        if ("Pending".equalsIgnoreCase(title)) {
            glowColor = "#F59E0B";
            hoverTextColor = "#FFD166";
        } else if ("Under Review".equalsIgnoreCase(title)) {
            glowColor = "#38BDF8";
            hoverTextColor = "#8DDFFF";
        } else if ("Resolved".equalsIgnoreCase(title)) {
            glowColor = "#35D978";
            hoverTextColor = "#8AFFB5";
        }

        final String cardGlowColor = glowColor;
        final String cardHoverTextColor = hoverTextColor;


        VBox card =
                new VBox(
                        5,
                        valueLabel,
                        titleLabel
                );

        card.setPadding(
                new Insets(15)
        );

        card.setMinHeight(90);

        card.setMaxWidth(
                Double.MAX_VALUE
        );

        card.setStyle(
                "-fx-background-color:" +
                        CARD + ";" +
                "-fx-border-color:" +
                        BORDER + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;"
        );

        HBox.setHgrow(
                card,
                Priority.ALWAYS
        );

        card.setOnMouseEntered(e -> {
            card.setStyle(
                    "-fx-background-color:" + CARD + ";" +
                    "-fx-border-color:" + cardGlowColor + ";" +
                    "-fx-border-width:2;" +
                    "-fx-border-radius:9;" +
                    "-fx-background-radius:9;" +
                    "-fx-effect:dropshadow(gaussian," + cardGlowColor + ",18,0.7,0,0);"
            );

            valueLabel.setStyle(
                    "-fx-text-fill:" + cardHoverTextColor + ";" +
                    "-fx-font-size:23px;" +
                    "-fx-font-weight:bold;"
            );

            titleLabel.setStyle(
                    "-fx-text-fill:" + cardHoverTextColor + ";" +
                    "-fx-font-size:11px;" +
                    "-fx-font-weight:bold;"
            );
        });

        card.setOnMouseExited(e -> {
            card.setStyle(
                    "-fx-background-color:" + CARD + ";" +
                    "-fx-border-color:" + BORDER + ";" +
                    "-fx-border-width:1;" +
                    "-fx-border-radius:9;" +
                    "-fx-background-radius:9;"
            );

            valueLabel.setStyle(
                    "-fx-text-fill:white;" +
                    "-fx-font-size:23px;" +
                    "-fx-font-weight:bold;"
            );

            titleLabel.setStyle(
                    "-fx-text-fill:" + GREY + ";" +
                    "-fx-font-size:11px;"
            );
        });

        return card;
    }

    private HBox createFilterBar() {

        searchField =
                new TextField();

        searchField.setPromptText(
                "Search report, buyer, target or reason..."
        );

        styleField(
                searchField
        );

        searchField.setPrefHeight(42);

        HBox.setHgrow(
                searchField,
                Priority.ALWAYS
        );

        typeFilter =
                createCombo(
                        "All Types"
                );

        typeFilter.getItems().addAll(
                "Dealer",
                "Auction",
                "Listing",
                "Buyer"
        );

        statusFilter =
                createCombo(
                        "All Status"
                );

        statusFilter.getItems().addAll(
                "Pending",
                "Under Review",
                "Resolved",
                "Rejected"
        );

        searchField.textProperty()
                .addListener(
                        (obs, oldValue, newValue) ->
                                applyFilters()
                );

        typeFilter.valueProperty()
                .addListener(
                        (obs, oldValue, newValue) ->
                                applyFilters()
                );

        statusFilter.valueProperty()
                .addListener(
                        (obs, oldValue, newValue) ->
                                applyFilters()
                );

        return new HBox(
                10,
                searchField,
                typeFilter,
                statusFilter
        );
    }

    private ComboBox<String> createCombo(
            String first) {

        ComboBox<String> combo =
                new ComboBox<>();

        combo.getItems().add(
                first
        );

        combo.setValue(
                first
        );

        combo.setPrefWidth(170);

        combo.setPrefHeight(42);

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

  private VBox createTableCard() {

    configureTable();

    reportTable.getSelectionModel()
            .selectedItemProperty()
            .addListener(
                    (obs, oldValue, newValue) -> {
                        selectedReport = newValue;
                    }
            );

    Button inspect =
            createButton(
                    "Inspect",
                    PURPLE
            );

    inspect.setOnAction(
            e -> inspectSelectedReport()
    );

    Button review =
            createButton(
                    "Under Review",
                    "#4B3280"
            );

    review.setOnAction(
            e -> reviewSelectedReport()
    );

    Button accept =
            createButton(
                    "Accept",
                    "#238B57"
            );

    accept.setOnAction(
            e -> acceptSelectedReport()
    );

    Button reject =
            createButton(
                    "Reject",
                    "#9B3048"
            );

    reject.setOnAction(
            e -> rejectSelectedReport()
    );

    HBox actions =
            new HBox(
                    8,
                    inspect,
                    review,
                    accept,
                    reject
            );

    actions.setAlignment(
            Pos.CENTER_RIGHT
    );

    VBox card =
            new VBox(
                    10,
                    reportTable,
                    actions
            );

    card.setPadding(
            new Insets(10)
    );

    card.setStyle(
            "-fx-background-color:" +
                    CARD + ";" +
            "-fx-border-color:" +
                    BORDER + ";" +
            "-fx-border-radius:10;" +
            "-fx-background-radius:10;"
    );

    VBox.setVgrow(
            reportTable,
            Priority.ALWAYS
    );

    return card;
}

private void inspectSelectedReport() {

    if (selectedReport == null) {

        show(
                Alert.AlertType.WARNING,
                "Select Report",
                "Select a report first."
        );

        return;
    }

    showSelectedReport();
}
private void reviewSelectedReport() {

    if (selectedReport == null) {

        show(
                Alert.AlertType.WARNING,
                "Select Report",
                "Select a report first."
        );

        return;
    }

    updateSelectedStatus(
            "Under Review"
    );
}
private void acceptSelectedReport() {

    if (selectedReport == null) {

        show(
                Alert.AlertType.WARNING,
                "Select Report",
                "Select a report first."
        );

        return;
    }

    Alert alert =
            new Alert(
                    Alert.AlertType.CONFIRMATION
            );

    alert.setTitle(
            "Accept Report"
    );

    alert.setHeaderText(
            "Accept this report?"
    );

    alert.setContentText(
            "The report will be marked as resolved."
    );

    alert.showAndWait()
            .ifPresent(
                    result -> {

                        if (result ==
                                ButtonType.OK) {

                            updateSelectedStatus(
                                    "Resolved"
                            );
                        }
                    }
            );
}
private void rejectSelectedReport() {

    if (selectedReport == null) {

        show(
                Alert.AlertType.WARNING,
                "Select Report",
                "Select a report first."
        );

        return;
    }

    Alert alert =
            new Alert(
                    Alert.AlertType.CONFIRMATION
            );

    alert.setTitle(
            "Reject Report"
    );

    alert.setHeaderText(
            "Reject this report?"
    );

    alert.setContentText(
            "The report will be marked as rejected."
    );

    alert.showAndWait()
            .ifPresent(
                    result -> {

                        if (result ==
                                ButtonType.OK) {

                            updateSelectedStatus(
                                    "Rejected"
                            );
                        }
                    }
            );
}

    private void configureTable() {

        reportTable
                .getColumns()
                .clear();

        reportTable.setPlaceholder(
                new Label(
                        "No reports found"
                )
        );

        reportTable.setColumnResizePolicy(
                TableView.CONSTRAINED_RESIZE_POLICY
        );

        reportTable.getColumns().addAll(

                column(
                        "REPORT ID",
                        "reportId"
                ),

                column(
                        "TYPE",
                        "targetType"
                ),

                column(
                        "TARGET ID",
                        "targetId"
                ),

                column(
                        "BUYER",
                        "buyerId"
                ),

                column(
                        "REASON",
                        "reason"
                ),

                statusColumn(),

                column(
                        "DATE",
                        "date"
                )
        );

        reportTable.setStyle(
        "-fx-background-color:transparent;" +
        "-fx-control-inner-background:" + CARD + ";" +
        "-fx-table-cell-border-color:#211D2A;" +
        "-fx-border-color:transparent;"
    );
    }

    private TableColumn<ReportRow, String> column(
            String title,
            String property) {

        TableColumn<ReportRow, String> column =
                new TableColumn<>(
                        title
                );

        column.setCellValueFactory(
                new PropertyValueFactory<>(
                        property
                )
        );

   
        column.setStyle(
                "-fx-background-color:#000000;" +
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;" +
                "-fx-alignment:CENTER;"
        );

      
        column.setCellFactory(col ->
                new TableCell<ReportRow, String>() {
                    @Override
                    protected void updateItem(
                            String value,
                            boolean empty) {

                        super.updateItem(
                                value,
                                empty
                        );

                        if (empty || value == null) {
                            setText(null);
                        } else {
                            setText(value);
                        }

                        setStyle(
                                "-fx-text-fill:white;" +
                                "-fx-font-size:12px;"
                        );
                    }
                }
        );

        return column;
    }

    private TableColumn<ReportRow, String>
            statusColumn() {

        TableColumn<ReportRow, String> column =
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
                                        "Resolved"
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
                                                ) ||
                                        "Under Review"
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

   private void loadReports() {

    selectedReport = null;

    allRows.clear();

    List<ReportModel> reports =
            reportController.getAllReports();

    if (reports != null) {

        for (ReportModel report : reports) {

            if (report == null) {
                continue;
            }

            allRows.add(
                    new ReportRow(report)
            );
        }
    }

    updateSummary();

    applyFilters();

    reportTable.getSelectionModel().clearSelection();
}
    private void updateSummary() {

        int total =
                allRows.size();

        int pending =
                0;

        int review =
                0;

        int resolved =
                0;

        for (
                ReportRow row :
                allRows
        ) {

            String status =
                    safe(
                            row.getStatus()
                    );

            if (
                    "Pending"
                            .equalsIgnoreCase(
                                    status
                            )
            ) {

                pending++;

            } else if (
                    "Under Review"
                            .equalsIgnoreCase(
                                    status
                            )
            ) {

                review++;

            } else if (
                    "Resolved"
                            .equalsIgnoreCase(
                                    status
                            )
            ) {

                resolved++;
            }
        }

        totalLabel.setText(
                String.valueOf(
                        total
                )
        );

        pendingLabel.setText(
                String.valueOf(
                        pending
                )
        );

        reviewLabel.setText(
                String.valueOf(
                        review
                )
        );

        resolvedLabel.setText(
                String.valueOf(
                        resolved
                )
        );
    }

    private void applyFilters() {

        if (
                searchField == null
        ) {

            return;
        }

        String search =
                safe(
                        searchField.getText()
                ).toLowerCase();

        String type =
                typeFilter.getValue();

        String status =
                statusFilter.getValue();

        List<ReportRow> filtered =
                new ArrayList<>();

        for (
                ReportRow row :
                allRows
        ) {

            boolean matchesSearch =
                    search.isBlank()

                    || contains(
                            row.getReportId(),
                            search
                    )

                    || contains(
                            row.getBuyerId(),
                            search
                    )

                    || contains(
                            row.getTargetId(),
                            search
                    )

                    || contains(
                            row.getReason(),
                            search
                    )

                    || contains(
                            row.getDescription(),
                            search
                    );

            boolean matchesType =
                    "All Types"
                            .equals(type)

                    || type.equalsIgnoreCase(
                            row.getTargetType()
                    );

            boolean matchesStatus =
                    "All Status"
                            .equals(status)

                    || status.equalsIgnoreCase(
                            row.getStatus()
                    );

            if (
                    matchesSearch &&
                    matchesType &&
                    matchesStatus
            ) {

                filtered.add(
                        row
                );
            }
        }

        reportTable.setItems(
                FXCollections
                        .observableArrayList(
                                filtered
                        )
        );
    }

   private void showSelectedReport() {

        if (selectedReport == null) {

            show(
                    Alert.AlertType.WARNING,
                    "Select Report",
                    "Select a report first."
            );

            return;
        }

        ReportRow row = selectedReport;

        Dialog<Void> dialog = new Dialog<>();
        dialog.setTitle("Report Details");

        DialogPane pane = dialog.getDialogPane();

        pane.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;" +
                "-fx-padding:0;"
        );

        VBox content = new VBox(14);
        content.setPadding(new Insets(22));
        content.setPrefWidth(560);
        content.setStyle(
                "-fx-background-color:" + CARD + ";"
        );

        // Header
        Label title = new Label("Report Details");
        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:20px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle = new Label(
                "Review the reported issue and its current status."
        );
        subtitle.setStyle(
                "-fx-text-fill:" + GREY + ";" +
                "-fx-font-size:11px;"
        );

        VBox header = new VBox(3, title, subtitle);

        // Summary card
        VBox summary = new VBox(9);
        summary.setPadding(new Insets(16));
        summary.setStyle(
                "-fx-background-color:" + FIELD + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;"
        );

        Label id = detailDialogLabel(
                "Report ID: " + row.getReportId()
        );
        Label type = detailDialogLabel(
                "Target Type: " + row.getTargetType()
        );
        Label target = detailDialogLabel(
                "Target ID: " + row.getTargetId()
        );
        Label buyer = detailDialogLabel(
                "Reported By / Buyer ID: " + row.getBuyerId()
        );
        Label reason = detailDialogLabel(
                "Reason: " + row.getReason()
        );

        Label status = new Label(
                "Status: " + row.getStatus()
        );
        status.setPadding(new Insets(6, 10, 6, 10));
        status.setStyle(dialogStatusStyle(row.getStatus()));

        summary.getChildren().addAll(
                id,
                type,
                target,
                buyer,
                reason,
                status
        );

        // Description
        Label descriptionTitle =
                new Label("Description");
        descriptionTitle.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
        );

        TextArea details =
                new TextArea(row.getDescription());

        details.setEditable(false);
        details.setWrapText(true);
        details.setPrefRowCount(7);
        details.setMaxWidth(Double.MAX_VALUE);
        details.setStyle(
                "-fx-background-color:" + FIELD + ";" +
                "-fx-control-inner-background:" + FIELD + ";" +
                "-fx-text-fill:white;" +
                "-fx-highlight-fill:" + PURPLE + ";" +
                "-fx-highlight-text-fill:white;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:12px;"
        );

        VBox descriptionBox =
                new VBox(7, descriptionTitle, details);

        // Complete report information
        Label submitted = detailDialogLabel(
                "Created At: " + row.getCreatedAt()
        );
        Label updated = detailDialogLabel(
                "Updated At: " + row.getUpdatedAt()
        );

        VBox timestamps = new VBox(4, submitted, updated);

        // Footer
        Button close = new Button("Close");
        close.setPrefWidth(95);
        close.setPrefHeight(36);
        close.setStyle(
                "-fx-background-color:" + PURPLE + ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;" +
                "-fx-cursor:hand;"
        );

        close.setOnMouseEntered(e ->
                close.setStyle(
                        "-fx-background-color:#8B4DE8;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:12px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:8;" +
                        "-fx-cursor:hand;"
                )
        );

        close.setOnMouseExited(e ->
                close.setStyle(
                        "-fx-background-color:" + PURPLE + ";" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:12px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:8;" +
                        "-fx-cursor:hand;"
                )
        );

        close.setOnAction(e -> {
            Window window = close.getScene().getWindow();
            if (window != null) {
                window.hide();
            }
        });

        HBox footer = new HBox(close);
        footer.setAlignment(Pos.CENTER_RIGHT);

        content.getChildren().addAll(
                header,
                summary,
                descriptionBox,
                timestamps,
                footer
        );

        pane.setHeader(null);
        pane.setContent(content);
        pane.getButtonTypes().clear();

        // Make internal DialogPane regions dark as well.
        pane.sceneProperty().addListener((obs, oldScene, newScene) -> {
            if (newScene != null) {
                newScene.setFill(javafx.scene.paint.Color.web(DARK));

                javafx.application.Platform.runLater(() -> {
                    javafx.scene.Node dialogContent =
                            pane.lookup(".content");
                    if (dialogContent != null) {
                        dialogContent.setStyle(
                                "-fx-background-color:" + CARD + ";"
                        );
                    }

                    javafx.scene.Node buttonBar =
                            pane.lookup(".button-bar");
                    if (buttonBar != null) {
                        buttonBar.setStyle(
                                "-fx-background-color:" + CARD + ";"
                        );
                    }
                });
            }
        });

        dialog.showAndWait();
    }

    private Label detailDialogLabel(String text) {

        Label label = new Label(text);
        label.setWrapText(true);
        label.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:12px;"
        );

        return label;
    }

    private String dialogStatusStyle(String status) {

        if ("Resolved".equalsIgnoreCase(status)) {
            return
                    "-fx-background-color:#163B29;" +
                    "-fx-text-fill:#5EE08C;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:7;";
        }

        if ("Pending".equalsIgnoreCase(status)) {
            return
                    "-fx-background-color:#3B2D12;" +
                    "-fx-text-fill:#F2B51D;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:7;";
        }

        if ("Under Review".equalsIgnoreCase(status)) {
            return
                    "-fx-background-color:#202044;" +
                    "-fx-text-fill:#8DDFFF;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:7;";
        }

        if ("Rejected".equalsIgnoreCase(status)) {
            return
                    "-fx-background-color:#421B29;" +
                    "-fx-text-fill:#FF7185;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:7;";
        }

        return
                "-fx-background-color:#2B1A38;" +
                "-fx-text-fill:#C48BFF;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:7;";
    }

   private void updateSelectedStatus(
        String newStatus) {

    if (selectedReport == null) {

        show(
                Alert.AlertType.WARNING,
                "Select Report",
                "Select a report first."
        );

        return;
    }

    String reportId =
            selectedReport.getReportId();

    boolean success =
            reportController
                    .updateStatus(
                            reportId,
                            newStatus
                    );

    if (success) {

        selectedReport = null;

        show(
                Alert.AlertType.INFORMATION,
                "Status Updated",
                "Report status changed to " +
                        newStatus +
                        "."
        );

        loadReports();

    } else {

        show(
                Alert.AlertType.ERROR,
                "Update Failed",
                "Unable to update the report status."
        );
    }
}

    private boolean contains(
            String value,
            String search) {

        return value != null &&
                value.toLowerCase()
                        .contains(
                                search
                        );
    }

    private void styleField(
            TextField field) {

        field.setStyle(
                "-fx-background-color:" +
                        FIELD + ";" +
                "-fx-text-fill:white;" +
                "-fx-prompt-text-fill:white;" +
                "-fx-border-color:" +
                        BORDER + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;"
        );
    }

    private Button createButton(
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
                "-fx-cursor:hand;"
        );

        return button;
    }

    private void show(
            Alert.AlertType type,
            String title,
            String message) {

        Alert alert =
                new Alert(type);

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

    private String formatDate(
            String value) {

        if (
                value == null ||
                value.isBlank()
        ) {

            return "";
        }

        try {

            LocalDateTime date =
                    LocalDateTime.parse(
                            value
                    );

            return date.format(
                    DateTimeFormatter.ofPattern(
                            "dd MMM yyyy, hh:mm a"
                    )
            );

        } catch (Exception e) {

            return value;
        }
    }

    private String safe(
            String value) {

        return value == null
                ? ""
                : value;
    }

    public static class ReportRow {

        private final String reportId;
        private final String targetType;
        private final String targetId;
        private final String buyerId;
        private final String reason;
        private final String description;
        private final String status;
        private final String date;
        private final String createdAt;
        private final String updatedAt;

        public ReportRow(
                ReportModel report) {

            this.reportId =
                    safeStatic(
                            report.getReportId()
                    );

            this.targetType =
                    safeStatic(
                            report.getTargetType()
                    );

            this.targetId =
                    safeStatic(
                            report.getTargetId()
                    );

            this.buyerId =
                    safeStatic(
                            report.getBuyerId()
                    );

            this.reason =
                    safeStatic(
                            report.getReason()
                    );

            this.description =
                    safeStatic(
                            report.getDescription()
                    );

            this.status =
                    safeStatic(
                            report.getStatus()
                    );

            this.createdAt =
                    safeStatic(
                            report.getCreatedAt()
                    );

            this.updatedAt =
                    safeStatic(
                            report.getUpdatedAt()
                    );

            this.date =
                    formatStaticDate(
                            report.getCreatedAt()
                    );
        }

        public String getReportId() {
            return reportId;
        }

        public String getTargetType() {
            return targetType;
        }

        public String getTargetId() {
            return targetId;
        }

        public String getBuyerId() {
            return buyerId;
        }

        public String getReason() {
            return reason;
        }

        public String getDescription() {
            return description;
        }

        public String getStatus() {
            return status;
        }

        public String getDate() {
            return date;
        }

        public String getCreatedAt() {
            return createdAt;
        }

        public String getUpdatedAt() {
            return updatedAt;
        }

        private static String safeStatic(
                String value) {

            return value == null
                    ? ""
                    : value;
        }

        private static String formatStaticDate(
                String value) {

            if (
                    value == null ||
                    value.isBlank()
            ) {

                return "";
            }

            try {

                LocalDateTime date =
                        LocalDateTime.parse(
                                value
                        );

                return date.format(
                        DateTimeFormatter.ofPattern(
                                "dd MMM yyyy"
                        )
                );

            } catch (Exception e) {

                return value;
            }
        }
    }
}