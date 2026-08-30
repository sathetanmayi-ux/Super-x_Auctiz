package com.core2web.view.Buyer;

import java.net.URL;
import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.util.List;

import com.core2web.config.RazorpayConfig;
import com.core2web.controller.BuyerController;
import com.core2web.controller.PaymentController;
import com.core2web.controller.WalletController;
import com.core2web.model.BuyerModel;
import com.core2web.model.PaymentModel;
import com.core2web.model.WalletModel;


import javafx.application.Platform;
import javafx.concurrent.Worker;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;

import netscape.javascript.JSObject;

public class BuyerWallet {

        private static final String BG = "#18051F";
        private static final String DARK = "#0A0D18";
        private static final String CARD = "#111524";
        private static final String BORDER = "#292338";
        private static final String PURPLE = "#7020D5";
        private static final String LIGHT_PURPLE = "#C084FC";
        private static final String MUTED = "#AAA6B8";
        private static final String WHITE = "#FFFFFF";
        private static final String GREEN = "#5EE08C";
        private static final String RED = "#FF6478";

        private final String buyerId;

        private final WalletController walletController = new WalletController();

        private final PaymentController paymentController = new PaymentController();

        private final DecimalFormat moneyFormat = new DecimalFormat("#,##0.00");

        private final VBox content = new VBox(20);

        private final Label balanceLabel = new Label();

        private final Label availableLabel = new Label();

        private final VBox transactionsBox = new VBox(8);

        private WebView razorpayWebView;

        private WebEngine razorpayEngine;

        private BuyerModel buyerModel;
        private BuyerController buyerController;

        public BuyerWallet(String buyerId) {
                this.buyerId = buyerId;
                buyerModel= buyerController.getBuyerById(buyerId);
        }

        public VBox getContent() {

                content.setPadding(
                                new Insets(25));

                content.setStyle(
                                "-fx-background-color:" +
                                                BG + ";");

                content.getChildren().clear();

                content.getChildren().addAll(
                                createHeader(),
                                createBalanceCard(),
                                createMainContent());

                refreshWallet();

                return content;
        }

        private HBox createHeader() {

                HBox header = new HBox();

                header.setAlignment(
                                Pos.CENTER_LEFT);

                Label title = new Label("Wallet");

                title.setStyle(
                                "-fx-text-fill:" + WHITE + ";" +
                                                "-fx-font-size:27px;" +
                                                "-fx-font-weight:bold;");

                Region spacer = new Region();

                HBox.setHgrow(
                                spacer,
                                Priority.ALWAYS);

                Button refresh = new Button("↻ Refresh");

                refresh.setPrefHeight(36);

                refresh.setStyle(
                                "-fx-background-color:" +
                                                DARK + ";" +
                                                "-fx-border-color:" +
                                                BORDER + ";" +
                                                "-fx-border-radius:8;" +
                                                "-fx-background-radius:8;" +
                                                "-fx-text-fill:" +
                                                MUTED + ";" +
                                                "-fx-font-size:11px;");

                refresh.setOnAction(
                                e -> refreshWallet());

                header.getChildren().addAll(
                                title,
                                spacer,
                                refresh);

                return header;
        }

