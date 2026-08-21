package com.core2web.view.Admin;

import java.util.List;

import com.core2web.controller.UserController;
import com.core2web.model.UserModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;

import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class Dealers {

   

    private final String DARK = "#18051F";
    private final String CARD = "#0A0D18";
    private final String BORDER = "#292338";
    private final String PURPLE = "#8B2CFF";
    private final String LIGHT_PURPLE = "#B85CFF";
    private final String WHITE = "#FFFFFF";
    private final String GREY = "#AAA6B8";
    UserController userController = new UserController();

    public BorderPane getDealerScene() {

        BorderPane root = new BorderPane();

        root.setStyle(
                "-fx-background-color: " + DARK + ";"
        );

        VBox mainContent = new VBox(18);

        mainContent.setPadding(
                new Insets(25)
        );

        mainContent.setStyle(
                "-fx-background-color: " + DARK + ";"
        );

        HBox tabs = createTabs();
        GridPane statistics = createStatistics();
        HBox mainSection = createMainSection();

        mainContent.getChildren().addAll( tabs, statistics, mainSection);
        ScrollPane scrollPane =new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        scrollPane.setStyle("-fx-background-color: #050711;-fx-background: #050711; -fx-border-color: transparent;");
        root.setCenter(scrollPane);

        return root;
    }

    

    private HBox createTabs() {

        HBox tabs =new HBox();
        tabs.setPrefHeight(48);
        tabs.setAlignment( Pos.CENTER_LEFT);
        tabs.setStyle("-fx-border-color: #292338;-fx-border-width: 0 0 1 0;");
        Label buyers =createTab("Buyers");
        Label dealers =  createTab("Dealers");
        Label pending =createTab("Pending Verification");

        // Default selected tab

        pending.setStyle("-fx-text-fill: #C05CFF; -fx-font-size: 14px;    -fx-padding: 0 22; -fx-border-color: #B52CFF;-fx-border-width: 0 0 2 0;");

        buyers.setOnMouseClicked(e -> {

            buyers.setStyle("-fx-text-fill: white; -fx-font-size: 14px;   -fx-padding: 0 22;  -fx-border-color: #B52CFF;-fx-border-width: 0 0 2 0;");
            dealers.setStyle( getNormalTabStyle());
            pending.setStyle(getNormalTabStyle());
        });

        dealers.setOnMouseClicked(e -> {
            dealers.setStyle("-fx-text-fill: white;-fx-font-size: 14px;  -fx-padding: 0 22;-fx-border-color: #B52CFF; -fx-border-width: 0 0 2 0;");
            buyers.setStyle(getNormalTabStyle());
            pending.setStyle( getNormalTabStyle());
        });

        pending.setOnMouseClicked(e -> {

            pending.setStyle("-fx-text-fill: #C05CFF; -fx-font-size: 14px;-fx-padding: 0 22;-fx-border-color: #B52CFF;-fx-border-width: 0 0 2 0;");

            buyers.setStyle(getNormalTabStyle());

            dealers.setStyle(getNormalTabStyle());
        });

        tabs.getChildren().addAll(   buyers,dealers, pending);

        return tabs;
    }

    private Label createTab(String text) {

        Label label = new Label(text);

        label.setAlignment(Pos.CENTER);

        label.setPrefHeight(48);

        label.setStyle(getNormalTabStyle());

        return label;
    }

    private String getNormalTabStyle() {

        return " -fx-text-fill: white;  -fx-font-size: 14px;-fx-padding: 0 22;-fx-border-color: transparent;";
    }

    private GridPane createStatistics() {

        GridPane grid =
                new GridPane();

        grid.setHgap(15);

        grid.setVgap(15);

        grid.add(
                createStatCard(
                        "Total Dealers",
                        "82",
                        "Registered dealers"
                ),
                1,
                0
        );

        grid.add(
                createStatCard(
                        "Pending Verification",
                        "18",
                        "Dealers awaiting review"
                ),
                2,
                0
        );

        grid.add(
                createStatCard(
                        "Verified Dealers",
                        "64",
                        "Active dealers"
                ),
                3,
                0
        );

        return grid;
    }

    private VBox createStatCard(
            String title,
            String value,
            String subtitle) {

        Label icon =
                new Label("●");

        icon.setStyle("""
                -fx-text-fill: #B52CFF;
                -fx-font-size: 20px;
                """);

        Label titleLabel =
                new Label(title);

        titleLabel.setStyle("""
                -fx-text-fill: #D6D2DE;
                -fx-font-size: 13px;
                """);

        Label valueLabel =
                new Label(value);

        valueLabel.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 27px;
                -fx-font-weight: bold;
                """);

        Label subtitleLabel =
                new Label(subtitle);

        subtitleLabel.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 11px;
                """);

        VBox card =
                new VBox(
                        6,
                        icon,
                        titleLabel,
                        valueLabel,
                        subtitleLabel
                );

        card.setPadding(
                new Insets(15)
        );

        card.setPrefHeight(125);

        card.setStyle("""
                -fx-background-color: #0A0D18;
                -fx-background-radius: 12;
                -fx-border-color: #292338;
                -fx-border-radius: 12;
                """);

        GridPane.setHgrow(
                card,
                Priority.ALWAYS
        );

        return card;
    }

    // =========================================================
    // MAIN SECTION
    // =========================================================

    private HBox createMainSection() {

        VBox tableSection =
                createDealerTable();

        VBox detailsSection =
                createDealerDetails();

        HBox.setHgrow(
                tableSection,
                Priority.ALWAYS
        );

        HBox main =
                new HBox(
                        18,
                        tableSection,
                        detailsSection
                );

        return main;
    }

    // =========================================================
    // TABLE SECTION
    // =========================================================

    private VBox createDealerTable() {

        VBox table =
                new VBox(12);

        table.setPadding(
                new Insets(15)
        );

        table.setStyle("""
                -fx-background-color: #0A0D18;
                -fx-background-radius: 12;
                -fx-border-color: #292338;
                -fx-border-radius: 12;
                """);

        // Search

        TextField search =
                new TextField();

        search.setPromptText(
                "Search by name, email, phone or business..."
        );

        search.setPrefHeight(42);

        search.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: white;
                -fx-prompt-text-fill: #777384;
                -fx-border-color: #30283D;
                -fx-border-radius: 8;
                -fx-background-radius: 8;
                -fx-padding: 0 12;
                """);

        HBox.setHgrow(
                search,
                Priority.ALWAYS
        );

        Label type =
                new Label("All Types  ▼");

        type.setPrefWidth(120);

        type.setAlignment(
                Pos.CENTER
        );

        type.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: #AAA6B8;
                -fx-border-color: #30283D;
                -fx-border-radius: 8;
                -fx-background-radius: 8;
                -fx-padding: 10;
                """);

        Label filter =
                new Label("☷  Filter");

        filter.setPrefWidth(85);

        filter.setAlignment(
                Pos.CENTER
        );

        filter.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: white;
                -fx-border-color: #30283D;
                -fx-border-radius: 8;
                -fx-background-radius: 8;
                """);

        Label refresh =
                new Label("↻");

        refresh.setPrefWidth(48);

        refresh.setAlignment(
                Pos.CENTER
        );

        refresh.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: white;
                -fx-border-color: #30283D;
                -fx-border-radius: 8;
                -fx-background-radius: 8;
                -fx-font-size: 18px;
                """);

        HBox filters =
                new HBox(
                        10,
                        search,
                        type,
                        filter,
                        refresh
                );

        // Header

        HBox header =
                createTableHeader();

        table.getChildren().addAll(
                filters,
                header
        );

        // Dealer rows

        List<UserModel> dealers = userController.getDealers();

        for(UserModel dealer: dealers){
                table.getChildren().addAll(createDealerRow(dealer.getUid(),dealer.getFullName(),dealer.getEmail(),dealer.getPhone(),dealer.getRole(),dealer.getStatus()));

        }
        // Pagination

        HBox pagination =
                createPagination();

        table.getChildren().add(
                pagination
        );

        return table;
    }

    // =========================================================
    // TABLE HEADER
    // =========================================================

    private HBox createTableHeader() {

        Label name =
                new Label("Name / Business");

        Label type =
                new Label("Type");

        Label email =
                new Label("Email / Phone");

        Label date =
                new Label("Submitted On");

        Label status =
                new Label("Status");

        Label action =
                new Label("Action");

        for (Label label :
                new Label[]{
                        name,
                        type,
                        email,
                        date,
                        status,
                        action
                }) {

            label.setStyle("""
                    -fx-text-fill: #AAA6B8;
                    -fx-font-size: 11px;
                    """);
        }

        HBox header =
                new HBox(
                        name,
                        type,
                        email,
                        date,
                        status,
                        action
                );

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        header.setPadding(
                new Insets(12, 10, 12, 10)
        );

        HBox.setHgrow(
                name,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                email,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                date,
                Priority.ALWAYS
        );

        name.setPrefWidth(180);
        type.setPrefWidth(90);
        email.setPrefWidth(180);
        date.setPrefWidth(120);
        status.setPrefWidth(90);
        action.setPrefWidth(60);

        return header;
    }

    // =========================================================
    // DEALER ROW
    // =========================================================

    private HBox createDealerRow(
           String userId,
            String dealerName,
                String email,
            String phone,
            String role,
            String status
            ) {

     

       Label dealerType = new Label(role);

        dealerType.setStyle("""
                -fx-background-color: #24103E;
                -fx-text-fill: #C47CFF;
                -fx-background-radius: 5;
                -fx-padding: 5 9;
                -fx-font-size: 10px;
                """);

        VBox contact =
                new VBox(
                        3,
                        new Label(email),
                        new Label(phone)
                );

        for (var node : contact.getChildren()) {

            ((Label) node).setStyle("""
                    -fx-text-fill: #D6D2DE;
                    -fx-font-size: 11px;
                    """);
        }

        VBox dateBox =
                new VBox(
                      
                        new Label("10:30 AM")
                );

        for (var node : dateBox.getChildren()) {

            ((Label) node).setStyle("""
                    -fx-text-fill: #D6D2DE;
                    -fx-font-size: 11px;
                    """);
        }

       Label status1 = new Label(status);

        status1.setStyle("""
                -fx-background-color: #2B2108;
                -fx-text-fill: #F6B817;
                -fx-background-radius: 5;
                -fx-padding: 6 10;
                -fx-font-size: 10px;
                """);
        Label username = new Label(userId);
        Label eye =
                new Label("◉");

        eye.setAlignment(
                Pos.CENTER
        );

        eye.setPrefSize(
                45,
                36
        );

        eye.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: #C47CFF;
                -fx-border-color: #30283D;
                -fx-border-radius: 7;
                -fx-background-radius: 7;
                -fx-font-size: 15px;
                """);

        HBox row =
                new HBox(
                        username,
                        dealerType,
                        contact,
                        dateBox,
                        status1,
                        eye
                );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setPadding(
                new Insets(8, 10, 8, 10)
        );

       

       

        HBox.setHgrow(
                contact,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                dateBox,
                Priority.ALWAYS
        );

       
        dealerType.setPrefWidth(90);
        contact.setPrefWidth(180);
        dateBox.setPrefWidth(120);
        status1.setPrefWidth(90);
        eye.setPrefWidth(60);

        return row;
    }

    // =========================================================
    // PAGINATION
    // =========================================================

    private HBox createPagination() {

        Label previous =
                new Label("‹");

        Label page1 =
                new Label("1");

        Label page2 =
                new Label("2");

        Label page3 =
                new Label("3");

        Label dots =
                new Label("...");

        Label page8 =
                new Label("8");

        Label next =
                new Label("›");

        page1.setStyle("""
                -fx-background-color: #7020D5;
                -fx-text-fill: white;
                -fx-padding: 9 14;
                -fx-background-radius: 6;
                """);

        for (Label label :
                new Label[]{
                        previous,
                        page2,
                        page3,
                        dots,
                        page8,
                        next
                }) {

            label.setStyle("""
                    -fx-text-fill: #D6D2DE;
                    -fx-padding: 9 12;
                    """);
        }

        HBox pages =
                new HBox(
                        4,
                        previous,
                        page1,
                        page2,
                        page3,
                        dots,
                        page8,
                        next
                );

        pages.setAlignment(
                Pos.CENTER
        );

        return pages;
    }

    // =========================================================
    // DETAILS PANEL
    // =========================================================

    private VBox createDealerDetails() {

        VBox panel =
                new VBox(15);

        panel.setPrefWidth(350);

        panel.setPadding(
                new Insets(20)
        );

        panel.setStyle("""
                -fx-background-color: #0A0D18;
                -fx-background-radius: 12;
                -fx-border-color: #292338;
                -fx-border-radius: 12;
                """);

        // Header

        Label dealerName =
                new Label("Dealer ABC");

        dealerName.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 20px;
                -fx-font-weight: bold;
                """);

        Label close =
                new Label("×");

        close.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 24px;
                """);

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        HBox heading =
                new HBox(
                        dealerName,
                        spacer,
                        close
                );

        heading.setAlignment(
                Pos.CENTER_LEFT
        );

        Label verification =
                new Label(
                        "Pending Verification"
                );

        verification.setStyle("""
                -fx-background-color: #2B2108;
                -fx-text-fill: #F6B817;
                -fx-background-radius: 5;
                -fx-padding: 6 10;
                -fx-font-size: 11px;
                """);

        Label submitted =
                new Label(
                        "Submitted on 18 May 2025, 10:30 AM"
                );

        submitted.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 11px;
                """);

        HBox tabs =
                new HBox(25);

        Label details =
                new Label("Details");

        Label documents =
                new Label("Documents");

        details.setStyle("""
                -fx-text-fill: #C05CFF;
                -fx-font-size: 13px;
                -fx-font-weight: bold;
                -fx-padding: 10 0;
                -fx-border-color: #B52CFF;
                -fx-border-width: 0 0 2 0;
                """);

        documents.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 13px;
                -fx-padding: 10 0;
                """);

        tabs.getChildren().addAll(
                details,
                documents
        );

        Label businessTitle =
                sectionTitle(
                        "Business Information"
                );

        VBox information =
                new VBox(
                        12,
                        informationItem(
                                "Business Name",
                                "ABC Motors"
                        ),
                        informationItem(
                                "Owner Name",
                                "Rohan Mehta"
                        ),
                        informationItem(
                                "Email",
                                "abc@motors.com"
                        ),
                        informationItem(
                                "Phone",
                                "9876543210"
                        ),
                        informationItem(
                                "Business Address",
                                "123, MG Road, Mumbai,\nMaharashtra - 400001"
                        ),
                        informationItem(
                                "GST Number",
                                "27ABCDE1234F1Z5"
                        ),
                        informationItem(
                                "Business Type",
                                "Individual"
                        )
                );

        Label aboutTitle =
                sectionTitle(
                        "About Business"
                );

        Label about =
                new Label(
                        "We deal in pre-owned and new vehicles.\n" +
                        "Trusted by 1000+ customers."
                );

        about.setWrapText(true);

        about.setStyle("""
                -fx-text-fill: #AAA6B8;
                -fx-font-size: 12px;
                """);

        Label noteTitle =
                sectionTitle(
                        "Verification Note"
                );

        TextField note =
                new TextField();

        note.setPromptText(
                "Add a note about verification..."
        );

        note.setPrefHeight(55);

        note.setStyle("""
                -fx-background-color: #080B14;
                -fx-text-fill: white;
                -fx-prompt-text-fill: #777384;
                -fx-border-color: #30283D;
                -fx-border-radius: 8;
                -fx-background-radius: 8;
                -fx-padding: 10;
                """);

        Region bottomSpacer =
                new Region();

        VBox.setVgrow(
                bottomSpacer,
                Priority.ALWAYS
        );

        Label reject =
                new Label("✕  Reject");

        reject.setAlignment(
                Pos.CENTER
        );

        reject.setPrefHeight(45);

        reject.setStyle("""
                -fx-background-color: transparent;
                -fx-text-fill: #FF3B4B;
                -fx-border-color: #FF3B4B;
                -fx-border-radius: 7;
                -fx-background-radius: 7;
                -fx-font-size: 12px;
                -fx-font-weight: bold;
                """);

        Label verify =
                new Label("Verify Dealer  ✓");

        verify.setAlignment(
                Pos.CENTER
        );

        verify.setPrefHeight(45);

        verify.setStyle("""
                -fx-background-color: #7020D5;
                -fx-text-fill: white;
                -fx-background-radius: 7;
                -fx-font-size: 12px;
                -fx-font-weight: bold;
                """);

        HBox buttons =
                new HBox(
                        12,
                        reject,
                        verify
                );

        HBox.setHgrow(
                reject,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                verify,
                Priority.ALWAYS
        );

        panel.getChildren().addAll(
                heading,
                verification,
                submitted,
                tabs,
                businessTitle,
                information,
                aboutTitle,
                about,
                noteTitle,
                note,
                bottomSpacer,
                buttons
        );

        return panel;
    }

    // =========================================================
    // DETAILS HELPERS
    // =========================================================

    private Label sectionTitle(String text) {

        Label label =
                new Label(text);

        label.setStyle("""
                -fx-text-fill: white;
                -fx-font-size: 14px;
                -fx-font-weight: bold;
                """);

        return label;
    }

    private VBox informationItem(
            String title,
            String value) {

        Label titleLabel =
                new Label(title);

        titleLabel.setStyle("""
                -fx-text-fill: #777384;
                -fx-font-size: 10px;
                """);

        Label valueLabel =
                new Label(value);

        valueLabel.setWrapText(true);

        valueLabel.setStyle("""
                -fx-text-fill: #E5E2EA;
                -fx-font-size: 12px;
                """);

        return new VBox(
                2,
                titleLabel,
                valueLabel
        );
    }
}