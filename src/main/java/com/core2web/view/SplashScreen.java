package com.core2web.view;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.stream.ImageInputStream;

import javafx.animation.FadeTransition;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;

public class SplashScreen extends Application {

    public static Stage splashStage;

    @Override
    public void start(Stage stage) {

        splashStage = stage;

        // =========================================================
        // BACKGROUND
        // =========================================================

        ImageView background =
                new ImageView("\\assets\\images\\backgroundImage.png");

        background.setPreserveRatio(false);
        background.setSmooth(true);

        // =========================================================
        // GIF
        // =========================================================

        ImageView gifView = new ImageView();

        gifView.setFitWidth(300);
        gifView.setFitHeight(200);
        gifView.setPreserveRatio(true);
        gifView.setSmooth(true);

        List<Image> frames = new ArrayList<>();
        List<Integer> delays = new ArrayList<>();

        loadGif(
                "src/main/resources/assets/images/auctizAnimation.gif",
                "/assets/images/auctizAnimation.gif",
                frames,
                delays
        );

        Timeline gifTimeline = new Timeline();

        if (!frames.isEmpty()) {

            gifView.setImage(frames.get(0));

            double currentTime = 0;

            for (int i = 1; i < frames.size(); i++) {

                currentTime += delays.get(i - 1);

                final int frameNumber = i;

                gifTimeline.getKeyFrames().add(
                        new KeyFrame(
                                Duration.millis(currentTime),
                                event -> gifView.setImage(
                                        frames.get(frameNumber)
                                )
                        )
                );
            }

            gifTimeline.setCycleCount(
                    Timeline.INDEFINITE
            );

            gifTimeline.play();

        } else {

            System.out.println(
                    "No GIF frames were loaded."
            );
        }

        // =========================================================
        // LOGO
        // =========================================================

        ImageView logo =
                new ImageView("\\assets\\images\\logoImage.png");

        logo.setFitWidth(260);
        logo.setFitHeight(260);
        logo.setPreserveRatio(true);
        logo.setSmooth(true);

        // =========================================================
        // BRAND NAME
        // =========================================================

        Label logoText =
                new Label("A U C T I Z");

        logoText.setStyle(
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

        winMore.setStyle(
                "-fx-text-fill: #b44cff;" +
                "-fx-font-size: 20px;"
        );

        tagline.setStyle(
                "-fx-text-fill: #dddddd;" +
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
        // LOADING TEXT
        // =========================================================

        Label loadingText =
                new Label("Loading Auctiz");

        loadingText.setStyle(
                "-fx-text-fill: #bbbbbb;" +
                "-fx-font-size: 15px;"
        );

        // =========================================================
        // LOADING DOTS
        // =========================================================

        HBox dots =
                new HBox(8);

        dots.setAlignment(
                Pos.CENTER
        );

        Label[] loadingDots =
                new Label[5];

        for (int i = 0; i < 5; i++) {

            Label dot =
                    new Label("●");

            dot.setStyle(
                    "-fx-text-fill: #555555;" +
                    "-fx-font-size: 14px;"
            );

            loadingDots[i] = dot;

            dots.getChildren().add(dot);
        }

        Timeline animation =
                new Timeline();

        for (int i = 0;
             i < loadingDots.length;
             i++) {

            Label dot =
                    loadingDots[i];

            KeyFrame start =
                    new KeyFrame(
                            Duration.millis(i * 200),
                            new KeyValue(
                                    dot.styleProperty(),
                                    "-fx-text-fill: #ffffff;" +
                                    "-fx-font-size: 18px;"
                            )
                    );

            KeyFrame end =
                    new KeyFrame(
                            Duration.millis(
                                    i * 200 + 400
                            ),
                            new KeyValue(
                                    dot.styleProperty(),
                                    "-fx-text-fill: #555555;" +
                                    "-fx-font-size: 14px;"
                            )
                    );

            animation.getKeyFrames().add(start);
            animation.getKeyFrames().add(end);
        }

        animation.setCycleCount(
                Timeline.INDEFINITE
        );

        animation.play();

        // =========================================================
        // CONTENT
        // =========================================================

        VBox content =
                new VBox(
                        5,
                        gifView,
                        logo,
                        logoText,
                        taglineBox,
                        loadingText,
                        dots
                );

        content.setAlignment(
                Pos.CENTER
        );

        // =========================================================
        // ROOT
        // =========================================================

        StackPane root =
                new StackPane(
                        background,
                        content
                );

        Scene scene =
                new Scene(
                        root,
                        1366,
                        768
                );

        background.fitWidthProperty()
                .bind(
                        scene.widthProperty()
                );

        background.fitHeightProperty()
                .bind(
                        scene.heightProperty()
                );

        // =========================================================
        // STAGE
        // =========================================================

        stage.getIcons().add(
                new Image(
                        getClass()
                                .getResource(
                                        "/assets/images/logoImage.png"
                                )
                                .toExternalForm()
                )
        );

        stage.setWidth(1500);
        stage.setHeight(800);
        stage.setScene(scene);
        stage.setTitle("Auctiz");
        stage.show();

        // =========================================================
        // FADE
        // =========================================================

        FadeTransition fade =
                new FadeTransition(
                        Duration.seconds(1.2),
                        content
                );

        fade.setFromValue(0);
        fade.setToValue(1);

        fade.play();

        // =========================================================
        // SPLASH TIMER
        // =========================================================

        Timeline splashTimer =
                new Timeline(
                        new KeyFrame(
                                Duration.seconds(4),
                                e -> {

                                    animation.stop();
                                    gifTimeline.stop();

                                    WelcomePage welcomePage =
                                            new WelcomePage();

                                    // YOUR EXISTING CALL - UNCHANGED
                                    splashStage.setScene(
                                            welcomePage
                                                    .getWelcomeScreen()
                                    );
                                }
                        )
                );

        splashTimer.play();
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

            // -----------------------------------------------------
            // FIRST: load directly from src/main/resources
            // -----------------------------------------------------

            File gifFile =
                    new File(filePath);

            if (gifFile.exists()) {

                System.out.println(
                        "GIF FOUND FROM FILE:"
                );

                System.out.println(
                        gifFile.getAbsolutePath()
                );

                input =
                        gifFile.toURI()
                                .toURL()
                                .openStream();
            }

            // -----------------------------------------------------
            // SECOND: try classpath
            // -----------------------------------------------------

            if (input == null) {

                URL gifUrl =
                        getClass().getResource(
                                resourcePath
                        );

                if (gifUrl != null) {

                    System.out.println(
                            "GIF FOUND FROM RESOURCES:"
                    );

                    System.out.println(
                            gifUrl
                    );

                    input =
                            gifUrl.openStream();
                }
            }

            // -----------------------------------------------------
            // GIF NOT FOUND
            // -----------------------------------------------------

            if (input == null) {

                System.out.println(
                        "================================"
                );

                System.out.println(
                        "GIF NOT FOUND"
                );

                System.out.println(
                        filePath
                );

                System.out.println(
                        "================================"
                );

                return;
            }

            // -----------------------------------------------------
            // READ GIF
            // -----------------------------------------------------

            ImageInputStream imageInput =
                    ImageIO.createImageInputStream(
                            input
                    );

            ImageReader reader =
                    ImageIO
                            .getImageReadersByFormatName(
                                    "gif"
                            )
                            .next();

            reader.setInput(
                    imageInput,
                    false
            );

            int frameCount =
                    reader.getNumImages(true);

            System.out.println(
                    "GIF FRAMES: "
                            + frameCount
            );

            for (int i = 0;
                 i < frameCount;
                 i++) {

                BufferedImage bufferedImage =
                        reader.read(i);

                ByteArrayOutputStream output =
                        new ByteArrayOutputStream();

                ImageIO.write(
                        bufferedImage,
                        "png",
                        output
                );

                Image image =
                        new Image(
                                new ByteArrayInputStream(
                                        output.toByteArray()
                                )
                        );

                frames.add(image);

                delays.add(
                        getDelay(
                                reader.getImageMetadata(i)
                        )
                );
            }

            reader.dispose();
            imageInput.close();
            input.close();

            System.out.println(
                    "GIF LOADED SUCCESSFULLY"
            );

        } catch (Exception e) {

            System.out.println(
                    "GIF ERROR:"
            );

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