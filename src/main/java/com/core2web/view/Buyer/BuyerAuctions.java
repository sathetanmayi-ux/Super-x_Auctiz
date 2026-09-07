package com.core2web.view.buyer;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

import com.core2web.controller.AuctionController;
import com.core2web.controller.BidController;
import com.core2web.model.AuctionModel;
import javafx.scene.control.Alert;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class BuyerAuctions {

    private static final String BG = "#18051F";
    private static final String CARD = "#0D1426";
    private static final String BORDER = "#292338";
    private static final String WHITE = "#F5F7FF";
    private static final String MUTED = "#AAA6B8";
    private static final String PURPLE = "#7020D5";
    private static final String LIGHT_PURPLE = "#A855F7";
    private static final String GREEN = "#22C55E";
    private static final String ORANGE = "#F59E0B";
    private static final String BLUE = "#3B82F6";
    private static final String PINK = "#EC4899";

    private final BidController bidController =
        new BidController();
    private final AuctionController auctionController =
            new AuctionController();

    private final String buyerId;

    private final TextField searchField =
            new TextField();

    private final ComboBox<String> sortBox =
            new ComboBox<>();

    private final FlowPane auctionList =
            new FlowPane();

    private final List<Button> categoryButtons =
            new ArrayList<>();

    private List<AuctionModel> auctions =
            new ArrayList<>();

    private String selectedCategory =
            "All Auctions";

    public BuyerAuctions(String buyerId) {
        this.buyerId = buyerId;
    }

    public VBox getContent() {

        VBox content =
                new VBox(18);

        content.setPadding(
                new Insets(
                        24,
                        28,
                        30,
                        28
                )
        );

        content.setStyle(
                "-fx-background-color:" +
                        BG + ";"
        );

        HBox pageTop =
                createPageTop();

        HBox controls =
                createControls();

        auctionList.setHgap(14);
        auctionList.setVgap(14);

        auctionList.setPrefWrapLength(
                1100
        );

        content.getChildren().addAll(
                pageTop,
                controls,
                auctionList
        );

        loadAuctions();

        return content;
    }

    private HBox createPageTop() {

        HBox pageTop =
                new HBox();

        pageTop.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox titleBox =
                new VBox(5);

        Label title =
                new Label("Auctions");

        title.setStyle(
                "-fx-text-fill:" + WHITE + ";" +
                "-fx-font-size:28px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle =
                new Label(
                        "Discover and bid on exclusive items"
                );

        subtitle.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:12px;"
        );

        titleBox.getChildren().addAll(
                title,
                subtitle
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        searchField.setPromptText(
                "Search auctions..."
        );

        searchField.setPrefWidth(260);
        searchField.setPrefHeight(40);

        searchField.setStyle(
                "-fx-background-color:#0A0D18;" +
                "-fx-border-color:#6A1D7E;" +
                "-fx-border-radius:7;" +
                "-fx-background-radius:7;" +
                "-fx-text-fill:white;" +
                "-fx-prompt-text-fill:" + MUTED + ";" +
                "-fx-font-size:11px;"
        );

        searchField.textProperty()
                .addListener(
                        (obs, oldValue, newValue) ->
                                refreshAuctions()
                );

        pageTop.getChildren().addAll(
                titleBox,
                spacer,
                searchField
        );

        return pageTop;
    }

    private HBox createControls() {

        HBox controls =
                new HBox();

        controls.setAlignment(
                Pos.CENTER_LEFT
        );

        HBox categories =
                new HBox(8);

        Button all =
                createCategoryButton(
                        "◈",
                        "All Auctions",
                        true
                );

        Button cars =
                createCategoryButton(
                        "🚗",
                        "Cars",
                        false
                );

        Button mobiles =
                createCategoryButton(
                        "📱",
                        "Mobiles",
                        false
                );

        Button bikes =
                createCategoryButton(
                        "🏍",
                        "Bikes",
                        false
                );

        Button laptops =
                createCategoryButton(
                        "💻",
                        "Laptops",
                        false
                );

        Button watches =
                createCategoryButton(
                        "⌚",
                        "Watches",
                        false
                );

        categoryButtons.addAll(List.of(
                all,
                cars,
                mobiles,
                bikes,
                laptops,
                watches)
        );

        all.setOnAction(
                e -> selectCategory(
                        all,
                        "All Auctions"
                )
        );

        cars.setOnAction(
                e -> selectCategory(
                        cars,
                        "Cars"
                )
        );

        mobiles.setOnAction(
                e -> selectCategory(
                        mobiles,
                        "Mobiles"
                )
        );

        bikes.setOnAction(
                e -> selectCategory(
                        bikes,
                        "Bikes"
                )
        );

        laptops.setOnAction(
                e -> selectCategory(
                        laptops,
                        "Laptops"
                )
        );

        watches.setOnAction(
                e -> selectCategory(
                        watches,
                        "Watches"
                )
        );

        categories.getChildren().addAll(
                all,
                cars,
                mobiles,
                bikes,
                laptops,
                watches
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label sortText =
                new Label("Sort by:");

        sortText.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:11px;"
        );

        sortBox.getItems().setAll(
                "Ending Soon",
                "Newest",
                "Highest Bid",
                "Lowest Bid"
        );

        sortBox.setValue(
                "Ending Soon"
        );

        sortBox.setPrefWidth(150);
        sortBox.setPrefHeight(38);

        sortBox.setStyle(
                "-fx-background-color:#0A0D18;" +
                "-fx-border-color:#6A1D7E;" +
                "-fx-border-radius:7;" +
                "-fx-background-radius:7;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:11px;"
        );

        sortBox.setOnAction(
                e -> refreshAuctions()
        );

        controls.getChildren().addAll(
                categories,
                spacer,
                sortText,
                sortBox
        );

        HBox.setMargin(
                sortText,
                new Insets(
                        0,
                        8,
                        0,
                        0
                )
        );

        return controls;
    }

    private Button createCategoryButton(
            String icon,
            String text,
            boolean active) {

        Button button =
                new Button(
                        icon + "  " + text
                );

        button.setPrefHeight(40);

        button.setPadding(
                new Insets(
                        0,
                        14,
                        0,
                        14
                )
        );

        setCategoryStyle(
                button,
                active
        );

        return button;
    }

    private void selectCategory(
            Button selectedButton,
            String category) {

        selectedCategory =
                category;

        for (Button button :
                categoryButtons) {

            setCategoryStyle(
                    button,
                    button == selectedButton
            );
        }

        refreshAuctions();
    }

    private void setCategoryStyle(
            Button button,
            boolean active) {

        button.setStyle(
                "-fx-background-color:" +
                        (active
                                ? "#6D1686"
                                : "#0A0D18") +
                        ";" +
                "-fx-border-color:" +
                        (active
                                ? "#A52CC7"
                                : "#6A1D7E") +
                        ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;" +
                "-fx-text-fill:white;" +
                "-fx-font-size:11px;" +
                (active
                        ? "-fx-font-weight:bold;"
                        : "")
        );
    }

    private void loadAuctions() {

        auctions =
                auctionController.getByStatus(
                        "Live"
                );

        for (AuctionModel auction :
                auctions) {

            auctionController.synchronizeStatus(
                    auction.getAuctionId()
            );
        }

        auctions =
                auctionController.getByStatus(
                        "Live"
                );

        refreshAuctions();
    }

    private void refreshAuctions() {

        auctionList
                .getChildren()
                .clear();

        String search =
                searchField.getText()
                        .trim()
                        .toLowerCase(
                                Locale.ROOT
                        );

        List<AuctionModel> filtered =
                new ArrayList<>();

        for (AuctionModel auction :
                auctions) {

            boolean categoryMatch =
                    selectedCategory.equals(
                            "All Auctions"
                    )
                    || selectedCategory.equalsIgnoreCase(
                            auction.getCategory()
                    );

            boolean searchMatch =
                    search.isEmpty()
                    || contains(
                            auction.getAssetName(),
                            search
                    )
                    || contains(
                            auction.getCategory(),
                            search
                    )
                    || contains(
                            auction.getCity(),
                            search
                    )
                    || contains(
                            auction.getState(),
                            search
                    );

            if (categoryMatch &&
                    searchMatch) {

                filtered.add(
                        auction
                );
            }
        }

        sortAuctions(
                filtered
        );

        if (filtered.isEmpty()) {

            Label empty =
                    new Label(
                            "No auctions found."
                    );

            empty.setStyle(
                    "-fx-text-fill:" +
                            MUTED + ";" +
                    "-fx-font-size:15px;" +
                    "-fx-padding:40px;"
            );

            auctionList
                    .getChildren()
                    .add(empty);

            return;
        }

        for (AuctionModel auction :
                filtered) {

            auctionList
                    .getChildren()
                    .add(
                            createAuctionCard(
                                    auction
                            )
                    );
        }
    }

    private void sortAuctions(
            List<AuctionModel> list) {

        String sort =
                sortBox.getValue();

        if ("Highest Bid".equals(sort)) {

            list.sort(
                    Comparator.comparingDouble(
                            this::getCurrentBid
                    ).reversed()
            );

        } else if ("Lowest Bid".equals(sort)) {

            list.sort(
                    Comparator.comparingDouble(
                            this::getCurrentBid
                    )
            );

        } else if ("Newest".equals(sort)) {

            list.sort(
                    Comparator.comparing(
                            AuctionModel::getCreatedAt,
                            Comparator.nullsLast(
                                    Comparator.reverseOrder()
                            )
                    )
            );
        }
    }

     private double getCurrentBid(
        AuctionModel auction) {

    try {

        return Double.parseDouble(
                safe(
                        auction.getCurrentBid(),
                        auction.getStartingPrice()
                )
        );

    } catch (Exception e) {

        return 0;
    }
}

    private boolean contains(
            String value,
            String search) {

        return value != null &&
                value.toLowerCase(
                        Locale.ROOT
                ).contains(search);
    }

    private VBox createAuctionCard(
            AuctionModel auction) {

        VBox card =
                new VBox(8);

        card.setPrefWidth(345);
        card.setMinWidth(345);
        card.setMaxWidth(345);

        card.setPadding(
                new Insets(10)
        );

        card.setStyle(
                "-fx-background-color:" +
                        CARD + ";" +
                "-fx-border-color:" +
                        BORDER + ";" +
                "-fx-border-width:1;" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;"
        );

        StackPane imageBox =
                createImageBox(
                        auction
                );

        Label title =
                new Label(
                        safe(
                                auction.getAssetName(),
                                "Auction"
                        )
                );

        title.setWrapText(true);

        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:15px;" +
                "-fx-font-weight:bold;"
        );

        Label details =
                new Label(
                        safe(
                                auction.getCategory(),
                                "-"
                        )
                        + "  ·  "
                        + location(
                                auction
                        )
                );

        details.setWrapText(true);

        details.setStyle(
                "-fx-text-fill:#C9B8CE;" +
                "-fx-font-size:9px;"
        );

        HBox bidSection =
                new HBox(34);

        bidSection.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox current =
                new VBox(3);

        Label currentText =
                new Label(
                        "CURRENT BID"
                );

        currentText.setStyle(
                "-fx-text-fill:" +
                        MUTED + ";" +
                "-fx-font-size:8px;" +
                "-fx-font-weight:bold;"
        );

        Label currentValue =
                new Label(
                        "₹ " +
                        safe(
                                auction.getCurrentBid(),
                                auction.getStartingPrice()
                        )
                );

        currentValue.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        current.getChildren().addAll(
                currentText,
                currentValue
        );

        bidSection.getChildren()
                .add(current);

        VBox bids =
                new VBox(3);

        Label bidsText =
                new Label(
                        "BIDS"
                );

        bidsText.setStyle(
                "-fx-text-fill:" +
                        MUTED + ";" +
                "-fx-font-size:8px;" +
                "-fx-font-weight:bold;"
        );

        Label bidsValue =
                new Label(
                        String.valueOf(
                                auction.getBidCount()
                        )
                );

        bidsValue.setStyle(
                "-fx-text-fill:" +
                        LIGHT_PURPLE + ";" +
                "-fx-font-size:16px;" +
                "-fx-font-weight:bold;"
        );

        bids.getChildren().addAll(
                bidsText,
                bidsValue
        );

        bidSection.getChildren()
                .add(bids);

        SeparatorSpacer separator =
                new SeparatorSpacer();

        HBox bottom =
                new HBox();

        bottom.setAlignment(
                Pos.CENTER_LEFT
        );

        VBox locationBox =
                new VBox(
                        smallLabel("Location"),
                        smallLabel(
                                location(
                                        auction
                                )
                        )
                );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Button bid =
                new Button(
                        "Place Bid →"
                );

        bid.setPrefWidth(115);
        bid.setPrefHeight(34);

        bid.setStyle(
                "-fx-background-color:" +
                        PURPLE + ";" +
                "-fx-text-fill:white;" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;" +
                "-fx-background-radius:7;"
        );

        bid.setOnAction(
                e -> placeBid(
                        auction
                )
        );

        bottom.getChildren().addAll(
                locationBox,
                spacer,
                bid
        );

        card.getChildren().addAll(
                imageBox,
                title,
                details,
                bidSection,
                separator,
                bottom
        );

        return card;
    }

    private StackPane createImageBox(
            AuctionModel auction) {

        StackPane box =
                new StackPane();

        box.setPrefWidth(323);
        box.setPrefHeight(145);

        box.setStyle(
                "-fx-background-color:#0A0D18;" +
                "-fx-background-radius:9;"
        );

        List<String> urls =
                auction.getImageUrls();

        if (urls != null &&
                !urls.isEmpty() &&
                urls.get(0) != null &&
                !urls.get(0).isBlank()) {

            try {

                Image image =
                        new Image(
                                urls.get(0),
                                323,
                                145,
                                false,
                                true,
                                true
                        );

                ImageView view =
                        new ImageView(
                                image
                        );

                view.setFitWidth(323);
                view.setFitHeight(145);
                view.setPreserveRatio(false);

                box.getChildren()
                        .add(view);

            } catch (Exception e) {

                box.getChildren()
                        .add(
                                placeholder()
                        );
            }

        } else {

            box.getChildren()
                    .add(
                            placeholder()
                    );
        }

        Label live =
                new Label("● LIVE");

        live.setStyle(
                "-fx-background-color:#123629;" +
                "-fx-text-fill:" + GREEN + ";" +
                "-fx-background-radius:5;" +
                "-fx-padding:6 9;" +
                "-fx-font-size:8px;" +
                "-fx-font-weight:bold;"
        );

        StackPane.setAlignment(
                live,
                Pos.TOP_LEFT
        );

        StackPane.setMargin(
                live,
                new Insets(7)
        );

        box.getChildren()
                .add(live);

        return box;
    }

    private Label placeholder() {

        Label label =
                new Label("▣");

        label.setStyle(
                "-fx-text-fill:#4A4160;" +
                "-fx-font-size:40px;"
        );

        return label;
    }

    private Label smallLabel(
            String text) {

        Label label =
                new Label(
                        safe(
                                text,
                                "-"
                        )
                );

        label.setStyle(
                "-fx-text-fill:" +
                        MUTED + ";" +
                "-fx-font-size:9px;"
        );

        return label;
    }

    private String location(
            AuctionModel auction) {

        String city =
                auction.getCity();

        String state =
                auction.getState();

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

        return city + ", " + state;
    }

    private String safe(
            String value,
            String fallback) {

        return value == null ||
                value.isBlank()
                ? fallback
                : value;
    }

    private void placeBid(
        AuctionModel auction) {

    Dialog<String> dialog =
            new Dialog<>();

    dialog.setTitle("Place Bid");
    dialog.setHeaderText(null);

    VBox box =
            new VBox(14);

    box.setPadding(
            new Insets(20)
    );

    box.setPrefWidth(400);

    box.setStyle(
            "-fx-background-color:#191522;"
    );

    Label title =
            new Label(
                    safe(
                            auction.getAssetName(),
                            "Auction"
                    )
            );

    title.setStyle(
            "-fx-text-fill:" + WHITE + ";" +
            "-fx-font-size:20px;" +
            "-fx-font-weight:bold;"
    );

    Label auctionId =
            new Label(
                    "Auction ID: " +
                            auction.getAuctionId()
            );

    auctionId.setStyle(
            "-fx-text-fill:" + MUTED + ";" +
            "-fx-font-size:10px;"
    );

    Label currentTitle =
            new Label(
                    "CURRENT BID"
            );

    currentTitle.setStyle(
            "-fx-text-fill:" + MUTED + ";" +
            "-fx-font-size:9px;" +
            "-fx-font-weight:bold;"
    );

    Label currentValue =
            new Label(
                    "₹ " +
                            safe(
                                    auction.getCurrentBid(),
                                    auction.getStartingPrice()
                            )
            );

    currentValue.setStyle(
            "-fx-text-fill:" + LIGHT_PURPLE + ";" +
            "-fx-font-size:22px;" +
            "-fx-font-weight:bold;"
    );

    VBox currentBox =
            new VBox(
                    4,
                    currentTitle,
                    currentValue
            );

    Label inputLabel =
            new Label(
                    "Enter your bid amount"
            );

    inputLabel.setStyle(
            "-fx-text-fill:" + WHITE + ";" +
            "-fx-font-size:11px;"
    );

    TextField amountField =
            new TextField();

    amountField.setPromptText(
            "Enter amount greater than current bid"
    );

    amountField.setPrefHeight(42);

    amountField.setStyle(
            "-fx-background-color:#0A0D18;" +
            "-fx-border-color:#6A1D7E;" +
            "-fx-border-radius:8;" +
            "-fx-background-radius:8;" +
            "-fx-text-fill:white;" +
            "-fx-prompt-text-fill:" + MUTED + ";" +
            "-fx-font-size:12px;"
    );

    Label errorLabel =
            new Label();

    errorLabel.setStyle(
            "-fx-text-fill:#FF6478;" +
            "-fx-font-size:10px;"
    );

    box.getChildren().addAll(
            title,
            auctionId,
            currentBox,
            inputLabel,
            amountField,
            errorLabel
    );

    dialog.getDialogPane()
            .setContent(box);

    ButtonType cancelButton =
            new ButtonType(
                    "Cancel",
                    ButtonBar.ButtonData.CANCEL_CLOSE
            );

    ButtonType placeButton =
            new ButtonType(
                    "Place Bid",
                    ButtonBar.ButtonData.OK_DONE
            );

    dialog.getDialogPane()
            .getButtonTypes()
            .addAll(
                    cancelButton,
                    placeButton
            );

    dialog.getDialogPane().setStyle(
            "-fx-background-color:#191522;" +
            "-fx-border-color:#7136A0;"
    );

    Button place =
            (Button)
                    dialog.getDialogPane()
                            .lookupButton(
                                    placeButton
                            );

    place.setStyle(
            "-fx-background-color:#7020D5;" +
            "-fx-text-fill:white;" +
            "-fx-font-size:11px;" +
            "-fx-font-weight:bold;" +
            "-fx-background-radius:7;"
    );

    Button cancel =
            (Button)
                    dialog.getDialogPane()
                            .lookupButton(
                                    cancelButton
                            );

    cancel.setStyle(
            "-fx-background-color:#0A0D18;" +
            "-fx-border-color:#6A1D7E;" +
            "-fx-text-fill:white;" +
            "-fx-border-radius:7;" +
            "-fx-background-radius:7;"
    );

    dialog.setResultConverter(
            button -> {

                if (button == placeButton) {

                    String amount =
                            amountField.getText()
                                    .trim();

                    if (amount.isEmpty()) {

                        errorLabel.setText(
                                "Please enter a bid amount."
                        );

                        return null;
                    }

                    double newBid;

                    double currentBid;

                    try {

                        newBid =
                                Double.parseDouble(
                                        amount
                                );

                        currentBid =
                                getCurrentBid(
                                        auction
                                );

                    } catch (NumberFormatException e) {

                        errorLabel.setText(
                                "Enter a valid numeric amount."
                        );

                        return null;
                    }

                    if (newBid <= 0) {

                        errorLabel.setText(
                                "Bid amount must be greater than zero."
                        );

                        return null;
                    }

                    if (newBid <= currentBid) {

                        errorLabel.setText(
                                "Bid must be greater than ₹"
                                        + formatAmount(
                                                currentBid
                                        )
                        );

                        return null;
                    }

                    return amount;
                }

                return null;
            }
    );

    dialog.showAndWait()
            .ifPresent(
                    amount -> {

                        boolean success =
                                bidController.placeBid(
                                        auction.getAuctionId(),
                                        buyerId,
                                        amount
                                );

                        if (success) {

                            showBidSuccess();

                            loadAuctions();

                        } else {

                            showBidError();
                        }
                    }
            );
}

    private static class SeparatorSpacer
            extends Region {

        SeparatorSpacer() {

            setPrefHeight(1);

            setStyle(
                    "-fx-background-color:#292338;"
            );
        }
    }
    private String formatAmount(
        double amount) {

    if (amount == Math.floor(amount)) {

        return String.format(
                "%.0f",
                amount
        );
    }

    return String.format(
            "%.2f",
            amount
    );
}
private void showBidSuccess() {

    Alert alert =
            new Alert(
                    Alert.AlertType.INFORMATION
            );

    alert.setTitle(
            "Bid Successful"
    );

    alert.setHeaderText(
            "Bid placed successfully ✓"
    );

    alert.setContentText(
            "Your bid has been submitted successfully."
    );

    alert.showAndWait();
}
private void showBidError() {

    Alert alert =
            new Alert(
                    Alert.AlertType.ERROR
            );

    alert.setTitle(
            "Bid Failed"
    );

    alert.setHeaderText(
            "Unable to place bid"
    );

    alert.setContentText(
            "The auction may have ended or another bidder may have placed a higher bid. Please refresh and try again."
    );

    alert.showAndWait();
}
   
}
