package com.core2web.view;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.stream.ImageInputStream;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

public class WelcomePage {

    private Scene welcomeScene;

    public Scene getWelcomeScreen() {

        // =========================================================
        // BACKGROUND
        // =========================================================

        ImageView backgroundImage =
                new ImageView(
                        "\\assets\\images\\backgroundImage.png"
                );

        backgroundImage.setPreserveRatio(false);
        backgroundImage.setSmooth(true);

        // =========================================================
        // LOGO
        // =========================================================

        ImageView logo =
                new ImageView(
                        "\\assets\\images\\logoImage.png"
                );

        logo.setFitWidth(250);
        logo.setFitHeight(250);
        logo.setPreserveRatio(true);
        logo.setSmooth(true);

        // =========================================================
        // GIF
        // =========================================================

        ImageView gifView =
                new ImageView();

        gifView.setFitWidth(220);
        gifView.setFitHeight(150);
        gifView.setPreserveRatio(true);
        gifView.setSmooth(true);

        List<Image> frames =
                new ArrayList<>();

        List<Integer> delays =
                new ArrayList<>();

        loadGif(
                "src/main/resources/assets/images/auctizAnimation.gif",
                "/assets/images/auctizAnimation.gif",
                frames,
                delays
        );

        Timeline gifTimeline =
                new Timeline();

        if (!frames.isEmpty()) {

            gifView.setImage(
                    frames.get(0)
            );

            double currentTime = 0;

            for (int i = 1;
                 i < frames.size();
                 i++) {

                currentTime +=
                        delays.get(i - 1);

                final int frameNumber = i;

                gifTimeline.getKeyFrames().add(
                        new KeyFrame(
                                Duration.millis(
                                        currentTime
                                ),
                                e -> gifView.setImage(
                                        frames.get(
                                                frameNumber
                                        )
                                )
                        )
                );
            }

            gifTimeline.setCycleCount(
                    Timeline.INDEFINITE
            );

            gifTimeline.play();
        }

        // =========================================================
        // BRAND NAME
        // =========================================================

        Label brandName =
                new Label("A U C T I Z");

        brandName.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 48px;" +
                "-fx-font-weight: bold;" +
                "-fx-letter-spacing: 12px;"
        );

        // =========================================================
        // TAGLINE
        // =========================================================

        Label tagline =
                new Label("Bid Smart. ");

        Label winMore =
                new Label("Win More.");

