package com.core2web.view.Admin;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class Reports {

    

    private final String DARK = "#050711";
    private final String CARD = "#0A0D18";
    private final String BORDER = "#292338";
    private final String PURPLE = "#8B2CFF";
    private final String LIGHT_PURPLE = "#C05CFF";
    private final String WHITE = "#FFFFFF";
    private final String GREY = "#AAA6B8";

    public BorderPane getReportScene() {

        BorderPane root = new BorderPane();

        root.setStyle(
                "-fx-background-color: " + DARK + ";"
        );

        VBox mainContent = new VBox(14);

        mainContent.setPadding(
                new Insets(22)
        );

        mainContent.setStyle(
                "-fx-background-color: " + DARK + ";"
        );


        HBox topBar = createTopBar();


       

        HBox tabs = createTabs();


        HBox reportArea = createReportArea();

        mainContent.getChildren().addAll(
                topBar,
                tabs,
                reportArea
        );

        ScrollPane scrollPane =
                new ScrollPane(mainContent);

        scrollPane.setFitToWidth(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setStyle("""
                -fx-background-color: #050711;
                -fx-background: #050711;
                -fx-border-color: transparent;
                """);

        root.setCenter(scrollPane);


        return root;
    }

    private HBox createTopBar() {
         VBox pageHeading = createPageHeading();

        TextField search =
                new TextField();

        search.setPromptText(
                "Search anything..."
        );

        search.setPrefWidth(340);
        search.setPrefHeight(44);

        search.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: white;
                -fx-prompt-text-fill: #777384;
                -fx-border-color: #30283D;
                -fx-border-radius: 9;
                -fx-background-radius: 9;
                -fx-padding: 0 15;
                -fx-font-size: 13px;
                """);

        Region spacer = new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label notification =
                new Label("♧");

        notification.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 25px;
                """);

        Label count =
                new Label("4");

        count.setStyle("""
                -fx-background-color: #8B2CFF;
                -fx-text-fill: white;
                -fx-font-size: 10px;
                -fx-font-weight: bold;
                -fx-background-radius: 20;
                -fx-padding: 3 6;
                """);

        HBox notificationBox =
                new HBox(
                        notification,
                        count
                );

        notificationBox.setAlignment(
                Pos.TOP_RIGHT
        );

        Label avatar =
                new Label("A");

        avatar.setPrefSize(44, 44);

        avatar.setAlignment(
                Pos.CENTER
        );

        avatar.setStyle("""
                -fx-background-color: #39245A;
                -fx-text-fill: white;
                -fx-background-radius: 50;
                -fx-font-size: 18px;
                """);

        Label admin =
                new Label("Admin");

        admin.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-font-weight: bold;
                """);

        Label role =
                new Label("Super Administrator");

        role.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 11px;
                """);

        VBox adminInfo =
                new VBox(
                        2,
                        admin,
                        role
                );

        HBox adminBox =
                new HBox(
                        10,
                        avatar,
                        adminInfo
                );

        adminBox.setAlignment(
                Pos.CENTER_LEFT
        );

        Label arrow =
                new Label("⌄");

        arrow.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 18px;
                """);

        HBox right =
                new HBox(
                        22,
                        search,
                        notificationBox,
                        adminBox,
                        arrow
                );

        right.setAlignment(
                Pos.CENTER_RIGHT
        );

        HBox top =
                new HBox(
                        pageHeading,
                        spacer,
                        right
                );

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        return top;
    }

    private VBox createPageHeading() {

        Label title =
                new Label("Reports & Disputes");

        title.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 26px;
                -fx-font-weight: bold;
                """);

        Label subtitle =
                new Label(
                        "Manage reports and disputes"
                );

        subtitle.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 12px;
                """);

        return new VBox(
                3,
                title,
                subtitle
        );
    }


    private HBox createTabs() {

        HBox tabs =
                new HBox();

        tabs.setPrefHeight(40);

        tabs.setAlignment(
                Pos.CENTER_LEFT
        );

        tabs.setStyle("""
                -fx-background-color: #0A0D18;
                -fx-border-color: #292338;
                -fx-border-radius: 8 8 0 0;
                -fx-background-radius: 8 8 0 0;
                """);

        Label disputes =
                createTab(
                        "Disputes",
                        true
                );

        Label listings =
                createTab(
                        "Reported Listings",
                        false
                );

        Label users =
                createTab(
                        "Reported Users",
                        false
                );

        disputes.setOnMouseClicked(e ->
                selectTab(
                        disputes,
                        listings,
                        users
                )
        );

        listings.setOnMouseClicked(e ->
                selectTab(
                        listings,
                        disputes,
                        users
                )
        );

        users.setOnMouseClicked(e ->
                selectTab(
                        users,
                        disputes,
                        listings
                )
        );

        tabs.getChildren().addAll(
                disputes,
                listings,
                users
        );

        return tabs;
    }

    private Label createTab(
            String text,
            boolean selected) {

        Label tab =
                new Label(text);

        tab.setPrefHeight(40);

        tab.setAlignment(
                Pos.CENTER
        );

        if (selected) {

            tab.setStyle("""
                    -fx-background-color: #35105C;
                    -fx-text-fill: #C05CFF;
                    -fx-font-size: 11px;
                    -fx-padding: 0 15;
                    -fx-border-color: #8B2CFF;
                    -fx-border-width: 0 0 2 0;
                    """);

        } else {

            tab.setStyle("""
                    -fx-background-color: transparent;
                    -fx-text-fill: #D6D2DE;
                    -fx-font-size: 11px;
                    -fx-padding: 0 15;
                    """);
        }

        return tab;
    }

    private void selectTab(
            Label selected,
            Label... others) {

        selected.setStyle("""
                -fx-background-color: #35105C;
                -fx-text-fill: #C05CFF;
                -fx-font-size: 11px;
                -fx-padding: 0 15;
                -fx-border-color: #8B2CFF;
                -fx-border-width: 0 0 2 0;
                """);

        for (Label other : others) {

            other.setStyle("""
                    -fx-background-color: transparent;
                    -fx-text-fill: #D6D2DE;
                    -fx-font-size: 11px;
                    -fx-padding: 0 15;
                    -fx-border-color: transparent;
                    """);
        }
    }

    private HBox createReportArea() {

        VBox reportList =
                createReportList();

        VBox reportDetails =
                createReportDetails();

        HBox.setHgrow(
                reportList,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                reportDetails,
                Priority.ALWAYS
        );

        HBox area =
                new HBox(
                        12,
                        reportList,
                        reportDetails
                );

        area.setPrefHeight(620);

        return area;
    }

    private VBox createReportList() {

        VBox list =
                new VBox(8);

        list.setPrefWidth(330);

        list.setPadding(
                new Insets(12)
        );

        list.setStyle("""
                -fx-background-color: #0A0D18;
                -fx-background-radius: 8;
                -fx-border-color: #292338;
                -fx-border-radius: 8;
                """);

        TextField search =
                new TextField();

        search.setPromptText(
                "Search by report ID or keyword..."
        );

        search.setPrefHeight(36);

        search.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: white;
                -fx-prompt-text-fill: #777384;
                -fx-border-color: #30283D;
                -fx-border-radius: 7;
                -fx-background-radius: 7;
                -fx-padding: 0 10;
                -fx-font-size: 10px;
                """);

        list.getChildren().add(
                search
        );

        list.getChildren().add(
                createReportItem(
                        "REPORT #1024",
                        "73 minutes ago · Dealer XYZ",
                        "High",
                        true
                )
        );

        list.getChildren().add(
                createReportItem(
                        "REPORT #1023",
                        "16 hours ago · Listing #4587",
                        "Medium",
                        false
                )
        );

        list.getChildren().add(
                createReportItem(
                        "REPORT #1022",
                        "19 hours ago · Dealer ABC",
                        "High",
                        false
                )
        );

        list.getChildren().add(
                createReportItem(
                        "REPORT #1021",
                        "16 hours ago · Listing #4521",
                        "Low",
                        false
                )
        );

        list.getChildren().add(
                createReportItem(
                        "REPORT #1020",
                        "16 minutes ago · User · Rohan",
                        "Medium",
                        false
                )
        );

        Region spacer = new Region();

        VBox.setVgrow(
                spacer,
                Priority.ALWAYS
        );

        list.getChildren().add(
                spacer
        );

        list.getChildren().add(
                createPagination()
        );

        return list;
    }


    private HBox createReportItem(
            String reportId,
            String details,
            String priority,
            boolean selected) {

        Label id =
                new Label(reportId);

        id.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 10px;
                -fx-font-weight: bold;
                """);

        Label detail =
                new Label(details);

        detail.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 9px;
                """);

        VBox text =
                new VBox(
                        4,
                        id,
                        detail
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label priorityLabel =
                new Label(priority);

        if (priority.equals("High")) {

            priorityLabel.setStyle("""
                    -fx-background-color: #3A1020;
                    -fx-text-fill: #FF4B68;
                    -fx-background-radius: 5;
                    -fx-padding: 3 7;
                    -fx-font-size: 8px;
                    """);

        } else if (priority.equals("Medium")) {

            priorityLabel.setStyle("""
                    -fx-background-color: #3A2A08;
                    -fx-text-fill: #F2B51D;
                    -fx-background-radius: 5;
                    -fx-padding: 3 7;
                    -fx-font-size: 8px;
                    """);

        } else {

            priorityLabel.setStyle("""
                    -fx-background-color: #0C301C;
                    -fx-text-fill: #35D978;
                    -fx-background-radius: 5;
                    -fx-padding: 3 7;
                    -fx-font-size: 8px;
                    """);
        }

        HBox item =
                new HBox(
                        text,
                        spacer,
                        priorityLabel
                );

        item.setAlignment(
                Pos.CENTER_LEFT
        );

        item.setPadding(
                new Insets(9)
        );

        if (selected) {

            item.setStyle("""
                    -fx-background-color: #321052;
                    -fx-border-color: #8B2CFF;
                    -fx-border-radius: 6;
                    -fx-background-radius: 6;
                    """);

        } else {

            item.setStyle("""
                    -fx-background-color: transparent;
                    -fx-border-color: transparent transparent #292338 transparent;
                    -fx-border-width: 0 0 1 0;
                    """);
        }

        return item;
    }

    private HBox createPagination() {

        Label previous =
                new Label("‹");

        Label page1 =
                new Label("1");

        Label page2 =
                new Label("2");

        Label page3 =
                new Label("3");

        Label next =
                new Label("›");

        page1.setStyle("""
                -fx-background-color: #7020D5;
                -fx-text-fill: white;
                -fx-padding: 6 10;
                -fx-background-radius: 5;
                """);

        for (Label label :
                new Label[]{
                        previous,
                        page2,
                        page3,
                        next
                }) {

            label.setStyle("""
                    -fx-text-fill: #D6D2DE;
                    -fx-padding: 6 9;
                    """);
        }

        HBox pages =
                new HBox(
                        3,
                        previous,
                        page1,
                        page2,
                        page3,
                        next
                );

        pages.setAlignment(
                Pos.CENTER
        );

        return pages;
    }


    private VBox createReportDetails() {

        VBox details =
                new VBox(12);

        details.setPadding(
                new Insets(18)
        );

        details.setStyle("""
                -fx-background-color: #0A0D18;
                -fx-background-radius: 8;
                -fx-border-color: #292338;
                -fx-border-radius: 8;
                """);


        Label title =
                new Label("REPORT #1024");

        title.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 15px;
                -fx-font-weight: bold;
                """);

        Label priority =
                new Label("High Priority");

        priority.setStyle("""
                -fx-background-color: #3A1020;
                -fx-text-fill: #FF4B68;
                -fx-background-radius: 5;
                -fx-padding: 5 9;
                -fx-font-size: 8px;
                """);

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        HBox header =
                new HBox(
                        title,
                        spacer,
                        priority
                );

        header.setAlignment(
                Pos.CENTER_LEFT
        );


        HBox people =
                new HBox(
                        70,
                        createPerson(
                                "Reported by",
                                "Buyer",
                                "Amit Sharma (Buyer)"
                        ),
                        createPerson(
                                "Against",
                                "Dealer",
                                "xyz@autos.com"
                        )
                );


        Label reasonTitle =
                createSectionTitle(
                        "Reason"
                );

        Label reason =
                createBodyText(
                        "Misleading asset information"
                );

        Label descriptionTitle =
                createSectionTitle(
                        "Description"
                );

        Label description =
                createBodyText(
                        "The dealer has provided incorrect information " +
                        "about the vehicle condition and history."
                );

        description.setWrapText(true);

        Label evidenceTitle =
                createSectionTitle(
                        "Evidence"
                );

        HBox evidence =
                createEvidence();


        Label reportedOn =
                createBodyText(
                        "Reported On\n18 May 2025, 11:20 AM"
                );


        Region bottomSpacer =
                new Region();

        VBox.setVgrow(
                bottomSpacer,
                Priority.ALWAYS
        );

        Label dismiss =
                new Label("Dismiss");

        dismiss.setPrefWidth(100);
        dismiss.setPrefHeight(36);

        dismiss.setAlignment(
                Pos.CENTER
        );

        dismiss.setStyle("""
                -fx-background-color: transparent;
                -fx-text-fill: white;
                -fx-border-color: #4A4554;
                -fx-border-radius: 6;
                -fx-background-radius: 6;
                -fx-font-size: 10px;
                """);

        Label takeAction =
                new Label("Take Action");

        takeAction.setPrefWidth(140);
        takeAction.setPrefHeight(36);

        takeAction.setAlignment(
                Pos.CENTER
        );

        takeAction.setStyle("""
                -fx-background-color: #7020D5;
                -fx-text-fill: white;
                -fx-background-radius: 6;
                -fx-font-size: 10px;
                -fx-font-weight: bold;
                """);

        HBox buttons =
                new HBox(
                        10,
                        dismiss,
                        takeAction
                );

        buttons.setAlignment(
                Pos.CENTER_RIGHT
        );

        details.getChildren().addAll(
                header,
                people,
                reasonTitle,
                reason,
                descriptionTitle,
                description,
                evidenceTitle,
                evidence,
                reportedOn,
                bottomSpacer,
                buttons
        );

        HBox.setHgrow(
                details,
                Priority.ALWAYS
        );

        return details;
    }


    private VBox createPerson(
            String heading,
            String type,
            String name) {

        Label headingLabel =
                new Label(heading);

        headingLabel.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 9px;
                """);

        Label icon =
                new Label(
                        type.equals("Buyer")
                                ? "●"
                                : "◆"
                );

        icon.setPrefSize(
                28,
                28
        );

        icon.setAlignment(
                Pos.CENTER
        );

        icon.setStyle("""
                -fx-background-color: #30233D;
                -fx-text-fill: #C05CFF;
                -fx-background-radius: 50;
                -fx-font-size: 10px;
                """);

        Label nameLabel =
                new Label(name);

        nameLabel.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 10px;
                """);

        HBox person =
                new HBox(
                        8,
                        icon,
                        nameLabel
                );

        person.setAlignment(
                Pos.CENTER_LEFT
        );

        return new VBox(
                5,
                headingLabel,
                person
        );
    }


    private HBox createEvidence() {

        HBox evidence =
                new HBox(10);

        evidence.getChildren().addAll(
                createEvidenceBox("IMG"),
                createEvidenceBox("DOC"),
                createEvidenceBox("DOC"),
                createEvidenceBox("+2")
        );

        return evidence;
    }

    private StackPane createEvidenceBox(
            String text) {

        StackPane box =
                new StackPane();

        box.setPrefSize(
                70,
                50
        );

        box.setStyle("""
                -fx-background-color: #111421;
                -fx-border-color: #30283D;
                -fx-border-radius: 6;
                -fx-background-radius: 6;
                """);

        Label label =
                new Label(text);

        label.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 9px;
                """);

        box.getChildren().add(
                label
        );

        return box;
    }


    private Label createSectionTitle(
            String text) {

        Label label =
                new Label(text);

        label.setStyle("""
                -fx-text-fill: #D6D2DE;
                -fx-font-size: 10px;
                -fx-font-weight: bold;
                """);

        return label;
    }

    private Label createBodyText(
            String text) {

        Label label =
                new Label(text);

        label.setStyle("""
                -fx-text-fill: #D6D2DE;
                -fx-font-size: 10px;
                """);

        return label;
    }
}