package com.core2web.view.dealer;

import java.io.File;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.AuctionController;
import com.core2web.controller.ImageUploadController;
import com.core2web.model.AuctionModel;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class DealerAuctions {

    private final String FIELD = "#080B14";
    private final String BORDER = "#292338";
    private final String DARK = "#18051F";
    private final String CARD = "#0A0D18";
    private final String PURPLE = "#7020D5";
    private final String MUTED = "#AAA6B8";
    private final String GREEN = "#35D978";
    private final String RED = "#FF4B68";

    private final String dealerId;

    private final AuctionController auctionController =
            new AuctionController();

    private final ImageUploadController imageUploadController =
            new ImageUploadController();

    private final FlowPane cardsContainer =
            new FlowPane();

    private final DateTimeFormatter TIME_FORMAT =
            DateTimeFormatter.ofPattern("HH:mm");

    public DealerAuctions(String dealerId) {

        this.dealerId = dealerId;
    }

    public StackPane getAuctionScene() {

        StackPane root =
                new StackPane();

        root.setStyle(
                "-fx-background-color:" + DARK + ";"
        );

        VBox main =
                new VBox(15);

        main.setPadding(
                new Insets(22)
        );

        Label title =
                new Label(
                        "Manage Auctions"
                );

        title.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:25px;" +
                "-fx-font-weight:bold;"
        );

        Label subtitle =
                new Label(
                        "Create and manage your auctions"
                );

        subtitle.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:12px;"
        );

        VBox heading =
                new VBox(
                        4,
                        title,
                        subtitle
                );

        Button add =
                createButton(
                        "+ Create Auction",
                        PURPLE
                );

        Button refresh =
                createButton(
                        "↻ Refresh",
                        "#30283D"
                );

        add.setOnAction(
                e -> openAuctionDialog(
                        null,
                        true
                )
        );

        refresh.setOnAction(
                e -> loadAuctions()
        );

        HBox top =
                new HBox(
                        15,
                        heading,
                        add,
                        refresh
                );

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        HBox.setHgrow(
                heading,
                Priority.ALWAYS
        );

        cardsContainer.setHgap(15);
        cardsContainer.setVgap(15);

        cardsContainer.setPadding(
                new Insets(5)
        );

        ScrollPane cardScroll =
                new ScrollPane(
                        cardsContainer
                );

        cardScroll.setFitToWidth(true);

        cardScroll.setStyle(
                "-fx-background-color:transparent;" +
                "-fx-background:transparent;" +
                "-fx-border-color:transparent;"
        );

        VBox.setVgrow(
                cardScroll,
                Priority.ALWAYS
        );

        main.getChildren().addAll(
                top,
                cardScroll
        );

        loadAuctions();

        ScrollPane outer =
                new ScrollPane(main);

        outer.setFitToWidth(true);
        outer.setFitToHeight(true);

        outer.setStyle(
                "-fx-background-color:" + DARK + ";" +
                "-fx-background:" + DARK + ";" +
                "-fx-border-color:transparent;"
        );

        root.getChildren().add(
                outer
        );

        return root;
    }

    private void loadAuctions() {

        cardsContainer
                .getChildren()
                .clear();

        List<AuctionModel> auctions =
                auctionController
                        .getByDealerId(
                                dealerId
                        );

        if (auctions == null) {

            auctions =
                    new ArrayList<>();
        }

        if (auctions.isEmpty()) {

            Label empty =
                    new Label(
                            "No auctions found."
                    );

            empty.setStyle(
                    "-fx-text-fill:" + MUTED + ";" +
                    "-fx-font-size:15px;"
            );

            cardsContainer
                    .getChildren()
                    .add(empty);

            return;
        }

        for (AuctionModel auction :
                auctions) {

            cardsContainer
                    .getChildren()
                    .add(
                            createAuctionCard(
                                    auction
                            )
                    );
        }
    }

    private VBox createAuctionCard(
            AuctionModel auction) {

        VBox card =
                new VBox(10);

        card.setPrefWidth(300);
        card.setMaxWidth(300);

        card.setPadding(
                new Insets(12)
        );

        card.setStyle(
                "-fx-background-color:" + CARD + ";" +
                "-fx-background-radius:12;" +
                "-fx-border-color:" + BORDER + ";" +
                "-fx-border-radius:12;"
        );

        StackPane image =
                createImagePreview(
                        auction
                );

        Label asset =
                label(
                        safe(
                                auction.getAssetName()
                        ),
                        17,
                        true
                );

        Label category =
                label(
                        safe(
                                auction.getCategory()
                        ),
                        12,
                        false
                );

        Label auctionId =
                label(
                        "ID: " +
                        safe(
                                auction.getAuctionId()
                        ),
                        10,
                        false
                );

        Label starting =
                label(
                        "Starting: ₹" +
                        safe(
                                auction.getStartingPrice()
                        ),
                        13,
                        false
                );

        Label current =
                label(
                        "Current Bid: ₹" +
                        safe(
                                auction.getCurrentBid()
                        ),
                        16,
                        true
                );

        Label bids =
                label(
                        "Bids: " +
                        auction.getBidCount(),
                        12,
                        false
                );

        Label status =
                label(
                        "Status: " +
                        safe(
                                auction.getStatus()
                        ),
                        12,
                        false
                );

        status.setStyle(
                "-fx-text-fill:" +
                getStatusColor(
                        auction.getStatus()
                ) +
                ";" +
                "-fx-font-size:12px;" +
                "-fx-font-weight:bold;"
        );

        Label verification =
                label(
                        "Verification: " +
                        safe(
                                auction.getVerificationStatus()
                        ),
                        11,
                        false
                );

        verification.setStyle(
                "-fx-text-fill:" +
                getVerificationColor(
                        auction.getVerificationStatus()
                ) +
                ";" +
                "-fx-font-size:11px;" +
                "-fx-font-weight:bold;"
        );

        Label schedule =
                label(
                        formatDateTime(
                                auction.getStartTime()
                        ) +
                        " → " +
                        formatDateTime(
                                auction.getEndTime()
                        ),
                        10,
                        false
                );

        Button update =
                createButton(
                        "Update",
                        "#30283D"
                );

        Button delete =
                createButton(
                        "Delete",
                        "#4A1825"
                );

        update.setOnAction(
                e -> openAuctionDialog(
                        auction,
                        false
                )
        );

        delete.setOnAction(
                e -> deleteAuction(
                        auction
                )
        );

        HBox actions =
                new HBox(
                        6,
                        update,
                        delete
                );

        actions.setAlignment(
                Pos.CENTER_LEFT
        );

        card.getChildren().addAll(
                image,
                asset,
                category,
                auctionId,
                starting,
                current,
                bids,
                status,
                verification,
                schedule,
                actions
        );

        return card;
    }

    private StackPane createImagePreview(
            AuctionModel auction) {

        StackPane container =
                new StackPane();

        container.setPrefHeight(155);
        container.setMaxHeight(155);

        container.setStyle(
                "-fx-background-color:" +
                FIELD +
                ";" +
                "-fx-background-radius:8;"
        );

        List<String> images =
                auction.getImageUrls();

        if (images != null &&
                !images.isEmpty()) {

            String imageUrl =
                    images.get(0);

            if (imageUrl != null &&
                    !imageUrl.isBlank()) {

                try {

                    Image image =
                            new Image(
                                    imageUrl,
                                    275,
                                    155,
                                    true,
                                    true,
                                    true
                            );

                    ImageView view =
                            new ImageView(
                                    image
                            );

                    view.setFitWidth(275);
                    view.setFitHeight(155);
                    view.setPreserveRatio(true);

                    container
                            .getChildren()
                            .add(view);

                    return container;

                } catch (Exception e) {

                    e.printStackTrace();
                }
            }
        }

        Label noImage =
                new Label(
                        "No Image"
                );

        noImage.setStyle(
                "-fx-text-fill:#777384;" +
                "-fx-font-size:13px;"
        );

        container
                .getChildren()
                .add(noImage);

        return container;
    }

    private void openAuctionDialog(
            AuctionModel existing,
            boolean addMode) {

        VBox form =
                createAuctionForm(
                        existing
                );

        Button save =
                createButton(
                        addMode
                                ? "Create Auction"
                                : "Update Auction",
                        PURPLE
                );

        Button cancel =
                createButton(
                        "Cancel",
                        "#30283D"
                );

        HBox buttons =
                new HBox(
                        10,
                        cancel,
                        save
                );

        buttons.setAlignment(
                Pos.CENTER_RIGHT
        );

        form.getChildren().add(
                buttons
        );

        Stage stage =
                new Stage();

        stage.setTitle(
                addMode
                        ? "Create Auction"
                        : "Update Auction"
        );

        ScrollPane scroll =
                new ScrollPane(
                        form
                );

        scroll.setFitToWidth(true);

        scroll.setStyle(
                "-fx-background-color:" + DARK + ";" +
                "-fx-background:" + DARK + ";"
        );

        stage.setScene(
                new Scene(
                        scroll,
                        550,
                        800
                )
        );

        cancel.setOnAction(
                e -> stage.close()
        );

        save.setOnAction(
                e -> {

                    TextField asset =
                            (TextField)
                            form.getProperties()
                                    .get("asset");

                    ComboBox<String> category =
                            (ComboBox<String>)
                            form.getProperties()
                                    .get("category");

                    TextArea description =
                            (TextArea)
                            form.getProperties()
                                    .get("description");

                    TextField price =
                            (TextField)
                            form.getProperties()
                                    .get("price");

                    TextField city =
                            (TextField)
                            form.getProperties()
                                    .get("city");

                    TextField state =
                            (TextField)
                            form.getProperties()
                                    .get("state");

                    DatePicker startDate =
                            (DatePicker)
                            form.getProperties()
                                    .get("startDate");

                    TextField startTime =
                            (TextField)
                            form.getProperties()
                                    .get("startTime");

                    DatePicker endDate =
                            (DatePicker)
                            form.getProperties()
                                    .get("endDate");

                    TextField endTime =
                            (TextField)
                            form.getProperties()
                                    .get("endTime");

                    ComboBox<String> type =
                            (ComboBox<String>)
                            form.getProperties()
                                    .get("type");

                    List<File> images =
                            (List<File>)
                            form.getProperties()
                                    .get("images");

                    if (asset.getText()
                            .trim()
                            .isBlank()
                            ||
                        category.getValue() == null
                            ||
                        price.getText()
                                    .trim()
                                    .isBlank()
                            ||
                        startDate.getValue() == null
                            ||
                        endDate.getValue() == null
                            ||
                        startTime.getText()
                                    .trim()
                                    .isBlank()
                            ||
                        endTime.getText()
                                    .trim()
                                    .isBlank()) {

                        showWarning(
                                "Please fill all required fields."
                        );

                        return;
                    }

                    LocalDateTime startDateTime;

                    LocalDateTime endDateTime;

                    try {

                        LocalTime startLocalTime =
                                LocalTime.parse(
                                        startTime
                                                .getText()
                                                .trim(),
                                        TIME_FORMAT
                                );

                        LocalTime endLocalTime =
                                LocalTime.parse(
                                        endTime
                                                .getText()
                                                .trim(),
                                        TIME_FORMAT
                                );

                        startDateTime =
                                LocalDateTime.of(
                                        startDate.getValue(),
                                        startLocalTime
                                );

                        endDateTime =
                                LocalDateTime.of(
                                        endDate.getValue(),
                                        endLocalTime
                                );

                    } catch (
                            DateTimeParseException ex) {

                        showWarning(
                                "Invalid time format.\n\n" +
                                "Please use HH:mm format.\n" +
                                "Example: 16:30"
                        );

                        return;
                    }

                    if (!endDateTime.isAfter(
                            startDateTime)) {

                        showWarning(
                                "End date and time must be after the start date and time."
                        );

                        return;
                    }

                    String startValue =
                            startDateTime.toString();

                    String endValue =
                            endDateTime.toString();

                    List<String> imageUrls =
                            new ArrayList<>();

                    if (images != null &&
                            !images.isEmpty()) {

                        imageUrls =
                                uploadImagesToCloudinary(
                                        images
                                );

                        if (imageUrls == null) {
                            return;
                        }
                    }

                    if (addMode) {

                        boolean success =
                                auctionController.addAuction(
                                        dealerId,
                                        type.getValue(),
                                        asset.getText()
                                                .trim(),
                                        category.getValue(),
                                        description.getText()
                                                .trim(),
                                        price.getText()
                                                .trim(),
                                        startValue,
                                        endValue,
                                        city.getText()
                                                .trim(),
                                        state.getText()
                                                .trim(),
                                        imageUrls,
                                        "Pending"
                                );

                        if (success) {

                            stage.close();

                            loadAuctions();

                            showInfo(
                                    "Auction created successfully.\n\n" +
                                    "Your auction is now waiting for admin approval."
                            );

                        } else {

                            showError(
                                    "Unable to create auction."
                            );
                        }

                    } else {

                        existing.setAssetName(
                                asset.getText().trim()
                        );

                        existing.setCategory(
                                category.getValue()
                        );

                        existing.setDescription(
                                description.getText().trim()
                        );

                        existing.setStartingPrice(
                                price.getText().trim()
                        );

                        existing.setStartTime(
                                startValue
                        );

                        existing.setEndTime(
                                endValue
                        );

                        existing.setAuctionType(
                                type.getValue()
                        );

                        existing.setCity(
                                city.getText().trim()
                        );

                        existing.setState(
                                state.getText().trim()
                        );

                        if (!imageUrls.isEmpty()) {

                            List<String> updatedImages =
                                    new ArrayList<>();

                            if (existing.getImageUrls() != null) {

                                updatedImages.addAll(
                                        existing.getImageUrls()
                                );
                            }

                            updatedImages.addAll(
                                    imageUrls
                            );

                            existing.setImageUrls(
                                    updatedImages
                            );
                        }

                        boolean success =
                                auctionController
                                        .updateAuction(
                                                existing
                                        );

                        if (success) {

                            stage.close();

                            loadAuctions();

                            showInfo(
                                    "Auction updated successfully."
                            );

                        } else {

                            showError(
                                    "Unable to update auction."
                            );
                        }
                    }
                }
        );

        stage.show();
    }

    private VBox createAuctionForm(
            AuctionModel auction) {

        TextField asset =
                createField(
                        auction == null
                                ? ""
                                : auction.getAssetName()
                );

        ComboBox<String> category =
                new ComboBox<>();

        category.getItems().addAll(
                "Housing",
                "Electronics",
                "Vehicle",
                "Land"
        );

        if (auction != null) {

            category.setValue(
                    auction.getCategory()
            );
        }

        styleCombo(category);

        TextArea description =
                new TextArea(
                        auction == null
                                ? ""
                                : safe(
                                        auction
                                                .getDescription()
                                )
                );

        description.setPrefHeight(80);
        description.setWrapText(true);

        description.setStyle(
                "-fx-control-inner-background:" +
                FIELD +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-text-box-border:" +
                BORDER +
                ";" +
                "-fx-focus-color:" +
                BORDER +
                ";" +
                "-fx-faint-focus-color:transparent;"
        );

        TextField price =
                createField(
                        auction == null
                                ? ""
                                : auction.getStartingPrice()
                );

        TextField city =
                createField(
                        auction == null
                                ? ""
                                : auction.getCity()
                );

        TextField state =
                createField(
                        auction == null
                                ? ""
                                : auction.getState()
                );

        DatePicker startDate =
                new DatePicker();

        TextField startTime =
                createField("");

        DatePicker endDate =
                new DatePicker();

        TextField endTime =
                createField("");

        styleDatePicker(
                startDate
        );

        styleDatePicker(
                endDate
        );

        startTime.setPromptText(
                "HH:mm  e.g. 16:30"
        );

        endTime.setPromptText(
                "HH:mm  e.g. 18:30"
        );

        if (auction != null) {

            loadDateTimeIntoFields(
                    auction.getStartTime(),
                    startDate,
                    startTime
            );

            loadDateTimeIntoFields(
                    auction.getEndTime(),
                    endDate,
                    endTime
            );
        }

        ComboBox<String> type =
                new ComboBox<>();

        type.getItems().addAll(
                "Open Auction",
                "Timed Auction"
        );

        if (auction != null) {

            type.setValue(
                    auction.getAuctionType()
            );

        } else {

            type.setValue(
                    "Timed Auction"
            );
        }

        styleCombo(type);

        VBox form =
                new VBox(10);

        form.setPadding(
                new Insets(20)
        );

        form.setStyle(
                "-fx-background-color:" +
                DARK +
                ";"
        );

        form.getChildren().addAll(

                createFieldWithLabel(
                        "Asset Name *",
                        asset
                ),

                createComboWithLabel(
                        "Category *",
                        category
                ),

                createTextAreaWithLabel(
                        "Description",
                        description
                ),

                createFieldWithLabel(
                        "Starting Price *",
                        price
                ),

                createComboWithLabel(
                        "Auction Type",
                        type
                ),

                createDateTimeFields(
                        "Start Date & Time *",
                        startDate,
                        startTime
                ),

                createDateTimeFields(
                        "End Date & Time *",
                        endDate,
                        endTime
                ),

                createImageSelector(
                        form,
                        auction
                ),

                createFieldWithLabel(
                        "City",
                        city
                ),

                createFieldWithLabel(
                        "State",
                        state
                )
        );

        form.getProperties().put(
                "asset",
                asset
        );

        form.getProperties().put(
                "category",
                category
        );

        form.getProperties().put(
                "description",
                description
        );

        form.getProperties().put(
                "price",
                price
        );

        form.getProperties().put(
                "type",
                type
        );

        form.getProperties().put(
                "startDate",
                startDate
        );

        form.getProperties().put(
                "startTime",
                startTime
        );

        form.getProperties().put(
                "endDate",
                endDate
        );

        form.getProperties().put(
                "endTime",
                endTime
        );

        form.getProperties().put(
                "city",
                city
        );

        form.getProperties().put(
                "state",
                state
        );

        form.getProperties().put(
                "images",
                new ArrayList<File>()
        );

        return form;
    }

    private void loadDateTimeIntoFields(
            String value,
            DatePicker datePicker,
            TextField timeField) {

        if (value == null ||
                value.isBlank()) {

            return;
        }

        try {

            LocalDateTime dateTime =
                    LocalDateTime.parse(
                            value
                    );

            datePicker.setValue(
                    dateTime.toLocalDate()
            );

            timeField.setText(
                    dateTime
                            .toLocalTime()
                            .format(
                                    TIME_FORMAT
                            )
            );

        } catch (DateTimeParseException e) {

            System.out.println(
                    "Invalid stored date/time: "
                            + value
            );
        }
    }

    private VBox createDateTimeFields(
            String text,
            DatePicker datePicker,
            TextField timeField) {

        Label label =
                new Label(text);

        label.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;"
        );

        HBox row =
                new HBox(8);

        HBox.setHgrow(
                datePicker,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                timeField,
                Priority.ALWAYS
        );

        row.getChildren().addAll(
                datePicker,
                timeField
        );

        return new VBox(
                5,
                label,
                row
        );
    }

    private void styleDatePicker(
            DatePicker picker) {

        picker.setPrefHeight(40);

        picker.setMaxWidth(
                Double.MAX_VALUE
        );

        picker.setStyle(
                "-fx-background-color:" +
                FIELD +
                ";" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;"
        );
    }

    private VBox createImageSelector(
            VBox form,
            AuctionModel auction) {

        Label label =
                new Label(
                        "Auction Images"
                );

        label.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;"
        );

        Button upload =
                createButton(
                        "Upload Images",
                        "#30283D"
                );

        Label selected =
                new Label(
                        "No new images selected"
                );

        selected.setStyle(
                "-fx-text-fill:" + MUTED + ";" +
                "-fx-font-size:11px;"
        );

        if (auction != null &&
                auction.getImageUrls() != null &&
                !auction.getImageUrls().isEmpty()) {

            selected.setText(
                    auction.getImageUrls().size() +
                    " existing image(s)"
            );
        }

        upload.setOnAction(
                e -> {

                    FileChooser chooser =
                            new FileChooser();

                    chooser.setTitle(
                            "Select Auction Images"
                    );

                    chooser.getExtensionFilters()
                            .add(
                                    new FileChooser
                                            .ExtensionFilter(
                                                    "Image Files",
                                                    "*.png",
                                                    "*.jpg",
                                                    "*.jpeg",
                                                    "*.webp"
                                            )
                            );

                    List<File> files =
                            chooser.showOpenMultipleDialog(
                                    upload.getScene()
                                            .getWindow()
                            );

                    if (files != null &&
                            !files.isEmpty()) {

                        form.getProperties()
                                .put(
                                        "images",
                                        files
                                );

                        selected.setText(
                                files.size() +
                                " new image(s) selected"
                        );
                    }
                }
        );

        return new VBox(
                5,
                label,
                upload,
                selected
        );
    }

    private List<String> uploadImagesToCloudinary(
            List<File> files) {

        List<String> urls =
                new ArrayList<>();

        for (File file : files) {

            String url =
                    imageUploadController
                            .imageUpload(file);

            if (url == null ||
                    url.isBlank()) {

                showError(
                        "Unable to upload image: " +
                        file.getName()
                );

                return null;
            }

            urls.add(url);
        }

        return urls;
    }

    private void deleteAuction(
            AuctionModel auction) {

        Alert alert =
                new Alert(
                        Alert.AlertType.CONFIRMATION
                );

        alert.setTitle(
                "Delete Auction"
        );

        alert.setHeaderText(
                "Delete " +
                safe(
                        auction.getAssetName()
                ) +
                "?"
        );

        alert.setContentText(
                "This action cannot be undone."
        );

        if (alert.showAndWait()
                .orElse(
                        ButtonType.CANCEL
                )
                == ButtonType.OK) {

            boolean success =
                    auctionController
                            .deleteAuction(
                                    auction.getAuctionId()
                            );

            if (success) {

                loadAuctions();

                showInfo(
                        "Auction deleted successfully."
                );

            } else {

                showError(
                        "Unable to delete auction."
                );
            }
        }
    }

    private VBox createFieldWithLabel(
            String text,
            TextField field) {

        Label label =
                new Label(text);

        label.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;"
        );

        return new VBox(
                5,
                label,
                field
        );
    }

    private VBox createComboWithLabel(
            String text,
            ComboBox<String> combo) {

        Label label =
                new Label(text);

        label.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;"
        );

        return new VBox(
                5,
                label,
                combo
        );
    }

    private VBox createTextAreaWithLabel(
            String text,
            TextArea area) {

        Label label =
                new Label(text);

        label.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-weight:bold;"
        );

        return new VBox(
                5,
                label,
                area
        );
    }

    private TextField createField(
            String value) {

        TextField field =
                new TextField(
                        safe(value)
                );

        field.setPrefHeight(40);

        field.setStyle(
                "-fx-background-color:" +
                FIELD +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-prompt-text-fill:#777384;" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;"
        );

        return field;
    }

    private void styleCombo(
            ComboBox<String> combo) {

        combo.setPrefHeight(40);

        combo.setMaxWidth(
                Double.MAX_VALUE
        );

        combo.setStyle(
                "-fx-background-color:" +
                FIELD +
                ";" +
                "-fx-border-color:" +
                BORDER +
                ";" +
                "-fx-border-radius:8;" +
                "-fx-background-radius:8;"
        );
    }

    private Label label(
            String text,
            int size,
            boolean bold) {

        Label label =
                new Label(text);

        label.setStyle(
                "-fx-text-fill:white;" +
                "-fx-font-size:" +
                size +
                "px;" +
                (
                        bold
                                ? "-fx-font-weight:bold;"
                                : ""
                )
        );

        return label;
    }

    private Button createButton(
            String text,
            String background) {

        Button button =
                new Button(text);

        button.setPrefHeight(38);

        button.setPadding(
                new Insets(
                        0,
                        12,
                        0,
                        12
                )
        );

        button.setStyle(
                "-fx-background-color:" +
                background +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:7;" +
                "-fx-cursor:hand;" +
                "-fx-font-weight:bold;"
        );

        return button;
    }

    private String getStatusColor(
            String status) {

        if ("Live".equalsIgnoreCase(status)) {
            return RED;
        }

        if ("Scheduled".equalsIgnoreCase(status)) {
            return "#C084FC";
        }

        if ("Completed".equalsIgnoreCase(status)) {
            return GREEN;
        }

        if ("Cancelled".equalsIgnoreCase(status)) {
            return RED;
        }

        return MUTED;
    }

    private String getVerificationColor(
            String status) {

        if ("Approved".equalsIgnoreCase(status)) {
            return GREEN;
        }

        if ("Rejected".equalsIgnoreCase(status)) {
            return RED;
        }

        return "#F2B51D";
    }

    private String formatDateTime(
            String value) {

        if (value == null ||
                value.isBlank()) {

            return "";
        }

        try {

            LocalDateTime dateTime =
                    LocalDateTime.parse(
                            value
                    );

            return dateTime
                    .format(
                            DateTimeFormatter.ofPattern(
                                    "dd MMM yyyy, HH:mm"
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

    private void showInfo(
            String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }

    private void showWarning(
            String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.WARNING
                );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }

    private void showError(
            String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alert.setHeaderText(
                null
        );

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }
}