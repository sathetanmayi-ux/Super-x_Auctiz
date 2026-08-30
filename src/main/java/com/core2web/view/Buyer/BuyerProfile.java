package com.core2web.view.Buyer;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import com.core2web.controller.BidController;
import com.core2web.controller.BuyerController;
import com.core2web.controller.PaymentController;
import com.core2web.model.BidModel;
import com.core2web.model.BuyerModel;
import com.core2web.model.PaymentModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

public class BuyerProfile {

    private static final String BG = "#18051F";
    private static final String DARK = "#0A0D18";
    private static final String CARD = "#111524";
    private static final String BORDER = "#292338";
    private static final String PURPLE = "#7020D5";
    private static final String MUTED = "#AAA6B8";
    private static final String WHITE = "#FFFFFF";
    private static final String GREEN = "#5EE08C";
    private static final String RED = "#FF6478";

    private final String buyerId;

    private final BuyerController buyerController =
            new BuyerController();

    private final BidController bidController =
            new BidController();

    private final PaymentController paymentController =
            new PaymentController();

    public BuyerProfile(String buyerId) {
        this.buyerId = buyerId;
    }

    public VBox getContent() {

        BuyerModel buyer =
                buyerController.getBuyerById(
                        buyerId
                );

        if (buyer == null) {

            VBox error =
                    new VBox();

            error.setAlignment(
                    Pos.CENTER
            );

            error.setStyle(
                    "-fx-background-color:" +
                            BG + ";"
            );

            Label message =
                    new Label(
                            "Unable to load buyer profile."
                    );

            message.setStyle(
                    "-fx-text-fill:" +
                            WHITE + ";" +
                    "-fx-font-size:16px;"
            );

            error.getChildren().add(
                    message
            );

            return error;
        }

        List<BidModel> bids =
                bidController.getBuyerBids(
                        buyerId
                );

        List<PaymentModel> payments =
                paymentController.getByBuyerId(
                        buyerId
                );

        VBox root =
                new VBox(20);

        root.setPadding(
                new Insets(25)
        );

        root.setStyle(
                "-fx-background-color:" +
                        BG + ";"
        );

        root.getChildren().addAll(
                createHeader(buyer),
                createProfileCard(buyer),
                createInformationSection(buyer),
                createStatisticsSection(
                        buyer,
                        bids
                ),
                createActivitySection(
                        bids,
                        payments
                )
        );

        ScrollPane scroll =
                new ScrollPane(root);

        scroll.setFitToWidth(true);

        scroll.setHbarPolicy(
                ScrollPane.ScrollBarPolicy.NEVER
        );

        scroll.setStyle(
                "-fx-background-color:" +
                        BG + ";" +
                "-fx-background:" +
                        BG + ";" +
                "-fx-border-color:transparent;"
        );

        VBox wrapper =
                new VBox(scroll);

        VBox.setVgrow(
                scroll,
                Priority.ALWAYS
        );

        wrapper.setStyle(
                "-fx-background-color:" +
                        BG + ";"
        );

        return wrapper;
    }