        private VBox createBalanceCard() {

                VBox card = new VBox(12);

                card.setPadding(
                                new Insets(22));

                card.setStyle(
                                "-fx-background-color:" +
                                                DARK + ";" +
                                                "-fx-border-color:" +
                                                BORDER + ";" +
                                                "-fx-border-radius:14;" +
                                                "-fx-background-radius:14;");

                Label heading = new Label(
                                "Available Balance");

                heading.setStyle(
                                "-fx-text-fill:" +
                                                MUTED + ";" +
                                                "-fx-font-size:12px;");

                balanceLabel.setStyle(
                                "-fx-text-fill:" +
                                                WHITE + ";" +
                                                "-fx-font-size:30px;" +
                                                "-fx-font-weight:bold;");

                availableLabel.setStyle(
                                "-fx-text-fill:" +
                                                GREEN + ";" +
                                                "-fx-font-size:11px;");

                HBox buttons = new HBox(10);

                Button topUp = new Button(
                                "+ Add Money");

                topUp.setPrefHeight(40);
                topUp.setPrefWidth(140);

                topUp.setStyle(
                                "-fx-background-color:" +
                                                PURPLE + ";" +
                                                "-fx-text-fill:white;" +
                                                "-fx-font-size:12px;" +
                                                "-fx-font-weight:bold;" +
                                                "-fx-background-radius:8;");

                topUp.setOnAction(
                                e -> showTopUpDialog());

                Button history = new Button(
                                "Transaction History");

                history.setPrefHeight(40);

                history.setStyle(
                                "-fx-background-color:#21152D;" +
                                                "-fx-border-color:#49305D;" +
                                                "-fx-border-radius:8;" +
                                                "-fx-background-radius:8;" +
                                                "-fx-text-fill:" +
                                                LIGHT_PURPLE + ";" +
                                                "-fx-font-size:11px;");

                buttons.getChildren().addAll(
                                topUp,
                                history);

                card.getChildren().addAll(
                                heading,
                                balanceLabel,
                                availableLabel,
                                buttons);

                return card;
        }

        private HBox createMainContent() {

                HBox main = new HBox(20);

                VBox transactions = createTransactionsSection();

                VBox actions = createActionsSection();

                HBox.setHgrow(
                                transactions,
                                Priority.ALWAYS);

                main.getChildren().addAll(
                                transactions,
                                actions);

                return main;
        }

        private VBox createTransactionsSection() {

                VBox box = new VBox(12);

                box.setPadding(
                                new Insets(18));

                box.setStyle(
                                "-fx-background-color:" +
                                                CARD + ";" +
                                                "-fx-border-color:" +
                                                BORDER + ";" +
                                                "-fx-border-radius:12;" +
                                                "-fx-background-radius:12;");

                Label title = new Label(
                                "Recent Transactions");

                title.setStyle(
                                "-fx-text-fill:" +
                                                WHITE + ";" +
                                                "-fx-font-size:16px;" +
                                                "-fx-font-weight:bold;");

                ScrollPane scroll = new ScrollPane(
                                transactionsBox);

                scroll.setFitToWidth(true);

                scroll.setPrefHeight(330);

                scroll.setHbarPolicy(
                                ScrollPane.ScrollBarPolicy.NEVER);

                scroll.setStyle(
                                "-fx-background-color:" +
                                                CARD + ";" +
                                                "-fx-background:" +
                                                CARD + ";" +
                                                "-fx-border-color:transparent;");

                box.getChildren().addAll(
                                title,
                                scroll);

                return box;
        }

        private VBox createActionsSection() {

                VBox box = new VBox(12);

                box.setPrefWidth(260);

                box.setPadding(
                                new Insets(18));

                box.setStyle(
                                "-fx-background-color:" +
                                                CARD + ";" +
                                                "-fx-border-color:" +
                                                BORDER + ";" +
                                                "-fx-border-radius:12;" +
                                                "-fx-background-radius:12;");

                Label title = new Label(
                                "Wallet Actions");

                title.setStyle(
                                "-fx-text-fill:" +
                                                WHITE + ";" +
                                                "-fx-font-size:16px;" +
                                                "-fx-font-weight:bold;");

                Label info = new Label(
                                "Your wallet is used for auction payments.");

                info.setWrapText(true);

                info.setStyle(
                                "-fx-text-fill:" +
                                                MUTED + ";" +
                                                "-fx-font-size:11px;");

                Button payment = new Button(
                                "Pay for Auction");

                payment.setPrefWidth(220);
                payment.setPrefHeight(42);

                payment.setStyle(
                                "-fx-background-color:#25153A;" +
                                                "-fx-border-color:#573170;" +
                                                "-fx-border-radius:8;" +
                                                "-fx-background-radius:8;" +
                                                "-fx-text-fill:" +
                                                LIGHT_PURPLE + ";" +
                                                "-fx-font-size:12px;" +
                                                "-fx-font-weight:bold;");

                payment.setOnAction(
                                e -> showAuctionPaymentDialog());

                box.getChildren().addAll(
                                title,
                                info,
                                payment);

                return box;
        }

