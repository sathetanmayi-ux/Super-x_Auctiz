package com.core2web.view.dealer;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;

import com.core2web.controller.ListingsController;
import com.core2web.model.ListingModel;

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

public class DealerInventory {

        private final String FIELD = "#080B14";
        private final String BORDER = "#292338";
        private final String DARK = "#18051F";
        private final String CARD = "#0A0D18";

        private final ListingsController listingsController = new ListingsController();

        private final String dealerId;

        private final FlowPane cardsContainer = new FlowPane();

        private final Path imageDirectory = Paths.get("listing_images");

        public DealerInventory(String dealerId) {

                this.dealerId = dealerId;

                try {

                        Files.createDirectories(
                                        imageDirectory);

                } catch (IOException e) {

                        e.printStackTrace();
                }
        }

        public StackPane getInventoryScene() {

                StackPane root = new StackPane();

                root.setStyle(
                                "-fx-background-color: #18051F;");

                VBox main = new VBox(15);

                main.setPadding(
                                new Insets(22));

                Label title = new Label(
                                "Manage Inventory");

                title.setStyle(
                                "-fx-text-fill: white;" +
                                                "-fx-font-size: 25px;" +
                                                "-fx-font-weight: bold;");

                Label subtitle = new Label(
                                "Manage your listings and assets");

                subtitle.setStyle(
                                "-fx-text-fill: #AAA6B8;" +
                                                "-fx-font-size: 12px;");

                VBox heading = new VBox(
                                4,
                                title,
                                subtitle);

                Button add = createButton(
                                "+ Add Listing",
                                "#7020D5");

                Button refresh = createButton(
                                "↻ Refresh",
                                "#30283D");

                add.setOnAction(
                                e -> openListingDialog(
                                                null,
                                                true));

                refresh.setOnAction(
                                e -> loadListings());

                HBox top = new HBox(
                                15,
                                heading,
                                add,
                                refresh);

                top.setAlignment(
                                Pos.CENTER_LEFT);

                HBox.setHgrow(
                                heading,
                                Priority.ALWAYS);

                cardsContainer.setHgap(15);
                cardsContainer.setVgap(15);

                cardsContainer.setPadding(
                                new Insets(5));

                ScrollPane cardScroll = new ScrollPane(
                                cardsContainer);

                cardScroll.setFitToWidth(true);

                cardScroll.setStyle(
                                "-fx-background-color: transparent;" +
                                                "-fx-background: transparent;" +
                                                "-fx-border-color: transparent;");

                VBox.setVgrow(
                                cardScroll,
                                Priority.ALWAYS);

                main.getChildren().addAll(
                                top,
                                cardScroll);

                loadListings();

                ScrollPane outerScroll = new ScrollPane(main);

                outerScroll.setFitToWidth(true);
                outerScroll.setFitToHeight(true);

                outerScroll.setStyle(
                                "-fx-background-color: #050711;" +
                                                "-fx-background: #050711;" +
                                                "-fx-border-color: transparent;");

                root.getChildren().add(
                                outerScroll);

                return root;
        }

      
        private void loadListings() {

                cardsContainer.getChildren().clear();

                List<ListingModel> result = listingsController.getByDealerId(
                                dealerId);

                if (result == null) {

                        result = new ArrayList<>();
                }

                if (result.isEmpty()) {

                        Label empty = new Label(
                                        "No listings found.");

                        empty.setStyle(
                                        "-fx-text-fill: #AAA6B8;" +
                                                        "-fx-font-size: 15px;");

                        cardsContainer.getChildren().add(
                                        empty);

                        return;
                }

                for (ListingModel listing : result) {

                        cardsContainer.getChildren().add(
                                        createListingCard(listing));
                }
        }

       
        private VBox createListingCard(
                        ListingModel listing) {

                VBox card = new VBox(10);

                card.setPrefWidth(285);
                card.setMaxWidth(285);

                card.setPadding(
                                new Insets(12));

                card.setStyle(
                                "-fx-background-color:" + CARD + ";" +
                                                "-fx-background-radius:12;" +
                                                "-fx-border-color:" + BORDER + ";" +
                                                "-fx-border-radius:12;");

                StackPane imageContainer = createImagePreview(listing);

                Label asset = new Label(
                                safe(
                                                listing.getAssetName()));

                asset.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-size:17px;" +
                                                "-fx-font-weight:bold;");