    private HBox createHeader(
            BuyerModel buyer) {

        HBox header =
                new HBox();

        header.setAlignment(
                Pos.CENTER_LEFT
        );

        Label title =
                new Label(
                        "My Profile"
                );

        title.setStyle(
                "-fx-text-fill:" +
                        WHITE + ";" +
                "-fx-font-size:27px;" +
                "-fx-font-weight:bold;"
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label id =
                new Label(
                        "AUCTIZ ID: " +
                                safe(
                                        buyer.getBuyerId()
                                )
                );

        id.setStyle(
                "-fx-text-fill:" +
                        MUTED + ";" +
                "-fx-font-size:11px;"
        );

        header.getChildren().addAll(
                title,
                spacer,
                id
        );

        return header;
    }

    private VBox createProfileCard(
            BuyerModel buyer) {

        VBox card =
                new VBox(12);

        card.setPadding(
                new Insets(22)
        );

        card.setStyle(
                "-fx-background-color:" +
                        DARK + ";" +
                "-fx-border-color:" +
                        BORDER + ";" +
                "-fx-border-radius:14;" +
                "-fx-background-radius:14;"
        );

        HBox top =
                new HBox(15);

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        Label avatar =
                new Label(
                        getInitial(
                                buyer.getFullName()
                        )
                );

        avatar.setMinSize(
                58,
                58
        );

        avatar.setMaxSize(
                58,
                58
        );

        avatar.setAlignment(
                Pos.CENTER
        );

        avatar.setStyle(
                "-fx-background-color:" +
                        PURPLE + ";" +
                "-fx-background-radius:50%;" +
                "-fx-text-fill:" +
                        WHITE + ";" +
                "-fx-font-size:22px;" +
                "-fx-font-weight:bold;"
        );

        VBox details =
                new VBox(5);

        Label name =
                new Label(
                        safe(
                                buyer.getFullName()
                        )
                );

        name.setStyle(
                "-fx-text-fill:" +
                        WHITE + ";" +
                "-fx-font-size:20px;" +
                "-fx-font-weight:bold;"
        );

        Label email =
                new Label(
                        safe(
                                buyer.getEmail()
                        )
                );

        email.setStyle(
                "-fx-text-fill:" +
                        MUTED + ";" +
                "-fx-font-size:11px;"
        );

        HBox badges =
                new HBox(8);

        Label verified =
                new Label(
                        "✓ Verified"
                );

        verified.setStyle(
                "-fx-background-color:#123521;" +
                "-fx-text-fill:" +
                        GREEN + ";" +
                "-fx-background-radius:6;" +
                "-fx-padding:5 9 5 9;" +
                "-fx-font-size:10px;"
        );

        Label account =
                new Label(
                        "Buyer Account"
                );

        account.setStyle(
                "-fx-background-color:#21152D;" +
                "-fx-text-fill:#C084FC;" +
                "-fx-background-radius:6;" +
                "-fx-padding:5 9 5 9;" +
                "-fx-font-size:10px;"
        );

        badges.getChildren().addAll(
                verified,
                account
        );

        details.getChildren().addAll(
                name,
                email,
                badges
        );

        top.getChildren().addAll(
                avatar,
                details
        );

        HBox bottom =
                new HBox();

        bottom.setAlignment(
                Pos.CENTER_LEFT
        );

        Label member =
                new Label(
                        "Member since " +
                                formatDate(
                                        buyer.getCreatedAt()
                                )
                );

        member.setStyle(
                "-fx-text-fill:" +
                        MUTED + ";" +
                "-fx-font-size:10px;"
        );

        bottom.getChildren().add(
                member
        );

        card.getChildren().addAll(
                top,
                bottom
        );

        return card;
    }

    private VBox createInformationSection(
            BuyerModel buyer) {

        VBox section =
                new VBox(12);

        Label title =
                new Label(
                        "Personal & Account Information"
                );

        title.setStyle(
                "-fx-text-fill:" +
                        WHITE + ";" +
                "-fx-font-size:17px;" +
                "-fx-font-weight:bold;"
        );

        GridPane grid =
                new GridPane();

        grid.setHgap(15);
        grid.setVgap(15);

        VBox personal =
                createInformationCard(
                        "Personal Information",
                        new String[][]{
                                {
                                        "Full Name",
                                        safe(
                                                buyer.getFullName()
                                        )
                                },
                                {
                                        "Email",
                                        safe(
                                                buyer.getEmail()
                                        )
                                },
                                {
                                        "Phone",
                                        safe(
                                                buyer.getPhone()
                                        )
                                },
                                {
                                        "Location",
                                        getLocation(
                                                buyer
                                        )
                                }
                        }
                );

        VBox account =
                createInformationCard(
                        "Account Information",
                        new String[][]{
                                {
                                        "AUCTIZ User ID",
                                        safe(
                                                buyer.getBuyerId()
                                        )
                                },
                                {
                                        "Account Type",
                                        "Buyer"
                                },
                                {
                                        "Account Status",
                                        safe(
                                                buyer.getStatus()
                                        )
                                },
                                {
                                        "Joined Date",
                                        formatDate(
                                                buyer.getCreatedAt()
                                        )
                                }
                        }
                );

        grid.add(
                personal,
                0,
                0
        );

        grid.add(
                account,
                1,
                0
        );

        GridPane.setHgrow(
                personal,
                Priority.ALWAYS
        );

        GridPane.setHgrow(
                account,
                Priority.ALWAYS
        );

        section.getChildren().addAll(
                title,
                grid
        );

        return section;
    }

    private VBox createInformationCard(
            String title,
            String[][] values) {

        VBox card =
                new VBox(12);

        card.setPadding(
                new Insets(18)
        );

        card.setStyle(
                "-fx-background-color:" +
                        CARD + ";" +
                "-fx-border-color:" +
                        BORDER + ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;"
        );

        Label heading =
                new Label(title);

        heading.setStyle(
                "-fx-text-fill:" +
                        WHITE + ";" +
                "-fx-font-size:14px;" +
                "-fx-font-weight:bold;"
        );

        card.getChildren().add(
                heading
        );

        for (String[] value :
                values) {

            VBox row =
                    new VBox(3);

            Label key =
                    new Label(
                            value[0]
                    );

            key.setStyle(
                    "-fx-text-fill:" +
                            MUTED + ";" +
                    "-fx-font-size:9px;"
            );

            Label val =
                    new Label(
                            value[1]
                    );

            val.setWrapText(true);

            val.setStyle(
                    "-fx-text-fill:" +
                            WHITE + ";" +
                    "-fx-font-size:11px;"
            );

            row.getChildren().addAll(
                    key,
                    val
            );

            card.getChildren().add(
                    row
            );
        }

        return card;
    }

    private VBox createStatisticsSection(
            BuyerModel buyer,
            List<BidModel> bids) {

        VBox section =
                new VBox(12);

        Label title =
                new Label(
                        "Auction Statistics"
                );

        title.setStyle(
                "-fx-text-fill:" +
                        WHITE + ";" +
                "-fx-font-size:17px;" +
                "-fx-font-weight:bold;"
        );

        HBox cards =
                new HBox(12);

        int participated =
                bids == null
                        ? 0
                        : countUniqueAuctions(
                                bids
                        );

        int won =
                buyer.getTotalPurchases();

        int active =
                countActiveBids(
                        bids
                );

        int watchlist =
                buyer.getWatchlistIds() == null
                        ? 0
                        : buyer.getWatchlistIds()
                                .size();

        cards.getChildren().addAll(
                stat(
                        "🔨",
                        "Auctions Participated",
                        String.valueOf(
                                participated
                        )
                ),
                stat(
                        "🏆",
                        "Auctions Won",
                        String.valueOf(
                                won
                        )
                ),
                stat(
                        "ϟ",
                        "Active Bids",
                        String.valueOf(
                                active
                        )
                ),
                stat(
                        "♡",
                        "Watchlist Items",
                        String.valueOf(
                                watchlist
                        )
                )
        );

        section.getChildren().addAll(
                title,
                cards
        );

        return section;
    }

    private VBox stat(
            String icon,
            String title,
            String value) {

        VBox card =
                new VBox(7);

        card.setPrefWidth(190);

        card.setPadding(
                new Insets(16)
        );

        card.setStyle(
                "-fx-background-color:" +
                        CARD + ";" +
                "-fx-border-color:" +
                        BORDER + ";" +
                "-fx-border-radius:12;" +
                "-fx-background-radius:12;"
        );

        Label iconLabel =
                new Label(icon);

        iconLabel.setStyle(
                "-fx-text-fill:" +
                        WHITE + ";" +
                "-fx-font-size:18px;"
        );

        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-text-fill:" +
                        MUTED + ";" +
                "-fx-font-size:10px;"
        );

        Label valueLabel =
                new Label(value);

        valueLabel.setStyle(
                "-fx-text-fill:" +
                        WHITE + ";" +
                "-fx-font-size:21px;" +
                "-fx-font-weight:bold;"
        );

        card.getChildren().addAll(
                iconLabel,
                titleLabel,
                valueLabel
        );

        return card;
    }