        private void showTopUpDialog() {

                Dialog<ButtonType> dialog = new Dialog<>();

                dialog.setTitle(
                                "Add Money");

                VBox box = new VBox(12);

                box.setPadding(
                                new Insets(20));

                Label title = new Label(
                                "Enter amount to add");

                title.setStyle(
                                "-fx-font-size:15px;" +
                                                "-fx-font-weight:bold;");

                TextField amountField = new TextField();

                amountField.setPromptText(
                                "Amount in ₹");

                Button proceed = new Button(
                                "Proceed to Payment");

                proceed.setPrefWidth(160);

                proceed.setOnAction(
                                e -> {

                                        try {

                                                double amount = Double.parseDouble(
                                                                amountField
                                                                                .getText()
                                                                                .trim());

                                                if (amount <= 0) {

                                                        showError(
                                                                        "Amount must be greater than ₹0.");

                                                        return;
                                                }

                                                dialog.close();

                                                openRazorpayCheckout(
                                                                amount);

                                        } catch (NumberFormatException ex) {

                                                showError(
                                                                "Please enter a valid amount.");
                                        }
                                });

                box.getChildren().addAll(
                                title,
                                amountField,
                                proceed);

                dialog.getDialogPane()
                                .setContent(box);

                dialog.getDialogPane()
                                .getButtonTypes()
                                .add(
                                                ButtonType.CLOSE);

                dialog.showAndWait();
        }

     private void openRazorpayCheckout(
        double amount) {

    String orderId =
            paymentController.createRazorpayOrder(
                    buyerId,
                    amount
            );

    if (orderId == null ||
            orderId.isBlank()) {

        showError(
                "Unable to create Razorpay order."
        );

        return;
    }

    razorpayWebView =
            new WebView();

    razorpayEngine =
            razorpayWebView.getEngine();

    razorpayEngine.setJavaScriptEnabled(true);

    URL resource =
            getClass()
                    .getResource(
                            "/razorpay/RazorpayCheckout.html"
                    );

    if (resource == null) {

        showError(
                "RazorpayCheckout.html was not found."
        );

        return;
    }

    VBox paymentBox =
            new VBox(
                    razorpayWebView
            );

    paymentBox.setPadding(
            new Insets(10)
    );

    paymentBox.setStyle(
            "-fx-background-color:" +
                    BG + ";"
    );

    VBox.setVgrow(
            razorpayWebView,
            Priority.ALWAYS
    );

    content.getChildren().clear();

    content.getChildren().add(
            paymentBox
    );

    razorpayEngine
            .getLoadWorker()
            .stateProperty()
            .addListener(
                    (obs, oldState, newState) -> {

                        if (newState ==
                                Worker.State.SUCCEEDED) {

                            try {

                                setupJavaBridge();

                                String keyId =
                                        RazorpayConfig
                                                .getKeyId();

                                String buyerName = buyerModel.getFullName();
                                       

                                String script =
                                        "window.startCheckout(" +
                                        "'" +
                                        escape(keyId) +
                                        "'," +
                                        "'" +
                                        escape(orderId) +
                                        "'," +
                                        Math.round(
                                                amount * 100
                                        ) +
                                        "," +
                                        "'" +
                                        escape(buyerName) +
                                        "'" +
                                        ")";

                                razorpayEngine
                                        .executeScript(
                                                script
                                        );

                            } catch (Exception ex) {

                                ex.printStackTrace();

                                restoreWalletView();

                                showError(
                                        "Unable to open Razorpay Checkout."
                                );
                            }
                        }
                    }
            );

    razorpayEngine.load(
            resource.toExternalForm()
    );
}
        private void setupJavaBridge() {

                JSObject window = (JSObject) razorpayEngine.executeScript(
                                "window");

                window.setMember(
                                "javaBridge",
                                new RazorpayBridge());
        }

