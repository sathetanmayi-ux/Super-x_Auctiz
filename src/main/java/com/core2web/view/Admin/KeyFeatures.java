package com.core2web.view.admin;

import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.TextAlignment;
import javafx.util.Duration;

import java.io.InputStream;

public class KeyFeatures {

    private static final String BG = "#080A12";
    private static final String BG_2 = "#0B0918";

    private static final String PURPLE = "#9D6BFF";
    private static final String LIGHT_PURPLE = "#BE9AFF";
    private static final String WHITE = "#F4F2F7";
    private static final String TEXT = "#AEB1BC";

    private static final String MISSION_IMAGE =
            "/assets/Images/mission.png";

    private static final String VISION_IMAGE =
            "/assets/Images/vision_eye.png";

    private static final String HAMMER_IMAGE =
            "/assets/Images/auctiz_hammer.png";

    private static final String SHIELD_IMAGE =
            "/assets/Images/trusted_shield.png";

    private static final String REALTIME_IMAGE =
            "/assets/Images/realtime_auctions.png";

    private static final String DISCOVER_IMAGE =
            "/assets/Images/discover.png";

    private static final String SHASHI_SIR_IMAGE =
            "/assets/Images/SashiSir.png";

    private static final String CORE2WEB_LOGO =
            "/assets/Images/Logo.png";

    private VBox selectedAdvantageCard = null;

    public ScrollPane createPage() {

        VBox mainContent = new VBox();
        mainContent.setFillWidth(true);

        mainContent.setStyle(
                "-fx-background-color: linear-gradient(to bottom, "
                        + BG + ", " + BG_2 + ", " + BG + ");"
        );

       
        mainContent.getChildren().addAll(

                createHeroSection(),

                createThanksHeroSection(),

                createProjectInfoSection(),
                createTeamInfoSection(),

                createPeopleThanksSection(),

                createTeamMembersSection(),

                createAboutSection(),
                createAdvantageSection(),
                createStatsSection(),
                createMissionVisionSection(),

                createFooter()
        );

        ScrollPane scrollPane = new ScrollPane(mainContent);

        scrollPane.setFitToWidth(true);
        scrollPane.setPannable(true);

        scrollPane.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scrollPane.setVbarPolicy(
                ScrollPane.ScrollBarPolicy.AS_NEEDED
        );

        scrollPane.setStyle(
                "-fx-background: " + BG + ";"
                        + "-fx-background-color: " + BG + ";"
                        + "-fx-border-color: transparent;"
        );

        return scrollPane;
    }

    private StackPane createHeroSection() {

        StackPane section = new StackPane();

        section.setPadding(
                new Insets(65, 60, 55, 60)
        );

        section.setMinHeight(390);

        VBox content = new VBox(18);
        content.setAlignment(Pos.CENTER);

        Label tag = createSectionTag(
                "WELCOME TO AUCTIZ"
        );

        VBox titleBox = new VBox(0);
        titleBox.setAlignment(Pos.CENTER);

        Label titleWhite = new Label(
                "More Than an Auction."
        );

        titleWhite.setWrapText(true);
        titleWhite.setTextAlignment(
                TextAlignment.CENTER
        );

        titleWhite.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 46px;"
                        + "-fx-font-weight: bold;"
        );

        Label titlePurple = new Label(
                "A Better Way to Win."
        );

        titlePurple.setWrapText(true);
        titlePurple.setTextAlignment(
                TextAlignment.CENTER
        );

        titlePurple.setStyle(
                "-fx-text-fill: " + LIGHT_PURPLE + ";"
                        + "-fx-font-size: 46px;"
                        + "-fx-font-weight: bold;"
        );

        titleBox.getChildren().addAll(
                titleWhite,
                titlePurple
        );

        Separator titleLine = createDivider();
        titleLine.setPrefWidth(90);

        Label description = new Label(
                "Auctiz is a modern auction platform designed to make "
                        + "bidding simple, secure and exciting. Discover "
                        + "unique opportunities and experience every auction "
                        + "with confidence."
        );

        description.setWrapText(true);
        description.setMaxWidth(760);

        description.setTextAlignment(
                TextAlignment.CENTER
        );

        description.setStyle(
                "-fx-text-fill: " + TEXT + ";"
                        + "-fx-font-size: 16px;"
                        + "-fx-line-spacing: 6px;"
        );

        HBox buttons = new HBox(15);

        buttons.setAlignment(Pos.CENTER);

        Button explore =
                createPurpleButton("Explore Auctions");

        Button learnMore =
                createOutlineButton("Learn More");

        buttons.getChildren().addAll(
                explore,
                learnMore
        );

        content.getChildren().addAll(
                tag,
                titleBox,
                titleLine,
                description,
                buttons
        );

        section.getChildren().add(content);

