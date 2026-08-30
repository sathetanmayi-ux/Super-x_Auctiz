package com.core2web.view;

import javafx.animation.*;
import javafx.geometry.Pos;
import javafx.scene.Group;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Ellipse;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class HammerAnimation extends Pane {

    private final Group hammerGroup;
    private final ImageView hammer;

    private final Ellipse impactGlow;
    private final Rectangle target;

    public HammerAnimation() {

        setPrefSize(500, 500);

        setStyle(
            "-fx-background-color: #07040D;"
        );

        /*
         * ==========================================
         * HAMMER IMAGE
         * ==========================================
         */

        Image image = new Image(
            getClass()
                .getResource("/assets/images/hammer.png")
                .toExternalForm()
        );

        hammer = new ImageView(image);

        hammer.setPreserveRatio(true);

        hammer.setFitWidth(250);

        /*
         * Group allows us to animate the complete
         * hammer together.
         */

        hammerGroup = new Group(hammer);

        hammerGroup.setLayoutX(125);
        hammerGroup.setLayoutY(40);

        /*
         * Purple glow
         */

        DropShadow glow = new DropShadow();

        glow.setColor(
            Color.rgb(130, 40, 255, 0.75)
        );

        glow.setRadius(18);

        glow.setSpread(0.25);

        hammerGroup.setEffect(glow);

        getChildren().add(hammerGroup);


        /*
         * ==========================================
         * TARGET
         * ==========================================
         */

        target = new Rectangle(
            190,
            45
        );

        target.setArcWidth(25);
        target.setArcHeight(25);

        target.setFill(Color.WHITE);

        target.setStroke(
            Color.web("#C98BFF")
        );

        target.setStrokeWidth(2);

        target.setLayoutX(155);
        target.setLayoutY(390);

        DropShadow targetShadow = new DropShadow();

        targetShadow.setColor(
            Color.rgb(130, 40, 255, 0.55)
        );

        targetShadow.setRadius(18);

        target.setEffect(targetShadow);

        getChildren().add(target);


        /*
         * ==========================================
         * IMPACT GLOW
         * ==========================================
         */

        impactGlow = new Ellipse(
            80,
            20
        );

        impactGlow.setFill(
            Color.rgb(145, 50, 255, 0.5)
        );

        impactGlow.setLayoutX(210);
        impactGlow.setLayoutY(385);

        impactGlow.setOpacity(0);

        getChildren().add(impactGlow);


        /*
         * Start animation
         */

        playAnimation();
    }


    /*
     * ==============================================
     * ANIMATION
     * ==============================================
     */

    private void playAnimation() {

        Timeline timeline = new Timeline();


        /*
         * ==========================================
         * 0 ms
         * HAMMER STARTS SMALL / HIDDEN
         * ==========================================
         */

        timeline.getKeyFrames().add(

            new KeyFrame(
                Duration.ZERO,

                new KeyValue(
                    hammerGroup.opacityProperty(),
                    0
                ),

                new KeyValue(
                    hammerGroup.scaleXProperty(),
                    0.45
                ),

                new KeyValue(
                    hammerGroup.scaleYProperty(),
                    0.45
                ),

                new KeyValue(
                    hammerGroup.translateXProperty(),
                    0
                ),

                new KeyValue(
                    hammerGroup.translateYProperty(),
                    -30
                ),

                new KeyValue(
                    hammerGroup.rotateProperty(),
                    0
                )
            )
        );


        /*
         * ==========================================
         * 300 ms
         * HAMMER APPEARS
         * ==========================================
         */

        timeline.getKeyFrames().add(

            new KeyFrame(
                Duration.millis(300),

                new KeyValue(
                    hammerGroup.opacityProperty(),
                    1,
                    Interpolator.EASE_OUT
                ),

                new KeyValue(
                    hammerGroup.scaleXProperty(),
                    1,
                    Interpolator.EASE_OUT
                ),

                new KeyValue(
                    hammerGroup.scaleYProperty(),
                    1,
                    Interpolator.EASE_OUT
                ),

                new KeyValue(
                    hammerGroup.translateYProperty(),
                    0,
                    Interpolator.EASE_OUT
                )
            )
        );


        /*
         * ==========================================
         * 800 ms
         * COMES TOWARDS SCREEN
         * ==========================================
         *
         * Large scale = comes toward viewer
         */

        timeline.getKeyFrames().add(

            new KeyFrame(
                Duration.millis(800),

                new KeyValue(
                    hammerGroup.scaleXProperty(),
                    1.65,
                    Interpolator.EASE_BOTH
                ),

                new KeyValue(
                    hammerGroup.scaleYProperty(),
                    1.65,
                    Interpolator.EASE_BOTH
                ),

                new KeyValue(
                    hammerGroup.translateYProperty(),
                    35,
                    Interpolator.EASE_BOTH
                )
            )
        );


        /*
         * ==========================================
         * 1050 ms
         * HOLD CLOSE
         * ==========================================
         */

        timeline.getKeyFrames().add(

            new KeyFrame(
                Duration.millis(1050),

                new KeyValue(
                    hammerGroup.scaleXProperty(),
                    1.65
                ),

                new KeyValue(
                    hammerGroup.scaleYProperty(),
                    1.65
                )
            )
        );


        /*
         * ==========================================
         * 1450 ms
         * GOES BACK
         * ==========================================
         */

        timeline.getKeyFrames().add(

            new KeyFrame(
                Duration.millis(1450),

                new KeyValue(
                    hammerGroup.scaleXProperty(),
                    1,
                    Interpolator.EASE_BOTH
                ),

                new KeyValue(
                    hammerGroup.scaleYProperty(),
                    1,
                    Interpolator.EASE_BOTH
                ),

                new KeyValue(
                    hammerGroup.translateYProperty(),
                    0,
                    Interpolator.EASE_BOTH
                )
            )
        );


        /*
         * ==========================================
         * 1750 ms
         * PULL BACK
         * ==========================================
         */

        timeline.getKeyFrames().add(

            new KeyFrame(
                Duration.millis(1750),

                new KeyValue(
                    hammerGroup.rotateProperty(),
                    -35,
                    Interpolator.EASE_OUT
                ),

                new KeyValue(
                    hammerGroup.translateXProperty(),
                    -15,
                    Interpolator.EASE_OUT
                ),

                new KeyValue(
                    hammerGroup.translateYProperty(),
                    -10,
                    Interpolator.EASE_OUT
                )
            )
        );


        /*
         * ==========================================
         * 2050 ms
         * SWING DOWN
         * ==========================================
         */

        timeline.getKeyFrames().add(

            new KeyFrame(
                Duration.millis(2050),

                new KeyValue(
                    hammerGroup.rotateProperty(),
                    42,
                    Interpolator.EASE_IN
                ),

                new KeyValue(
                    hammerGroup.translateXProperty(),
                    20,
                    Interpolator.EASE_IN
                ),

                new KeyValue(
                    hammerGroup.translateYProperty(),
                    65,
                    Interpolator.EASE_IN
                )
            )
        );


        /*
         * ==========================================
         * 2180 ms
         * HIT
         * ==========================================
         */

        timeline.getKeyFrames().add(

            new KeyFrame(
                Duration.millis(2180),

                new KeyValue(
                    hammerGroup.rotateProperty(),
                    15,
                    Interpolator.EASE_IN
                ),

                new KeyValue(
                    hammerGroup.translateXProperty(),
                    5
                ),

                new KeyValue(
                    hammerGroup.translateYProperty(),
                    105
                ),

                new KeyValue(
                    hammerGroup.scaleXProperty(),
                    1.08
                ),

                new KeyValue(
                    hammerGroup.scaleYProperty(),
                    1.08
                )
            )
        );


        /*
         * ==========================================
         * 2250 ms
         * REBOUND
         * ==========================================
         */

        timeline.getKeyFrames().add(

            new KeyFrame(
                Duration.millis(2250),

                new KeyValue(
                    hammerGroup.rotateProperty(),
                    -8,
                    Interpolator.EASE_OUT
                ),

                new KeyValue(
                    hammerGroup.translateYProperty(),
                    45,
                    Interpolator.EASE_OUT
                ),

                new KeyValue(
                    hammerGroup.scaleXProperty(),
                    1
                ),

                new KeyValue(
                    hammerGroup.scaleYProperty(),
                    1
                )
            )
        );


        /*
         * ==========================================
         * 2700 ms
         * RETURN
         * ==========================================
         */

        timeline.getKeyFrames().add(

            new KeyFrame(
                Duration.millis(2700),

                new KeyValue(
                    hammerGroup.rotateProperty(),
                    0,
                    Interpolator.EASE_BOTH
                ),

                new KeyValue(
                    hammerGroup.translateXProperty(),
                    0,
                    Interpolator.EASE_BOTH
                ),

                new KeyValue(
                    hammerGroup.translateYProperty(),
                    0,
                    Interpolator.EASE_BOTH
                )
            )
        );


        /*
         * ==========================================
         * 3200 ms
         * RESET
         * ==========================================
         */

        timeline.getKeyFrames().add(

            new KeyFrame(
                Duration.millis(3200),

                new KeyValue(
                    hammerGroup.opacityProperty(),
                    0
                ),

                new KeyValue(
                    hammerGroup.scaleXProperty(),
                    0.45
                ),

                new KeyValue(
                    hammerGroup.scaleYProperty(),
                    0.45
                ),

                new KeyValue(
                    hammerGroup.translateYProperty(),
                    -30
                )
            )
        );


        /*
         * ==========================================
         * TARGET HIT ANIMATION
         * ==========================================
         */

        Timeline targetAnimation = new Timeline(

            new KeyFrame(
                Duration.ZERO,
                new KeyValue(
                    target.scaleXProperty(),
                    1
                )
            ),

            new KeyFrame(
                Duration.millis(2180),
                new KeyValue(
                    target.scaleXProperty(),
                    1
                )
            ),

            new KeyFrame(
                Duration.millis(2240),
                new KeyValue(
                    target.scaleXProperty(),
                    0.88,
                    Interpolator.EASE_IN
                ),

                new KeyValue(
                    target.scaleYProperty(),
                    0.88,
                    Interpolator.EASE_IN
                )
            ),

            new KeyFrame(
                Duration.millis(2310),
                new KeyValue(
                    target.scaleXProperty(),
                    1.08,
                    Interpolator.EASE_OUT
                ),

                new KeyValue(
                    target.scaleYProperty(),
                    1.08,
                    Interpolator.EASE_OUT
                )
            ),

            new KeyFrame(
                Duration.millis(2420),
                new KeyValue(
                    target.scaleXProperty(),
                    1
                ),

                new KeyValue(
                    target.scaleYProperty(),
                    1
                )
            )
        );


        /*
         * ==========================================
         * IMPACT GLOW
         * ==========================================
         */

        Timeline impactAnimation = new Timeline(

            new KeyFrame(
                Duration.ZERO,

                new KeyValue(
                    impactGlow.opacityProperty(),
                    0
                ),

                new KeyValue(
                    impactGlow.scaleXProperty(),
                    0.3
                ),

                new KeyValue(
                    impactGlow.scaleYProperty(),
                    0.3
                )
            ),

            new KeyFrame(
                Duration.millis(2180),

                new KeyValue(
                    impactGlow.opacityProperty(),
                    0
                )
            ),

            new KeyFrame(
                Duration.millis(2230),

                new KeyValue(
                    impactGlow.opacityProperty(),
                    0.9
                ),

                new KeyValue(
                    impactGlow.scaleXProperty(),
                    1.3
                ),

                new KeyValue(
                    impactGlow.scaleYProperty(),
                    1.3
                )
            ),

            new KeyFrame(
                Duration.millis(2400),

                new KeyValue(
                    impactGlow.opacityProperty(),
                    0
                ),

                new KeyValue(
                    impactGlow.scaleXProperty(),
                    2
                ),

                new KeyValue(
                    impactGlow.scaleYProperty(),
                    2
                )
            )
        );


        /*
         * Repeat forever
         */

        timeline.setCycleCount(
            Animation.INDEFINITE
        );

        targetAnimation.setCycleCount(
            Animation.INDEFINITE
        );

        impactAnimation.setCycleCount(
            Animation.INDEFINITE
        );


        timeline.play();
        targetAnimation.play();
        impactAnimation.play();
    }
}