package com.core2web.payment;

import java.net.URL;

import com.core2web.config.RazorpayConfig;
import com.core2web.controller.PaymentController;

import javafx.concurrent.Worker;

import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;

import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Modality;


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


   
    DialogPane dialogPane =
            new DialogPane();

    dialogPane.setContent(
            webView
    );

    dialogPane.setPrefWidth(500);
    dialogPane.setPrefHeight(700);

    dialogPane.setStyle(
            "-fx-background-color: #0D101C;" +
            "-fx-padding: 0;"
    );


  
    Dialog<Void> dialog =
            new Dialog<>();

    dialog.setDialogPane(
            dialogPane
    );

    dialog.setTitle(
            "AUCTIZ - Wallet Recharge"
    );

    dialog.setHeaderText(null);

    dialog.initModality(
            Modality.APPLICATION_MODAL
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

                                                dialog.close();

                                                if (onSuccess != null) {
                                                    onSuccess.run();
                                                }
                                            },

                                         
                                            () -> {

                                                dialog.close();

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


    
    dialog.setOnCloseRequest(
            e -> {

                if (onCancel != null) {
                    onCancel.run();
                }
            }
    );


   
    dialog.showAndWait();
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