        private String escape(
                        String value) {

                if (value == null) {
                        return "";
                }

                return value
                                .replace(
                                                "\\",
                                                "\\\\")
                                .replace(
                                                "'",
                                                "\\'")
                                .replace(
                                                "\n",
                                                "")
                                .replace(
                                                "\r",
                                                "");
        }

        private void showAuctionPaymentDialog() {

                Dialog<ButtonType> dialog = new Dialog<>();

                dialog.setTitle(
                                "Auction Payment");

                VBox box = new VBox(12);

                box.setPadding(
                                new Insets(20));

                Label title = new Label(
                                "Enter Auction ID");

                title.setStyle(
                                "-fx-font-size:15px;" +
                                                "-fx-font-weight:bold;");

                TextField auctionField = new TextField();

                auctionField.setPromptText(
                                "AUC-XXXXXXXX");

                Button pay = new Button(
                                "Pay from Wallet");

                pay.setPrefWidth(140);

                pay.setOnAction(
                                e -> {

                                        String auctionId = auctionField
                                                        .getText()
                                                        .trim();

                                        if (auctionId.isBlank()) {

                                                showError(
                                                                "Please enter an auction ID.");

                                                return;
                                        }

                                        boolean success = paymentController
                                                        .payForAuction(
                                                                        buyerId,
                                                                        auctionId);

                                        if (success) {

                                                dialog.close();

                                                refreshWallet();

                                                showSuccess(
                                                                "Auction payment completed successfully.");

                                        } else {

                                                showError(
                                                                "Auction payment failed. Check that you are the winner and have sufficient wallet balance.");
                                        }
                                });

                box.getChildren().addAll(
                                title,
                                auctionField,
                                pay);

                dialog.getDialogPane()
                                .setContent(box);

                dialog.getDialogPane()
                                .getButtonTypes()
                                .add(
                                                ButtonType.CLOSE);

                dialog.showAndWait();
        }

        private void refreshWallet() {

                WalletModel wallet = walletController.getByBuyerId(
                                buyerId);

                double balance = wallet == null
                                ? 0.0
                                : wallet.getBalance();

                balanceLabel.setText(
                                "₹ " +
                                                moneyFormat.format(
                                                                balance));

                availableLabel.setText(
                                "Available for auction payments");

                loadTransactions();
        }

        private void loadTransactions() {

                transactionsBox
                                .getChildren()
                                .clear();

                List<PaymentModel> payments = paymentController
                                .getByBuyerId(
                                                buyerId);

                if (payments == null ||
                                payments.isEmpty()) {

                        Label empty = new Label(
                                        "No transactions yet.");

                        empty.setStyle(
                                        "-fx-text-fill:" +
                                                        MUTED + ";" +
                                                        "-fx-font-size:11px;" +
                                                        "-fx-padding:15px;");

                        transactionsBox
                                        .getChildren()
                                        .add(empty);

                        return;
                }

                for (PaymentModel payment : payments) {

                        transactionsBox
                                        .getChildren()
                                        .add(
                                                        createTransaction(
                                                                        payment));
                }
        }