    private VBox createActivitySection(
            List<BidModel> bids,
            List<PaymentModel> payments) {

        VBox section =
                new VBox(12);

        Label title =
                new Label(
                        "Recent Activity"
                );

        title.setStyle(
                "-fx-text-fill:" +
                        WHITE + ";" +
                "-fx-font-size:17px;" +
                "-fx-font-weight:bold;"
        );

        VBox activity =
                new VBox(8);

        int count = 0;

        if (payments != null) {

            for (PaymentModel payment :
                    payments) {

                if (count >= 5) {
                    break;
                }

                activity.getChildren().add(
                        activityRow(
                                getPaymentTitle(
                                        payment
                                ),
                                formatDateTime(
                                        payment.getCreatedAt()
                                ),
                                payment.getStatus()
                        )
                );

                count++;
            }
        }

        if (bids != null) {

            for (BidModel bid :
                    bids) {

                if (count >= 5) {
                    break;
                }

                activity.getChildren().add(
                        activityRow(
                                "Bid placed on " +
                                        safe(
                                                bid.getAuctionId()
                                        ),
                                formatDateTime(
                                        bid.getBidTime()
                                ),
                                "₹" +
                                        bid.getBidAmount()
                        )
                );

                count++;
            }
        }

        if (activity.getChildren().isEmpty()) {

            Label empty =
                    new Label(
                            "No recent activity."
                    );

            empty.setStyle(
                    "-fx-text-fill:" +
                            MUTED + ";" +
                    "-fx-font-size:11px;"
            );

            activity.getChildren().add(
                    empty
            );
        }

        section.getChildren().addAll(
                title,
                activity
        );

        return section;
    }

