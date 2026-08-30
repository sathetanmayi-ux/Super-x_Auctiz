package com.core2web.view.Buyer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.core2web.controller.ReportController;
import com.core2web.model.ReportModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class BuyerReports {

    private static final String BG = "#3A0750";
    private static final String CARD = "#191522";
    private static final String BORDER = "#7136A0";
    private static final String WHITE = "#F4F1F6";
    private static final String MUTED = "#B8AEC0";
    private static final String LIGHT_PURPLE = "#A56BFF";

    private final String buyerId;

    private final ReportController reportController =
            new ReportController();

    private VBox reportsContainer;
    private Label totalLabel;
    private Label pendingLabel;
    private Label resolvedLabel;

    public BuyerReports(String buyerId) {
        this.buyerId = buyerId;
    }

    public VBox getContent() {

        VBox root =
                new VBox(18);

        root.setPadding(
                new Insets(
                        30,
                        30,
                        28,
                        30
                )
        );

        root.setStyle(
                "-fx-background-color: " +
                        BG + ";"
        );

        HBox header =
                createHeader();

        HBox statistics =
                createStatistics();

        reportsContainer =
                new VBox(14);

        refreshReports();

        ScrollPane scrollPane =
                new ScrollPane(
                        reportsContainer
                );

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setStyle(
                "-fx-background-color: " +
                        BG + ";" +
                "-fx-background: " +
                        BG + ";" +
                "-fx-border-color: transparent;"
        );

        VBox.setVgrow(
                scrollPane,
                Priority.ALWAYS
        );

        root.getChildren().addAll(
                header,
                statistics,
                scrollPane
        );

        return root;
    }

    private HBox createHeader() {

        VBox left =
                new VBox(6);

        Label title =
                new Label(
                        "Reports"
                );

        title.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 32px;" +
                "-fx-font-weight: bold;"
        );

        Label subtitle =
                new Label(
                        "Track the reports you've submitted"
                );

        subtitle.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 16px;"
        );

        left.getChildren().addAll(
                title,
                subtitle
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button submitButton =
                new Button(
                        "+  Submit Report"
                );

        submitButton.setPrefHeight(48);

        submitButton.setPadding(
                new Insets(
                        0,
                        22,
                        0,
                        22
                )
        );

        submitButton.setStyle(
                "-fx-background-color: linear-gradient(" +
                        "to right, #6C2AA9, #8D49D2);" +
                "-fx-background-radius: 12;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 14px;" +
                "-fx-font-weight: bold;"
        );

        submitButton.setOnAction(
                e -> showSubmitForm()
        );

        HBox header =
                new HBox(
                        18,
                        left,
                        spacer,
                        submitButton
                );

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        return header;
    }

    private HBox createStatistics() {

        totalLabel =
                new Label("0");

        pendingLabel =
                new Label("0");

        resolvedLabel =
                new Label("0");

        HBox box =
                new HBox(14);

        box.getChildren().addAll(
                createStatCard(
                        "Total Reports",
                        totalLabel,
                        "◉"
                ),
                createStatCard(
                        "Pending",
                        pendingLabel,
                        "◷"
                ),
                createStatCard(
                        "Resolved",
                        resolvedLabel,
                        "✓"
                )
        );

        return box;
    }

    private VBox createStatCard(
            String title,
            Label value,
            String icon) {

        VBox card =
                new VBox(7);

        card.setPrefWidth(210);

        card.setPadding(
                new Insets(17)
        );

        card.setStyle(
                "-fx-background-color: " +
                        CARD + ";" +
                "-fx-border-color: " +
                        BORDER + ";" +
                "-fx-border-radius: 14;" +
                "-fx-background-radius: 14;"
        );

        Label iconLabel =
                new Label(icon);

        iconLabel.setStyle(
                "-fx-text-fill: " +
                        LIGHT_PURPLE + ";" +
                "-fx-font-size: 18px;"
        );

        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 10px;"
        );

        value.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 23px;" +
                "-fx-font-weight: bold;"
        );

        card.getChildren().addAll(
                iconLabel,
                titleLabel,
                value
        );

        return card;
    }

    private void refreshReports() {

        reportsContainer
                .getChildren()
                .clear();

        List<ReportModel> reports =
                reportController.getByBuyerId(
                        buyerId
                );

        int total =
                reports == null
                        ? 0
                        : reports.size();

        int pending = 0;
        int resolved = 0;

        if (reports != null) {

            for (ReportModel report :
                    reports) {

                if (report == null) {
                    continue;
                }

                String status =
                        safe(
                                report.getStatus()
                        );

                if ("Pending".equalsIgnoreCase(
                        status
                )) {

                    pending++;

                } else if (
                        "Resolved"
                                .equalsIgnoreCase(
                                        status
                                )
                ) {

                    resolved++;
                }
            }
        }

        totalLabel.setText(
                String.valueOf(total)
        );

        pendingLabel.setText(
                String.valueOf(pending)
        );

        resolvedLabel.setText(
                String.valueOf(resolved)
        );

        if (reports == null ||
                reports.isEmpty()) {

            showEmptyState();

            return;
        }

        for (ReportModel report :
                reports) {

            if (report != null) {

                reportsContainer
                        .getChildren()
                        .add(
                                createReportCard(
                                        report
                                )
                        );
            }
        }
    }

    private void showEmptyState() {

        VBox empty =
                new VBox(10);

        empty.setAlignment(
                Pos.CENTER
        );

        empty.setPadding(
                new Insets(
                        90,
                        20,
                        90,
                        20
                )
        );

        Label icon =
                new Label("⚑");

        icon.setStyle(
                "-fx-text-fill: " +
                        LIGHT_PURPLE + ";" +
                "-fx-font-size: 55px;"
        );

        Label title =
                new Label(
                        "No reports yet"
                );

        title.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 22px;" +
                "-fx-font-weight: bold;"
        );

        Label description =
                new Label(
                        "Reports you submit will appear here."
                );

        description.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 14px;"
        );

        empty.getChildren().addAll(
                icon,
                title,
                description
        );

        reportsContainer
                .getChildren()
                .add(empty);
    }

    private VBox createReportCard(
            ReportModel report) {

        VBox card =
                new VBox(14);

        card.setPadding(
                new Insets(18)
        );

        card.setStyle(
                "-fx-background-color: " +
                        CARD + ";" +
                "-fx-border-color: " +
                        BORDER + ";" +
                "-fx-border-width: 1.1;" +
                "-fx-border-radius: 15;" +
                "-fx-background-radius: 15;"
        );

        HBox top =
                new HBox(12);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox reportInfo =
                new VBox(4);

        Label reportId =
                new Label(
                        safe(
                                report.getReportId()
                        )
                );

        reportId.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 15px;" +
                "-fx-font-weight: bold;"
        );

        Label date =
                new Label(
                        formatDate(
                                report.getCreatedAt()
                        )
                );

        date.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 10px;"
        );

        reportInfo.getChildren().addAll(
                reportId,
                date
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label status =
                new Label(
                        safe(
                                report.getStatus()
                        )
                );

        status.setPadding(
                new Insets(
                        6,
                        12,
                        6,
                        12
                )
        );

        status.setStyle(
                "-fx-background-color: " +
                        getStatusColor(
                                report.getStatus()
                        ) +
                        ";" +
                "-fx-background-radius: 8;" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 10px;" +
                "-fx-font-weight: bold;"
        );

        top.getChildren().addAll(
                reportInfo,
                spacer,
                status
        );

        HBox targetRow =
                new HBox(12);

        Label targetType =
                new Label(
                        safe(
                                report.getTargetType()
                        )
                );

        targetType.setPadding(
                new Insets(
                        6,
                        10,
                        6,
                        10
                )
        );

        targetType.setStyle(
                "-fx-background-color: #35274A;" +
                "-fx-background-radius: 7;" +
                "-fx-text-fill: " +
                        LIGHT_PURPLE + ";" +
                "-fx-font-size: 10px;"
        );

        Label targetId =
                new Label(
                        "Target: " +
                                safe(
                                        report.getTargetId()
                                )
                );

        targetId.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 11px;"
        );

        targetRow.getChildren().addAll(
                targetType,
                targetId
        );

        Label reason =
                new Label(
                        safe(
                                report.getReason()
                        )
                );

        reason.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 16px;" +
                "-fx-font-weight: bold;"
        );

        Label description =
                new Label(
                        safe(
                                report.getDescription()
                        )
                );

        description.setWrapText(true);

        description.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 12px;"
        );

        HBox bottom =
                new HBox();

        bottom.setAlignment(
                Pos.CENTER_LEFT
        );

        Label updated =
                new Label(
                        "Last updated: " +
                                formatDate(
                                        report.getUpdatedAt()
                                )
                );

        updated.setStyle(
                "-fx-text-fill: " +
                        MUTED + ";" +
                "-fx-font-size: 10px;"
        );

        bottom.getChildren().add(
                updated
        );

        card.getChildren().addAll(
                top,
                targetRow,
                reason,
                description,
                bottom
        );

        card.setOnMouseEntered(
                e ->
                        card.setStyle(
                                "-fx-background-color: #201928;" +
                                "-fx-border-color: #A05AE0;" +
                                "-fx-border-width: 1.5;" +
                                "-fx-border-radius: 15;" +
                                "-fx-background-radius: 15;" +
                                "-fx-effect: dropshadow(" +
                                "gaussian, rgba(141,73,210,0.30)," +
                                "15, 0, 0, 4);"
                        )
        );

        card.setOnMouseExited(
                e ->
                        card.setStyle(
                                "-fx-background-color: " +
                                        CARD + ";" +
                                "-fx-border-color: " +
                                        BORDER + ";" +
                                "-fx-border-width: 1.1;" +
                                "-fx-border-radius: 15;" +
                                "-fx-background-radius: 15;"
                        )
        );

        return card;
    }

    private void showSubmitForm() {

        VBox form =
                new VBox(14);

        form.setPadding(
                new Insets(22)
        );

        form.setMaxWidth(650);

        form.setStyle(
                "-fx-background-color: #191522;" +
                "-fx-border-color: " +
                        BORDER + ";" +
                "-fx-border-radius: 16;" +
                "-fx-background-radius: 16;"
        );

        Label title =
                new Label(
                        "Submit a Report"
                );

        title.setStyle(
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-font-size: 21px;" +
                "-fx-font-weight: bold;"
        );

        TextField typeField =
                createField(
                        "Target Type"
                );

        TextField targetField =
                createField(
                        "Target ID"
                );

        TextField reasonField =
                createField(
                        "Reason"
                );

        TextArea descriptionField =
                new TextArea();

        descriptionField.setPromptText(
                "Describe the issue..."
        );

        descriptionField.setPrefRowCount(4);

        descriptionField.setWrapText(true);

        descriptionField.setStyle(
                "-fx-control-inner-background: #211A29;" +
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-prompt-text-fill: " +
                        MUTED + ";" +
                "-fx-border-color: " +
                        BORDER + ";" +
                "-fx-border-radius: 9;" +
                "-fx-background-radius: 9;"
        );

        HBox buttons =
                new HBox(10);

        buttons.setAlignment(
                Pos.CENTER_RIGHT
        );

        Button cancel =
                new Button(
                        "Cancel"
                );

        cancel.setStyle(
                "-fx-background-color: transparent;" +
                "-fx-border-color: " +
                        BORDER + ";" +
                "-fx-border-radius: 9;" +
                "-fx-text-fill: " +
                        WHITE + ";"
        );

        Button submit =
                new Button(
                        "Submit Report"
                );

        submit.setStyle(
                "-fx-background-color: linear-gradient(" +
                        "to right, #6C2AA9, #8D49D2);" +
                "-fx-background-radius: 9;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;"
        );

        Label message =
                new Label();

        message.setStyle(
                "-fx-text-fill: #FF6478;" +
                "-fx-font-size: 11px;"
        );

        buttons.getChildren().addAll(
                cancel,
                submit
        );

        form.getChildren().addAll(
                title,
                typeField,
                targetField,
                reasonField,
                descriptionField,
                message,
                buttons
        );

        StackPane overlay =
                new StackPane();

        overlay.setStyle(
                "-fx-background-color: rgba(0,0,0,0.65);"
        );

        StackPane.setAlignment(
                form,
                Pos.CENTER
        );

        overlay.getChildren().add(
                form
        );

        submit.setOnAction(
                e -> {

                    if (
                            typeField.getText()
                                    .isBlank() ||
                            targetField.getText()
                                    .isBlank() ||
                            reasonField.getText()
                                    .isBlank()
                    ) {

                        message.setText(
                                "Please fill all required fields."
                        );

                        return;
                    }

                    boolean success =
                            reportController.submitReport(
                                    buyerId,
                                    typeField.getText()
                                            .trim(),
                                    targetField.getText()
                                            .trim(),
                                    reasonField.getText()
                                            .trim(),
                                    descriptionField
                                            .getText()
                                            .trim()
                            );

                    if (success) {

                        refreshReports();

                        StackPane parent =
                                (StackPane)
                                        getContent()
                                                .getParent();

                        if (parent != null) {
                            parent.getChildren()
                                    .remove(
                                            overlay
                                    );
                        }

                    } else {

                        message.setText(
                                "Unable to submit report."
                        );
                    }
                }
        );

        cancel.setOnAction(
                e -> {

                    StackPane parent =
                            (StackPane)
                                    getContent()
                                            .getParent();

                    if (parent != null) {

                        parent.getChildren()
                                .remove(
                                        overlay
                                );
                    }
                }
        );

        VBox wrapper =
                getContent();

        StackPane root =
                new StackPane(
                        wrapper,
                        overlay
                );

        if (wrapper.getParent() instanceof Pane) {

            Pane parent =
                    (Pane)
                            wrapper.getParent();

            int index =
                    parent.getChildren()
                            .indexOf(wrapper);

            parent.getChildren()
                    .set(
                            index,
                            root
                    );
        }
    }

    private TextField createField(
            String prompt) {

        TextField field =
                new TextField();

        field.setPromptText(
                prompt
        );

        field.setPrefHeight(42);

        field.setStyle(
                "-fx-background-color: #211A29;" +
                "-fx-text-fill: " +
                        WHITE + ";" +
                "-fx-prompt-text-fill: " +
                        MUTED + ";" +
                "-fx-border-color: " +
                        BORDER + ";" +
                "-fx-border-radius: 9;" +
                "-fx-background-radius: 9;"
        );

        return field;
    }

    private String getStatusColor(
            String status) {

        if ("Pending".equalsIgnoreCase(
                status
        )) {

            return "#70551F";
        }

        if ("Resolved".equalsIgnoreCase(
                status
        )) {

            return "#28563E";
        }

        if ("Rejected".equalsIgnoreCase(
                status
        )) {

            return "#71343D";
        }

        return "#7136A0";
    }

    private String formatDate(
            String value) {

        if (value == null ||
                value.isBlank()) {

            return "N/A";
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
}