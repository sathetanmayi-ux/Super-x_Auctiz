package com.core2web.view.buyer;

import java.io.InputStream;
import java.util.Map;

import com.core2web.controller.ListingsController;
import com.core2web.controller.PaymentController;
import com.core2web.controller.WalletController;
import com.core2web.model.ListingModel;
import com.core2web.model.PaymentModel;
import com.core2web.model.UserModel;
import com.core2web.view.SplashScreen;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.DialogPane;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;

public class ListingDetails {

    private static final String BG = "#18051F";
    private static final String DARK = "#0A0D18";
    private static final String CARD = "#111524";
    private static final String BORDER = "#292338";

    private static final String PURPLE = "#7020D5";
    private static final String PURPLE_LIGHT = "#C084FC";

    private static final String WHITE = "#FFFFFF";
    private static final String MUTED = "#AAA6B8";
    private static final String GREEN = "#5EE08C";

    private final String listingId;
    private final String buyerId;
    private final UserModel user;

    private final ListingsController listingsController =
            new ListingsController();

    private final PaymentController paymentController =
            new PaymentController();

    private final WalletController walletController =
            new WalletController();

    private ListingModel listing;

    public ListingDetails(
            String listingId,
            String buyerId,
            UserModel user) {

        this.listingId = listingId;
        this.buyerId = buyerId;
        this.user = user;
    }

    // =========================================================
    // SCENE
    // =========================================================

    public Scene getScene() {

        listing =
                listingsController.getByListingId(
                        listingId
                );

        if (listing == null) {

            showError(
                    "Listing not found."
            );

            return null;
        }

        if (!"Approved".equalsIgnoreCase(
                listing.getVerificationStatus())) {

            showError(
                    "This listing is not available for buyers."
            );

            return null;
        }

        if (!"Active".equalsIgnoreCase(
                listing.getStatus())) {

            showError(
                    "This listing is no longer active."
            );

            return null;
        }

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color:" +
                BG +
                ";"
        );

        root.setTop(
                createTopBar()
        );

        VBox content =
                createContent();

        ScrollPane scroll =
                new ScrollPane(
                        content
                );

        scroll.setFitToWidth(
                true
        );

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setStyle(
                "-fx-background-color:" +
                BG +
                ";" +
                "-fx-background:" +
                BG +
                ";" +
                "-fx-border-color:transparent;"
        );

        root.setCenter(
                scroll
        );