    private HBox activityRow(
            String title,
            String date,
            String status) {

        HBox row =
                new HBox(12);

        row.setPadding(
                new Insets(12)
        );

        row.setAlignment(
                Pos.CENTER_LEFT
        );

        row.setStyle(
                "-fx-background-color:" +
                        DARK + ";" +
                "-fx-border-color:" +
                        BORDER + ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;"
        );

        Label icon =
                new Label("•");

        icon.setStyle(
                "-fx-text-fill:" +
                        PURPLE + ";" +
                "-fx-font-size:18px;"
        );

        VBox details =
                new VBox(3);

        Label name =
                new Label(title);

        name.setStyle(
                "-fx-text-fill:" +
                        WHITE + ";" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;"
        );

        Label time =
                new Label(date);

        time.setStyle(
                "-fx-text-fill:" +
                        MUTED + ";" +
                "-fx-font-size:9px;"
        );

        details.getChildren().addAll(
                name,
                time
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label state =
                new Label(
                        safe(status)
                );

        state.setStyle(
                "-fx-text-fill:" +
                        GREEN + ";" +
                "-fx-font-size:10px;" +
                "-fx-font-weight:bold;"
        );

        row.getChildren().addAll(
                icon,
                details,
                spacer,
                state
        );

        return row;
    }

    private int countUniqueAuctions(
            List<BidModel> bids) {

        java.util.Set<String> auctions =
                new java.util.HashSet<>();

        for (BidModel bid :
                bids) {

            if (bid != null &&
                    bid.getAuctionId() != null) {

                auctions.add(
                        bid.getAuctionId()
                );
            }
        }

        return auctions.size();
    }

    private int countActiveBids(
            List<BidModel> bids) {

        if (bids == null) {
            return 0;
        }

        return bids.size();
    }

    private String getPaymentTitle(
            PaymentModel payment) {

        if ("WALLET_RECHARGE"
                .equalsIgnoreCase(
                        payment.getPaymentType()
                )) {

            return "Wallet recharge";
        }

        if ("AUCTION_PAYMENT"
                .equalsIgnoreCase(
                        payment.getPaymentType()
                )) {

            return "Auction payment";
        }

        return "Payment";
    }

    private String getLocation(
            BuyerModel buyer) {

        String city =
                safe(
                        buyer.getCity()
                );

        String state =
                safe(
                        buyer.getState()
                );

        if (!city.isBlank() &&
                !state.isBlank()) {

            return city + ", " + state;
        }

        if (!city.isBlank()) {
            return city;
        }

        return state;
    }

    private String getInitial(
            String name) {

        if (name == null ||
                name.isBlank()) {

            return "?";
        }

        return name
                .trim()
                .substring(0, 1)
                .toUpperCase();
    }

    private String formatDate(
            String value) {

        if (value == null ||
                value.isBlank()) {

            return "N/A";
        }

        try {

            LocalDateTime date =
                    LocalDateTime.parse(
                            value
                    );

            return date.format(
                    DateTimeFormatter.ofPattern(
                            "MMMM yyyy"
                    )
            );

        } catch (Exception e) {

            return value;
        }
    }

    private String formatDateTime(
            String value) {

        if (value == null ||
                value.isBlank()) {

            return "";
        }

        try {

            LocalDateTime date =
                    LocalDateTime.parse(
                            value
                    );

            return date.format(
                    DateTimeFormatter.ofPattern(
                            "dd MMM yyyy, hh:mm a"
                    )
            );

        } catch (Exception e) {

            return value;
        }
    }

    private String safe(
            String value) {

        return value == null
                ? ""
                : value;
    }
}