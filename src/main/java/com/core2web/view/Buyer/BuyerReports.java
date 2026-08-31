package com.core2web.view.buyer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.controller.ListingsController;
import com.core2web.controller.ReportController;
import com.core2web.model.AuctionModel;
import com.core2web.model.ListingModel;
import com.core2web.model.ReportModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class BuyerReports {

    private static final String BG = "#18051F";
    private static final String PANEL = "#120A1A";
    private static final String CARD = "#21172B";
    private static final String CARD_HOVER = "#2A1A38";
    private static final String BORDER = "#3A2B49";
    private static final String BORDER_ACTIVE = "#7B3FC4";
    private static final String WHITE = "#F4F1F6";
    private static final String MUTED = "#A99AAF";
    private static final String LIGHT_PURPLE = "#B47CFF";
    private static final String PURPLE = "#7A3FD1";

    private final String buyerId;

    private final ReportController reportController =
            new ReportController();
        private final AuctionController auctionController = new AuctionController();
        private final ListingsController listingsController= new ListingsController();

    private VBox reportsContainer;
    private StackPane pageRoot;
    private TextField searchField;
    private ComboBox<String> sortBox;
    private Label reportsCountLabel;

    private Label totalLabel;
    private Label pendingLabel;
    private Label reviewLabel;
    private Label resolvedLabel;
    private Label rejectedLabel;

    private final List<ReportModel> allReports =
            new ArrayList<>();

    private String activeFilter = "All Reports";

    private Button allButton;
    private Button pendingButton;
    private Button reviewButton;
    private Button resolvedButton;
    private Button rejectedButton;

    public BuyerReports(String buyerId) {
        this.buyerId = buyerId;
    }

    public StackPane getContent() {

        VBox content = new VBox(14);
        content.setPadding(new Insets(18, 20, 22, 20));
        content.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        content.getChildren().addAll(
                createHeader(),
                createStatistics(),
                createFilterBar(),
                createRecentReportsSection()
        );

        pageRoot = new StackPane(content);
        pageRoot.setStyle(
                "-fx-background-color:" + BG + ";"
        );

        refreshReports();

        return pageRoot;
    }

    private HBox createHeader() {

        VBox left = new VBox(3);

        Label title = new Label("Reports");
        title.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:24px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle = new Label(
                "Track the reports you've submitted"
        );
        subtitle.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:10px;"
        );

        left.getChildren().addAll(title, subtitle);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button submitButton = new Button("+  Submit Report");
        submitButton.setPrefHeight(32);
        submitButton.setPadding(new Insets(0, 18, 0, 18));
        submitButton.setStyle(
                "-fx-background-color:linear-gradient(to right, #6330AE, #8B4DE2);" +
                "-fx-background-radius:6;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        submitButton.setOnMouseEntered(e ->
                submitButton.setStyle(
                        "-fx-background-color:linear-gradient(to right, #7440C5, #9C5AF0);" +
                        "-fx-background-radius:6;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:10px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-cursor:hand;"
                )
        );

        submitButton.setOnMouseExited(e ->
                submitButton.setStyle(
                        "-fx-background-color:linear-gradient(to right, #6330AE, #8B4DE2);" +
                        "-fx-background-radius:6;" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:10px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-cursor:hand;"
                )
        );

        submitButton.setOnAction(e -> showSubmitForm());

        HBox header = new HBox(12, left, spacer, submitButton);
        header.setAlignment(Pos.CENTER_LEFT);

        return header;
    }

    private HBox createStatistics() {

        totalLabel = new Label("0");
        pendingLabel = new Label("0");
        reviewLabel = new Label("0");
        resolvedLabel = new Label("0");
        rejectedLabel = new Label("0");

        HBox box = new HBox(12);
        box.setMaxWidth(Double.MAX_VALUE);

        VBox total = createStatCard(
                "Total Reports", totalLabel, "◈",
                "#8B63E6", "All reports"
        );
        VBox pending = createStatCard(
                "Pending", pendingLabel, "◷",
                "#E2A33A", "Awaiting review"
        );
        VBox review = createStatCard(
                "Under Review", reviewLabel, "◉",
                "#4A9BEE", "Being reviewed"
        );
        VBox resolved = createStatCard(
                "Resolved", resolvedLabel, "✓",
                "#55C985", "Completed"
        );
        VBox rejected = createStatCard(
                "Rejected", rejectedLabel, "×",
                "#E16473", "Closed"
        );

        box.getChildren().addAll(
                total, pending, review, resolved, rejected
        );

        for (Node node : box.getChildren()) {
            HBox.setHgrow(node, Priority.ALWAYS);
        }

        return box;
    }

    private VBox createStatCard(
            String title,
            Label value,
            String icon,
            String accent,
            String caption) {

        VBox card = new VBox();
        card.setPadding(new Insets(16, 18, 12, 18));
        card.setPrefHeight(128);
        card.setMinHeight(128);
        card.setMaxWidth(Double.MAX_VALUE);
        card.setStyle(statCardStyle(accent, false));

        HBox header = new HBox(12);
        header.setAlignment(Pos.CENTER_LEFT);

        StackPane iconBox = new StackPane();
        iconBox.setMinSize(38, 38);
        iconBox.setPrefSize(38, 38);
        iconBox.setMaxSize(38, 38);
        iconBox.setStyle(
                "-fx-background-color:rgba(180,124,255,0.10);" +
                "-fx-border-color:" + accent + ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:11;" +
                "-fx-background-radius:11;"
        );

        Label iconLabel = new Label(icon);
        iconLabel.setStyle(
                "-fx-text-fill:" + accent + ";" +
                "-fx-font-size:18px;" +
                "-fx-font-weight:bold;"
        );
        iconBox.getChildren().add(iconLabel);

        VBox textBox = new VBox(2);
        Label titleLabel = new Label(title);
        titleLabel.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;"
        );

        Label captionLabel = new Label(caption);
        captionLabel.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:8px;"
        );
        textBox.getChildren().addAll(titleLabel, captionLabel);

        header.getChildren().addAll(iconBox, textBox);

        value.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        Region accentLine = new Region();
        accentLine.setPrefHeight(2);
        accentLine.setMaxWidth(Double.MAX_VALUE);
        accentLine.setStyle(
                "-fx-background-color:" + accent + ";" +
                "-fx-opacity:0.75;" +
                "-fx-background-radius:2;"
        );

        card.getChildren().addAll(header, value, spacer, accentLine);

        card.setOnMouseEntered(e -> {
            card.setStyle(statCardStyle(accent, true));
            card.setScaleX(1.018);
            card.setScaleY(1.018);
        });

        card.setOnMouseExited(e -> {
            card.setStyle(statCardStyle(accent, false));
            card.setScaleX(1.0);
            card.setScaleY(1.0);
        });

        return card;
    }

    private String statCardStyle(
            String accent,
            boolean hover) {

        return "-fx-background-color:" +
                (hover ? "#2A1933" : "#241A2D") + ";" +
                "-fx-border-color:" +
                (hover ? accent : "#3E2B4B") + ";" +
                "-fx-border-width:" +
                (hover ? "1.4" : "1") + ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;" +
                "-fx-cursor:hand;";
    }

    private VBox createFilterBar() {

        VBox outer = new VBox();
        outer.setPadding(new Insets(9, 11, 9, 11));

        outer.setStyle(
                "-fx-background-color:linear-gradient(to right, #120A1A, #1A0D22);" +
                "-fx-border-color:#382246;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:11;" +
                "-fx-background-radius:11;"
        );

        HBox row = new HBox(8);
        row.setAlignment(Pos.CENTER_LEFT);

        allButton = createFilterButton("All Reports");
        pendingButton = createFilterButton("Pending");
        reviewButton = createFilterButton("Under Review");
        resolvedButton = createFilterButton("Resolved");
        rejectedButton = createFilterButton("Rejected");

        allButton.setOnAction(e -> setActiveFilter("All Reports"));
        pendingButton.setOnAction(e -> setActiveFilter("Pending"));
        reviewButton.setOnAction(e -> setActiveFilter("Under Review"));
        resolvedButton.setOnAction(e -> setActiveFilter("Resolved"));
        rejectedButton.setOnAction(e -> setActiveFilter("Rejected"));

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        sortBox = new ComboBox<>();
        sortBox.getItems().addAll("Newest First", "Oldest First");
        sortBox.setValue("Newest First");
        sortBox.setPrefHeight(32);
        sortBox.setPrefWidth(118);
        sortBox.setStyle(
                "-fx-background-color:#0D0914;" +
                "-fx-border-color:#35213F;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:9px;"
        );
        sortBox.valueProperty().addListener(
                (observable, oldValue, newValue) -> renderReports()
        );

        HBox searchBox = new HBox(7);
        searchBox.setAlignment(Pos.CENTER_LEFT);
        searchBox.setPadding(new Insets(0, 9, 0, 9));
        searchBox.setPrefHeight(32);
        searchBox.setPrefWidth(180);
        searchBox.setStyle(
                "-fx-background-color:#0D0914;" +
                "-fx-border-color:#35213F;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;"
        );

        Label searchIcon = new Label("⌕");
        searchIcon.setStyle(
                "-fx-text-fill:#9C7CB5;" +
                "-fx-font-size:15px;"
        );

        searchField = new TextField();
        searchField.setPromptText("Search reports...");
        searchField.setPrefHeight(28);
        HBox.setHgrow(searchField, Priority.ALWAYS);
        searchField.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-prompt-text-fill:#75687E;" +
                "-fx-font-size:10px;" +
                "-fx-border-color:transparent;" +
                "-fx-padding:0;"
        );

        searchField.textProperty().addListener(
                (observable, oldValue, newValue) -> renderReports()
        );

        searchBox.getChildren().addAll(searchIcon, searchField);

        Button resetButton = new Button("↻");
        resetButton.setPrefSize(32, 32);

        String resetNormal =
                "-fx-background-color:#211329;" +
                "-fx-border-color:#382246;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:" + LIGHT_PURPLE + ";" +
                "-fx-font-size:14px;" +
                "-fx-cursor:hand;";

        String resetHover =
                "-fx-background-color:#2D1740;" +
                "-fx-border-color:" + BORDER_ACTIVE + ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:#D5B7FF;" +
                "-fx-font-size:14px;" +
                "-fx-cursor:hand;";

        resetButton.setStyle(resetNormal);
        resetButton.setOnMouseEntered(e -> resetButton.setStyle(resetHover));
        resetButton.setOnMouseExited(e -> resetButton.setStyle(resetNormal));

        resetButton.setOnAction(e -> {
            searchField.clear();
            sortBox.setValue("Newest First");
            setActiveFilter("All Reports");
        });

        row.getChildren().addAll(
                allButton,
                pendingButton,
                reviewButton,
                resolvedButton,
                rejectedButton,
                spacer,
                sortBox,
                searchBox,
                resetButton
        );

        outer.getChildren().add(row);
        updateFilterButtons();

        return outer;
    }

    private Button createFilterButton(String text) {

        Button button = new Button(text);
        button.setUserData(text);
        button.setPrefHeight(32);
        button.setPadding(new Insets(0, 13, 0, 13));
        button.setStyle(filterStyle(false));

        button.setOnMouseEntered(e -> {
            String filter = (String) button.getUserData();
            if (!filter.equals(activeFilter)) {
                button.setStyle(filterHoverStyle());
            }
        });

        button.setOnMouseExited(e -> {
            String filter = (String) button.getUserData();
            button.setStyle(filterStyle(filter.equals(activeFilter)));
        });

        return button;
    }

    private String filterStyle(boolean active) {

        if (active) {
            return "-fx-background-color:linear-gradient(to right, #3B2160, #512B78);" +
                    "-fx-border-color:#8A50D1;" +
                    "-fx-border-width:1;" +
                    "-fx-border-radius:8;" +
                    "-fx-background-radius:8;" +
                    "-fx-text-fill:#F4EEFF;" +
                    "-fx-font-size:10px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-cursor:hand;";
        }

        return "-fx-background-color:transparent;" +
                "-fx-border-color:transparent;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:#A99AAF;" +
                "-fx-font-size:10px;" +
                "-fx-cursor:hand;";
    }

    private String filterHoverStyle() {
        return "-fx-background-color:#24142F;" +
                "-fx-border-color:#3F2850;" +
                "-fx-border-width:1;" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:#D6C4E8;" +
                "-fx-font-size:10px;" +
                "-fx-cursor:hand;";
    }

    private void setActiveFilter(String filter) {
        activeFilter = filter;
        updateFilterButtons();
        renderReports();
    }

    private void updateFilterButtons() {

        if (allButton == null) {
            return;
        }

        allButton.setStyle(
                filterStyle("All Reports".equals(activeFilter))
        );
        pendingButton.setStyle(
                filterStyle("Pending".equals(activeFilter))
        );
        reviewButton.setStyle(
                filterStyle("Under Review".equals(activeFilter))
        );
        resolvedButton.setStyle(
                filterStyle("Resolved".equals(activeFilter))
        );
        rejectedButton.setStyle(
                filterStyle("Rejected".equals(activeFilter))
        );
    }

    private VBox createRecentReportsSection() {

        VBox section = new VBox(8);

        HBox heading = new HBox(8);
        heading.setAlignment(Pos.CENTER_LEFT);

        Label title = new Label("Recent Reports");
        title.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;"
        );

        reportsCountLabel = new Label("0 reports");
        reportsCountLabel.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:8px;"
        );

        heading.getChildren().addAll(title, reportsCountLabel);

        reportsContainer = new VBox(6);
        reportsContainer.setPadding(new Insets(10));
        reportsContainer.setMinHeight(138);
        reportsContainer.setStyle(
                "-fx-background-color:" + PANEL + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:9;" +
                "-fx-background-radius:9;"
        );

        section.getChildren().addAll(heading, reportsContainer);
        return section;
    }

    private void refreshReports() {

        allReports.clear();

        List<ReportModel> reports =
                reportController.getByBuyerId(buyerId);

        if (reports != null) {
            for (ReportModel report : reports) {
                if (report != null) {
                    allReports.add(report);
                }
            }
        }

        updateStatistics();
        renderReports();
    }

    private void updateStatistics() {

        int pending = 0;
        int underReview = 0;
        int resolved = 0;
        int rejected = 0;

        for (ReportModel report : allReports) {

            String status = safe(report.getStatus());

            if ("Pending".equalsIgnoreCase(status)) {
                pending++;
            } else if (isUnderReview(status)) {
                underReview++;
            } else if ("Resolved".equalsIgnoreCase(status)) {
                resolved++;
            } else if ("Rejected".equalsIgnoreCase(status)) {
                rejected++;
            }
        }

        int total = allReports.size();

        totalLabel.setText(String.valueOf(total));
        pendingLabel.setText(String.valueOf(pending));
        reviewLabel.setText(String.valueOf(underReview));
        resolvedLabel.setText(String.valueOf(resolved));
        rejectedLabel.setText(String.valueOf(rejected));

        if (reportsCountLabel != null) {
            reportsCountLabel.setText(
                    total == 1 ? "1 report" : total + " reports"
            );
        }

        if (allButton != null) {
            allButton.setText("All Reports  " + total);
            pendingButton.setText("Pending  " + pending);
            reviewButton.setText("Under Review  " + underReview);
            resolvedButton.setText("Resolved  " + resolved);
            rejectedButton.setText("Rejected  " + rejected);
        }
    }

    private void renderReports() {

        if (reportsContainer == null) {
            return;
        }

        reportsContainer.getChildren().clear();

        String query = searchField == null
                ? ""
                : safe(searchField.getText()).trim().toLowerCase();

        List<ReportModel> filtered = new ArrayList<>();

        for (ReportModel report : allReports) {

            if (!matchesFilter(report)) {
                continue;
            }

            if (!matchesSearch(report, query)) {
                continue;
            }

            filtered.add(report);
        }

        if (sortBox != null
                && "Oldest First".equals(sortBox.getValue())) {

            filtered.sort((first, second) -> {
                LocalDateTime firstDate = parseDate(first.getCreatedAt());
                LocalDateTime secondDate = parseDate(second.getCreatedAt());

                if (firstDate == null && secondDate == null) return 0;
                if (firstDate == null) return 1;
                if (secondDate == null) return -1;

                return firstDate.compareTo(secondDate);
            });

        } else {

            filtered.sort((first, second) -> {
                LocalDateTime firstDate = parseDate(first.getCreatedAt());
                LocalDateTime secondDate = parseDate(second.getCreatedAt());

                if (firstDate == null && secondDate == null) return 0;
                if (firstDate == null) return 1;
                if (secondDate == null) return -1;

                return secondDate.compareTo(firstDate);
            });
        }

        if (filtered.isEmpty()) {
            showEmptyState(query);
            return;
        }

        for (ReportModel report : filtered) {
            reportsContainer.getChildren().add(
                    createReportRow(report)
            );
        }
    }

    private boolean matchesFilter(ReportModel report) {

        if ("All Reports".equals(activeFilter)) {
            return true;
        }

        String status = safe(report.getStatus());

        if ("Under Review".equals(activeFilter)) {
            return isUnderReview(status);
        }

        return activeFilter.equalsIgnoreCase(status);
    }

    private boolean matchesSearch(
            ReportModel report,
            String query) {

        if (query.isBlank()) {
            return true;
        }

        String searchable = (
                safe(report.getReportId()) + " " +
                safe(report.getTargetType()) + " " +
                safe(report.getTargetId()) + " " +
                safe(report.getReason()) + " " +
                safe(report.getDescription()) + " " +
                safe(report.getStatus())
        ).toLowerCase();

        return searchable.contains(query);
    }

    private boolean isUnderReview(String status) {
        return "Under Review".equalsIgnoreCase(status)
                || "In Review".equalsIgnoreCase(status)
                || "Review".equalsIgnoreCase(status);
    }

    private void showEmptyState(String query) {

        VBox empty = new VBox(7);
        empty.setAlignment(Pos.CENTER);
        empty.setPadding(new Insets(24, 10, 24, 10));

        Label icon = new Label(query.isBlank() ? "⚑" : "⌕");
        icon.setStyle(
                "-fx-text-fill:" + LIGHT_PURPLE + ";" +
                "-fx-font-size:28px;"
        );

        Label title = new Label(
                query.isBlank()
                        ? "No reports yet"
                        : "No matching reports"
        );
        title.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;"
        );

        Label text = new Label(
                query.isBlank()
                        ? "You haven't submitted any reports yet."
                        : "Try a different search or filter."
        );
        text.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:9px;"
        );

        empty.getChildren().addAll(icon, title, text);

        if (query.isBlank()) {
            Button submitFirstReport =
                    new Button("+ Submit Your First Report");

            submitFirstReport.setPrefHeight(28);
            submitFirstReport.setPadding(new Insets(0, 14, 0, 14));

            String normal =
                    "-fx-background-color:linear-gradient(to right, #6330AE, #8B4DE2);" +
                    "-fx-background-radius:7;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:9px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-cursor:hand;";

            String hover =
                    "-fx-background-color:linear-gradient(to right, #7440C5, #9C5AF0);" +
                    "-fx-background-radius:7;" +
                    "-fx-text-fill:white;" +
                    "-fx-font-size:9px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-cursor:hand;";

            submitFirstReport.setStyle(normal);
            submitFirstReport.setOnMouseEntered(
                    e -> submitFirstReport.setStyle(hover)
            );
            submitFirstReport.setOnMouseExited(
                    e -> submitFirstReport.setStyle(normal)
            );
            submitFirstReport.setOnAction(e -> showSubmitForm());

            empty.getChildren().add(submitFirstReport);
        }

        reportsContainer.getChildren().add(empty);
    }

    private HBox createReportRow(ReportModel report) {

        HBox row = new HBox(10);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(8, 9, 8, 9));
        row.setStyle(reportRowStyle(false));

        VBox iconBox = new VBox();
        iconBox.setAlignment(Pos.CENTER);
        iconBox.setPrefSize(23, 23);
        iconBox.setMinSize(23, 23);
        iconBox.setStyle(
                "-fx-background-color:" + getReasonBackground(report.getReason()) + ";" +
                "-fx-background-radius:5;"
        );

        Label icon = new Label(getReasonIcon(report.getReason()));
        icon.setStyle(
                "-fx-text-fill:" + getReasonColor(report.getReason()) + ";" +
                "-fx-font-size:10px;"
        );
        iconBox.getChildren().add(icon);

        VBox info = new VBox(2);
        info.setMinWidth(140);

        Label reason = new Label(
                displayReason(report.getReason())
        );
        reason.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:8px;" +
                "-fx-font-weight:bold;"
        );

        Label target = new Label(
                safe(report.getTargetType()) +
                (safe(report.getTargetId()).isBlank()
                        ? ""
                        : " • " + safe(report.getTargetId()))
        );
        target.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:7px;"
        );

        info.getChildren().addAll(reason, target);

        Label description = new Label(
                trimText(safe(report.getDescription()), 48)
        );
        description.setWrapText(false);
        description.setStyle(
                "-fx-text-fill:#C7BDCC;" +
                "-fx-font-size:7px;"
        );
        description.setPrefWidth(150);
        description.setMaxWidth(150);

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        VBox dateBox = new VBox(2);
        dateBox.setMinWidth(70);

        Label date = new Label(
                formatShortDate(report.getCreatedAt())
        );
        date.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:7px;"
        );

        Label time = new Label(
                formatShortTime(report.getCreatedAt())
        );
        time.setStyle(
                "-fx-text-fill:#75687E;" +
                "-fx-font-size:7px;"
        );

        dateBox.getChildren().addAll(date, time);

        Label status = new Label(
                displayStatus(report.getStatus())
        );
        status.setMinWidth(62);
        status.setAlignment(Pos.CENTER);
        status.setPadding(new Insets(4, 6, 4, 6));
        status.setStyle(statusStyle(report.getStatus()));

        Button details = new Button("View Details  →");
        details.setPrefHeight(22);
        details.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-border-color:#6330AE;" +
                "-fx-border-radius:4;" +
                "-fx-background-radius:4;" +
                "-fx-text-fill:" + LIGHT_PURPLE + ";" +
                "-fx-font-size:7px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );
        details.setOnAction(e -> showReportDetails(report));

        row.getChildren().addAll(
                iconBox,
                info,
                description,
                spacer,
                dateBox,
                status,
                details
        );

        row.setOnMouseEntered(e ->
                row.setStyle(reportRowStyle(true))
        );
        row.setOnMouseExited(e ->
                row.setStyle(reportRowStyle(false))
        );

        return row;
    }

    private String reportRowStyle(boolean hover) {
        return "-fx-background-color:" +
                (hover ? "#1E1428" : "#17101F") + ";" +
                "-fx-border-color:" +
                (hover ? BORDER_ACTIVE : "#2A2034") + ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:6;" +
                "-fx-background-radius:6;";
    }

    private void showReportDetails(ReportModel report) {

        VBox card = new VBox(11);
        card.setPadding(new Insets(18));
        card.setMaxWidth(520);
        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER_ACTIVE + ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;"
        );

        Label title = new Label("Report Details");
        title.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        Label id = detailLabel(
                "Report ID: " + safe(report.getReportId())
        );
        Label type = detailLabel(
                "Target: " + safe(report.getTargetType()) +
                "  " + safe(report.getTargetId())
        );
        Label reason = detailLabel(
                "Reason: " + displayReason(report.getReason())
        );
        Label date = detailLabel(
                "Submitted: " + formatDate(report.getCreatedAt())
        );

        Label status = new Label(
                displayStatus(report.getStatus())
        );
        status.setPadding(new Insets(5, 10, 5, 10));
        status.setStyle(statusStyle(report.getStatus()));

        TextArea description = new TextArea(
                safe(report.getDescription())
        );
        description.setEditable(false);
        description.setWrapText(true);
        description.setPrefRowCount(4);
        description.setStyle(
                "-fx-control-inner-background:#140C1C;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:6;" +
                "-fx-background-radius:6;"
        );

        Button close = new Button("Close");
        close.setStyle(
                "-fx-background-color:#2A1A38;" +
                "-fx-border-color:" + BORDER_ACTIVE + ";" +
                "-fx-border-radius:5;" +
                "-fx-background-radius:5;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:9px;" +
                "-fx-cursor:hand;"
        );

        HBox footer = new HBox(close);
        footer.setAlignment(Pos.CENTER_RIGHT);

        card.getChildren().addAll(
                title, id, type, reason, date, status,
                description, footer
        );

        showOverlay(card, close);
    }

    private Label detailLabel(String text) {
        Label label = new Label(text);
        label.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:9px;"
        );
        return label;
    }

    private void showSubmitForm() {

        VBox form = new VBox(14);
        form.setPadding(new Insets(24));
        form.setMaxWidth(560);
        form.setMinWidth(520);
        form.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-border-color:" + BORDER_ACTIVE + ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:14;" +
                "-fx-background-radius:14;"
        );

        HBox titleRow = new HBox();
        titleRow.setAlignment(Pos.CENTER_LEFT);

        VBox titleBox = new VBox(4);

        Label title = new Label("Submit a Report");
        title.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:20px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle = new Label(
                "Tell us what went wrong. We will review your report."
        );
        subtitle.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:10px;"
        );

        titleBox.getChildren().addAll(title, subtitle);
        titleRow.getChildren().add(titleBox);

        VBox targetSection = new VBox(6);
        Label targetLabel = createFormLabel("What is this report about? *");

        ComboBox<String> typeField = new ComboBox<>();
        typeField.getItems().addAll(
                "Auction",
                "Item / Product",
                "Seller / Dealer",
                "Payment",
                "Account",
                "Other"
        );
        typeField.setPromptText("Select report type");
        typeField.setMaxWidth(Double.MAX_VALUE);
        styleComboBox(typeField);

        Label targetHint = createHelpText(
                "Choose the area where you experienced the problem."
        );

        targetSection.getChildren().addAll(
                targetLabel, typeField, targetHint
        );

       VBox idSection = new VBox(6);

