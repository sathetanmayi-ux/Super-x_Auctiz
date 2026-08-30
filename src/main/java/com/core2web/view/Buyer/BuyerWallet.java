package com.core2web.view.buyer;

import java.awt.Desktop;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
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

    private final WalletController walletController =
            new WalletController();

    private final PaymentController paymentController =
            new PaymentController();

    private final BuyerController buyerController =
            new BuyerController();

    private final DecimalFormat moneyFormat =
            new DecimalFormat("#,##0.00");

    private final VBox content =
            new VBox(20);

    private final Label balanceLabel =
            new Label();

    private final Label availableLabel =
            new Label();

    private final VBox transactionsBox =
            new VBox(8);

    private BuyerModel buyerModel;

    public BuyerWallet(String buyerId) {

        this.buyerId = buyerId;

        buyerModel =
                buyerController.getBuyerById(
                        buyerId);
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

    // ============================================================
    // HEADER
    // ============================================================

    private HBox createHeader() {

        HBox header =
                new HBox();

        header.setAlignment(
                Pos.CENTER_LEFT);

        Label title =
                new Label("Wallet");

        title.setStyle(
                "-fx-text-fill:" +
                        WHITE + ";" +
                        "-fx-font-size:27px;" +
                        "-fx-font-weight:bold;");

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS);

        Button refresh =
                new Button("↻ Refresh");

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

    // ============================================================
    // BALANCE CARD
    // ============================================================

    private VBox createBalanceCard() {

        VBox card =
                new VBox(12);

        card.setPadding(
                new Insets(22));

        card.setStyle(
                "-fx-background-color:" +
                        DARK + ";" +
                        "-fx-border-color:" +
                        BORDER + ";" +
                        "-fx-border-radius:14;" +
                        "-fx-background-radius:14;");

        Label heading =
                new Label(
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

        HBox buttons =
                new HBox(10);

        Button topUp =
                new Button("+ Add Money");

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

        Button history =
                new Button(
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

    // ============================================================
    // MAIN CONTENT
    // ============================================================

    private HBox createMainContent() {

        HBox main =
                new HBox(20);

        VBox transactions =
                createTransactionsSection();

        VBox actions =
                createActionsSection();

        HBox.setHgrow(
                transactions,
                Priority.ALWAYS);

        main.getChildren().addAll(
                transactions,
                actions);

        return main;
    }

    // ============================================================
    // TRANSACTIONS
    // ============================================================

    private VBox createTransactionsSection() {

        VBox box =
                new VBox(12);

        box.setPadding(
                new Insets(18));

        box.setStyle(
                "-fx-background-color:" +
                        CARD + ";" +
                        "-fx-border-color:" +
                        BORDER + ";" +
                        "-fx-border-radius:12;" +
                        "-fx-background-radius:12;");

        Label title =
                new Label(
                        "Recent Transactions");

        title.setStyle(
                "-fx-text-fill:" +
                        WHITE + ";" +
                        "-fx-font-size:16px;" +
                        "-fx-font-weight:bold;");

        ScrollPane scroll =
                new ScrollPane(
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

    // ============================================================
    // ACTIONS
    // ============================================================

    private VBox createActionsSection() {

        VBox box =
                new VBox(12);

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

        Label title =
                new Label(
                        "Wallet Actions");

        title.setStyle(
                "-fx-text-fill:" +
                        WHITE + ";" +
                        "-fx-font-size:16px;" +
                        "-fx-font-weight:bold;");

        Label info =
                new Label(
                        "Your wallet is used for auction payments.");

        info.setWrapText(true);

        info.setStyle(
                "-fx-text-fill:" +
                        MUTED + ";" +
                        "-fx-font-size:11px;");

        Button payment =
                new Button(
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

    // ============================================================
    // ADD MONEY
    // ============================================================

   private void showTopUpDialog() {

    Dialog<ButtonType> dialog =
            new Dialog<>();

    dialog.setTitle(
            "Add Money");

    VBox box =
            new VBox(18);

    box.setPadding(
            new Insets(30));

    box.setPrefWidth(550);
    box.setPrefHeight(300);

    // --------------------------------------------------------
    // TITLE
    // --------------------------------------------------------

    Label title =
            new Label(
                    "Enter amount to add");

    title.setStyle(
            "-fx-font-size:20px;" +
            "-fx-font-weight:bold;");

    // --------------------------------------------------------
    // AMOUNT
    // --------------------------------------------------------

    TextField amountField =
            new TextField();

    amountField.setPromptText(
            "Amount in ₹");

    amountField.setPrefHeight(45);

    amountField.setStyle(
            "-fx-font-size:14px;");

    // --------------------------------------------------------
    // PROCEED BUTTON
    // --------------------------------------------------------

    Button proceed =
            new Button(
                    "Proceed to Payment");

    proceed.setPrefWidth(200);
    proceed.setPrefHeight(45);

    proceed.setStyle(
            "-fx-background-color:" +
                    PURPLE + ";" +
            "-fx-text-fill:white;" +
            "-fx-font-size:13px;" +
            "-fx-font-weight:bold;" +
            "-fx-background-radius:8;");

    // --------------------------------------------------------
    // PROCEED ACTION
    // --------------------------------------------------------

    proceed.setOnAction(
            e -> {

                try {

                    double amount =
                            Double.parseDouble(
                                    amountField
                                            .getText()
                                            .trim());

                    if (Double.isNaN(amount) ||
                            Double.isInfinite(amount) ||
                            amount <= 0) {

                        showError(
                                "Please enter a valid amount.");

                        return;
                    }

                    String orderId =
                            paymentController
                                    .createRazorpayOrder(
                                            buyerId,
                                            amount);

                    if (orderId == null ||
                            orderId.isBlank()) {

                        showError(
                                "Unable to create Razorpay order.");

                        return;
                    }

                    boolean browserOpened =
                            openRazorpayCheckout(
                                    amount,
                                    orderId);

                    if (!browserOpened) {
                        return;
                    }

                    // Change the same dialog
                    // into verification screen.
                    showPaymentVerificationContent(
                            dialog,
                            box,
                            orderId);

                } catch (
                        NumberFormatException ex) {

                    showError(
                            "Please enter a valid amount.");
                }
            });

    box.getChildren().addAll(
            title,
            amountField,
            proceed);

    // --------------------------------------------------------
    // DIALOG SIZE
    // --------------------------------------------------------

    dialog.getDialogPane()
            .setPrefWidth(600);

    dialog.getDialogPane()
            .setPrefHeight(350);

    dialog.getDialogPane()
            .setMinWidth(600);

    dialog.getDialogPane()
            .setMinHeight(350);

    dialog.getDialogPane()
            .setContent(box);

    dialog.getDialogPane()
            .getButtonTypes()
            .add(
                    ButtonType.CLOSE);

    dialog.showAndWait();
}
    // ============================================================
    // OPEN RAZORPAY IN BROWSER
    // ============================================================

    private boolean openRazorpayCheckout(
            double amount,
            String orderId) {

        try {

            String keyId =
                    RazorpayConfig.getKeyId();

            if (keyId == null ||
                    keyId.isBlank()) {

                showError(
                        "Razorpay Key ID is not configured.");

                return false;
            }

            String buyerName =
                    buyerModel == null
                            ? ""
                            : buyerModel.getFullName();

            long amountInPaise =
                    Math.round(
                            amount * 100);

            String html =
                    createBrowserCheckoutHtml(
                            keyId,
                            orderId,
                            amountInPaise,
                            buyerName);

            Path htmlFile =
                    Files.createTempFile(
                            "auctiz_razorpay_",
                            ".html");

            Files.writeString(
                    htmlFile,
                    html,
                    StandardCharsets.UTF_8);

            if (!Desktop.isDesktopSupported()) {

                showError(
                        "Unable to open your default browser.");

                return false;
            }

            System.out.println();
            System.out.println(
                    "==========================================");

            System.out.println(
                    "OPENING RAZORPAY IN BROWSER");

            System.out.println(
                    "Order ID : " + orderId);

            System.out.println(
                    "Amount   : ₹" + amount);

            System.out.println(
                    "==========================================");

            Desktop.getDesktop()
                    .browse(
                            htmlFile.toUri());

            return true;

        } catch (Exception e) {

            e.printStackTrace();

            showError(
                    "Unable to open Razorpay Checkout.\n\n"
                            + e.getMessage());

            return false;
        }
    }

    // ============================================================
    // RAZORPAY CHECKOUT HTML
    // ============================================================

    private String createBrowserCheckoutHtml(
            String keyId,
            String orderId,
            long amount,
            String buyerName) {

        return """
                <!DOCTYPE html>

                <html>

                <head>

                    <meta charset="UTF-8">

                    <meta name="viewport"
                          content="width=device-width,
                                   initial-scale=1.0">

                    <title>Auctiz Payment</title>

                    <script
                        src="https://checkout.razorpay.com/v1/checkout.js">
                    </script>

                </head>

                <body>

                    <script>

                        var options = {

                            key: '%s',

                            amount: %d,

                            currency: 'INR',

                            name: 'Auctiz',

                            description:
                                'Wallet Recharge',

                            order_id: '%s',

                            prefill: {

                                name: '%s'

                            },

                            theme: {

                                color: '#7020D5'

                            }

                        };


                        var razorpay =
                                new Razorpay(options);


                        razorpay.on(
                            'payment.failed',
                            function(response) {

                                console.log(
                                    'Razorpay payment failed');

                                console.log(
                                    response);

                            }
                        );


                        razorpay.open();

                    </script>

                </body>

                </html>
                """.formatted(
                        escapeJavascript(keyId),
                        amount,
                        escapeJavascript(orderId),
                        escapeJavascript(buyerName));
    }

    // ============================================================
    // ESCAPE JAVASCRIPT
    // ============================================================

    private String escapeJavascript(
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
                        "\r",
                        "")
                .replace(
                        "\n",
                        "");
    }

    // ============================================================
    // PAYMENT VERIFICATION CONTENT
    // ============================================================

    private void showPaymentVerificationContent(
            Dialog<ButtonType> dialog,
            VBox box,
            String orderId) {

        box.getChildren()
                .clear();

        // --------------------------------------------------------
        // TITLE
        // --------------------------------------------------------

        Label title =
                new Label(
                        "Payment Verification");

        title.setStyle(
                "-fx-font-size:17px;" +
                        "-fx-font-weight:bold;");

        // --------------------------------------------------------
        // INSTRUCTION
        // --------------------------------------------------------

        Label instruction =
                new Label(
                        "Complete the payment in your browser.\n\n"
                        + "After successful payment, Razorpay "
                        + "generates a Payment ID.\n"
                        + "Copy that Payment ID and paste it below.");

        instruction.setWrapText(true);

        instruction.setStyle(
                "-fx-text-fill:#555555;" +
                        "-fx-font-size:12px;");

        // --------------------------------------------------------
        // ORDER ID
        // --------------------------------------------------------

        Label orderLabel =
                new Label(
                        "Order ID: " + orderId);

        orderLabel.setWrapText(true);

        orderLabel.setStyle(
                "-fx-text-fill:#777777;" +
                        "-fx-font-size:11px;");

        // --------------------------------------------------------
        // PAYMENT ID
        // --------------------------------------------------------

        Label paymentLabel =
                new Label(
                        "Razorpay Payment ID");

        paymentLabel.setStyle(
                "-fx-font-size:12px;" +
                        "-fx-font-weight:bold;");

        TextField paymentIdField =
                new TextField();

        paymentIdField.setPromptText(
                "pay_xxxxxxxxxxxxxxxxx");

        paymentIdField.setPrefHeight(38);

        // --------------------------------------------------------
        // VERIFY
        // --------------------------------------------------------

        Button verify =
                new Button(
                        "Verify Payment");

        verify.setPrefWidth(150);

        verify.setPrefHeight(38);

        verify.setStyle(
                "-fx-background-color:" +
                        PURPLE + ";" +
                        "-fx-text-fill:white;" +
                        "-fx-font-size:12px;" +
                        "-fx-font-weight:bold;" +
                        "-fx-background-radius:8;");

        // --------------------------------------------------------
        // CANCEL
        // --------------------------------------------------------

        Button cancel =
                new Button(
                        "Cancel");

        cancel.setPrefWidth(90);

        cancel.setPrefHeight(38);

        // --------------------------------------------------------
        // BUTTONS
        // --------------------------------------------------------

        HBox buttons =
                new HBox(10);

        buttons.setAlignment(
                Pos.CENTER_RIGHT);

        buttons.getChildren().addAll(
                cancel,
                verify);

        // --------------------------------------------------------
        // VERIFY ACTION
        // --------------------------------------------------------

        verify.setOnAction(
                e -> {

                    String paymentId =
                            paymentIdField
                                    .getText()
                                    .trim();

                    if (paymentId.isBlank()) {

                        showError(
                                "Please enter the Razorpay Payment ID.");

                        return;
                    }

                    if (!paymentId.startsWith(
                            "pay_")) {

                        showError(
                                "Invalid Razorpay Payment ID.\n\n"
                                + "The Payment ID should start with pay_");

                        return;
                    }

                    System.out.println();
                    System.out.println(
                            "==========================================");

                    System.out.println(
                            "VERIFYING RAZORPAY PAYMENT");

                    System.out.println(
                            "Buyer ID   : " + buyerId);

                    System.out.println(
                            "Order ID   : " + orderId);

                    System.out.println(
                            "Payment ID : " + paymentId);

                    System.out.println(
                            "==========================================");

                    /*
                     * Verify Payment ID with Razorpay.
                     */
                    boolean verified =
                            paymentController
                                    .verifyRazorpayPaymentByPaymentId(
                                            buyerId,
                                            orderId,
                                            paymentId);

                    if (verified) {

                        System.out.println(
                                "PAYMENT VERIFIED SUCCESSFULLY");

                        dialog.close();

                        restoreWalletView();

                        showSuccess(
                                "Payment successful!\n\n"
                                + "Payment ID:\n"
                                + paymentId
                                + "\n\n"
                                + "Your wallet has been updated.");

                    } else {

                        System.out.println(
                                "PAYMENT VERIFICATION FAILED");

                        showError(
                                "Payment could not be verified.\n\n"
                                + "Please make sure:\n"
                                + "• Payment was completed.\n"
                                + "• Payment ID is correct.\n"
                                + "• Payment ID belongs to this order.\n"
                                + "• Payment has been captured.");

                    }
                });

        // --------------------------------------------------------
        // CANCEL ACTION
        // --------------------------------------------------------

        cancel.setOnAction(
                e -> {

                    dialog.close();

                    showError(
                            "Payment remains pending.\n\n"
                            + "Order ID: "
                            + orderId);
                });

        // --------------------------------------------------------
        // ENTER KEY
        // --------------------------------------------------------

        paymentIdField.setOnAction(
                e -> verify.fire());

        // --------------------------------------------------------
        // ADD CONTENT
        // --------------------------------------------------------

        box.getChildren().addAll(
                title,
                instruction,
                orderLabel,
                paymentLabel,
                paymentIdField,
                buttons);

        box.requestLayout();

        dialog.getDialogPane()
                .requestLayout();

        dialog.getDialogPane()
                .setPrefWidth(500);
    }

    // ============================================================
    // AUCTION PAYMENT
    // ============================================================

    private void showAuctionPaymentDialog() {

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Auction Payment");

        VBox box =
                new VBox(12);

        box.setPadding(
                new Insets(20));

        Label title =
                new Label(
                        "Enter Auction ID");

        title.setStyle(
                "-fx-font-size:15px;" +
                        "-fx-font-weight:bold;");

        TextField auctionField =
                new TextField();

        auctionField.setPromptText(
                "AUC-XXXXXXXX");

        Button pay =
                new Button(
                        "Pay from Wallet");

        pay.setPrefWidth(140);

        pay.setOnAction(
                e -> {

                    String auctionId =
                            auctionField
                                    .getText()
                                    .trim();

                    if (auctionId.isBlank()) {

                        showError(
                                "Please enter an auction ID.");

                        return;
                    }

                    boolean success =
                            paymentController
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
                                "Auction payment failed. "
                                + "Check that you are the winner "
                                + "and have sufficient wallet balance.");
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

    // ============================================================
    // REFRESH WALLET
    // ============================================================

    private void refreshWallet() {

        WalletModel wallet =
                walletController.getByBuyerId(
                        buyerId);

        double balance =
                wallet == null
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

    // ============================================================
    // LOAD TRANSACTIONS
    // ============================================================

    private void loadTransactions() {

        transactionsBox
                .getChildren()
                .clear();

        List<PaymentModel> payments =
                paymentController
                        .getByBuyerId(
                                buyerId);

        if (payments == null ||
                payments.isEmpty()) {

            Label empty =
                    new Label(
                            "No transactions yet.");

            empty.setStyle(
                    "-fx-text-fill:" +
                            MUTED + ";" +
                            "-fx-font-size:11px;" +
                            "-fx-padding:15px;");

            transactionsBox
                    .getChildren()
                    .add(
                            empty);

            return;
        }

        for (PaymentModel payment :
                payments) {

            transactionsBox
                    .getChildren()
                    .add(
                            createTransaction(
                                    payment));
        }
    }

    // ============================================================
    // TRANSACTION ROW
    // ============================================================

    private HBox createTransaction(
            PaymentModel payment) {

        HBox row =
                new HBox(12);

        row.setPadding(
                new Insets(10));

        row.setAlignment(
                Pos.CENTER_LEFT);

        row.setStyle(
                "-fx-background-color:#0A0D18;" +
                        "-fx-background-radius:8;" +
                        "-fx-border-color:#292338;" +
                        "-fx-border-radius:8;");

        boolean recharge =
                "WALLET_RECHARGE"
                        .equalsIgnoreCase(
                                payment.getPaymentType());

        Label icon =
                new Label(
                        recharge
                                ? "＋"
                                : "₹");

        icon.setStyle(
                "-fx-text-fill:" +
                        (recharge
                                ? GREEN
                                : LIGHT_PURPLE)
                        + ";" +
                        "-fx-font-size:18px;");

        VBox details =
                new VBox(3);

        Label name =
                new Label(
                        recharge
                                ? "Wallet Top Up"
                                : "Auction Payment");

        name.setStyle(
                "-fx-text-fill:" +
                        WHITE + ";" +
                        "-fx-font-size:11px;" +
                        "-fx-font-weight:bold;");

        Label date =
                new Label(
                        formatDate(
                                payment.getCreatedAt()));

        date.setStyle(
                "-fx-text-fill:" +
                        MUTED + ";" +
                        "-fx-font-size:9px;");

        Label status =
                new Label(
                        payment.getStatus());

        status.setStyle(
                "-fx-text-fill:" +
                        ("SUCCESS".equalsIgnoreCase(
                                payment.getStatus())
                                ? GREEN
                                : MUTED)
                        + ";" +
                        "-fx-font-size:9px;");

        details.getChildren().addAll(
                name,
                date,
                status);

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS);

        Label amount =
                new Label(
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
                        + ";" +
                        "-fx-font-size:12px;" +
                        "-fx-font-weight:bold;");

        row.getChildren().addAll(
                icon,
                details,
                spacer,
                amount);

        return row;
    }

    // ============================================================
    // FORMAT DATE
    // ============================================================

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

    // ============================================================
    // RESTORE WALLET
    // ============================================================

    private void restoreWalletView() {

        content.getChildren().clear();

        content.getChildren().addAll(
                createHeader(),
                createBalanceCard(),
                createMainContent());

        refreshWallet();
    }

    // ============================================================
    // SUCCESS
    // ============================================================

    private void showSuccess(
            String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION);

        alert.setTitle(
                "Success");

        alert.setHeaderText(
                null);

        alert.setContentText(
                message);

        alert.showAndWait();
    }

    // ============================================================
    // ERROR
    // ============================================================

    private void showError(
            String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR);

        alert.setTitle(
                "Wallet");

        alert.setHeaderText(
                null);

        alert.setContentText(
                message);

        alert.showAndWait();
    }
}