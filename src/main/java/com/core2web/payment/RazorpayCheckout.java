package com.core2web.payment;

import java.net.URL;

import com.core2web.config.RazorpayConfig;
import com.core2web.controller.PaymentController;

import javafx.concurrent.Worker;
import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Modality;
import javafx.stage.Stage;

import netscape.javascript.JSObject;

public class RazorpayCheckout {

    public static void open(
            String buyerId,
            double amount,
            PaymentController paymentController,
            Runnable onSuccess,
            Runnable onCancel) {

        String orderId =
                paymentController.createRazorpayOrder(
                        buyerId,
                        amount
                );

        if (orderId == null) {
            return;
        }

        WebView webView =
                new WebView();

        WebEngine engine =
                webView.getEngine();

        URL resource =
                RazorpayCheckout.class
                        .getResource(
                                "/razorpay/RazorpayCheckout.html"
                        );

        if (resource == null) {
            return;
        }

        engine.load(
                resource.toExternalForm()
        );

        Stage stage =
                new Stage();

        stage.initModality(
                Modality.APPLICATION_MODAL
        );

        stage.setTitle(
                "AUCTIZ - Wallet Recharge"
        );

        stage.setWidth(500);
        stage.setHeight(700);

        StackPane root =
                new StackPane(
                        webView
                );

        stage.setScene(
                new Scene(root)
        );

        engine.getLoadWorker()
                .stateProperty()
                .addListener(
                        (obs, oldState, newState) -> {

                            if (newState ==
                                    Worker.State.SUCCEEDED) {

                                JSObject window =
                                        (JSObject)
                                        engine.executeScript(
                                                "window"
                                        );

                                RazorpayBridge bridge =
                                        new RazorpayBridge(
                                                buyerId,
                                                amount,
                                                paymentController,
                                                () -> {
                                                    stage.close();

                                                    if (onSuccess != null) {
                                                        onSuccess.run();
                                                    }
                                                },
                                                () -> {
                                                    stage.close();

                                                    if (onCancel != null) {
                                                        onCancel.run();
                                                    }
                                                }
                                        );

                                window.setMember(
                                        "javaBridge",
                                        bridge
                                );

                                engine.executeScript(
                                        "startPayment(" +
                                        "'" +
                                        escape(
                                                RazorpayConfig.getKeyId()
                                        ) +
                                        "'," +
                                        "'" +
                                        escape(orderId) +
                                        "'," +
                                        Math.round(
                                                amount * 100
                                        ) +
                                        "," +
                                        "'" +
                                        escape(buyerId) +
                                        "'" +
                                        ")"
                                );
                            }
                        }
                );

        stage.show();
    }

    private static String escape(
            String value) {

        if (value == null) {
            return "";
        }

        return value
                .replace(
                        "\\",
                        "\\\\"
                )
                .replace(
                        "'",
                        "\\'"
                );
    }
}