        private HBox createTransaction(
                        PaymentModel payment) {

                HBox row = new HBox(12);

                row.setPadding(
                                new Insets(10));

                row.setAlignment(
                                Pos.CENTER_LEFT);

                row.setStyle(
                                "-fx-background-color:#0A0D18;" +
                                                "-fx-background-radius:8;" +
                                                "-fx-border-color:#292338;" +
                                                "-fx-border-radius:8;");

                boolean recharge = "WALLET_RECHARGE"
                                .equalsIgnoreCase(
                                                payment.getPaymentType());

                Label icon = new Label(
                                recharge
                                                ? "＋"
                                                : "₹");

                icon.setStyle(
                                "-fx-text-fill:" +
                                                (recharge
                                                                ? GREEN
                                                                : LIGHT_PURPLE)
                                                +
                                                ";" +
                                                "-fx-font-size:18px;");

                VBox details = new VBox(3);

                Label name = new Label(
                                recharge
                                                ? "Wallet Top Up"
                                                : "Auction Payment");

                name.setStyle(
                                "-fx-text-fill:" +
                                                WHITE + ";" +
                                                "-fx-font-size:11px;" +
                                                "-fx-font-weight:bold;");

                Label date = new Label(
                                formatDate(
                                                payment.getCreatedAt()));

                date.setStyle(
                                "-fx-text-fill:" +
                                                MUTED + ";" +
                                                "-fx-font-size:9px;");

                Label status = new Label(
                                payment.getStatus());

                status.setStyle(
                                "-fx-text-fill:" +
                                                ("SUCCESS".equalsIgnoreCase(
                                                                payment.getStatus())
                                                                                ? GREEN
                                                                                : MUTED)
                                                +
                                                ";" +
                                                "-fx-font-size:9px;");

                details.getChildren().addAll(
                                name,
                                date,
                                status);

                Region spacer = new Region();

                HBox.setHgrow(
                                spacer,
                                Priority.ALWAYS);

                Label amount = new Label(
                                (recharge
                                                ? "+"
                                                : "-") +
                                                " ₹" +
                                                moneyFormat.format(
                                                                payment.getAmount()));

                amount.setStyle(
                                "-fx-text-fill:" +
                                                (recharge
                                                                ? GREEN
                                                                : RED)
                                                +
                                                ";" +
                                                "-fx-font-size:12px;" +
                                                "-fx-font-weight:bold;");

                row.getChildren().addAll(
                                icon,
                                details,
                                spacer,
                                amount);

                return row;
        }

        private String formatDate(
                        String date) {

                if (date == null ||
                                date.isBlank()) {

                        return "";
                }

                try {

                        return LocalDateTime
                                        .parse(date)
                                        .toLocalDate()
                                        .toString();

                } catch (Exception e) {

                        return date;
                }
        }

        private void restoreWalletView() {

                content.getChildren().clear();

                content.getChildren().addAll(
                                createHeader(),
                                createBalanceCard(),
                                createMainContent());

                refreshWallet();
        }

        private void showSuccess(
                        String message) {

                Alert alert = new Alert(
                                Alert.AlertType.INFORMATION);

                alert.setTitle(
                                "Success");

                alert.setHeaderText(
                                null);

                alert.setContentText(
                                message);

                alert.showAndWait();
        }

        private void showError(
                        String message) {

                Alert alert = new Alert(
                                Alert.AlertType.ERROR);

                alert.setTitle(
                                "Wallet");

                alert.setHeaderText(
                                null);

                alert.setContentText(
                                message);

                alert.showAndWait();
        }

        public class RazorpayBridge {

                public void paymentSuccess(
                                String paymentId,
                                String orderId,
                                String signature) {

                        Platform.runLater(
                                        () -> {

                                                boolean verified = paymentController
                                                                .verifyRazorpayPayment(
                                                                                buyerId,
                                                                                orderId,
                                                                                paymentId,
                                                                                signature);

                                                if (verified) {

                                                        restoreWalletView();

                                                        showSuccess(
                                                                        "Payment successful. Wallet balance has been updated.");

                                                } else {

                                                        restoreWalletView();

                                                        showError(
                                                                        "Payment verification failed. Your wallet was not credited.");
                                                }
                                        });
                }

                public void paymentCancelled() {

                        Platform.runLater(
                                        () -> {

                                                restoreWalletView();

                                                showError(
                                                                "Payment was cancelled.");
                                        });
                }

                public void paymentFailed(
                                String message) {

                        Platform.runLater(
                                        () -> {

                                                restoreWalletView();

                                                showError(
                                                                "Payment failed: " +
                                                                                message);
                                        });
                }
        }
}