        return section;
    }

   

    private VBox createThanksHeroSection() {

        VBox section = new VBox(20);

        section.setAlignment(
                Pos.CENTER
        );

        section.setPadding(
                new Insets(45, 65, 45, 65)
        );

        Label tag = createSectionTag(
                "ABOUT US"
        );

        Label title = new Label(
                "Thanks to Shashi Sir & Core2Web"
        );

        title.setWrapText(true);
        title.setTextAlignment(
                TextAlignment.CENTER
        );

        title.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 42px;"
                        + "-fx-font-weight: bold;"
        );

        Label description = new Label(
                "For their constant support, guidance and for providing us "
                        + "with this amazing opportunity to learn and work on "
                        + "real-world projects."
        );

        description.setWrapText(true);
        description.setMaxWidth(760);

        description.setTextAlignment(
                TextAlignment.CENTER
        );

        description.setStyle(
                "-fx-text-fill: " + TEXT + ";"
                        + "-fx-font-size: 15px;"
                        + "-fx-line-spacing: 5px;"
        );

        HBox thanksCards = new HBox(28);

        thanksCards.setAlignment(
                Pos.CENTER
        );

        thanksCards.setMaxWidth(1100);

        VBox core2WebCard =
                createCore2WebCard();

        VBox shashiCard =
                createShashiCard();

        HBox.setHgrow(
                core2WebCard,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                shashiCard,
                Priority.ALWAYS
        );

        thanksCards.getChildren().addAll(
                core2WebCard,
                shashiCard
        );

        section.getChildren().addAll(
                tag,
                title,
                description,
                thanksCards
        );

        return section;
    }

    private VBox createCore2WebCard() {

        HBox content = new HBox(24);

        content.setAlignment(
                Pos.CENTER_LEFT
        );

        StackPane imageBox = new StackPane();

        imageBox.setMinSize(
                260,
                180
        );

        imageBox.setPrefSize(
                260,
                180
        );

        imageBox.setMaxSize(
                260,
                180
        );

        ImageView logo =
                loadImage(
                        CORE2WEB_LOGO,
                        240,
                        155
                );

        if (logo.getImage() != null) {

            imageBox.getChildren().add(
                    logo
            );

        } else {

            Label fallback =
                    new Label("Core2Web");

            fallback.setStyle(
                    "-fx-text-fill: " + WHITE + ";"
                            + "-fx-font-size: 30px;"
                            + "-fx-font-weight: bold;"
            );

            imageBox.getChildren().add(
                    fallback
            );
        }

        VBox text = new VBox(9);

        text.setAlignment(
                Pos.CENTER_LEFT
        );

        Label tag =
                createSectionTag("CORE2WEB");

        Label coreTitle =
                new Label(
                        "A Special Thanks to Core2Web"
                );

        coreTitle.setWrapText(true);

        coreTitle.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 23px;"
                        + "-fx-font-weight: bold;"
        );

        Label coreSubtitle =
                new Label(
                        "Learn • Build • Grow"
                );

        coreSubtitle.setStyle(
                "-fx-text-fill: " + TEXT + ";"
                        + "-fx-font-size: 14px;"
        );

        text.getChildren().addAll(
                tag,
                coreTitle,
                coreSubtitle
        );

        HBox.setHgrow(
                text,
                Priority.ALWAYS
        );

        content.getChildren().addAll(
                imageBox,
                text
        );

        VBox card = createInfoCard(
                content
        );

        card.setMinHeight(225);

        return card;
    }

    private VBox createShashiCard() {

        HBox content = new HBox(24);

        content.setAlignment(
                Pos.CENTER_LEFT
        );

        StackPane imageBox = new StackPane();

        imageBox.setMinSize(
                180,
                220
        );

        imageBox.setPrefSize(
                180,
                220
        );

        imageBox.setMaxSize(
                180,
                220
        );

        ImageView image =
                loadImage(
                        SHASHI_SIR_IMAGE,
                        175,
                        210
                );

        if (image.getImage() != null) {

            imageBox.getChildren().add(
                    image
            );

        } else {

            Label fallback =
                    new Label("Shashi Sir");

            fallback.setStyle(
                    "-fx-text-fill: " + WHITE + ";"
                            + "-fx-font-size: 28px;"
                            + "-fx-font-weight: bold;"
            );

            imageBox.getChildren().add(
                    fallback
            );
        }

        VBox text = new VBox(9);

        text.setAlignment(
                Pos.CENTER_LEFT
        );

        Label tag =
                createSectionTag(
                        "SPECIAL THANKS"
                );

        Label name =
                new Label("Shashi Sir");

        name.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 27px;"
                        + "-fx-font-weight: bold;"
        );

        Label role =
                new Label("Core2Web");

        role.setStyle(
                "-fx-text-fill: " + TEXT + ";"
                        + "-fx-font-size: 14px;"
        );

        Label thanks =
                new Label(
                        "Thank you for believing in us!"
                );

        thanks.setWrapText(true);

        thanks.setStyle(
                "-fx-text-fill: " + LIGHT_PURPLE + ";"
                        + "-fx-font-size: 16px;"
                        + "-fx-font-style: italic;"
        );

        text.getChildren().addAll(
                tag,
                name,
                role,
                thanks
        );

        HBox.setHgrow(
                text,
                Priority.ALWAYS
        );

        content.getChildren().addAll(
                imageBox,
                text
        );

        VBox card = createInfoCard(
                content
        );

        card.setMinHeight(225);

        return card;
    }

    private VBox createInfoCard(
            HBox content) {

        VBox card = new VBox();

        card.setPadding(
                new Insets(20)
        );

        card.setStyle(
                "-fx-background-color: rgba(255,255,255,0.012);"
                        + "-fx-border-color: rgba(157,107,255,0.45);"
                        + "-fx-border-width: 1.1;"
                        + "-fx-background-radius: 22;"
                        + "-fx-border-radius: 22;"
        );

        card.getChildren().add(
                content
        );

        return card;
    }

  
    private VBox createProjectInfoSection() {

        VBox section = new VBox();

        section.setAlignment(
                Pos.CENTER
        );

        section.setPadding(
                new Insets(35, 90, 30, 90)
        );

        HBox content = new HBox(50);

        content.setAlignment(
                Pos.CENTER
        );

        content.setMaxWidth(1050);

        VBox heading = new VBox(11);

        heading.setAlignment(
                Pos.CENTER_LEFT
        );

        heading.setMinWidth(300);

        Label tag =
                createSectionTag("PROJECT");

        Label title =
                new Label(
                        "Project\nDescription"
                );

        title.setWrapText(true);

        title.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 31px;"
                        + "-fx-font-weight: bold;"
        );

        Separator line =
                createDivider();

      

        heading.getChildren().addAll(
                tag,
                title,
                line
        );

        VBox descriptionBox =
                new VBox();

        descriptionBox.setAlignment(
                Pos.CENTER_LEFT
        );

        HBox.setHgrow(
                descriptionBox,
                Priority.ALWAYS
        );

        Label description =
                new Label(
                        "Auctiz is an online auction platform designed to make "
                                + "buying and selling simple, transparent and exciting. "
                                + "It allows users to discover unique items, place bids "
                                + "in real-time and experience a secure and seamless "
                                + "auction process. This project helped us apply our "
                                + "skills, learn new technologies and understand "
                                + "real-world software development."
                );

        description.setWrapText(true);

        description.setMaxWidth(650);

        description.setStyle(
                "-fx-text-fill: " + TEXT + ";"
                        + "-fx-font-size: 15px;"
                        + "-fx-line-spacing: 7px;"
        );

        descriptionBox.getChildren().add(
                description
        );

        content.getChildren().addAll(
                heading,
                descriptionBox
        );

        section.getChildren().add(
                content
        );

        return section;
    }

    private VBox createTeamInfoSection() {

        VBox section = new VBox();

        section.setAlignment(
                Pos.CENTER
        );

        section.setPadding(
                new Insets(25, 100, 35, 100)
        );

        HBox content = new HBox(50);

        content.setAlignment(
                Pos.CENTER
        );

        content.setMaxWidth(1000);

        VBox heading = new VBox(10);

        heading.setAlignment(
                Pos.CENTER_LEFT
        );

        heading.setMinWidth(280);

        Label tag =
                createSectionTag("OUR TEAM");

        Label title =
                new Label("Team Info");

        title.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 30px;"
                        + "-fx-font-weight: bold;"
        );

        Separator line =
                createDivider();

       
        heading.getChildren().addAll(
                tag,
                title,
                line
        );

        Label description =
                new Label(
                        "A passionate group of learners who worked together "
                                + "to build Auctiz."
                );

        description.setWrapText(true);

        description.setMaxWidth(560);

        description.setStyle(
                "-fx-text-fill: " + TEXT + ";"
                        + "-fx-font-size: 16px;"
                        + "-fx-line-spacing: 6px;"
        );

        HBox.setHgrow(
                description,
                Priority.ALWAYS
        );

        content.getChildren().addAll(
                heading,
                description
        );

        section.getChildren().add(
                content
        );

        return section;
    }

    // =========================================================
    // PEOPLE THANKS
    // Same order, each group is horizontal.
    // =========================================================

    private VBox createPeopleThanksSection() {

        VBox section = new VBox(14);

        section.setAlignment(
                Pos.CENTER
        );

        section.setPadding(
                new Insets(25, 70, 50, 70)
        );

        VBox instructors =
                createPeopleSection(
                        "INSTRUCTORS",
                        "Thanks to Instructors",
                        "For their valuable guidance, support "
                                + "and constant motivation.",
                        "Sachin Sir",
                        "Pramod Sir",
                        "Akshay Sir"
                );

        VBox superMentors =
                createPeopleSection(
                        "SUPER MENTORS",
                        "Thanks to Super Mentors",
                        "For their continuous support, feedback "
                                + "and encouragement.",
                        "Shiv Sir",
                        "Subodh Sir"
                );

        VBox mentors =
                createPeopleSection(
                        "MENTORS",
                        "Thanks to Mentors",
                        "For their guidance, support and motivation.",
                        "Manasi",
                        "Dhanashree",
                        "Sumit"
                );

        VBox teamLead =
                createPeopleSection(
                        "TEAM LEAD",
                        "Thanks to Team Lead",
                        "For guidance, coordination and support "
                                + "throughout the project.",
                        "Mayur Mulmule"
                );

        section.getChildren().addAll(

                instructors,

                createHorizontalDivider(),

                superMentors,

                createHorizontalDivider(),

                mentors,

                createHorizontalDivider(),

                teamLead
        );

        return section;
    }

    private VBox createPeopleSection(

            String tagText,
            String titleText,
            String descriptionText,
            String... names) {

        HBox layout = new HBox(35);

        layout.setAlignment(
                Pos.CENTER_LEFT
        );

        layout.setMaxWidth(1100);

        VBox heading = new VBox(7);

        heading.setAlignment(
                Pos.CENTER_LEFT
        );

        heading.setMinWidth(270);

        Label tag =
                createSectionTag(tagText);

        Label title =
                new Label(titleText);

        title.setWrapText(true);

        title.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 21px;"
                        + "-fx-font-weight: bold;"
        );

        heading.getChildren().addAll(
                tag,
                title
        );

        VBox right = new VBox(12);

        right.setAlignment(
                Pos.CENTER_LEFT
        );

        HBox.setHgrow(
                right,
                Priority.ALWAYS
        );

        Label description =
                new Label(
                        descriptionText
                );

        description.setWrapText(true);

        description.setMaxWidth(650);

        description.setStyle(
                "-fx-text-fill: " + TEXT + ";"
                        + "-fx-font-size: 14px;"
                        + "-fx-line-spacing: 5px;"
        );

        HBox namesBox =
                new HBox(12);

        namesBox.setAlignment(
                Pos.CENTER_LEFT
        );

        for (String name : names) {

            namesBox.getChildren().add(
                    createPersonChip(name)
            );
        }

        right.getChildren().addAll(
                description,
                namesBox
        );

        layout.getChildren().addAll(
                heading,
                right
        );

        VBox card =
                new VBox(layout);

        card.setPadding(
                new Insets(17, 23, 17, 23)
        );

        card.setStyle(
                "-fx-background-color: rgba(255,255,255,0.008);"
                        + "-fx-border-color: rgba(157,107,255,0.30);"
                        + "-fx-border-width: 1;"
                        + "-fx-background-radius: 18;"
                        + "-fx-border-radius: 18;"
        );

        return card;
    }

    private Label createPersonChip(
            String name) {

        Label chip =
                new Label(name);

        chip.setAlignment(
                Pos.CENTER
        );

        chip.setStyle(
                "-fx-background-color: rgba(157,107,255,0.08);"
                        + "-fx-border-color: rgba(157,107,255,0.42);"
                        + "-fx-border-width: 1;"
                        + "-fx-background-radius: 10;"
                        + "-fx-border-radius: 10;"
                        + "-fx-padding: 10 16 10 16;"
                        + "-fx-text-fill: " + LIGHT_PURPLE + ";"
                        + "-fx-font-size: 14px;"
                        + "-fx-font-weight: bold;"
        );

        return chip;
    }

 
    private VBox createTeamMembersSection() {

        VBox section = new VBox(18);

        section.setAlignment(
                Pos.CENTER
        );

        section.setFillWidth(true);

        section.setPadding(
                new Insets(30, 70, 55, 70)
        );

        Label tag =
                createSectionTag(
                        "OUR TEAM MEMBERS"
                );

        Label title =
                new Label("Meet Our Team");

        title.setAlignment(
                Pos.CENTER
        );

        title.setTextAlignment(
                TextAlignment.CENTER
        );

        title.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 30px;"
                        + "-fx-font-weight: bold;"
        );

        Separator line =
                createDivider();

     
        Label description =
                new Label(
                        "The team members who worked together to design, develop "
                                + "and build the Auctiz auction platform."
                );

        description.setWrapText(true);

        description.setMaxWidth(750);

        description.setAlignment(
                Pos.CENTER
        );

        description.setTextAlignment(
                TextAlignment.CENTER
        );

        description.setStyle(
                "-fx-text-fill: " + TEXT + ";"
                        + "-fx-font-size: 16px;"
                        + "-fx-line-spacing: 6px;"
        );

        HBox members =
                new HBox(18);

        members.setAlignment(
                Pos.CENTER
        );

        members.setMaxWidth(1050);

        String[] names = {
                "Tanmayi",
                "Sanskruti",
                "Aniket",
                "Sakshi"
        };

        for (String name : names) {

            VBox card =
                    createTeamMemberCard(name);

            HBox.setHgrow(
                    card,
                    Priority.ALWAYS
            );

            members.getChildren().add(
                    card
            );
        }

        section.getChildren().addAll(
                tag,
                title,
                line,
                description,
                members
        );

        return section;
    }

    private VBox createTeamMemberCard(
            String name) {

        VBox card =
                new VBox(9);

        card.setAlignment(
                Pos.CENTER
        );

        card.setPrefWidth(220);
        card.setMinWidth(170);
        card.setPrefHeight(120);

        card.setPadding(
                new Insets(18, 14, 18, 14)
        );

        Label initial =
                new Label(
                        name.substring(0, 1)
                                .toUpperCase()
                );

        initial.setAlignment(
                Pos.CENTER
        );

        initial.setStyle(
                "-fx-background-color: rgba(157,107,255,0.10);"
                        + "-fx-border-color: rgba(157,107,255,0.55);"
                        + "-fx-border-width: 1;"
                        + "-fx-background-radius: 50;"
                        + "-fx-border-radius: 50;"
                        + "-fx-min-width: 42px;"
                        + "-fx-min-height: 42px;"
                        + "-fx-font-size: 18px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: " + LIGHT_PURPLE + ";"
        );

        Label nameLabel =
                new Label(name);

        nameLabel.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 17px;"
                        + "-fx-font-weight: bold;"
        );

        card.getChildren().addAll(
                initial,
                nameLabel
        );

        applyNormalCardStyle(card);
        addSoftHoverEffect(card);

        return card;
    }

    // =========================================================
    // OUR STORY
    // =========================================================

    private VBox createAboutSection() {

        HBox layout =
                new HBox(55);

        layout.setAlignment(
                Pos.CENTER
        );

        layout.setPadding(
                new Insets(35, 90, 55, 90)
        );

        layout.setMaxWidth(1200);

        StackPane visualBox =
                new StackPane();

        visualBox.setPrefSize(
                410,
                310
        );

        visualBox.setMinSize(
                360,
                290
        );

        visualBox.setStyle(
                "-fx-background-color: rgba(157,107,255,0.025);"
                        + "-fx-border-color: rgba(157,107,255,0.60);"
                        + "-fx-border-width: 1.2;"
                        + "-fx-border-radius: 28;"
                        + "-fx-background-radius: 28;"
        );

        ImageView missionVisual =
                loadImage(
                        MISSION_IMAGE,
                        180,
                        180
                );

        ImageView visionVisual =
                loadImage(
                        VISION_IMAGE,
                        125,
                        125
                );

        StackPane.setAlignment(
                missionVisual,
                Pos.TOP_LEFT
        );

        StackPane.setMargin(
                missionVisual,
                new Insets(30, 0, 0, 55)
        );

        StackPane.setAlignment(
                visionVisual,
                Pos.BOTTOM_RIGHT
        );

        StackPane.setMargin(
                visionVisual,
                new Insets(0, 48, 45, 0)
        );

        visualBox.getChildren().addAll(
                missionVisual,
                visionVisual
        );

        VBox textSection =
                new VBox(16);

        textSection.setAlignment(
                Pos.CENTER_LEFT
        );

        textSection.setMaxWidth(620);

        HBox.setHgrow(
                textSection,
                Priority.ALWAYS
        );

        Label tag =
                createSectionTag("OUR STORY");

        Label title =
                new Label(
                        "Built Around Trust,\n"
                                + "Transparency & Opportunity"
                );

        title.setWrapText(true);

        title.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 37px;"
                        + "-fx-font-weight: bold;"
        );

        Label description =
                new Label(
                        "We believe online auctions should be accessible, transparent "
                                + "and enjoyable for everyone. Auctiz brings buyers and "
                                + "sellers together through a platform built around trust, "
                                + "innovation and a seamless bidding experience."
                );

        description.setWrapText(true);

        description.setMaxWidth(600);

        description.setStyle(
                "-fx-text-fill: " + TEXT + ";"
                        + "-fx-font-size: 16px;"
                        + "-fx-line-spacing: 7px;"
        );

        textSection.getChildren().addAll(
                tag,
                title,
                description
        );

        layout.getChildren().addAll(
                visualBox,
                textSection
        );

        VBox wrapper =
                new VBox(layout);

        wrapper.setAlignment(
                Pos.CENTER
        );

        return wrapper;
    }

    // =========================================================
    // MISSION / VISION
    // =========================================================

    private HBox createMissionVisionSection() {

        HBox section =
                new HBox(25);

        section.setAlignment(
                Pos.CENTER
        );

        section.setPadding(
                new Insets(15, 50, 65, 50)
        );

        VBox missionCard =
                createMissionCard();

        VBox visionCard =
                createVisionCard();

        HBox.setHgrow(
                missionCard,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                visionCard,
                Priority.ALWAYS
        );

        section.getChildren().addAll(
                missionCard,
                visionCard
        );

        return section;
    }

    private VBox createMissionCard() {

        HBox content =
                new HBox(22);

        content.setAlignment(
                Pos.CENTER_LEFT
        );

        ImageView missionImage =
                loadImage(
                        MISSION_IMAGE,
                        85,
                        85
                );

        StackPane iconBox =
                createIconBox();

        if (missionImage.getImage() != null) {

            iconBox.getChildren().add(
                    missionImage
            );

        } else {

            iconBox.getChildren().add(
                    createFallbackSymbol("◎")
            );
        }

        VBox textContent =
                new VBox(9);

        textContent.setAlignment(
                Pos.CENTER_LEFT
        );

        HBox.setHgrow(
                textContent,
                Priority.ALWAYS
        );

        Label tag =
                createSectionTag(
                        "OUR MISSION"
                );

        Label title =
                new Label(
                        "Empower Every Bidder"
                );

        title.setWrapText(true);

        title.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 24px;"
                        + "-fx-font-weight: bold;"
        );

        Label description =
                new Label(
                        "Our mission is to make auctions accessible to everyone by "
                                + "providing a secure, transparent and user-friendly "
                                + "platform that empowers people to discover and own "
                                + "exceptional items."
                );

        description.setWrapText(true);

        description.setMaxWidth(420);

        description.setStyle(
                "-fx-text-fill: " + TEXT + ";"
                        + "-fx-font-size: 14px;"
                        + "-fx-line-spacing: 5px;"
        );

        textContent.getChildren().addAll(
                tag,
                title,
                description
        );

        content.getChildren().addAll(
                iconBox,
                textContent
        );

        VBox card =
                new VBox(content);

        card.setPadding(
                new Insets(25)
        );

        card.setPrefHeight(220);

        applyNormalCardStyle(card);
        addSoftHoverEffect(card);

        return card;
    }

    private VBox createVisionCard() {

        HBox content =
                new HBox(22);

        content.setAlignment(
                Pos.CENTER_LEFT
        );

        ImageView visionImage =
                loadImage(
                        VISION_IMAGE,
                        85,
                        85
                );

        StackPane iconBox =
                createIconBox();

        if (visionImage.getImage() != null) {

            iconBox.getChildren().add(
                    visionImage
            );

        } else {

            iconBox.getChildren().add(
                    createFallbackSymbol("◉")
            );
        }

        VBox textContent =
                new VBox(9);

        textContent.setAlignment(
                Pos.CENTER_LEFT
        );

        HBox.setHgrow(
                textContent,
                Priority.ALWAYS
        );

        Label tag =
                createSectionTag(
                        "OUR VISION"
                );

        Label title =
                new Label(
                        "Shape the Future of Auctions"
                );

        title.setWrapText(true);

        title.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 24px;"
                        + "-fx-font-weight: bold;"
        );

        Label description =
                new Label(
                        "Our vision is to become the most trusted and innovative "
                                + "auction platform, connecting people worldwide and "
                                + "redefining the way auctions are experienced."
                );

        description.setWrapText(true);

        description.setMaxWidth(420);

        description.setStyle(
                "-fx-text-fill: " + TEXT + ";"
                        + "-fx-font-size: 14px;"
                        + "-fx-line-spacing: 5px;"
        );

        textContent.getChildren().addAll(
                tag,
                title,
                description
        );

        content.getChildren().addAll(
                iconBox,
                textContent
        );

        VBox card =
                new VBox(content);

        card.setPadding(
                new Insets(25)
        );

        card.setPrefHeight(220);

        applyNormalCardStyle(card);
        addSoftHoverEffect(card);

        return card;
    }

    private StackPane createIconBox() {

        StackPane iconBox =
                new StackPane();

        iconBox.setMinSize(
                110,
                110
        );

        iconBox.setPrefSize(
                110,
                110
        );

        iconBox.setMaxSize(
                110,
                110
        );

        iconBox.setStyle(
                "-fx-background-color: rgba(157,107,255,0.025);"
                        + "-fx-border-color: rgba(157,107,255,0.72);"
                        + "-fx-border-width: 1.4;"
                        + "-fx-background-radius: 100;"
                        + "-fx-border-radius: 100;"
        );

        return iconBox;
    }

    // =========================================================
    // ADVANTAGES
    // =========================================================

    private VBox createAdvantageSection() {

        VBox section =
                new VBox(25);

        section.setAlignment(
                Pos.CENTER
        );

        section.setPadding(
                new Insets(25, 48, 65, 48)
        );

        Label tag =
                createSectionTag(
                        "WHY AUCTIZ?"
                );

        Label title =
                new Label(
                        "The Auctiz Advantage"
                );

        title.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 43px;"
                        + "-fx-font-weight: bold;"
        );

        Separator line =
                createDivider();

     

        VBox heading =
                new VBox(14);

        heading.setAlignment(
                Pos.CENTER
        );

        heading.getChildren().addAll(
                tag,
                title,
                line
        );

        HBox cards =
                new HBox(20);

        cards.setAlignment(
                Pos.CENTER
        );

        cards.setMaxWidth(1250);

        VBox easyCard =
                createAdvantageCard(
                        HAMMER_IMAGE,
                        "Easy & Fun Bidding",
                        "Place bids effortlessly with a smooth and enjoyable auction experience."
                );

        VBox secureCard =
                createAdvantageCard(
                        SHIELD_IMAGE,
                        "Secure & Trusted",
                        "Bid with confidence through a secure and reliable auction platform."
                );

        VBox realtimeCard =
                createAdvantageCard(
                        REALTIME_IMAGE,
                        "Real-Time Auctions",
                        "Stay connected to live auctions and never miss an important moment."
                );

        VBox discoverCard =
                createAdvantageCard(
                        DISCOVER_IMAGE,
                        "Discover Unique Items",
                        "Explore exciting opportunities and discover exceptional items waiting for their next owner."
                );

        HBox.setHgrow(
                easyCard,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                secureCard,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                realtimeCard,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                discoverCard,
                Priority.ALWAYS
        );

        cards.getChildren().addAll(
                easyCard,
                secureCard,
                realtimeCard,
                discoverCard
        );

        section.getChildren().addAll(
                heading,
                cards
        );

        return section;
    }

    private VBox createAdvantageCard(
            String imagePath,
            String titleText,
            String descriptionText) {

        VBox card =
                new VBox(12);

        card.setAlignment(
                Pos.TOP_CENTER
        );

        card.setPrefWidth(290);
        card.setMinWidth(220);
        card.setMaxWidth(330);
        card.setPrefHeight(350);

        card.setPadding(
                new Insets(22, 18, 20, 18)
        );

        applyAdvantageNormalStyle(
                card
        );

        card.setCursor(
                Cursor.HAND
        );

        ImageView image =
                loadImage(
                        imagePath,
                        150,
                        140
                );

        StackPane imageBox =
                new StackPane();

        imageBox.setPrefHeight(
                150
        );

        if (image.getImage() != null) {

            imageBox.getChildren().add(
                    image
            );

        } else {

            imageBox.getChildren().add(
                    createFallbackSymbol(
                            getFeatureSymbol(titleText)
                    )
            );
        }

        Label title =
                new Label(titleText);

        title.setWrapText(true);

        title.setAlignment(
                Pos.CENTER
        );

        title.setTextAlignment(
                TextAlignment.CENTER
        );

        title.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 20px;"
                        + "-fx-font-weight: bold;"
        );

        Label description =
                new Label(
                        descriptionText
                );

        description.setWrapText(true);

        description.setAlignment(
                Pos.CENTER
        );

        description.setTextAlignment(
                TextAlignment.CENTER
        );

        description.setMaxWidth(245);

        description.setStyle(
                "-fx-text-fill: " + TEXT + ";"
                        + "-fx-font-size: 14px;"
                        + "-fx-line-spacing: 5px;"
        );

        Region spacer =
                new Region();

        VBox.setVgrow(
                spacer,
                Priority.ALWAYS
        );

        Separator bottomLine =
                createDivider();

      

        card.getChildren().addAll(
                imageBox,
                title,
                description,
                spacer,
                bottomLine
        );

        card.setOnMouseEntered(e -> {

            if (card != selectedAdvantageCard) {

                applyAdvantageHoverStyle(
                        card
                );

                DropShadow glow =
                        new DropShadow();

                glow.setColor(
                        Color.rgb(
                                157,
                                107,
                                255,
                                0.18
                        )
                );

                glow.setRadius(14);
                glow.setSpread(0.02);

                card.setEffect(
                        glow
                );
            }
        });

        card.setOnMouseExited(e -> {

            if (card != selectedAdvantageCard) {

                applyAdvantageNormalStyle(
                        card
                );

                card.setEffect(
                        null
                );
            }
        });

        card.setOnMouseClicked(e -> {

            if (selectedAdvantageCard != null
                    && selectedAdvantageCard != card) {

                applyAdvantageNormalStyle(
                        selectedAdvantageCard
                );

                selectedAdvantageCard.setEffect(
                        null
                );

                selectedAdvantageCard.setScaleX(
                        1
                );

                selectedAdvantageCard.setScaleY(
                        1
                );
            }

            selectedAdvantageCard =
                    card;

            applyAdvantageSelectedStyle(
                    card
            );

            DropShadow selectedGlow =
                    new DropShadow();

            selectedGlow.setColor(
                    Color.rgb(
                            157,
                            107,
                            255,
                            0.35
                    )
            );

            selectedGlow.setRadius(22);
            selectedGlow.setSpread(0.04);

            card.setEffect(
                    selectedGlow
            );

            ScaleTransition animation =
                    new ScaleTransition(
                            Duration.millis(140),
                            card
                    );

            animation.setFromX(1.0);
            animation.setFromY(1.0);

            animation.setToX(1.015);
            animation.setToY(1.015);

            animation.setAutoReverse(
                    true
            );

            animation.setCycleCount(2);

            animation.play();
        });

        return card;
    }

    private void applyAdvantageNormalStyle(
            VBox card) {

        card.setStyle(
                "-fx-background-color: transparent;"
                        + "-fx-border-color: rgba(157,107,255,0.65);"
                        + "-fx-border-width: 1.2;"
                        + "-fx-border-radius: 22;"
                        + "-fx-background-radius: 22;"
        );
    }

    private void applyAdvantageHoverStyle(
            VBox card) {

        card.setStyle(
                "-fx-background-color: rgba(157,107,255,0.025);"
                        + "-fx-border-color: rgba(190,154,255,0.95);"
                        + "-fx-border-width: 1.5;"
                        + "-fx-border-radius: 22;"
                        + "-fx-background-radius: 22;"
        );
    }

    private void applyAdvantageSelectedStyle(
            VBox card) {

        card.setStyle(
                "-fx-background-color: rgba(157,107,255,0.04);"
                        + "-fx-border-color: #C18AFF;"
                        + "-fx-border-width: 1.8;"
                        + "-fx-border-radius: 22;"
                        + "-fx-background-radius: 22;"
        );
    }

    // =========================================================
    // STATS
    // =========================================================

    private HBox createStatsSection() {

        HBox section =
                new HBox();

        section.setAlignment(
                Pos.CENTER
        );

        section.setPadding(
                new Insets(0, 55, 60, 55)
        );

        HBox stats =
                new HBox();

        stats.setAlignment(
                Pos.CENTER
        );

        stats.setPadding(
                new Insets(25, 30, 25, 30)
        );

        stats.setStyle(
                "-fx-background-color: rgba(255,255,255,0.012);"
                        + "-fx-border-color: rgba(157,107,255,0.55);"
                        + "-fx-border-width: 1.1;"
                        + "-fx-background-radius: 22;"
                        + "-fx-border-radius: 22;"
        );

        stats.getChildren().addAll(

                createStat(
                        "10K+",
                        "Happy Users"
                ),

                createSeparator(),

                createStat(
                        "5K+",
                        "Auctions Completed"
                ),

                createSeparator(),

                createStat(
                        "200+",
                        "Categories"
                ),

                createSeparator(),

                createStat(
                        "24/7",
                        "Platform Access"
                )
        );

        section.getChildren().add(
                stats
        );

        return section;
    }

    private VBox createStat(
            String number,
            String text) {

        VBox box =
                new VBox(7);

        box.setAlignment(
                Pos.CENTER
        );

        box.setPrefWidth(
                180
        );

        Label numberLabel =
                new Label(number);

        numberLabel.setStyle(
                "-fx-text-fill: " + LIGHT_PURPLE + ";"
                        + "-fx-font-size: 28px;"
                        + "-fx-font-weight: bold;"
        );

        Label textLabel =
                new Label(text);

        textLabel.setStyle(
                "-fx-text-fill: " + TEXT + ";"
                        + "-fx-font-size: 13px;"
        );

        box.getChildren().addAll(
                numberLabel,
                textLabel
        );

        return box;
    }

    private Separator createDivider() {
    Separator divider = new Separator();
    divider.setPrefWidth(900);
    return divider;
}
    private StackPane createCTASection() {

        StackPane wrapper =
                new StackPane();

        wrapper.setPadding(
                new Insets(10, 65, 60, 65)
        );

        HBox cta =
                new HBox();

        cta.setAlignment(
                Pos.CENTER_LEFT
        );

        cta.setPadding(
                new Insets(34)
        );

        cta.setStyle(
                "-fx-background-color: rgba(157,107,255,0.035);"
                        + "-fx-border-color: rgba(157,107,255,0.70);"
                        + "-fx-border-width: 1.2;"
                        + "-fx-background-radius: 25;"
                        + "-fx-border-radius: 25;"
        );

        VBox textBox =
                new VBox(8);

        Label title =
                new Label(
                        "Ready to Find Your Next Win?"
                );

        title.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 29px;"
                        + "-fx-font-weight: bold;"
        );

        Label subtitle =
                new Label(
                        "Join Auctiz and experience a better way "
                                + "to discover, bid and win."
                );

        subtitle.setStyle(
                "-fx-text-fill: " + TEXT + ";"
                        + "-fx-font-size: 14px;"
        );

        textBox.getChildren().addAll(
                title,
                subtitle
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button button =
                createPurpleButton(
                        "Get Started"
                );

        cta.getChildren().addAll(
                textBox,
                spacer,
                button
        );

        wrapper.getChildren().add(
                cta
        );

        return wrapper;
    }

    // =========================================================
    // FOOTER
    // =========================================================

    private VBox createFooter() {

        VBox footer =
                new VBox(10);

        footer.setAlignment(
                Pos.CENTER
        );

        footer.setPadding(
                new Insets(35)
        );

        footer.setStyle(
                "-fx-background-color: #070910;"
                        + "-fx-border-color: #252331 transparent transparent transparent;"
                        + "-fx-border-width: 1 0 0 0;"
        );

        Label logo =
                new Label("Auctiz");

        logo.setStyle(
                "-fx-text-fill: " + WHITE + ";"
                        + "-fx-font-size: 24px;"
                        + "-fx-font-weight: bold;"
        );

        Label slogan =
                new Label(
                        "Bid. Discover. Win."
                );

        slogan.setStyle(
                "-fx-text-fill: " + PURPLE + ";"
                        + "-fx-font-size: 14px;"
        );

        Label copyright =
                new Label(
                        "© 2026 Auctiz. All Rights Reserved."
                );

        copyright.setStyle(
                "-fx-text-fill: #777B87;"
                        + "-fx-font-size: 12px;"
        );

        footer.getChildren().addAll(
                logo,
                slogan,
                copyright
        );

        return footer;
    }

    // =========================================================
    // HELPERS
    // =========================================================

    private ImageView loadImage(
            String imagePath,
            double width,
            double height) {

        ImageView imageView =
                new ImageView();

        try {

            InputStream inputStream =
                    KeyFeatures.class.getResourceAsStream(
                            imagePath
                    );

            if (inputStream == null) {

                System.out.println(
                        "IMAGE NOT FOUND: "
                                + imagePath
                );

                return imageView;
            }

            Image image =
                    new Image(inputStream);

            if (image.isError()) {

                System.out.println(
                        "IMAGE ERROR: "
                                + imagePath
                );

                return imageView;
            }

            imageView.setImage(
                    image
            );

            imageView.setFitWidth(
                    width
            );

            imageView.setFitHeight(
                    height
            );

            imageView.setPreserveRatio(
                    true
            );

            imageView.setSmooth(
                    true
            );

        } catch (Exception e) {

            System.out.println(
                    "ERROR LOADING IMAGE: "
                            + imagePath
            );

            e.printStackTrace();
        }

        return imageView;
    }

    private void applyNormalCardStyle(
            Region card) {

        card.setStyle(
                "-fx-background-color: rgba(255,255,255,0.012);"
                        + "-fx-border-color: rgba(157,107,255,0.65);"
                        + "-fx-border-width: 1.2;"
                        + "-fx-background-radius: 25;"
                        + "-fx-border-radius: 25;"
        );
    }

    private void addSoftHoverEffect(
            Region card) {

        card.setCursor(
                Cursor.HAND
        );

        card.setOnMouseEntered(
                event -> {

                    ScaleTransition scale =
                            new ScaleTransition(
                                    Duration.millis(180),
                                    card
                            );

                    scale.setToX(1.01);
                    scale.setToY(1.01);

                    scale.play();

                    DropShadow glow =
                            new DropShadow();

                    glow.setRadius(14);

                    glow.setColor(
                            Color.rgb(
                                    157,
                                    107,
                                    255,
                                    0.18
                            )
                    );

                    card.setEffect(
                            glow
                    );
                }
        );

        card.setOnMouseExited(
                event -> {

                    ScaleTransition scale =
                            new ScaleTransition(
                                    Duration.millis(180),
                                    card
                            );

                    scale.setToX(1);
                    scale.setToY(1);

                    scale.play();

                    card.setEffect(
                            null
                    );
                }
        );
    }

    private Label createFallbackSymbol(
            String symbol) {

        Label icon =
                new Label(symbol);

        icon.setStyle(
                "-fx-text-fill: " + LIGHT_PURPLE + ";"
                        + "-fx-font-size: 30px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-padding: 8 14 8 14;"
                        + "-fx-border-color: rgba(157,107,255,0.55);"
                        + "-fx-border-radius: 50;"
                        + "-fx-background-radius: 50;"
                        + "-fx-background-color: rgba(157,107,255,0.05);"
        );

        return icon;
    }

    private String getFeatureSymbol(
            String title) {

        if (title.contains("Secure")) {
            return "✓";
        }

        if (title.contains("Real-Time")) {
            return "◷";
        }

        if (title.contains("Discover")) {
            return "◇";
        }

        return "✦";
    }

    private Button createPurpleButton(
            String text) {

        Button button =
                new Button(text);

        button.setCursor(
                Cursor.HAND
        );

        button.setStyle(
                "-fx-background-color: linear-gradient(to right, "
                        + "#7040D5, #A66BFF);"
                        + "-fx-text-fill: white;"
                        + "-fx-font-size: 13px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-padding: 12 22 12 22;"
                        + "-fx-background-radius: 9;"
        );

        return button;
    }

    private Button createOutlineButton(
            String text) {

        Button button =
                new Button(text);

        button.setCursor(
                Cursor.HAND
        );

        button.setStyle(
                "-fx-background-color: transparent;"
                        + "-fx-border-color: #8D59DF;"
                        + "-fx-border-width: 1.2;"
                        + "-fx-text-fill: #EDEAF3;"
                        + "-fx-font-size: 13px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-padding: 11 22 11 22;"
                        + "-fx-border-radius: 9;"
                        + "-fx-background-radius: 9;"
        );

        return button;
    }

    private Label createSectionTag(
            String text) {

        Label label =
                new Label(text);

        label.setStyle(
                "-fx-text-fill: " + LIGHT_PURPLE + ";"
                        + "-fx-font-size: 13px;"
                        + "-fx-font-weight: bold;"
        );

        return label;
    }

    private Rectangle createSeparator() {

        Rectangle separator =
                new Rectangle(
                        1,
                        55
                );

        separator.setFill(
                Color.web("#343544")
        );

        return separator;
    }

    private Rectangle createHorizontalDivider() {

        Rectangle divider =
                new Rectangle(
                        600,
                        1
                );

        divider.setFill(
                Color.web("#343544")
        );

        return divider;
    }
}