                Label category = new Label(
                                safe(
                                                listing.getCategory()));

                category.setStyle(
                                "-fx-text-fill:#AAA6B8;" +
                                                "-fx-font-size:12px;");

                Label price = new Label(
                                "₹ " +
                                                safe(
                                                                listing.getStartingPrice()));

                price.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-size:16px;" +
                                                "-fx-font-weight:bold;");

                Label location = new Label(
                                safe(
                                                listing.getCity()) +
                                                ", " +
                                                safe(
                                                                listing.getState()));

                location.setStyle(
                                "-fx-text-fill:#AAA6B8;" +
                                                "-fx-font-size:12px;");

                Label listingId = new Label(
                                safe(
                                                listing.getListingId()));

                listingId.setStyle(
                                "-fx-text-fill:#777384;" +
                                                "-fx-font-size:10px;");

                Label status = new Label(
                                "● " +
                                                safe(
                                                                listing.getStatus()));

                status.setStyle(
                                "-fx-text-fill:#AAA6B8;" +
                                                "-fx-font-size:12px;");

                Button update = createButton(
                                "Update",
                                "#30283D");

                Button delete = createButton(
                                "Delete",
                                "#4A1825");

                Button toggle = createButton(
                                "Toggle",
                                "#30283D");

                update.setOnAction(
                                e -> openListingDialog(
                                                listing,
                                                false));

                delete.setOnAction(
                                e -> deleteListing(
                                                listing));

                toggle.setOnAction(
                                e -> toggleListing(
                                                listing));

                HBox actions = new HBox(
                                6,
                                update,
                                delete,
                                toggle);

                actions.setAlignment(
                                Pos.CENTER_LEFT);

                card.getChildren().addAll(
                                imageContainer,
                                asset,
                                category,
                                price,
                                location,
                                status,
                                listingId,
                                actions);

                return card;
        }

       
        private StackPane createImagePreview(
                        ListingModel listing) {

                StackPane container = new StackPane();

                container.setPrefHeight(150);
                container.setMaxHeight(150);

                container.setStyle(
                                "-fx-background-color:" +
                                                FIELD +
                                                ";" +
                                                "-fx-background-radius:8;");

                List<String> images = listing.getImageUrls();

                if (images != null &&
                                !images.isEmpty()) {

                        String imagePath = images.get(0);

                        File imageFile = new File(imagePath);

                        if (imageFile.exists()) {

                                try {

                                        Image image = new Image(
                                                        imageFile
                                                                        .toURI()
                                                                        .toString(),
                                                        260,
                                                        150,
                                                        true,
                                                        true);

                                        ImageView imageView = new ImageView(
                                                        image);

                                        imageView.setFitWidth(
                                                        260);

                                        imageView.setFitHeight(
                                                        150);

                                        imageView.setPreserveRatio(
                                                        true);

                                        container.getChildren().add(
                                                        imageView);

                                        return container;

                                } catch (Exception e) {

                                        e.printStackTrace();
                                }
                        }
                }

                Label noImage = new Label(
                                "No Image");

                noImage.setStyle(
                                "-fx-text-fill:#777384;" +
                                                "-fx-font-size:13px;");

                container.getChildren().add(
                                noImage);

                return container;
        }

      
        private void openListingDialog(
                        ListingModel existing,
                        boolean addMode) {

                VBox form = createListingForm(
                                existing);

                Button save = createButton(
                                addMode
                                                ? "Add Listing"
                                                : "Update Listing",
                                "#7020D5");

                Button cancel = createButton(
                                "Cancel",
                                "#30283D");

                HBox buttons = new HBox(
                                10,
                                cancel,
                                save);

                buttons.setAlignment(
                                Pos.CENTER_RIGHT);

                form.getChildren().add(
                                buttons);

                Stage stage = new Stage();

                stage.setTitle(
                                addMode
                                                ? "Add Listing"
                                                : "Update Listing");

                Scene scene = new Scene(
                                form,
                                520,
                                720);

                stage.setScene(
                                scene);

                cancel.setOnAction(
                                e -> stage.close());

                save.setOnAction(
                                e -> {

                                        TextField asset = (TextField) form.getProperties()
                                                        .get("asset");

                                        ComboBox<String> category = (ComboBox<String>) form.getProperties()
                                                        .get("category");

                                        TextArea description = (TextArea) form.getProperties()
                                                        .get("description");

                                        TextField startingPrice = (TextField) form.getProperties()
                                                        .get("startingPrice");

                                        TextField city = (TextField) form.getProperties()
                                                        .get("city");

                                        TextField state = (TextField) form.getProperties()
                                                        .get("state");

                                        List<File> selectedImages = (List<File>) form.getProperties()
                                                        .get("images");

                                      
                                        if (asset.getText()
                                                        .trim()
                                                        .isBlank()
                                                        ||
                                                        category.getValue() == null
                                                        ||
                                                        startingPrice.getText()
                                                                        .trim()
                                                                        .isBlank()) {

                                                showWarning(
                                                                "Please fill all required fields.");

                                                return;
                                        }

                                      
                                        List<String> imagePaths = new ArrayList<>();

                                        if (selectedImages != null &&
                                                        !selectedImages.isEmpty()) {

                                                imagePaths = saveImagesLocally(
                                                                selectedImages,
                                                                existing);
                                        }

                                       
                                        if (!addMode &&
                                                        imagePaths.isEmpty() &&
                                                        existing != null &&
                                                        existing.getImageUrls() != null) {

                                                imagePaths = new ArrayList<>(
                                                                existing.getImageUrls());
                                        }

                                        boolean success;

                                       
                                        if (addMode) {

                                                success = listingsController.addListing(
                                                                asset.getText()
                                                                                .trim(),

                                                                category.getValue(),

                                                                description.getText()
                                                                                .trim(),

                                                                startingPrice.getText()
                                                                                .trim(),

                                                                city.getText()
                                                                                .trim(),

                                                                state.getText()
                                                                                .trim(),

                                                                dealerId,

                                                                imagePaths);

                                        } else {

                                                success = listingsController.updateListing(
                                                                existing.getListingId(),

                                                                asset.getText()
                                                                                .trim(),

                                                                category.getValue(),

                                                                description.getText()
                                                                                .trim(),

                                                                startingPrice.getText()
                                                                                .trim(),

                                                                city.getText()
                                                                                .trim(),

                                                                state.getText()
                                                                                .trim(),

                                                                imagePaths);
                                        }

                                        if (success) {

                                                stage.close();

                                                loadListings();

                                                showInfo(
                                                                addMode
                                                                                ? "Listing added successfully."
                                                                                : "Listing updated successfully.");

                                        } else {

                                                showError(
                                                                addMode
                                                                                ? "Unable to add listing."
                                                                                : "Unable to update listing.");
                                        }
                                });

                stage.show();
        }

      
        private VBox createListingForm(
                        ListingModel listing) {

                TextField asset = createField(
                                listing == null
                                                ? ""
                                                : listing.getAssetName());

                ComboBox<String> category = new ComboBox<>();

                category.getItems().addAll(
                                "Housing",
                                "Electronics",
                                "Vehicle",
                                "Land");

                if (listing != null) {

                        category.setValue(
                                        listing.getCategory());
                }

                category.setPrefHeight(40);

                category.setMaxWidth(
                                Double.MAX_VALUE);

                category.setStyle(
                                "-fx-background-color:" + FIELD + ";" +
                                                "-fx-text-fill:white;" +
                                                "-fx-border-color:" + BORDER + ";" +
                                                "-fx-border-radius:8;" +
                                                "-fx-background-radius:8;");

                TextArea description = new TextArea(
                                listing == null
                                                ? ""
                                                : safe(
                                                                listing.getDescription()));

                description.setPrefHeight(
                                80);

                description.setWrapText(
                                true);

                description.setStyle(
        "-fx-control-inner-background:" + FIELD + ";" +
        "-fx-background-color:"+FIELD+";"+
        "-fx-text-fill:white;" +
        "-fx-prompt-text-fill:#777384;" +
        "-fx-border-color:" + BORDER + ";" +
        "-fx-border-radius:8;" +
        "-fx-background-radius:8;" +
        "-fx-background-insets:0;" +
        "-fx-padding:0;"
);

                TextField startingPrice = createField(
                                listing == null
                                                ? ""
                                                : listing.getStartingPrice());

                TextField city = createField(
                                listing == null
                                                ? ""
                                                : listing.getCity());

                TextField state = createField(
                                listing == null
                                                ? ""
                                                : listing.getState());

                VBox form = new VBox(10);

                form.setPadding(
                                new Insets(20));

                form.setStyle(
                                "-fx-background-color:" +
                                                DARK +
                                                ";");

                form.getChildren().addAll(

                                createFieldWithLabel(
                                                "Asset Name *",
                                                asset),

                                createComboWithLabel(
                                                "Category *",
                                                category),

                                createTextAreaWithLabel(
                                                "Description",
                                                description),

                                createFieldWithLabel(
                                                "Starting Price *",
                                                startingPrice),

                                createImageSelector(
                                                form,
                                                listing),

                                createFieldWithLabel(
                                                "City",
                                                city),

                                createFieldWithLabel(
                                                "State",
                                                state));

              
                form.getProperties().put(
                                "asset",
                                asset);

                form.getProperties().put(
                                "category",
                                category);

                form.getProperties().put(
                                "description",
                                description);

                form.getProperties().put(
                                "startingPrice",
                                startingPrice);

                form.getProperties().put(
                                "city",
                                city);

                form.getProperties().put(
                                "state",
                                state);

                form.getProperties().put(
                                "images",
                                new ArrayList<File>());

                return form;
        }

       
        private VBox createImageSelector(
                        VBox form,
                        ListingModel listing) {

                Label label = new Label(
                                "Listing Images");

                label.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;");

                Button upload = createButton(
                                "Upload Images",
                                "#30283D");

                Label selected = new Label(
                                "No images selected");

                selected.setStyle(
                                "-fx-text-fill:#AAA6B8;" +
                                                "-fx-font-size:11px;");

                upload.setOnAction(
                                e -> {

                                        FileChooser chooser = new FileChooser();

                                        chooser.setTitle(
                                                        "Select Listing Images");

                                        chooser.getExtensionFilters()
                                                        .add(
                                                                        new FileChooser.ExtensionFilter(
                                                                                        "Image Files",
                                                                                        "*.png",
                                                                                        "*.jpg",
                                                                                        "*.jpeg",
                                                                                        "*.webp"));

                                        List<File> files = chooser.showOpenMultipleDialog(
                                                        upload.getScene()
                                                                        .getWindow());

                                        if (files != null &&
                                                        !files.isEmpty()) {

                                                form.getProperties().put(
                                                                "images",
                                                                files);

                                                selected.setText(
                                                                files.size() +
                                                                                " image(s) selected");
                                        }
                                });

                return new VBox(
                                5,
                                label,
                                upload,
                                selected);
        }

     
        private List<String> saveImagesLocally(
                        List<File> files,
                        ListingModel existing) {

                List<String> paths = new ArrayList<>();

             
                String folderName;

                if (existing != null &&
                                existing.getListingId() != null &&
                                !existing.getListingId().isBlank()) {

                        folderName = existing.getListingId();

                } else {

                        folderName = "TEMP-" +
                                        System.currentTimeMillis();
                }

                Path listingFolder = imageDirectory.resolve(
                                folderName);

                try {

                        Files.createDirectories(
                                        listingFolder);

                        for (File file : files) {

                                String fileName = System.currentTimeMillis() +
                                                "_" +
                                                file.getName();

                                Path destination = listingFolder.resolve(
                                                fileName);

                                Files.copy(
                                                file.toPath(),
                                                destination,
                                                StandardCopyOption.REPLACE_EXISTING);

                                paths.add(
                                                destination.toString());
                        }

                } catch (IOException e) {

                        e.printStackTrace();

                        showError(
                                        "Unable to save listing images.");
                }

                return paths;
        }

        private VBox createFieldWithLabel(
                        String text,
                        TextField field) {

                Label label = new Label(text);

                label.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;");

                return new VBox(
                                5,
                                label,
                                field);
        }

        private VBox createComboWithLabel(
                        String text,
                        ComboBox<String> combo) {

                Label label = new Label(text);

                label.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;");

                return new VBox(
                                5,
                                label,
                                combo);
        }

        private VBox createTextAreaWithLabel(
                        String text,
                        TextArea area) {

                Label label = new Label(text);

                label.setStyle(
                                "-fx-text-fill:white;" +
                                                "-fx-font-weight:bold;");

                return new VBox(
                                5,
                                label,
                                area);
        }

        private TextField createField(
                        String value) {

                TextField field = new TextField(
                                safe(value));

                field.setPrefHeight(
                                40);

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
                                                "-fx-background-radius:8;");

                return field;
        }

        private void deleteListing(
                        ListingModel selected) {

                Alert alert = new Alert(
                                Alert.AlertType.CONFIRMATION);

                alert.setTitle(
                                "Delete Listing");

                alert.setHeaderText(
                                "Delete " +
                                                selected.getAssetName() +
                                                "?");

                alert.setContentText(
                                "This action cannot be undone.");

                if (alert.showAndWait()
                                .orElse(
                                                ButtonType.CANCEL) == ButtonType.OK) {

                        boolean success = listingsController
                                        .deleteListing(
                                                        selected.getListingId());

                        if (success) {

                                loadListings();

                                showInfo(
                                                "Listing deleted successfully.");

                        } else {

                                showError(
                                                "Unable to delete listing.");
                        }
                }
        }

        private void toggleListing(
                        ListingModel selected) {

                String current = selected.getStatus();

                String newStatus = "Active".equalsIgnoreCase(
                                current)
                                                ? "Inactive"
                                                : "Active";

                boolean success = listingsController.updateStatus(
                                selected.getListingId(),
                                newStatus);

                if (success) {

                        loadListings();

                        showInfo(
                                        "Listing status updated.");

                } else {

                        showError(
                                        "Unable to update status.");
                }
        }

        private Button createButton(
                        String text,
                        String background) {

                Button button = new Button(text);

                button.setPrefHeight(
                                38);

                button.setStyle(
                                "-fx-background-color:" +
                                                background +
                                                ";" +
                                                "-fx-text-fill:white;" +
                                                "-fx-background-radius:7;" +
                                                "-fx-cursor:hand;");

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

                Alert alert = new Alert(
                                Alert.AlertType.INFORMATION);

                alert.setHeaderText(
                                null);

                alert.setContentText(
                                message);

                alert.showAndWait();
        }

        private void showWarning(
                        String message) {

                Alert alert = new Alert(
                                Alert.AlertType.WARNING);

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

                alert.setHeaderText(
                                null);

                alert.setContentText(
                                message);

                alert.showAndWait();
        }
}