        tagline.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 20px;"
        );

        winMore.setStyle(
                "-fx-text-fill: #b44cff;" +
                "-fx-font-size: 20px;"
        );

        HBox taglineBox =
                new HBox(
                        tagline,
                        winMore
                );

        taglineBox.setAlignment(
                Pos.CENTER
        );

        // =========================================================
        // BRANDING
        // =========================================================

        VBox branding =
                new VBox(
                        5,
                        gifView,
                        logo,
                        brandName,
                        taglineBox
                );

        branding.setAlignment(
                Pos.CENTER
        );

        // =========================================================
        // PANEL
        // =========================================================

        VBox panel =
                new VBox(25);

        panel.setAlignment(
                Pos.CENTER
        );

        panel.setPadding(
                new Insets(
                        35,
                        40,
                        35,
                        40
                )
        );

        panel.setPrefWidth(650);
        panel.setPrefHeight(600);
        panel.setMaxWidth(650);
        panel.setMaxHeight(600);

        panel.setStyle(
                "-fx-background-color: rgba(8, 5, 20, 0.88);" +
                "-fx-background-radius: 25;" +
                "-fx-border-color: #7c22c9;" +
                "-fx-border-radius: 25;" +
                "-fx-border-width: 1;"
        );

        // =========================================================
        // WELCOME TEXT
        // =========================================================

        Label welcome =
                new Label(
                        "Welcome to Auctiz!"
                );

        welcome.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 34px;" +
                "-fx-font-weight: bold;"
        );

        Label chooseRole =
                new Label(
                        "Choose your role to continue"
                );

        chooseRole.setStyle(
                "-fx-text-fill: #cccccc;" +
                "-fx-font-size: 18px;"
        );

        // =========================================================
        // ROLE CARDS
        // =========================================================

        HBox roleCards =
                new HBox(25);

        roleCards.setAlignment(
                Pos.CENTER
        );

        ImageView buyerImage =
                new ImageView(
                        "\\assets\\icons\\userImage.png"
                );

        ImageView dealerImage =
                new ImageView(
                        "\\assets\\icons\\dealerImage.png"
                );

        VBox buyerCard =
                createRoleCard(
                        buyerImage,
                        "Buyer",
                        "Explore, bid &\nwin amazing deals"
                );

        VBox dealerCard =
                createRoleCard(
                        dealerImage,
                        "Dealer",
                        "List vehicles, manage\nauctions & grow sales"
                );

        roleCards.getChildren().addAll(
                buyerCard,
                dealerCard
        );

        panel.getChildren().addAll(
                welcome,
                chooseRole,
                roleCards
        );

        // =========================================================
        // MAIN CONTENT
        // =========================================================

        HBox mainContent =
                new HBox(200);

        mainContent.setAlignment(
                Pos.CENTER
        );

        mainContent.getChildren().addAll(
                branding,
                panel
        );

        // =========================================================
        // ROOT
        // =========================================================

        StackPane root =
                new StackPane(
                        backgroundImage,
                        mainContent
                );

        Scene scene =
                new Scene(
                        root,
                        1366,
                        768
                );

        welcomeScene =
                scene;

        backgroundImage.fitWidthProperty()
                .bind(
                        scene.widthProperty()
                );

        backgroundImage.fitHeightProperty()
                .bind(
                        scene.heightProperty()
                );

        return welcomeScene;
    }

    // =============================================================
    // ROLE CARD
    // =============================================================

    private VBox createRoleCard(
            ImageView icon,
            String title,
            String description) {

        ImageView image =
                icon;

        image.setFitHeight(52);
        image.setFitWidth(52);

        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;"
        );

        Label descriptionLabel =
                new Label(description);

        descriptionLabel.setStyle(
                "-fx-text-fill: #bbbbbb;" +
                "-fx-font-size: 14px;" +
                "-fx-text-alignment: center;" +
                "-fx-alignment: cente"
        );

        StackPane arrowCircle =
                new StackPane();

        arrowCircle.setPrefSize(
                52,
                52
        );

        Label arrow =
                new Label("→");

        arrow.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 22px;" +
                "-fx-font-weight: bold;"
        );

        arrowCircle.setStyle(
                "-fx-background-color: linear-gradient(to right, #6d16d9, #9c2cff);" +
                "-fx-text-fill: white;" +
                "-fx-font-size: 20px;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 12;" +
                "-fx-cursor: hand"
        );

        arrowCircle.getChildren().add(
                arrow
        );

        // =========================================================
        // EXISTING CALL - UNCHANGED
        // =========================================================

        arrowCircle.setOnMouseClicked(e -> {

            Login login =
                    new Login();

            SplashScreen.splashStage.setScene(
                    login.getLoginScene(title)
            );

        });

        VBox card =
                new VBox(
                        15,
                        image,
                        titleLabel,
                        descriptionLabel,
                        arrowCircle
                );

        card.setAlignment(
                Pos.CENTER
        );

        card.setPrefWidth(200);
        card.setPrefHeight(280);

        card.setPadding(
                new Insets(20)
        );

        card.setStyle(
                "-fx-background-color: rgba(10, 8, 25, 0.9);" +
                "-fx-background-radius: 18;" +
                "-fx-border-color: #7c22c9;" +
                "-fx-border-radius: 18;" +
                "-fx-border-width: 1;" +
                "-fx-cursor: hand;"
        );

        return card;
    }

    // =============================================================
    // LOAD GIF
    // =============================================================

    private void loadGif(
            String filePath,
            String resourcePath,
            List<Image> frames,
            List<Integer> delays) {

        try {

            InputStream input = null;

            // First try the project's resources folder directly.
            File gifFile = new File(filePath);

            if (gifFile.exists()) {
                input = gifFile.toURI().toURL().openStream();
                System.out.println("WELCOME GIF FOUND: " + gifFile.getAbsolutePath());
            }

            // Then try the normal Java classpath.
            if (input == null) {
                URL gifUrl = getClass().getResource(resourcePath);
                if (gifUrl != null) {
                    input = gifUrl.openStream();
                    System.out.println("WELCOME GIF FOUND FROM RESOURCES: " + gifUrl);
                }
            }

            if (input == null) {
                System.out.println("WELCOME GIF NOT FOUND: " + filePath);
                return;
            }

            ImageInputStream imageInput =
                    ImageIO.createImageInputStream(input);

            ImageReader reader =
                    ImageIO.getImageReadersByFormatName("gif").next();

            reader.setInput(imageInput, false);

            int frameCount = reader.getNumImages(true);

            System.out.println("WELCOME GIF FRAMES: " + frameCount);

            for (int i = 0; i < frameCount; i++) {

                BufferedImage bufferedImage = reader.read(i);

                ByteArrayOutputStream output =
                        new ByteArrayOutputStream();

                ImageIO.write(bufferedImage, "png", output);

                Image image = new Image(
                        new ByteArrayInputStream(output.toByteArray())
                );

                frames.add(image);
                delays.add(getDelay(reader.getImageMetadata(i)));
            }

            reader.dispose();
            imageInput.close();
            input.close();

            System.out.println("WELCOME GIF LOADED SUCCESSFULLY");

        } catch (Exception e) {
            System.out.println("WELCOME GIF ERROR:");
            e.printStackTrace();
        }
    }

    // =============================================================
    // GET GIF DELAY
    // =============================================================

    private int getDelay(
            IIOMetadata metadata) {

        try {

            org.w3c.dom.Node root =
                    metadata.getAsTree(
                            "javax_imageio_gif_image_1.0"
                    );

            org.w3c.dom.Node node =
                    root.getFirstChild();

            while (node != null) {

                if ("GraphicControlExtension"
                        .equals(
                                node.getNodeName()
                        )) {

                    org.w3c.dom.Node delayNode =
                            node.getAttributes()
                                    .getNamedItem(
                                            "delayTime"
                                    );

                    if (delayNode != null) {

                        int delay =
                                Integer.parseInt(
                                        delayNode
                                                .getNodeValue()
                                );

                        return Math.max(
                                delay * 10,
                                30
                        );
                    }
                }

                node =
                        node.getNextSibling();
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return 100;
    }
}