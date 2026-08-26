package com.core2web.payment;

import com.core2web.controller.PaymentController;

import javafx.application.Platform;
import javafx.scene.control.Alert;

public class RazorpayBridge {

    private final String buyerId;
    private final double amount;
    private final PaymentController paymentController;
    private final Runnable onSuccess;
    private final Runnable onCancel;

    public RazorpayBridge(
            String buyerId,
            double amount,
            PaymentController paymentController,
            Runnable onSuccess,
            Runnable onCancel) {

        this.buyerId = buyerId;
        this.amount = amount;
        this.paymentController = paymentController;
        this.onSuccess = onSuccess;
        this.onCancel = onCancel;
    }

    public void paymentSuccess(
            String paymentId,
            String orderId,
            String signature) {

        Platform.runLater(() -> {

            boolean verified =
                    paymentController.verifyRazorpayPayment(
                            buyerId,
                            orderId,
                            paymentId,
                            signature
                    );

            if (verified) {

                if (onSuccess != null) {
                    onSuccess.run();
                }

            } else {

                showAlert(
                        "Payment Verification Failed",
                        "The payment could not be verified."
                );
            }
        });
    }

    public void paymentCancelled() {

        Platform.runLater(() -> {

            if (onCancel != null) {
                onCancel.run();
            }
        });
    }

    public void paymentFailed(
            String code,
            String description) {

        Platform.runLater(() -> {

            showAlert(
                    "Payment Failed",
                    description
            );
        });
    }

    private void showAlert(
            String title,
            String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.show();
    }
}