        return new Scene(
                root,
                1366,
                768
        );
    }

    // =========================================================
    // TOP BAR
    // =========================================================

    private HBox createTopBar() {

        HBox top = new HBox();

        top.setPrefHeight(70);

        top.setPadding(
                new Insets(
                        0,
                        25,
                        0,
                        25
                )
        );

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        top.setStyle(
                "-fx-background-color:" +
                "linear-gradient(to bottom,#2D1E36 0%,#18051F 55%,#02060E 100%);" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-width:0 0 1 0;"
        );

        ImageView logo =
                createLogoView();

        if (logo != null) {
            top.getChildren().add(
                    logo
            );
        }

        return top;
    }

    private ImageView createLogoView() {

        try {

            InputStream stream =
                    getClass().getResourceAsStream(
                            "/assets/images/logoImage.png"
                    );

            if (stream == null) {
                return null;
            }

            Image image =
                    new Image(stream);

            if (image.isError()) {
                return null;
            }

            ImageView view =
                    new ImageView(image);

            view.setFitHeight(36);
            view.setPreserveRatio(true);
            view.setSmooth(true);

            return view;

        } catch (Exception e) {

            return null;
        }
    }

    // =========================================================
    // MAIN CONTENT
    // =========================================================

    private VBox createContent() {

        VBox content =
                new VBox(20);

        content.setPadding(
                new Insets(
                        30,
                        55,
                        40,
                        55
                )
        );

        content.setStyle(
                "-fx-background-color:" +
                BG +
                ";"
        );

        Button back =
                new Button(
                        "← Back"
                );

        setBackButtonNormalStyle(back);

        back.setOnMouseEntered(
                e -> setBackButtonHoverStyle(back)
        );

        back.setOnMouseExited(
                e -> setBackButtonNormalStyle(back)
        );

        back.setOnAction(
                e -> goBack()
        );

        Label title =
                new Label(
                        safe(
                                listing.getAssetName(),
                                "Listing"
                        )
                );

        title.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        Label id =
                new Label(
                        "Listing ID: " +
                        safe(
                                listing.getListingId(),
                                "-"
                        )
                );

        id.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:11px;"
        );

        HBox main =
                new HBox(25);

        VBox left =
                createImageSection();

        VBox right =
                createInformationSection();

        HBox.setHgrow(
                left,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                right,
                Priority.ALWAYS
        );

        main.getChildren().addAll(
                left,
                right
        );

        VBox description =
                createDescriptionSection();

        VBox specifications =
                createSpecificationsSection();

        content.getChildren().addAll(
                back,
                title,
                id,
                main,
                description,
                specifications
        );

        return content;
    }

    // =========================================================
    // IMAGE
    // =========================================================

    private VBox createImageSection() {

        VBox box =
                new VBox(10);

        box.setPrefWidth(650);

        StackPane image =
                createMainImage();

        Label count =
                new Label(
                        getImageCountText()
                );

        count.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:11px;"
        );

        box.getChildren().addAll(
                image,
                count
        );

        return box;
    }

    private StackPane createMainImage() {

        StackPane container =
                new StackPane();

        container.setPrefHeight(380);
        container.setMinHeight(380);

        container.setStyle(
                "-fx-background-color:" +
                DARK +
                ";" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:14;"
        );

        if (listing.getImageUrls() != null &&
                !listing.getImageUrls().isEmpty()) {

            String imageUrl =
                    listing.getImageUrls()
                            .get(0);

            if (imageUrl != null &&
                    !imageUrl.isBlank()) {

                try {

                    Image image =
                            new Image(
                                    imageUrl,
                                    620,
                                    360,
                                    true,
                                    true,
                                    true
                            );

                    ImageView imageView =
                            new ImageView(image);

                    imageView.setFitWidth(620);
                    imageView.setFitHeight(360);
                    imageView.setPreserveRatio(true);

                    Rectangle clip =
                            new Rectangle(
                                    620,
                                    360
                            );

                    clip.setArcWidth(25);
                    clip.setArcHeight(25);

                    imageView.setClip(clip);

                    container.getChildren().add(
                            imageView
                    );

                    return container;

                } catch (Exception e) {

                    e.printStackTrace();
                }
            }
        }

        Label placeholder =
                new Label("▣");

        placeholder.setStyle(
                "-fx-text-fill:#4A4160;" +
                "-fx-font-size:60px;"
        );

        container.getChildren().add(
                placeholder
        );

        return container;
    }

    private String getImageCountText() {

        int count =
                listing.getImageUrls() == null
                        ? 0
                        : listing.getImageUrls().size();

        return count +
                " image(s)";
    }

    // =========================================================
    // INFORMATION
    // =========================================================

    private VBox createInformationSection() {

        VBox box =
                new VBox(15);

        box.setPrefWidth(500);

        box.setPadding(
                new Insets(20)
        );

        box.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:14;"
        );

        Label status =
                createStatusLabel();

        Label category =
                detailLabel(
                        "Category",
                        listing.getCategory()
                );

        Label dealer =
                detailLabel(
                        "Posted By Dealer",
                        listing.getDealerId()
                );

        Label location =
                detailLabel(
                        "Location",
                        location(
                                listing.getCity(),
                                listing.getState()
                        )
                );

        Label type =
                detailLabel(
                        "Listing Type",
                        listing.getListingType()
                );

        Label priceTitle =
                new Label("Price");

        priceTitle.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:11px;"
        );

        Label price =
                new Label(
                        "₹ " +
                        safe(
                                listing.getStartingPrice(),
                                "0"
                        )
                );

        price.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:29px;" +
                "-fx-font-weight:bold;"
        );

        Button buy =
                new Button(
                        "Buy Now"
                );

        buy.setMaxWidth(
                Double.MAX_VALUE
        );

        buy.setPrefHeight(46);

        buy.setStyle(
                "-fx-background-color:" +
                PURPLE +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;" +
                "-fx-cursor:hand;"
        );

        buy.setOnAction(
                e -> handleBuy()
        );

        box.getChildren().addAll(
                status,
                category,
                dealer,
                location,
                type,
                priceTitle,
                price,
                buy
        );

        return box;
    }

    // =========================================================
    // STATUS
    // =========================================================

    private Label createStatusLabel() {

        String currentStatus =
                safe(
                        listing.getStatus(),
                        "Unknown"
                );

        Label status =
                new Label(
                        "● " +
                        currentStatus.toUpperCase()
                );

        if ("Active".equalsIgnoreCase(
                currentStatus)) {

            status.setStyle(
                    "-fx-background-color:#123629;" +
                    "-fx-text-fill:" +
                    GREEN +
                    ";" +
                    "-fx-font-size:11px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:7;" +
                    "-fx-padding:7 12 7 12;"
            );

        } else {

            status.setStyle(
                    "-fx-background-color:#24202D;" +
                    "-fx-text-fill:" +
                    MUTED +
                    ";" +
                    "-fx-font-size:11px;" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:7;" +
                    "-fx-padding:7 12 7 12;"
            );
        }

        return status;
    }

    // =========================================================
    // BACK BUTTON
    // =========================================================

    private void setBackButtonNormalStyle(
            Button button) {

        button.setStyle(
                "-fx-background-color:#131728;" +
                "-fx-border-color:#343A58;" +
                "-fx-border-radius:20;" +
                "-fx-background-radius:20;" +
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:7 20;" +
                "-fx-cursor:hand;"
        );
    }

    private void setBackButtonHoverStyle(
            Button button) {

        button.setStyle(
                "-fx-background-color:#211A32;" +
                "-fx-border-color:" +
                PURPLE +
                ";" +
                "-fx-border-radius:20;" +
                "-fx-background-radius:20;" +
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:7 20;" +
                "-fx-cursor:hand;"
        );
    }

    // =========================================================
    // DESCRIPTION
    // =========================================================

    private VBox createDescriptionSection() {

        VBox box =
                new VBox(8);

        box.setPadding(
                new Insets(20)
        );

        box.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:14;"
        );

        Label title =
                new Label(
                        "Description"
                );

        title.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        Label description =
                new Label(
                        safe(
                                listing.getDescription(),
                                "No description available."
                        )
                );

        description.setWrapText(true);

        description.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:13px;"
        );

        box.getChildren().addAll(
                title,
                description
        );

        return box;
    }

    // =========================================================
    // SPECIFICATIONS
    // =========================================================

    private VBox createSpecificationsSection() {

        VBox box =
                new VBox(12);

        box.setPadding(
                new Insets(20)
        );

        box.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-background-radius:14;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:14;"
        );

        Label title =
                new Label(
                        "Specifications"
                );

        title.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        box.getChildren().add(title);

        Map<String, String> specifications =
                listing.getSpecifications();

        if (specifications == null ||
                specifications.isEmpty()) {

            Label empty =
                    new Label(
                            "No specifications available."
                    );

            empty.setStyle(
                    "-fx-text-fill:" +
                    MUTED +
                    ";" +
                    "-fx-font-size:12px;"
            );

            box.getChildren().add(empty);

            return box;
        }

        GridPane grid =
                new GridPane();

        grid.setHgap(30);
        grid.setVgap(10);

        int row = 0;

        for (Map.Entry<String, String> entry :
                specifications.entrySet()) {

            Label key =
                    new Label(
                            safe(
                                    entry.getKey(),
                                    "-"
                            )
                    );

            key.setStyle(
                    "-fx-text-fill:" +
                    MUTED +
                    ";" +
                    "-fx-font-size:11px;"
            );

            Label value =
                    new Label(
                            safe(
                                    entry.getValue(),
                                    "-"
                            )
                    );

            value.setStyle(
                    "-fx-text-fill:" +
                    WHITE +
                    ";" +
                    "-fx-font-size:12px;"
            );

            grid.add(
                    key,
                    0,
                    row
            );

            grid.add(
                    value,
                    1,
                    row
            );

            row++;
        }

        box.getChildren().add(grid);

        return box;
    }

    // =========================================================
    // BUY
    // =========================================================

    private void handleBuy() {

        /*
         * Always fetch the latest listing.
         * This prevents buying an old/stale listing.
         */

        ListingModel latest =
                listingsController.getByListingId(
                        listingId
                );

        if (latest == null) {

            showError(
                    "Listing is no longer available."
            );

            return;
        }

        listing = latest;

        if (!"Approved".equalsIgnoreCase(
                listing.getVerificationStatus())) {

            showError(
                    "This listing is no longer approved."
            );

            return;
        }

        if (!"Active".equalsIgnoreCase(
                listing.getStatus())) {

            showError(
                    "This listing is no longer active."
            );

            return;
        }

        if (buyerId == null ||
                buyerId.isBlank()) {

            showError(
                    "Unable to identify the buyer."
            );

            return;
        }

        showPaymentOptions();
    }

    // =========================================================
    // PAYMENT OPTIONS
    // =========================================================

    private void showPaymentOptions() {

        double price;

        try {

            price =
                    Double.parseDouble(
                            listing.getStartingPrice()
                    );

        } catch (Exception e) {

            showError(
                    "Invalid listing price."
            );

            return;
        }

        if (price <= 0) {

            showError(
                    "Invalid listing price."
            );

            return;
        }

        double balance =
                walletController.getBalance(
                        buyerId
                );

        Dialog<ButtonType> dialog =
                new Dialog<>();

        dialog.setTitle(
                "Payment Options"
        );

        DialogPane pane =
                dialog.getDialogPane();

        pane.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:14;" +
                "-fx-background-radius:14;"
        );

        VBox content =
                new VBox(16);

        content.setPrefWidth(440);

        content.setPadding(
                new Insets(24)
        );

        content.setStyle(
                "-fx-background-color:" +
                CARD +
                ";"
        );

        Label title =
                new Label(
                        "Choose Payment Method"
                );

        title.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:20px;" +
                "-fx-font-weight:800;"
        );

        VBox summary =
                new VBox(5);

        summary.setPadding(
                new Insets(14)
        );

        summary.setStyle(
                "-fx-background-color:#191D2B;" +
                "-fx-background-radius:10;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:10;"
        );

        Label asset =
                new Label(
                        safe(
                                listing.getAssetName(),
                                "Listing"
                        )
                );

        asset.setWrapText(true);

        asset.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;"
        );

        Label amount =
                new Label(
                        "₹ " +
                        formatAmount(price)
                );

        amount.setStyle(
                "-fx-text-fill:" +
                PURPLE_LIGHT +
                ";" +
                "-fx-font-size:20px;" +
                "-fx-font-weight:900;"
        );

        Label wallet =
                new Label(
                        "Wallet Balance: ₹ " +
                        formatAmount(balance)
                );

        wallet.setStyle(
                "-fx-text-fill:" +
                GREEN +
                ";" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );

        summary.getChildren().addAll(
                asset,
                amount,
                wallet
        );

        ToggleGroup paymentGroup =
                new ToggleGroup();

        /*
         * Wallet is now the only payment method
         * for listing purchases.
         */

        RadioButton walletRadio =
                new RadioButton(
                        "Wallet"
                );

        walletRadio.setToggleGroup(
                paymentGroup
        );

        walletRadio.setSelected(true);

        walletRadio.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;"
        );

        HBox walletRow =
                createPaymentRow(
                        "₹",
                        "Wallet",
                        "Pay using your wallet balance",
                        walletRadio
                );

        content.getChildren().addAll(
                title,
                summary,
                walletRow
        );

        pane.setContent(content);

        ButtonType continueType =
                new ButtonType(
                        "Continue",
                        ButtonBar.ButtonData.OK_DONE
                );

        ButtonType cancelType =
                new ButtonType(
                        "Cancel",
                        ButtonBar.ButtonData.CANCEL_CLOSE
                );

        pane.getButtonTypes().addAll(
                continueType,
                cancelType
        );

        Button continueButton =
                (Button) pane.lookupButton(
                        continueType
                );

        continueButton.setStyle(
                "-fx-background-color:" +
                PURPLE +
                ";" +
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:10 24;" +
                "-fx-background-radius:8;" +
                "-fx-cursor:hand;"
        );

        Button cancelButton =
                (Button) pane.lookupButton(
                        cancelType
                );

        cancelButton.setStyle(
                "-fx-background-color:#191D2B;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-padding:10 20;" +
                "-fx-background-radius:8;" +
                "-fx-border-radius:8;" +
                "-fx-cursor:hand;"
        );

        dialog.showAndWait().ifPresent(
                result -> {

                    if (result == continueType) {

                        RadioButton selected =
                                (RadioButton)
                                paymentGroup
                                .getSelectedToggle();

                        if (selected == null) {

                            showError(
                                    "Please select a payment method."
                            );

                            return;
                        }

                        showPaymentConfirmation(
                                selected.getText()
                        );
                    }
                }
        );
    }

    // =========================================================
    // PAYMENT ROW
    // =========================================================

    private HBox createPaymentRow(
            String icon,
            String title,
            String subtitle,
            RadioButton radio) {

        HBox row =
                new HBox(12);

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setPadding(
                new Insets(
                        13,
                        14,
                        13,
                        14
                )
        );

        row.setMaxWidth(
                Double.MAX_VALUE
        );

        row.setStyle(
                "-fx-background-color:#191D2B;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:10;" +
                "-fx-background-radius:10;" +
                "-fx-cursor:hand;"
        );

        Label iconLabel =
                new Label(icon);

        iconLabel.setStyle(
                "-fx-font-size:20px;"
        );

        VBox text =
                new VBox(2);

        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitleLabel =
                new Label(subtitle);

        subtitleLabel.setStyle(
                "-fx-text-fill:" +
                MUTED +
                ";" +
                "-fx-font-size:11px;"
        );

        text.getChildren().addAll(
                titleLabel,
                subtitleLabel
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        row.getChildren().addAll(
                iconLabel,
                text,
                spacer,
                radio
        );

        row.setOnMouseClicked(
                e -> radio.setSelected(true)
        );

        return row;
    }

    // =========================================================
    // PAYMENT CONFIRMATION
    // =========================================================

    private void showPaymentConfirmation(
            String paymentMethod) {

        double amount;

        try {

            amount =
                    Double.parseDouble(
                            listing.getStartingPrice()
                    );

        } catch (Exception e) {

            showError(
                    "Invalid listing price."
            );

            return;
        }

        double balance =
                walletController.getBalance(
                        buyerId
                );

        if (balance < amount) {

            showInsufficientBalance(
                    amount,
                    balance
            );

            return;
        }

        Alert confirmation =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        confirmation.setTitle(
                "Confirm Purchase"
        );

        confirmation.setHeaderText(
                "Confirm Listing Purchase"
        );

        confirmation.setContentText(
                "Listing: " +
                safe(
                        listing.getAssetName(),
                        "Listing"
                ) +
                "\n\n" +
                "Amount: ₹" +
                formatAmount(amount) +
                "\n" +
                "Wallet Balance: ₹" +
                formatAmount(balance) +
                "\n" +
                "Balance After Purchase: ₹" +
                formatAmount(
                        balance - amount
                ) +
                "\n\n" +
                "Payment Method: " +
                paymentMethod
        );

        stylePopupAlert(
                confirmation,
                GREEN
        );

        confirmation.showAndWait().ifPresent(
                result -> {

                    if (result ==
                            ButtonType.OK) {

                        processListingPurchase(
                                amount
                        );
                    }
                }
        );
    }

    // =========================================================
    // PROCESS LISTING PURCHASE
    // =========================================================

    private void processListingPurchase(
            double amount) {

        /*
         * Fetch listing one more time immediately
         * before deduction.
         */

        ListingModel latest =
                listingsController.getByListingId(
                        listingId
                );

        if (latest == null) {

            showError(
                    "Listing is no longer available."
            );

            return;
        }

        listing = latest;

        if (!"Approved".equalsIgnoreCase(
                listing.getVerificationStatus())) {

            showError(
                    "This listing is no longer approved."
            );

            return;
        }

        if (!"Active".equalsIgnoreCase(
                listing.getStatus())) {

            showError(
                    "This listing has already been sold or is no longer active."
            );

            return;
        }

        /*
         * Re-read actual price from Firestore.
         */

        double actualAmount;

        try {

            actualAmount =
                    Double.parseDouble(
                            listing.getStartingPrice()
                    );

        } catch (Exception e) {

            showError(
                    "Invalid listing price."
            );

            return;
        }

        if (actualAmount <= 0) {

            showError(
                    "Invalid listing price."
            );

            return;
        }

        /*
         * Prevent using an old price.
         */

        if (Math.abs(
                actualAmount - amount
        ) > 0.001) {

            showError(
                    "The listing price has changed. Please try again."
            );

            return;
        }

        /*
         * Check current wallet balance.
         */

        double balance =
                walletController.getBalance(
                        buyerId
                );

        if (balance < actualAmount) {

            showInsufficientBalance(
                    actualAmount,
                    balance
            );

            return;
        }

      

        boolean paid =
                paymentController.payForListing(
                        buyerId,
                        listingId
                );

        if (!paid) {

            showError(
                    "Purchase could not be completed.\n\n" +
                    "Your wallet has not been charged."
            );

            return;
        }

        double remainingBalance =
                walletController.getBalance(
                        buyerId
                );

        showPurchaseSuccess(
                actualAmount,
                remainingBalance
        );
    }

    // =========================================================
    // INSUFFICIENT BALANCE
    // =========================================================

  private void showInsufficientBalance(
        double amount,
        double balance) {

    double shortage =
            amount - balance;

    Dialog<ButtonType> dialog =
            new Dialog<>();

    dialog.setTitle(
            "Insufficient Wallet Balance"
    );

    DialogPane dialogPane =
            dialog.getDialogPane();

    VBox content =
            new VBox(16);

    content.setPrefWidth(480);

    content.setPadding(
            new Insets(24)
    );

    content.setStyle(
            "-fx-background-color:" +
            CARD +
            ";" +
            "-fx-border-color:" +
            BORDER +
            ";" +
            "-fx-border-width:1;" +
            "-fx-border-radius:14;" +
            "-fx-background-radius:14;"
    );

    // =====================================================
    // HEADER
    // =====================================================

    Label title =
            new Label(
                    "⚠  Insufficient Wallet Balance"
            );

    title.setStyle(
            "-fx-text-fill:" +
            WHITE +
            ";" +
            "-fx-font-size:18px;" +
            "-fx-font-weight:bold;"
    );

    // =====================================================
    // MESSAGE
    // =====================================================

    Label message =
            new Label(
                    "You do not have enough balance in your " +
                    "wallet to purchase this listing."
            );

    message.setWrapText(true);

    message.setStyle(
            "-fx-text-fill:" +
            MUTED +
            ";" +
            "-fx-font-size:13px;"
    );

    // =====================================================
    // BALANCE CARD
    // =====================================================

    VBox balanceBox =
            new VBox(12);

    balanceBox.setPadding(
            new Insets(16)
    );

    balanceBox.setStyle(
            "-fx-background-color:" +
            DARK +
            ";" +
            "-fx-background-radius:10;" +
            "-fx-border-color:" +
            BORDER +
            ";" +
            "-fx-border-radius:10;"
    );

    // -----------------------------------------------------
    // LISTING PRICE
    // -----------------------------------------------------

    HBox priceRow =
            createBalanceRow(
                    "Listing Price",
                    amount,
                    WHITE
            );

    // -----------------------------------------------------
    // WALLET BALANCE
    // -----------------------------------------------------

    HBox balanceRow =
            createBalanceRow(
                    "Wallet Balance",
                    balance,
                    PURPLE_LIGHT
            );

    // -----------------------------------------------------
    // SHORTAGE
    // -----------------------------------------------------

    HBox shortageRow =
            createBalanceRow(
                    "Amount Required",
                    shortage,
                    "#EF4444"
            );

    balanceBox.getChildren().addAll(
            priceRow,
            balanceRow,
            shortageRow
    );

    // =====================================================
    // FOOTER MESSAGE
    // =====================================================

    Label footer =
            new Label(
                    "Please recharge your wallet before " +
                    "purchasing this listing."
            );

    footer.setWrapText(true);

    footer.setStyle(
            "-fx-text-fill:" +
            MUTED +
            ";" +
            "-fx-font-size:12px;"
    );

    content.getChildren().addAll(
            title,
            message,
            balanceBox,
            footer
    );

    dialogPane.setContent(
            content
    );

    dialogPane.setStyle(
            "-fx-background-color:" +
            CARD +
            ";"
    );

    // =====================================================
    // BUTTONS
    // =====================================================

    ButtonType closeButton =
            new ButtonType(
                    "Close",
                    ButtonBar.ButtonData.CANCEL_CLOSE
            );

    dialogPane.getButtonTypes().add(
            closeButton
    );

    Button close =
            (Button) dialogPane.lookupButton(
                    closeButton
            );

    close.setStyle(
            "-fx-background-color:" +
            PURPLE +
            ";" +
            "-fx-text-fill:" +
            WHITE +
            ";" +
            "-fx-font-size:13px;" +
            "-fx-font-weight:bold;" +
            "-fx-padding:10 24;" +
            "-fx-background-radius:8;" +
            "-fx-cursor:hand;"
    );

    dialog.showAndWait();
}
private HBox createBalanceRow(
        String labelText,
        double amount,
        String amountColor) {

    HBox row =
            new HBox();

    row.setAlignment(
            Pos.CENTER_LEFT
    );

    Label label =
            new Label(
                    labelText
            );

    label.setStyle(
            "-fx-text-fill:" +
            MUTED +
            ";" +
            "-fx-font-size:12px;"
    );

    Region spacer =
            new Region();

    HBox.setHgrow(
            spacer,
            Priority.ALWAYS
    );

    Label value =
            new Label(
                    "₹ " +
                    formatAmount(amount)
            );

    value.setStyle(
            "-fx-text-fill:" +
            amountColor +
            ";" +
            "-fx-font-size:14px;" +
            "-fx-font-weight:bold;"
    );

    row.getChildren().addAll(
            label,
            spacer,
            value
    );

    return row;
}
    // =========================================================
    // PURCHASE SUCCESS
    // =========================================================

    private void showPurchaseSuccess(
            double amount,
            double remainingBalance) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setTitle(
                "Purchase Successful"
        );

        alert.setHeaderText(
                "Purchase Successful"
        );

        alert.setContentText(
                safe(
                        listing.getAssetName(),
                        "Listing"
                ) +
                " has been purchased successfully.\n\n" +
                "Amount Paid: ₹" +
                formatAmount(amount) +
                "\n" +
                "Payment Method: Wallet\n" +
                "Remaining Balance: ₹" +
                formatAmount(
                        remainingBalance
                ) +
                "\n\n" +
                "The purchase has been recorded against your buyer account."
        );

        stylePopupAlert(
                alert,
                GREEN
        );

        alert.showAndWait();
    }

    // =========================================================
    // BACK
    // =========================================================

    private void goBack() {

        if (user == null) {

            showError(
                    "Unable to return to buyer homepage."
            );

            return;
        }

        BuyerHomePage home =
                new BuyerHomePage(
                        user
                );

        Scene scene =
                home.getScene();

        if (scene != null) {

            SplashScreen
                    .splashStage
                    .setScene(
                            scene
                    );
        }
    }

    // =========================================================
    // HELPERS
    // =========================================================

    private Label detailLabel(
            String title,
            String value) {

        Label label =
                new Label(
                        title +
                        "\n" +
                        safe(
                                value,
                                "-"
                        )
                );

        label.setWrapText(true);

        label.setStyle(
                "-fx-text-fill:" +
                WHITE +
                ";" +
                "-fx-font-size:12px;"
        );

        return label;
    }

    private String location(
            String city,
            String state) {

        if (city == null ||
                city.isBlank()) {

            return safe(
                    state,
                    "Location unavailable"
            );
        }

        if (state == null ||
                state.isBlank()) {

            return city;
        }

        return city +
                ", " +
                state;
    }

    private String safe(
            String value,
            String fallback) {

        return value == null ||
                value.isBlank()
                ? fallback
                : value;
    }

    private String formatAmount(
            double amount) {

        return String.format(
                "%,.2f",
                amount
        );
    }

    private void showError(
            String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alert.setTitle(
                "Listing"
        );

        alert.setHeaderText(null);

        alert.setContentText(
                message
        );

        stylePopupAlert(
                alert,
                "#EF4444"
        );

        alert.showAndWait();
    }

    private void stylePopupAlert(
            Alert alert,
            String accentColor) {

        DialogPane pane =
                alert.getDialogPane();

        pane.setStyle(
                "-fx-background-color:" +
                CARD +
                ";" +
                "-fx-border-color:" +
                accentColor +
                "88;" +
                "-fx-border-width:1.5;" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;"
        );

        Label content =
                (Label) pane.lookup(
                        ".content"
                );

        if (content != null) {

            content.setStyle(
                    "-fx-text-fill:" +
                    WHITE +
                    ";" +
                    "-fx-font-size:14px;" +
                    "-fx-padding:10 0 10 0;"
            );
        }

        Button ok =
                (Button) pane.lookupButton(
                        ButtonType.OK
                );

        if (ok != null) {

            ok.setStyle(
                    "-fx-background-color:" +
                    PURPLE +
                    ";" +
                    "-fx-text-fill:" +
                    WHITE +
                    ";" +
                    "-fx-font-weight:bold;" +
                    "-fx-background-radius:8;" +
                    "-fx-cursor:hand;"
            );
        }
    }
}