Label idLabel =
        createFormLabel("Related ID or reference *");

ComboBox<String> targetCombo =
        new ComboBox<>();

targetCombo.setMaxWidth(
        Double.MAX_VALUE
);

targetCombo.setPromptText(
        "Select related auction or listing"
);

styleComboBox(
        targetCombo
);

TextField targetField =
        createField(
                "Enter related ID or reference"
);

targetField.setMaxWidth(
        Double.MAX_VALUE
);

Label idHint =
        createHelpText(
                "Select the auction or listing related to this issue."
);

idSection.getChildren().addAll(
        idLabel,
        targetCombo,
        idHint
);

typeField.valueProperty().addListener(
        (observable, oldValue, newValue) -> {

            targetCombo.getItems().clear();
            targetCombo.setValue(null);

            if ("Auction".equalsIgnoreCase(newValue)) {

                List<AuctionModel> auctions =
                        auctionController.getAllAuctions();

                if (auctions != null) {

                    for (AuctionModel auction : auctions) {

                        if (auction == null) {
                            continue;
                        }

                        String auctionId =
                                safe(auction.getAuctionId());

                        String assetName =
                                safe(auction.getAssetName());

                        if (!auctionId.isBlank()) {

                            targetCombo.getItems().add(
                                    auctionId +
                                    " - " +
                                    assetName
                            );
                        }
                    }
                }

                targetCombo.setPromptText(
                        "Select an auction"
                );

                idHint.setText(
                        "Select the auction related to this issue."
                );

            } else if ("Item / Product".equalsIgnoreCase(newValue)) {

                List<ListingModel> listings =
                        listingsController.getAllListings();

                if (listings != null) {

                    for (ListingModel listing : listings) {

                        if (listing == null) {
                            continue;
                        }

                        String listingId =
                                safe(listing.getListingId());

                        String assetName =
                                safe(listing.getAssetName());

                        if (!listingId.isBlank()) {

                            targetCombo.getItems().add(
                                    listingId +
                                    " - " +
                                    assetName
                            );
                        }
                    }
                }

                targetCombo.setPromptText(
                        "Select a listing"
                );

                idHint.setText(
                        "Select the listing related to this issue."
                );
            }
        }
);

        VBox reasonSection = new VBox(6);
        Label reasonLabel = createFormLabel("Reason for reporting *");

        ComboBox<String> reasonField = new ComboBox<>();
        reasonField.getItems().addAll(
                "Auction Issue",
                "Payment Issue",
                "Wrong Product / Listing",
                "Seller / Dealer Issue",
                "Fraud or Suspicious Activity",
                "Account Issue",
                "Other"
        );
        reasonField.setPromptText("Select a reason");
        reasonField.setMaxWidth(Double.MAX_VALUE);
        styleComboBox(reasonField);

        reasonSection.getChildren().addAll(reasonLabel, reasonField);

        VBox descriptionSection = new VBox(6);
        Label descriptionLabel = createFormLabel("Describe the issue *");

        TextArea descriptionField = new TextArea();
        descriptionField.setPromptText(
                "Explain what happened and include any useful details..."
        );
        descriptionField.setPrefRowCount(5);
        descriptionField.setWrapText(true);
        descriptionField.setStyle(
                "-fx-control-inner-background:#140C1C;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-prompt-text-fill:#75687E;" +
                "-fx-font-size:10px;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;"
        );

        Label descriptionHint = createHelpText(
                "Please provide enough information for the support team to understand the problem."
        );

        descriptionSection.getChildren().addAll(
                descriptionLabel, descriptionField, descriptionHint
        );

        Label message = new Label();
        message.setWrapText(true);
        message.setStyle(
                "-fx-text-fill:#FF8792;" +
                "-fx-font-size:9px;" +
                "-fx-font-weight:bold;"
        );

        Button cancel = new Button("Cancel");
        cancel.setPrefHeight(34);
        cancel.setPadding(new Insets(0, 16, 0, 16));
        cancel.setStyle(
                "-fx-background-color:#1A1021;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:7;" +
                "-fx-background-radius:7;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:10px;" +
                "-fx-cursor:hand;"
        );

        Button submit = new Button("Submit Report");
        submit.setPrefHeight(34);
        submit.setPadding(new Insets(0, 18, 0, 18));
        submit.setStyle(
                "-fx-background-color:linear-gradient(to right, #6330AE, #8B4DE2);" +
                "-fx-background-radius:7;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        );

        HBox buttons = new HBox(9, cancel, submit);
        buttons.setAlignment(Pos.CENTER_RIGHT);

        form.getChildren().addAll(
                titleRow,
                targetSection,
                idSection,
                reasonSection,
                descriptionSection,
                message,
                buttons
        );

        StackPane overlay = createOverlay(form);

        cancel.setOnAction(e -> pageRoot.getChildren().remove(overlay));

       submit.setOnAction(e -> {

    message.setText("");

    if (buyerId == null || buyerId.isBlank()) {
        message.setText(
                "Your buyer session is missing. Please log in again and try once more."
        );
        return;
    }

    if (typeField.getValue() == null) {
        message.setText(
                "Please select what your report is about."
        );
        return;
    }

    if (targetCombo.getValue() == null ||
            targetCombo.getValue().isBlank()) {

        message.setText(
                "Please select the related auction or listing."
        );
        return;
    }

    if (reasonField.getValue() == null) {
        message.setText(
                "Please select a reason for the report."
        );
        return;
    }

    if (descriptionField.getText() == null ||
            descriptionField.getText().trim().isBlank()) {

        message.setText(
                "Please describe the issue before submitting."
        );
        return;
    }

    String targetId =
            targetCombo.getValue().trim();

    if (targetId.contains(" - ")) {
        targetId =
                targetId.substring(
                        0,
                        targetId.indexOf(" - ")
                ).trim();
    }

    boolean success = false;

    try {

        success =
                reportController.submitReport(
                        buyerId.trim(),
                        typeField.getValue().trim(),
                        targetId,
                        reasonField.getValue().trim(),
                        descriptionField.getText().trim()
                );

    } catch (Exception ex) {

        ex.printStackTrace();

        message.setText(
                "An error occurred while submitting the report."
        );

        return;
    }

    if (success) {

        pageRoot.getChildren().remove(
                overlay
        );

        refreshReports();

    } else {

        message.setText(
                "We could not submit the report. Please check the selected related ID and try again."
        );
    }
});

        pageRoot.getChildren().add(overlay);
    }

    private Label createFormLabel(String text) {
        Label label = new Label(text);
        label.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;"
        );
        return label;
    }

    private Label createHelpText(String text) {
        Label label = new Label(text);
        label.setStyle(
                "-fx-text-fill:#75687E;" +
                "-fx-font-size:8px;"
        );
        return label;
    }

    private void styleComboBox(ComboBox<String> comboBox) {
        comboBox.setPrefHeight(36);
        comboBox.setStyle(
                "-fx-background-color:#140C1C;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:10px;"
        );

        comboBox.setOnMouseEntered(e -> comboBox.setStyle(
                "-fx-background-color:#1A1021;" +
                "-fx-border-color:" + BORDER_ACTIVE + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:10px;"
        ));

        comboBox.setOnMouseExited(e -> comboBox.setStyle(
                "-fx-background-color:#140C1C;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-font-size:10px;"
        ));
    }

    private void showOverlay(Node content, Button closeButton) {
        StackPane overlay = createOverlay(content);
        closeButton.setOnAction(e -> pageRoot.getChildren().remove(overlay));
        pageRoot.getChildren().add(overlay);
    }

    private StackPane createOverlay(Node content) {
        StackPane overlay = new StackPane(content);
        overlay.setStyle(
                "-fx-background-color:rgba(0,0,0,0.72);"
        );
        return overlay;
    }

    private TextField createField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefHeight(34);
        field.setStyle(
                "-fx-background-color:#140C1C;" +
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-prompt-text-fill:#75687E;" +
                "-fx-font-size:9px;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:6;" +
                "-fx-background-radius:6;"
        );
        return field;
    }

    private String statusStyle(String status) {

        if ("Pending".equalsIgnoreCase(status)) {
            return badgeStyle("#6B4C13", "#F1B43B");
        }

        if (isUnderReview(safe(status))) {
            return badgeStyle("#123B66", "#56A6FF");
        }

        if ("Resolved".equalsIgnoreCase(status)) {
            return badgeStyle("#164A32", "#66D596");
        }

        if ("Rejected".equalsIgnoreCase(status)) {
            return badgeStyle("#5A1C28", "#FF7380");
        }

        return badgeStyle("#33223F", LIGHT_PURPLE);
    }

    private String badgeStyle(String background, String text) {
        return "-fx-background-color:" + background + ";" +
                "-fx-background-radius:4;" +
                "-fx-text-fill:" + text + ";" +
                "-fx-font-size:7px;" +
                "-fx-font-weight:bold;";
    }

    private String displayStatus(String status) {
        if (isUnderReview(safe(status))) {
            return "Under Review";
        }
        return safe(status).isBlank() ? "Pending" : safe(status);
    }

    private String displayReason(String reason) {
        return safe(reason).isBlank() ? "Report" : safe(reason);
    }

    private String getReasonIcon(String reason) {
        String value = safe(reason).toLowerCase();
        if (value.contains("payment") || value.contains("wallet")) return "▣";
        if (value.contains("auction") || value.contains("bid")) return "◆";
        if (value.contains("seller") || value.contains("user")) return "◉";
        if (value.contains("fraud") || value.contains("suspicious")) return "!";
        return "●";
    }

    private String getReasonColor(String reason) {
        String value = safe(reason).toLowerCase();
        if (value.contains("payment") || value.contains("wallet")) return "#F0C14B";
        if (value.contains("auction") || value.contains("bid")) return "#59A9FF";
        if (value.contains("seller") || value.contains("user")) return "#60D495";
        if (value.contains("fraud") || value.contains("suspicious")) return "#FF6D7A";
        return LIGHT_PURPLE;
    }

    private String getReasonBackground(String reason) {
        String value = safe(reason).toLowerCase();
        if (value.contains("payment") || value.contains("wallet")) return "#493716";
        if (value.contains("auction") || value.contains("bid")) return "#173754";
        if (value.contains("seller") || value.contains("user")) return "#153D2B";
        if (value.contains("fraud") || value.contains("suspicious")) return "#4D1D2A";
        return "#302040";
    }

    private String trimText(String value, int max) {
        if (value == null || value.isBlank()) return "No description provided";
        if (value.length() <= max) return value;
        return value.substring(0, max - 3) + "...";
    }

    private String formatShortDate(String value) {
        LocalDateTime date = parseDate(value);
        if (date == null) return "N/A";
        return date.format(DateTimeFormatter.ofPattern("dd MMM yyyy"));
    }

    private String formatShortTime(String value) {
        LocalDateTime date = parseDate(value);
        if (date == null) return "";
        return date.format(DateTimeFormatter.ofPattern("hh:mm a"));
    }

    private String formatDate(String value) {
        LocalDateTime date = parseDate(value);
        if (date == null) return safe(value).isBlank() ? "N/A" : value;
        return date.format(
                DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a")
        );
    }

    private LocalDateTime parseDate(String value) {
        if (value == null || value.isBlank()) return null;
        try {
            return LocalDateTime.parse(value);
        } catch (Exception e) {
            return null;
        }
    }

    private String safe(String value) {
        return value == null ? "" : value;
    }
}