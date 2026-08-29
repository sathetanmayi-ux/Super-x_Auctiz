package com.core2web.view.dealer;

import java.io.File;
import java.time.LocalDateTime;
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

    private final String dealerId;

    private final AuctionController auctionController =
            new AuctionController();

    private final ImageUploadController imageUploadController =
            new ImageUploadController();

    private final FlowPane cardsContainer =
            new FlowPane();

    public DealerAuctions(
            String dealerId) {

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
                "-fx-text-fill:#AAA6B8;" +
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
                        "#7020D5"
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
                    "-fx-text-fill:#AAA6B8;" +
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
                        "● " +
                        safe(
                                auction.getStatus()
                        ),
                        12,
                        false
                );

        Label schedule =
                label(
                        safe(
                                auction.getStartTime()
                        ) +
                        " → " +
                        safe(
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

        Button toggle =
                createButton(
                        "Toggle",
                        "#30283D"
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

        toggle.setOnAction(
                e -> toggleAuction(
                        auction
                )
        );

        HBox actions =
                new HBox(
                        6,
                        update,
                        delete,
                        toggle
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
                        "#7020D5"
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
                        750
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

                    TextField start =
                            (TextField)
                            form.getProperties()
                                    .get("start");

                    TextField end =
                            (TextField)
                            form.getProperties()
                                    .get("end");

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
                        start.getText()
                                    .trim()
                                    .isBlank()
                            ||
                        end.getText()
                                    .trim()
                                    .isBlank()) {

                        showWarning(
                                "Please fill all required fields."
                        );

                        return;
                    }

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
                                        asset.getText().trim(),
                                        category.getValue(),
                                        description.getText().trim(),
                                        price.getText().trim(),
                                        start.getText().trim(),
                                        end.getText().trim(),
                                        city.getText().trim(),
                                        state.getText().trim(),
                                        imageUrls,"Pending"
                                );

                        if (success) {

                            stage.close();

                            loadAuctions();

                            showInfo(
                                    "Auction created successfully."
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
                                start.getText().trim()
                        );

                        existing.setEndTime(
                                end.getText().trim()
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
                                    auction.getDescription()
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

        TextField start =
                createField(
                        auction == null
                                ? ""
                                : auction.getStartTime()
                );

        TextField end =
                createField(
                        auction == null
                                ? ""
                                : auction.getEndTime()
                );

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

                createFieldWithLabel(
                        "Start Time *",
                        start
                ),

                createFieldWithLabel(
                        "End Time *",
                        end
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
                "start",
                start
        );

        form.getProperties().put(
                "end",
                end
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
                "-fx-text-fill:#AAA6B8;" +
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
                                new FileChooser.ExtensionFilter(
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
                .orElse(ButtonType.CANCEL)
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

    private void toggleAuction(
            AuctionModel auction) {

        String current =
                safe(
                    auction.getStatus()
                );

        String newStatus;

        if ("Live".equalsIgnoreCase(
                current)) {

            newStatus = "Paused";

        } else {

            newStatus = "Live";
        }

        boolean success =
                auctionController.updateStatus(
                        auction.getAuctionId(),
                        newStatus
                );

        if (success) {

            loadAuctions();

            showInfo(
                    "Auction status changed to " +
                    newStatus +
                    "."
            );

        } else {

            showError(
                    "Unable to update auction status."
            );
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

        alert.setHeaderText(null);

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

        alert.setHeaderText(null);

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

        alert.setHeaderText(null);

        alert.setContentText(
                message
        );

        alert.showAndWait();
    }
}