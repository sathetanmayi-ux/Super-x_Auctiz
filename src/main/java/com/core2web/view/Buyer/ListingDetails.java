package com.core2web.view.buyer;

import java.io.InputStream;


import com.core2web.controller.ListingsController;
import com.core2web.controller.PaymentController;
import com.core2web.controller.WalletController;
import com.core2web.model.ListingModel;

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
    private static final double BOOKING_PERCENTAGE = 0.05;
    private Button buyActionButton;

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

       
        content.getChildren().addAll(
                back,
                title,
                id,
                main,
                description
        );

        return content;
    }

   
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

   
    private VBox createInformationSection() {

        VBox box =
                new VBox(15);

        box.setPrefWidth(500);

        box.setPadding(
                new Insets(20)
        );

        box.setStyle(
                "-fx-background-color:#21172C;" +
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

       buyActionButton =
        new Button(
                "Buy Now"
        );

       buyActionButton.setMaxWidth(
        Double.MAX_VALUE
);

buyActionButton.setPrefHeight(46);

buyActionButton.setStyle(
        "-fx-background-color:" +
        PURPLE +
        ";" +
        "-fx-text-fill:white;" +
        "-fx-font-size:13px;" +
        "-fx-font-weight:bold;" +
        "-fx-background-radius:8;" +
        "-fx-cursor:hand;"
);

      buyActionButton.setOnAction(
        e -> handleMainAction()
);
        Button storefrontButton =
        new Button("🏪  View Storefront");

storefrontButton.setMaxWidth(
        Double.MAX_VALUE
);

storefrontButton.setPrefHeight(44);

storefrontButton.setStyle(
        "-fx-background-color:#21172C;" +
        "-fx-border-color:" + PURPLE + ";" +
        "-fx-border-radius:8;" +
        "-fx-background-radius:8;" +
        "-fx-text-fill:" + PURPLE_LIGHT + ";" +
        "-fx-font-size:13px;" +
        "-fx-font-weight:bold;" +
        "-fx-cursor:hand;"
);

storefrontButton.setOnMouseEntered(
        e -> storefrontButton.setStyle(
                "-fx-background-color:#302040;" +
                "-fx-border-color:" + PURPLE_LIGHT + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        )
);

storefrontButton.setOnMouseExited(
        e -> storefrontButton.setStyle(
                "-fx-background-color:#21172C;" +
                "-fx-border-color:" + PURPLE + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:" + PURPLE_LIGHT + ";" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-cursor:hand;"
        )
);

storefrontButton.setOnAction(
        e -> openDealerStorefront()
);

       box.getChildren().addAll(
        status,
        category,
        dealer,
        location,
        type,
        priceTitle,
        price,
        buyActionButton,
        storefrontButton
);
updateMainActionButton();

        return box;
    }

  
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
private void handleMainAction() {

    if (isBookingPaid()) {

        showContactDealer();

    } else {

        handleBuy();
    }
}
private boolean isBookingPaid() {

    if (buyerId == null ||
            buyerId.isBlank()) {

        return false;
    }

    return paymentController.isListingBookingPaid(
            buyerId,
            listingId
    );
}
private void updateMainActionButton() {

    if (buyActionButton == null) {
        return;
    }

    if (isBookingPaid()) {

        buyActionButton.setText(
                "Contact Dealer"
        );

        buyActionButton.setStyle(
                "-fx-background-color:" +
                GREEN +
                ";" +
                "-fx-text-fill:#0A0D18;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;" +
                "-fx-cursor:hand;"
        );

    } else {

        buyActionButton.setText(
                "Buy Now"
        );

        buyActionButton.setStyle(
                "-fx-background-color:" +
                PURPLE +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:13px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:8;" +
                "-fx-cursor:hand;"
        );
    }
}

private void showContactDealer() {

    String dealerId =
            listing.getDealerId();

    if (dealerId == null ||
            dealerId.isBlank()) {

        showError(
                "Dealer information is unavailable."
        );

        return;
    }

    Dialog<ButtonType> dialog =
            new Dialog<>();

    dialog.setTitle(
            "Contact Dealer"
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
            new VBox(14);

    content.setPrefWidth(420);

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
                    "Contact Dealer"
            );

    title.setStyle(
            "-fx-text-fill:" +
            WHITE +
            ";" +
            "-fx-font-size:20px;" +
            "-fx-font-weight:bold;"
    );

    Label message =
            new Label(
                    "Your booking for this listing is confirmed."
            );

    message.setWrapText(true);

    message.setStyle(
            "-fx-text-fill:" +
            MUTED +
            ";" +
            "-fx-font-size:13px;"
    );

    Label dealerLabel =
            new Label(
                    "Dealer ID: " + dealerId
            );

    dealerLabel.setStyle(
            "-fx-text-fill:" +
            WHITE +
            ";" +
            "-fx-font-size:14px;" +
            "-fx-font-weight:bold;"
    );

    Label note =
            new Label(
                    "You can now contact the dealer to discuss " +
                    "the remaining payment and complete the transaction."
            );

    note.setWrapText(true);

    note.setStyle(
            "-fx-text-fill:" +
            MUTED +
            ";" +
            "-fx-font-size:12px;"
    );

    content.getChildren().addAll(
            title,
            message,
            dealerLabel,
            note
    );

    pane.setContent(
            content
    );

    ButtonType closeType =
            new ButtonType(
                    "Close",
                    ButtonBar.ButtonData.CANCEL_CLOSE
            );

    pane.getButtonTypes().add(
            closeType
    );

    Button closeButton =
            (Button) pane.lookupButton(
                    closeType
            );

    closeButton.setStyle(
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

 
    private VBox createDescriptionSection() {

        VBox box =
                new VBox(8);

        box.setPadding(
                new Insets(20)
        );

        box.setStyle(
                "-fx-background-color:#21172C;" +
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
    private double getListingPrice() {

    try {

        return Double.parseDouble(
                listing.getStartingPrice()
                        .replace(",", "")
                        .trim()
        );

    } catch (Exception e) {

        return 0.0;
    }
}


private double getBookingAmount() {

    double price = getListingPrice();

    if (price <= 0) {
        return 0.0;
    }

    return Math.round(
            price * BOOKING_PERCENTAGE * 100.0
    ) / 100.0;
}
 
    private void handleBuy() {

     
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

   
    private void showPaymentOptions() {

    double price = getListingPrice();

    if (price <= 0) {

        showError(
                "Invalid listing price."
        );

        return;
    }

    double bookingAmount =
            getBookingAmount();

    if (bookingAmount <= 0) {

        showError(
                "Unable to calculate booking amount."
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
            "Listing Booking"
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
                    "Book This Listing"
            );

    title.setStyle(
            "-fx-text-fill:" +
            WHITE +
            ";" +
            "-fx-font-size:20px;" +
            "-fx-font-weight:800;"
    );

    VBox summary =
            new VBox(8);

    summary.setPadding(
            new Insets(16)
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

    Label listingPrice =
            new Label(
                    "Listing Price: ₹" +
                    formatAmount(price)
            );

    listingPrice.setStyle(
            "-fx-text-fill:" +
            MUTED +
            ";" +
            "-fx-font-size:13px;"
    );

    Label bookingRate =
            new Label(
                    "Booking Amount: 5%"
            );

    bookingRate.setStyle(
            "-fx-text-fill:" +
            MUTED +
            ";" +
            "-fx-font-size:13px;"
    );

    Label bookingAmountLabel =
            new Label(
                    "₹ " +
                    formatAmount(
                            bookingAmount
                    )
            );

    bookingAmountLabel.setStyle(
            "-fx-text-fill:" +
            PURPLE_LIGHT +
            ";" +
            "-fx-font-size:24px;" +
            "-fx-font-weight:900;"
    );

    Label bookingText =
            new Label(
                    "Amount payable now"
            );

    bookingText.setStyle(
            "-fx-text-fill:" +
            GREEN +
            ";" +
            "-fx-font-size:12px;" +
            "-fx-font-weight:bold;"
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
            listingPrice,
            bookingRate,
            bookingAmountLabel,
            bookingText,
            wallet
    );

    Label note =
            new Label(
                    "Only 5% of the listing value is required " +
                    "as a booking amount. The remaining amount " +
                    "will be paid to the dealer later."
            );

    note.setWrapText(true);

    note.setStyle(
            "-fx-text-fill:" +
            MUTED +
            ";" +
            "-fx-font-size:12px;"
    );

    ToggleGroup paymentGroup =
            new ToggleGroup();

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
                    "Pay the 5% booking amount",
                    walletRadio
            );

    content.getChildren().addAll(
            title,
            summary,
            note,
            walletRow
    );

    pane.setContent(
            content
    );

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

    
   private void showPaymentConfirmation(
        String paymentMethod) {

    double listingPrice =
            getListingPrice();

    double bookingAmount =
            getBookingAmount();

    if (listingPrice <= 0 ||
            bookingAmount <= 0) {

        showError(
                "Invalid booking amount."
        );

        return;
    }

    double balance =
            walletController.getBalance(
                    buyerId
            );

    if (balance < bookingAmount) {

        showInsufficientBalance(
                bookingAmount,
                balance
        );

        return;
    }

    Alert confirmation =
            new Alert(
                    Alert.AlertType.CONFIRMATION
            );

    confirmation.setTitle(
            "Confirm Booking"
    );

    confirmation.setHeaderText(
            "Confirm Listing Booking"
    );

    confirmation.setContentText(
            "Listing: " +
            safe(
                    listing.getAssetName(),
                    "Listing"
            ) +
            "\n\n" +
            "Listing Price: ₹" +
            formatAmount(
                    listingPrice
            ) +
            "\n" +
            "Booking Amount: 5%\n" +
            "Amount to Pay Now: ₹" +
            formatAmount(
                    bookingAmount
            ) +
            "\n" +
            "Wallet Balance: ₹" +
            formatAmount(
                    balance
            ) +
            "\n" +
            "Balance After Booking: ₹" +
            formatAmount(
                    balance - bookingAmount
            ) +
            "\n\n" +
            "Payment Method: " +
            paymentMethod +
            "\n\n" +
            "The remaining amount will be paid to the dealer later."
    );

    stylePopupAlert(
            confirmation,
            GREEN
    );

    confirmation.showAndWait().ifPresent(
            result -> {

                if (result ==
                        ButtonType.OK) {

                    processListingBooking(
                            bookingAmount
                    );
                }
            }
    );
}

private void processListingBooking(
        double bookingAmount) {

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

    double actualBookingAmount =
            getBookingAmount();

    if (actualBookingAmount <= 0) {

        showError(
                "Unable to calculate booking amount."
        );

        return;
    }

    /*
     * Recalculate the booking amount from
     * the latest listing price.
     */
    if (Math.abs(
            actualBookingAmount - bookingAmount
    ) > 0.001) {

        showError(
                "The listing price has changed. " +
                "Please try again."
        );

        return;
    }

    double balance =
            walletController.getBalance(
                    buyerId
            );

    if (balance < actualBookingAmount) {

        showInsufficientBalance(
                actualBookingAmount,
                balance
        );

        return;
    }

    boolean paid =
            paymentController.payForListingBooking(
                    buyerId,
                    listingId,
                    actualBookingAmount
            );

    if (!paid) {

        showError(
                "Booking payment could not be completed.\n\n" +
                "Your wallet has not been charged."
        );

        return;
    }

    double remainingBalance =
            walletController.getBalance(
                    buyerId
            );

    showBookingSuccess(
            actualBookingAmount,
            remainingBalance
    );
    updateMainActionButton();
}

private void showBookingSuccess(
        double amount,
        double remainingBalance) {

    Alert alert =
            new Alert(
                    Alert.AlertType.INFORMATION
            );

    alert.setTitle(
            "Booking Successful"
    );

    alert.setHeaderText(
            "Listing Booked Successfully"
    );

    alert.setContentText(
            safe(
                    listing.getAssetName(),
                    "Listing"
            ) +
            " has been booked successfully.\n\n" +
            "Booking Amount Paid: ₹" +
            formatAmount(amount) +
            "\n" +
            "Payment Method: Wallet\n" +
            "Remaining Wallet Balance: ₹" +
            formatAmount(
                    remainingBalance
            ) +
            "\n\n" +
            "Only the booking amount has been paid. " +
            "The remaining amount will be paid to the dealer later."
    );

    stylePopupAlert(
            alert,
            GREEN
    );

    alert.showAndWait();
}
   
   
   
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

    
    HBox priceRow =
            createBalanceRow(
                    "Listing Price",
                    amount,
                    WHITE
            );

  
    HBox balanceRow =
            createBalanceRow(
                    "Wallet Balance",
                    balance,
                    PURPLE_LIGHT
            );

   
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
    
   
private void openDealerStorefront() {

    String dealerId =
            listing.getDealerId();

    if (dealerId == null ||
            dealerId.isBlank()) {

        showError(
                "Dealer information is unavailable."
        );

        return;
    }

    try {

        DealerStorefront storefront =
                new DealerStorefront(
                        dealerId,
                        buyerId,
                        user
                );

        Scene scene =
                storefront.getScene();

        if (scene != null) {

            SplashScreen
                    .splashStage
                    .setScene(scene);
        }

    } catch (Exception e) {

        e.printStackTrace();

        showError(
                "Unable to open dealer storefront."
        );
    }
}
   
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