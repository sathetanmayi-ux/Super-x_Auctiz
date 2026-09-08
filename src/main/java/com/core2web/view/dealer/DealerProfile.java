package com.core2web.view.dealer;

import java.io.File;

import com.core2web.controller.DealerBankDetailsController;
import com.core2web.controller.DealerController;
import com.core2web.controller.DealerDocumentController;
import com.core2web.controller.ImageUploadController;
import com.core2web.model.DealerBankDetails;
import com.core2web.model.DealerDocument;
import com.core2web.model.DealerModel;

import javafx.animation.ScaleTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;

import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Window;
import javafx.util.Duration;

public class DealerProfile {

    private final String dealerId;

    private final DealerController dealerController =
            new DealerController();

    private final ImageUploadController imageUploadController =
            new ImageUploadController();
        private final DealerBankDetailsController bankDetailsController =
        new DealerBankDetailsController();

private final DealerDocumentController documentController =
        new DealerDocumentController();

    private DealerModel dealer;

    private VBox content;

    private ImageView mainAvatarView;

   
    private String selectedImageUrl = null;


    public DealerProfile(String dealerId) {
        this.dealerId = dealerId;
    }


   
    public BorderPane getProfileScene() {

        BorderPane root = new BorderPane();

        root.setStyle(
                "-fx-background-color: #18051F;"
        );

        content = new VBox(25);

        content.setPadding(
                new Insets(
                        30,
                        45,
                        35,
                        45
                )
        );

        content.setMaxWidth(1100);

        ScrollPane scrollPane =
                new ScrollPane(content);

        scrollPane.setFitToWidth(true);

        scrollPane.setStyle(
                "-fx-background: transparent;" +
                "-fx-background-color: transparent;"
        );

        root.setCenter(scrollPane);

        loadProfile();

        return root;
    }


   
    private void loadProfile() {

        dealer =
                dealerController.getDealer(
                        dealerId
                );

        if (dealer == null) {

            showError(
                    "Dealer profile not found."
            );

            return;
        }

       
        if (dealer.getProfileImagePath() != null &&
                !dealer.getProfileImagePath().isBlank()) {

            selectedImageUrl =
                    dealer.getProfileImagePath();
        }

        displayProfileDashboard();
    }


   
    private void displayProfileDashboard() {

        content.getChildren().clear();


      
        VBox headerBox =
                new VBox(6);

        Label title =
                new Label("Dealer Profile");

        title.setStyle(
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-size: 26px;" +
                "-fx-font-weight: 800;"
        );

        Label subTitle =
                new Label(
                        "View and manage your dealership profile credentials and information."
                );

        subTitle.setStyle(
                "-fx-text-fill: #8E8A9F;" +
                "-fx-font-size: 13px;"
        );

        headerBox.getChildren().addAll(
                title,
                subTitle
        );


       
        HBox mainContainer =
                new HBox(25);

        mainContainer.setAlignment(
                Pos.TOP_LEFT
        );


        
        VBox leftCard =
                createDashboardAvatarCard();

        leftCard.setPrefWidth(280);


       
        VBox rightCard =
                new VBox(20);

        rightCard.setPadding(
                new Insets(25)
        );

        rightCard.setStyle(
                "-fx-background-color: #21102C;" +
                "-fx-background-radius: 14;" +
                "-fx-border-color: #63367A;" +
                "-fx-border-radius: 14;"
        );

        addCardHoverEffect(rightCard, false);

        HBox.setHgrow(
                rightCard,
                Priority.ALWAYS
        );


        GridPane grid =
                new GridPane();

        grid.setHgap(20);
        grid.setVgap(18);


        grid.add(
                createReadonlyBox(
                        "Business Name",
                        dealer.getBusinessName()
                ),
                0,
                0
        );

        grid.add(
                createReadonlyBox(
                        "Owner Name",
                        dealer.getOwnerName()
                ),
                1,
                0
        );

        grid.add(
                createReadonlyBox(
                        "Business Type",
                        dealer.getBusinessType()
                ),
                0,
                1
        );

        grid.add(
                createReadonlyBox(
                        "GST Number",
                        dealer.getGstNumber()
                ),
                1,
                1
        );

        grid.add(
                createReadonlyBox(
                        "Email Address",
                        dealer.getEmail()
                ),
                0,
                2
        );

        grid.add(
                createReadonlyBox(
                        "Phone Number",
                        dealer.getPhone()
                ),
                1,
                2
        );

        grid.add(
                createReadonlyBox(
                        "Street Address",
                        dealer.getAddress()
                ),
                0,
                3
        );

        grid.add(
                createReadonlyBox(
                        "City",
                        dealer.getCity()
                ),
                1,
                3
        );

        grid.add(
                createReadonlyBox(
                        "State",
                        dealer.getState()
                ),
                0,
                4
        );

        grid.add(
                createReadonlyBox(
                        "Pincode",
                        dealer.getPincode()
                ),
                1,
                4
        );


        ColumnConstraints col1 =
                new ColumnConstraints();

        col1.setPercentWidth(50);

        ColumnConstraints col2 =
                new ColumnConstraints();

        col2.setPercentWidth(50);

        grid.getColumnConstraints()
                .addAll(
                        col1,
                        col2
                );


      
        Button editBtn =
                new Button(
                        "Edit Profile"
                );

        editBtn.setPrefHeight(40);

        editBtn.setPadding(
                new Insets(
                        0,
                        26,
                        0,
                        26
                )
        );

        editBtn.setStyle(
                "-fx-background-color: linear-gradient(to right, #7928CA, #9333EA);" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 13px;"
        );

        addButtonHoverEffect(
                editBtn,
                "-fx-background-color: linear-gradient(to right, #8B3DDB, #A855F7);" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8;" +
                "-fx-cursor: hand;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 13px;"
        );

        editBtn.setOnAction(
                e -> openEditProfileModal()
        );


        HBox actions =
                new HBox(editBtn);

        actions.setAlignment(
                Pos.CENTER_RIGHT
        );

        actions.setPadding(
                new Insets(
                        10,
                        0,
                        0,
                        0
                )
        );

        VBox verificationCard =
        createVerificationAndBankCard();


        rightCard.getChildren().addAll(
                grid,
                actions
        );

        mainContainer.getChildren().addAll(
                leftCard,
                rightCard
        );

       content.getChildren().addAll(
        headerBox,
        mainContainer,
        verificationCard
);
    }


   
   private void openEditProfileModal() {

  
    Dialog<Void> dialog =
            new Dialog<>();

    dialog.setTitle(
            "Edit Dealership Profile"
    );

    dialog.setHeaderText(
            null
    );

    dialog.initModality(
            Modality.APPLICATION_MODAL
    );

 
    if (content.getScene() != null &&
            content.getScene().getWindow() != null) {

        dialog.initOwner(
                content.getScene().getWindow()
        );
    }

   
    VBox modalRoot =
            new VBox(20);

    modalRoot.setPadding(
            new Insets(
                    30,
                    35,
                    30,
                    35
            )
    );

    modalRoot.setPrefWidth(
            680
    );

    modalRoot.setStyle(
            "-fx-background-color: #150A24;" +
            "-fx-background-radius: 16;" +
            "-fx-border-color: #351C56;" +
            "-fx-border-width: 1.5;" +
            "-fx-border-radius: 16;"
    );

    DropShadow shadow =
            new DropShadow();

    shadow.setColor(
            Color.rgb(
                    0,
                    0,
                    0,
                    0.75
            )
    );

    shadow.setRadius(
            30
    );

    shadow.setOffsetY(
            10
    );

    modalRoot.setEffect(
            shadow
    );

  
    HBox topBar =
            new HBox();

    topBar.setAlignment(
            Pos.CENTER_LEFT
    );

    VBox titleBox =
            new VBox(4);

    Label modalTitle =
            new Label(
                    "Edit Dealership Profile"
            );

    modalTitle.setStyle(
            "-fx-text-fill: #FFFFFF;" +
            "-fx-font-size: 20px;" +
            "-fx-font-weight: bold;"
    );

    Label modalSub =
            new Label(
                    "Update your business identity and regional contact details."
            );

    modalSub.setStyle(
            "-fx-text-fill: #8E8A9F;" +
            "-fx-font-size: 12px;"
    );

    titleBox.getChildren().addAll(
            modalTitle,
            modalSub
    );

    Region spacer =
            new Region();

    HBox.setHgrow(
            spacer,
            Priority.ALWAYS
    );

    Button closeIconBtn =
            new Button(
                    "✕"
            );

    closeIconBtn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #8E8A9F;" +
            "-fx-font-size: 14px;" +
            "-fx-cursor: hand;"
    );

    closeIconBtn.setOnMouseEntered(
            e ->
                    closeIconBtn.setStyle(
                            "-fx-background-color: #2A123D;" +
                            "-fx-text-fill: #FFFFFF;" +
                            "-fx-font-size: 14px;" +
                            "-fx-background-radius: 8;" +
                            "-fx-cursor: hand;"
                    )
    );

    closeIconBtn.setOnMouseExited(
            e ->
                    closeIconBtn.setStyle(
                            "-fx-background-color: transparent;" +
                            "-fx-text-fill: #8E8A9F;" +
                            "-fx-font-size: 14px;" +
                            "-fx-cursor: hand;"
                    )
    );

    closeIconBtn.setOnAction(
            e -> {
                Window window = dialog.getDialogPane()
                                .getScene()
                                .getWindow();
                            if(window != null) {        
                                window.hide();
                            }
                        }
    );

    topBar.getChildren().addAll(
            titleBox,
            spacer,
            closeIconBtn
    );

  
    HBox photoSection =
            new HBox(15);

    photoSection.setAlignment(
            Pos.CENTER_LEFT
    );

    photoSection.setPadding(
            new Insets(
                    10,
                    0,
                    10,
                    0
            )
    );

    ImageView modalAvatar =
            new ImageView();

    modalAvatar.setFitWidth(
            60
    );

    modalAvatar.setFitHeight(
            60
    );

    modalAvatar.setPreserveRatio(
            false
    );

    modalAvatar.setClip(
            new Circle(
                    30,
                    30,
                    30
            )
    );


    loadImageIntoView(
            modalAvatar,
            selectedImageUrl
    );

    StackPane modalAvatarBox =
            new StackPane(
                    modalAvatar
            );

    modalAvatarBox.setStyle(
            "-fx-border-color: #7928CA;" +
            "-fx-border-radius: 30;" +
            "-fx-border-width: 2;" +
            "-fx-background-color: #26133E;" +
            "-fx-background-radius: 30;"
    );

    modalAvatarBox.setPrefSize(
            60,
            60
    );

    Button changePicBtn =
            new Button(
                    "Change Photo"
            );

    changePicBtn.setStyle(
            "-fx-background-color: #26133E;" +
            "-fx-text-fill: #D8B4FE;" +
            "-fx-border-color: #581C87;" +
            "-fx-border-radius: 6;" +
            "-fx-background-radius: 6;" +
            "-fx-font-size: 12px;" +
            "-fx-cursor: hand;"
    );

    addButtonHoverEffect(
            changePicBtn,
            "-fx-background-color: #3A1A58;" +
            "-fx-text-fill: #FFFFFF;" +
            "-fx-border-color: #A855F7;" +
            "-fx-border-radius: 6;" +
            "-fx-background-radius: 6;" +
            "-fx-font-size: 12px;" +
            "-fx-cursor: hand;"
    );

   
    changePicBtn.setOnAction(
            e ->
                    uploadProfileImage(
                            dialog,
                            modalAvatar,
                            changePicBtn
                    )
    );

    photoSection.getChildren().addAll(
            modalAvatarBox,
            changePicBtn
    );

   
    GridPane grid =
            new GridPane();

    grid.setHgap(
            16
    );

    grid.setVgap(
            14
    );

    TextField businessName =
            createInputField(
                    "Business Name",
                    dealer.getBusinessName()
            );

    TextField ownerName =
            createInputField(
                    "Owner Name",
                    dealer.getOwnerName()
            );

    TextField businessType =
            createInputField(
                    "Business Type",
                    dealer.getBusinessType()
            );

    TextField gst =
            createInputField(
                    "GST Number",
                    dealer.getGstNumber()
            );

    TextField email =
            createInputField(
                    "Email Address (Locked)",
                    dealer.getEmail()
            );

    TextField phone =
            createInputField(
                    "Phone Number",
                    dealer.getPhone()
            );

    TextField address =
            createInputField(
                    "Street Address",
                    dealer.getAddress()
            );

    TextField city =
            createInputField(
                    "City",
                    dealer.getCity()
            );

    TextField state =
            createInputField(
                    "State",
                    dealer.getState()
            );

    TextField pincode =
            createInputField(
                    "Pincode",
                    dealer.getPincode()
            );

    email.setDisable(
            true
    );

    email.setOpacity(
            0.55
    );

    grid.add(
            createInputBox(
                    "Business Name",
                    businessName
            ),
            0,
            0
    );

    grid.add(
            createInputBox(
                    "Owner Name",
                    ownerName
            ),
            1,
            0
    );

    grid.add(
            createInputBox(
                    "Business Type",
                    businessType
            ),
            0,
            1
    );

    grid.add(
            createInputBox(
                    "GST Number",
                    gst
            ),
            1,
            1
    );

    grid.add(
            createInputBox(
                    "Email Address (Locked)",
                    email
            ),
            0,
            2
    );

    grid.add(
            createInputBox(
                    "Phone Number",
                    phone
            ),
            1,
            2
    );

    grid.add(
            createInputBox(
                    "Street Address",
                    address
            ),
            0,
            3
    );

    grid.add(
            createInputBox(
                    "City",
                    city
            ),
            1,
            3
    );

    grid.add(
            createInputBox(
                    "State",
                    state
            ),
            0,
            4
    );

    grid.add(
            createInputBox(
                    "Pincode",
                    pincode
            ),
            1,
            4
    );

   
    ColumnConstraints editCol1 =
            new ColumnConstraints();

    editCol1.setPercentWidth(
            50
    );

    ColumnConstraints editCol2 =
            new ColumnConstraints();

    editCol2.setPercentWidth(
            50
    );

    grid.getColumnConstraints()
            .addAll(
                    editCol1,
                    editCol2
            );

  
    Button cancelBtn =
            new Button(
                    "Cancel"
            );

    cancelBtn.setPrefHeight(
            38
    );

    cancelBtn.setPadding(
            new Insets(
                    0,
                    18,
                    0,
                    18
            )
    );

    cancelBtn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #B3A8C6;" +
            "-fx-border-color: #382454;" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-font-size: 12px;"
    );

    addButtonHoverEffect(
            cancelBtn,
            "-fx-background-color: #241331;" +
            "-fx-text-fill: #FFFFFF;" +
            "-fx-border-color: #6B4A91;" +
            "-fx-border-radius: 8;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-font-size: 12px;"
    );

    cancelBtn.setOnAction(
            e -> {
                Window window = dialog.getDialogPane()
                                .getScene()
                                .getWindow();
                            if(window != null) {        
                                window.hide();
                            }

            }
    );

   
    Button saveBtn =
            new Button(
                    "Save Changes"
            );

    saveBtn.setPrefHeight(
            38
    );

    saveBtn.setPadding(
            new Insets(
                    0,
                    24,
                    0,
                    24
            )
    );

    saveBtn.setStyle(
            "-fx-background-color: linear-gradient(to right, #7928CA, #9333EA);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 12px;"
    );

    addButtonHoverEffect(
            saveBtn,
            "-fx-background-color: linear-gradient(to right, #8B3DDB, #A855F7);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 12px;"
    );

    saveBtn.setOnAction(
            e -> {

                dealer.setBusinessName(
                        businessName.getText()
                );

                dealer.setOwnerName(
                        ownerName.getText()
                );

                dealer.setBusinessType(
                        businessType.getText()
                );

                dealer.setGstNumber(
                        gst.getText()
                );

                dealer.setPhone(
                        phone.getText()
                );

                dealer.setAddress(
                        address.getText()
                );

                dealer.setCity(
                        city.getText()
                );

                dealer.setState(
                        state.getText()
                );

                dealer.setPincode(
                        pincode.getText()
                );

                dealer.setProfileImagePath(
                        selectedImageUrl
                );

                dealer.setUpdatedAt(
                        String.valueOf(
                                System.currentTimeMillis()
                        )
                );

                if (dealerController.updateDealer(
                        dealer
                )) {

                   Window window = dialog.getDialogPane()
                                .getScene()
                                .getWindow();
                            if(window != null) {        
                                window.hide();
                            }

                    displayProfileDashboard();

                    showInfo(
                            "Profile updated successfully."
                    );

                } else {

                    showError(
                            "Unable to update profile."
                    );
                }
            }
    );

   
    HBox buttonBar =
            new HBox(
                    12,
                    cancelBtn,
                    saveBtn
            );

    buttonBar.setAlignment(
            Pos.CENTER_RIGHT
    );

    buttonBar.setPadding(
            new Insets(
                    10,
                    0,
                    0,
                    0
            )
    );

  
    modalRoot.getChildren().addAll(
            topBar,
            photoSection,
            new Separator(),
            grid,
            buttonBar
    );

    DialogPane dialogPane =
            new DialogPane();

    dialogPane.setContent(
            modalRoot
    );

    dialogPane.setPrefWidth(
            750
    );

    dialogPane.setPrefHeight(
            650
    );

    dialogPane.setMinWidth(
            750
    );

    dialogPane.setMinHeight(
            650
    );

    
    dialogPane.getButtonTypes()
            .clear();

   
    dialogPane.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-padding: 0;"
    );

    dialog.setDialogPane(
            dialogPane
    );

   
    dialog.showAndWait();
}


   
   private void uploadProfileImage(
        Dialog<Void> ownerDialog,
        ImageView avatarView,
        Button uploadButton) {

    FileChooser fileChooser =
            new FileChooser();

    fileChooser.setTitle(
            "Select Profile Image"
    );

    fileChooser.getExtensionFilters()
            .add(
                    new FileChooser.ExtensionFilter(
                            "Image Files",
                            "*.png",
                            "*.jpg",
                            "*.jpeg"
                    )
            );

    
    Window ownerWindow =
            ownerDialog.getDialogPane()
                    .getScene()
                    .getWindow();

    File file =
            fileChooser.showOpenDialog(
                    ownerWindow
            );

    if (file == null) {
        return;
    }

   
    String fileName =
            file.getName().toLowerCase();

    if (!fileName.endsWith(".png") &&
            !fileName.endsWith(".jpg") &&
            !fileName.endsWith(".jpeg")) {

        showError(
                "Please select a PNG or JPG image."
        );

        return;
    }

   
    uploadButton.setDisable(
            true
    );

    uploadButton.setText(
            "Uploading..."
    );

   
    String cloudinaryUrl =
            imageUploadController.imageUpload(
                    file
            );

  
    if (cloudinaryUrl == null ||
            cloudinaryUrl.isBlank()) {

        uploadButton.setDisable(
                false
        );

        uploadButton.setText(
                "Change Photo"
        );

        showError(
                "Unable to upload image to Cloudinary."
        );

        return;
    }

  
    selectedImageUrl =
            cloudinaryUrl;

  
    dealer.setProfileImagePath(
            cloudinaryUrl
    );

    
    boolean saved =
            dealerController.updateDealer(
                    dealer
            );

    if (!saved) {

        uploadButton.setDisable(
                false
        );

        uploadButton.setText(
                "Change Photo"
        );

        showError(
                "Image uploaded, but could not save the image URL."
        );

        return;
    }

   
    loadImageIntoView(
            avatarView,
            cloudinaryUrl
    );

   
    if (mainAvatarView != null) {

        loadImageIntoView(
                mainAvatarView,
                cloudinaryUrl
        );
    }

    uploadButton.setDisable(
            false
    );

    uploadButton.setText(
            "Change Photo"
    );

    showInfo(
            "Profile image uploaded successfully."
    );
}

   
    private void loadImageIntoView(
            ImageView imageView,
            String imageUrl) {

        if (imageView == null) {
            return;
        }

        if (imageUrl == null ||
                imageUrl.isBlank()) {

            imageView.setImage(null);

            return;
        }

        try {

            Image image =
                    new Image(
                            imageUrl,
                            true
                    );

            imageView.setImage(
                    image
            );

        } catch (Exception e) {

            e.printStackTrace();

            imageView.setImage(null);
        }
    }

    private VBox createVerificationAndBankCard() {

    VBox card = new VBox(18);

    card.setPadding(new Insets(22));

    card.setStyle(
            "-fx-background-color: #21102C;" +
            "-fx-background-radius: 14;" +
            "-fx-border-color: #63367A;" +
            "-fx-border-radius: 14;"
    );

    addCardHoverEffect(card, false);


    
    HBox header = new HBox(14);

    header.setAlignment(Pos.CENTER_LEFT);


    StackPane iconBox = new StackPane();

    iconBox.setPrefSize(46, 46);
    iconBox.setMinSize(46, 46);
    iconBox.setMaxSize(46, 46);

    iconBox.setStyle(
            "-fx-background-color: #2D1641;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #6D28D9;" +
            "-fx-border-radius: 12;"
    );


    Label icon = new Label("✓");

    icon.setStyle(
            "-fx-text-fill: #C084FC;" +
            "-fx-font-size: 21px;" +
            "-fx-font-weight: bold;"
    );

    iconBox.getChildren().add(icon);


    VBox titleBox = new VBox(3);

    Label title =
            new Label("Bank & Verification");

    title.setStyle(
            "-fx-text-fill: #FFFFFF;" +
            "-fx-font-size: 17px;" +
            "-fx-font-weight: 800;"
    );


    Label subtitle =
            new Label(
                    "Manage your banking information and verification documents."
            );

    subtitle.setStyle(
            "-fx-text-fill: #8E8A9F;" +
            "-fx-font-size: 12px;"
    );


    titleBox.getChildren().addAll(
            title,
            subtitle
    );


    Region spacer = new Region();

    HBox.setHgrow(
            spacer,
            Priority.ALWAYS
    );


    Button manageButton =
            new Button("Manage");

    manageButton.setPrefHeight(36);

    manageButton.setPadding(
            new Insets(0, 20, 0, 20)
    );

    manageButton.setStyle(
            "-fx-background-color: linear-gradient(to right, #7928CA, #9333EA);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 12px;"
    );

    addButtonHoverEffect(
            manageButton,
            "-fx-background-color: linear-gradient(to right, #8B3DDB, #A855F7);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 12px;"
    );


    manageButton.setOnAction(
            e -> openBankAndVerificationModal()
    );


    header.getChildren().addAll(
            iconBox,
            titleBox,
            spacer,
            manageButton
    );


  
    HBox summary = new HBox(15);

    summary.setAlignment(Pos.CENTER_LEFT);


    VBox bankSummary =
            createMiniSummaryCard(
                    "Bank Details",
                    "Account information",
                    "₹",
                    "#4A9BEE"
            );


    VBox documentSummary =
            createMiniSummaryCard(
                    "Verification Documents",
                    "6 documents required",
                    "▣",
                    "#A855F7"
            );


    HBox.setHgrow(
            bankSummary,
            Priority.ALWAYS
    );

    HBox.setHgrow(
            documentSummary,
            Priority.ALWAYS
    );


    summary.getChildren().addAll(
            bankSummary,
            documentSummary
    );


    card.getChildren().addAll(
            header,
            new Separator(),
            summary
    );


    return card;
}
private VBox createMiniSummaryCard(
        String titleText,
        String subtitleText,
        String iconText,
        String accent) {

    VBox card = new VBox(8);

    card.setPadding(
            new Insets(15)
    );

    card.setMaxWidth(
            Double.MAX_VALUE
    );

    card.setStyle(
            "-fx-background-color: #180B25;" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: #352044;" +
            "-fx-border-radius: 10;"
    );


    HBox row = new HBox(12);

    row.setAlignment(
            Pos.CENTER_LEFT
    );


    StackPane iconBox =
            new StackPane();

    iconBox.setPrefSize(40, 40);
    iconBox.setMinSize(40, 40);
    iconBox.setMaxSize(40, 40);

    iconBox.setStyle(
            "-fx-background-color: " + accent + "20;" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: " + accent + "55;" +
            "-fx-border-radius: 10;"
    );


    Label icon =
            new Label(iconText);

    icon.setStyle(
            "-fx-text-fill: " + accent + ";" +
            "-fx-font-size: 18px;" +
            "-fx-font-weight: bold;"
    );


    iconBox.getChildren().add(icon);


    VBox text = new VBox(2);

    Label title =
            new Label(titleText);

    title.setStyle(
            "-fx-text-fill: #FFFFFF;" +
            "-fx-font-size: 13px;" +
            "-fx-font-weight: bold;"
    );


    Label subtitle =
            new Label(subtitleText);

    subtitle.setStyle(
            "-fx-text-fill: #8E8A9F;" +
            "-fx-font-size: 11px;"
    );


    text.getChildren().addAll(
            title,
            subtitle
    );


    row.getChildren().addAll(
            iconBox,
            text
    );


    card.getChildren().add(row);


    return card;
}
   
    private VBox createDashboardAvatarCard() {

        VBox card =
                new VBox(16);

        card.setAlignment(
                Pos.CENTER
        );

        card.setPadding(
                new Insets(25)
        );

        card.setStyle(
                "-fx-background-color: #21102C;" +
                "-fx-background-radius: 14;" +
                "-fx-border-color: #63367A;" +
                "-fx-border-radius: 14;"
        );

        addCardHoverEffect(card, true);


        mainAvatarView =
                new ImageView();

        mainAvatarView.setFitWidth(
                110
        );

        mainAvatarView.setFitHeight(
                110
        );

        mainAvatarView.setPreserveRatio(
                false
        );


        Circle clip =
                new Circle(
                        55,
                        55,
                        55
                );

        mainAvatarView.setClip(
                clip
        );


      
        loadImageIntoView(
                mainAvatarView,
                selectedImageUrl
        );


        StackPane avatarContainer =
                new StackPane(
                        mainAvatarView
                );

        avatarContainer.setStyle(
                "-fx-border-color: #7928CA;" +
                "-fx-border-radius: 60;" +
                "-fx-border-width: 2;" +
                "-fx-background-color: #26133E;" +
                "-fx-background-radius: 60;"
        );

        avatarContainer.setPrefSize(
                110,
                110
        );

        avatarContainer.setMaxSize(
                110,
                110
        );

        DropShadow avatarGlow =
                new DropShadow(
                        22,
                        Color.rgb(147, 51, 234, 0.45)
                );
        avatarContainer.setEffect(avatarGlow);

        avatarContainer.setOnMouseEntered(e -> {
            avatarContainer.setScaleX(1.04);
            avatarContainer.setScaleY(1.04);
            avatarContainer.setEffect(
                    new DropShadow(
                            32,
                            Color.rgb(236, 72, 153, 0.78)
                    )
            );
        });

        avatarContainer.setOnMouseExited(e -> {
            avatarContainer.setScaleX(1.0);
            avatarContainer.setScaleY(1.0);
            avatarContainer.setEffect(avatarGlow);
        });


        String status =
                dealer.getVerificationStatus() != null
                        ? dealer.getVerificationStatus()
                        : "Pending";


        Label statusBadge =
                new Label(
                        status.toUpperCase()
                );

        statusBadge.setPadding(
                new Insets(
                        5,
                        14,
                        5,
                        14
                )
        );

        boolean verified =
                "VERIFIED".equalsIgnoreCase(
                        status
                );


        statusBadge.setStyle(
                "-fx-background-color: "
                +
                (
                        verified
                                ? "#064E3B;"
                                : "#78350F;"
                )
                +
                "-fx-text-fill: "
                +
                (
                        verified
                                ? "#34D399;"
                                : "#FBBF24;"
                )
                +
                "-fx-background-radius: 20;" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: bold;"
        );


        if (verified) {
            statusBadge.setEffect(new DropShadow(14, Color.rgb(16, 185, 129, 0.42)));
        } else {
            statusBadge.setEffect(new DropShadow(12, Color.rgb(245, 158, 11, 0.35)));
        }

        card.getChildren().addAll(
                avatarContainer,
                new Separator(),
                statusBadge
        );


        return card;
    }


    
    private VBox createReadonlyBox(
            String labelText,
            String valueText) {

        Label label =
                new Label(
                        labelText
                );

        label.setStyle(
                "-fx-text-fill: #8E8A9F;" +
                "-fx-font-size: 11px;" +
                "-fx-font-weight: 600;"
        );


        Label value =
                new Label(
                        valueText == null ||
                        valueText.trim().isEmpty()
                                ? "—"
                                : valueText
                );

        value.setWrapText(
                true
        );

        value.setStyle(
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: 500;" +
                "-fx-background-color: #0E0517;" +
                "-fx-padding: 10 14 10 14;" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: #231138;" +
                "-fx-border-radius: 8;"
        );

        value.setMaxWidth(
                Double.MAX_VALUE
        );

        String normalValueStyle =
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: 500;" +
                "-fx-background-color: #0E0517;" +
                "-fx-padding: 10 14 10 14;" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: #231138;" +
                "-fx-border-radius: 8;";

        String hoverValueStyle =
                "-fx-text-fill: #FFFFFF;" +
                "-fx-font-size: 13px;" +
                "-fx-font-weight: 600;" +
                "-fx-background-color: #160A26;" +
                "-fx-padding: 10 14 10 14;" +
                "-fx-background-radius: 8;" +
                "-fx-border-color: #7C3AED;" +
                "-fx-border-radius: 8;";

        Color accent = getFieldAccent(labelText);

        value.setOnMouseEntered(e -> {
            value.setStyle(hoverValueStyle.replace("#7C3AED", toHex(accent)));
            value.setEffect(new DropShadow(16, accent.deriveColor(0, 1, 1, 0.48)));
        });

        value.setOnMouseExited(e -> {
            value.setStyle(normalValueStyle);
            value.setEffect(null);
        });


        return new VBox(
                5,
                label,
                value
        );
    }

    private void openBankAndVerificationModal() {

    Dialog<Void> dialog =
            new Dialog<>();

    dialog.setTitle(
            "Bank & Verification"
    );

    dialog.setHeaderText(null);

    dialog.initModality(
            Modality.APPLICATION_MODAL
    );


    if (content.getScene() != null &&
            content.getScene().getWindow() != null) {

        dialog.initOwner(
                content.getScene().getWindow()
        );
    }


    VBox root =
            new VBox(22);

    root.setPadding(
            new Insets(28)
    );

    root.setPrefWidth(850);

    root.setStyle(
            "-fx-background-color: #150A24;" +
            "-fx-background-radius: 16;" +
            "-fx-border-color: #351C56;" +
            "-fx-border-width: 1.5;" +
            "-fx-border-radius: 16;"
    );


    // ====================================
    // HEADER
    // ====================================

    HBox header =
            new HBox();

    header.setAlignment(
            Pos.CENTER_LEFT
    );


    VBox titleBox =
            new VBox(4);


    Label title =
            new Label(
                    "Bank & Verification"
            );

    title.setStyle(
            "-fx-text-fill: #FFFFFF;" +
            "-fx-font-size: 21px;" +
            "-fx-font-weight: 800;"
    );


    Label subtitle =
            new Label(
                    "Complete your dealership verification to build trust with buyers."
            );

    subtitle.setStyle(
            "-fx-text-fill: #8E8A9F;" +
            "-fx-font-size: 12px;"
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


    Button closeBtn =
            new Button("✕");

    closeBtn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: #8E8A9F;" +
            "-fx-font-size: 15px;" +
            "-fx-cursor: hand;"
    );


    closeBtn.setOnAction(e -> {

        Window window =
                dialog.getDialogPane()
                        .getScene()
                        .getWindow();

        if (window != null) {
            window.hide();
        }
    });


    header.getChildren().addAll(
            titleBox,
            spacer,
            closeBtn
    );


    // ====================================
    // BANK DETAILS
    // ====================================

    VBox bankSection =
            createBankDetailsSection();


    // ====================================
    // DOCUMENTS
    // ====================================

    VBox documentSection =
            createDocumentsSection();


    VBox body =
            new VBox(
                    22,
                    bankSection,
                    documentSection
            );


    ScrollPane scrollPane =
            new ScrollPane(body);

    scrollPane.setFitToWidth(true);

    scrollPane.setHbarPolicy(
            ScrollPane.ScrollBarPolicy.NEVER
    );

    scrollPane.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-background: transparent;" +
            "-fx-border-color: transparent;"
    );


    root.getChildren().addAll(
            header,
            scrollPane
    );


    VBox.setVgrow(
            scrollPane,
            Priority.ALWAYS
    );


    DialogPane dialogPane =
            new DialogPane();

    dialogPane.setContent(root);

    dialogPane.setPrefWidth(900);
    dialogPane.setPrefHeight(720);

    dialogPane.setMinWidth(900);
    dialogPane.setMinHeight(720);

    dialogPane.getButtonTypes().clear();


    dialogPane.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-padding: 0;" +
            "-fx-border-width: 0;"
    );


    dialog.setDialogPane(
            dialogPane
    );


    dialog.showAndWait();
}

private VBox createBankDetailsSection() {

    VBox section =
            new VBox(14);

    section.setPadding(
            new Insets(20)
    );

    section.setStyle(
            "-fx-background-color: #21102C;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #3D2750;" +
            "-fx-border-radius: 12;"
    );


    // Header
    VBox heading =
            new VBox(4);


    Label title =
            new Label("Bank Details");

    title.setStyle(
            "-fx-text-fill: #FFFFFF;" +
            "-fx-font-size: 16px;" +
            "-fx-font-weight: bold;"
    );


    Label subtitle =
            new Label(
                    "Enter the bank account details used for dealership transactions."
            );

    subtitle.setStyle(
            "-fx-text-fill: #8E8A9F;" +
            "-fx-font-size: 11px;"
    );


    heading.getChildren().addAll(
            title,
            subtitle
    );


    DealerBankDetails existing =
            bankDetailsController.getBankDetails(
                    dealerId
            );


    String accountHolder =
            existing != null
                    ? existing.getAccountHolderName()
                    : "";

    String bankName =
            existing != null
                    ? existing.getBankName()
                    : "";

    String accountNumber =
            existing != null
                    ? existing.getAccountNumber()
                    : "";

    String ifsc =
            existing != null
                    ? existing.getIfscCode()
                    : "";


    TextField accountHolderField =
            createInputField(
                    "Account Holder Name",
                    accountHolder
            );


    TextField bankNameField =
            createInputField(
                    "Bank Name",
                    bankName
            );


    TextField accountNumberField =
            createInputField(
                    "Account Number",
                    accountNumber
            );


    TextField ifscField =
            createInputField(
                    "IFSC Code",
                    ifsc
            );


    GridPane grid =
            new GridPane();

    grid.setHgap(16);
    grid.setVgap(14);


    grid.add(
            createInputBox(
                    "Account Holder Name",
                    accountHolderField
            ),
            0,
            0
    );


    grid.add(
            createInputBox(
                    "Bank Name",
                    bankNameField
            ),
            1,
            0
    );


    grid.add(
            createInputBox(
                    "Account Number",
                    accountNumberField
            ),
            0,
            1
    );


    grid.add(
            createInputBox(
                    "IFSC Code",
                    ifscField
            ),
            1,
            1
    );


    ColumnConstraints c1 =
            new ColumnConstraints();

    c1.setPercentWidth(50);


    ColumnConstraints c2 =
            new ColumnConstraints();

    c2.setPercentWidth(50);


    grid.getColumnConstraints()
            .addAll(c1, c2);


    Button saveButton =
            new Button("Save Bank Details");

    saveButton.setPrefHeight(36);

    saveButton.setStyle(
            "-fx-background-color: linear-gradient(to right, #7928CA, #9333EA);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;"
    );


    addButtonHoverEffect(
            saveButton,
            "-fx-background-color: linear-gradient(to right, #8B3DDB, #A855F7);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;"
    );


    saveButton.setOnAction(e -> {

        if (accountHolderField.getText().trim().isEmpty() ||
                bankNameField.getText().trim().isEmpty() ||
                accountNumberField.getText().trim().isEmpty() ||
                ifscField.getText().trim().isEmpty()) {

            showError(
                    "Please fill in all bank details."
            );

            return;
        }


        DealerBankDetails details =
                new DealerBankDetails();

        details.setDealerId(
                dealerId
        );

        details.setAccountHolderName(
                accountHolderField.getText().trim()
        );

        details.setBankName(
                bankNameField.getText().trim()
        );

        details.setAccountNumber(
                accountNumberField.getText().trim()
        );

        details.setIfscCode(
                ifscField.getText().trim()
        );


        boolean saved =
                bankDetailsController
                        .saveBankDetails(dealerId, details);


        if (saved) {

            showInfo(
                    "Bank details saved successfully."
            );

        } else {

            showError(
                    "Unable to save bank details."
            );
        }
    });


    HBox buttonRow =
            new HBox(saveButton);

    buttonRow.setAlignment(
            Pos.CENTER_RIGHT
    );


    section.getChildren().addAll(
            heading,
            new Separator(),
            grid,
            buttonRow
    );


    return section;
}

private VBox createDocumentsSection() {

    VBox section =
            new VBox(14);

    section.setPadding(
            new Insets(20)
    );

    section.setStyle(
            "-fx-background-color: #21102C;" +
            "-fx-background-radius: 12;" +
            "-fx-border-color: #3D2750;" +
            "-fx-border-radius: 12;"
    );


    VBox heading =
            new VBox(4);


    Label title =
            new Label("Verification Documents");

    title.setStyle(
            "-fx-text-fill: #FFFFFF;" +
            "-fx-font-size: 16px;" +
            "-fx-font-weight: bold;"
    );


    Label subtitle =
            new Label(
                    "Upload the documents required to verify your dealership."
            );

    subtitle.setStyle(
            "-fx-text-fill: #8E8A9F;" +
            "-fx-font-size: 11px;"
    );


    heading.getChildren().addAll(
            title,
            subtitle
    );


    GridPane documentsGrid =
            new GridPane();

    documentsGrid.setHgap(14);
    documentsGrid.setVgap(14);


    documentsGrid.add(
            createDocumentCard(
                    "Business Registration Certificate",
                    "business_registration"
            ),
            0,
            0
    );


    documentsGrid.add(
            createDocumentCard(
                    "GST Certificate",
                    "gst_certificate"
            ),
            1,
            0
    );


    documentsGrid.add(
            createDocumentCard(
                    "PAN Card",
                    "pan_card"
            ),
            0,
            1
    );


    documentsGrid.add(
            createDocumentCard(
                    "Business Address Proof",
                    "business_address"
            ),
            1,
            1
    );


    documentsGrid.add(
            createDocumentCard(
                    "Dealer / Trade License",
                    "trade_license"
            ),
            0,
            2
    );


    documentsGrid.add(
            createDocumentCard(
                    "Bank Proof",
                    "bank_proof"
            ),
            1,
            2
    );


    ColumnConstraints c1 =
            new ColumnConstraints();

    c1.setPercentWidth(50);


    ColumnConstraints c2 =
            new ColumnConstraints();

    c2.setPercentWidth(50);


    documentsGrid.getColumnConstraints()
            .addAll(c1, c2);


    section.getChildren().addAll(
            heading,
            new Separator(),
            documentsGrid
    );


    return section;
}

private VBox createDocumentCard(
        String documentType,
        String documentKey) {

    VBox card =
            new VBox(10);

    card.setPadding(
            new Insets(15)
    );

    card.setMaxWidth(
            Double.MAX_VALUE
    );

    card.setStyle(
            "-fx-background-color: #180B25;" +
            "-fx-background-radius: 10;" +
            "-fx-border-color: #352044;" +
            "-fx-border-radius: 10;"
    );


    HBox top =
            new HBox(10);

    top.setAlignment(
            Pos.CENTER_LEFT
    );


    StackPane iconBox =
            new StackPane();

    iconBox.setPrefSize(38, 38);
    iconBox.setMinSize(38, 38);
    iconBox.setMaxSize(38, 38);

    iconBox.setStyle(
            "-fx-background-color: #2B1640;" +
            "-fx-background-radius: 9;" +
            "-fx-border-color: #5B3280;" +
            "-fx-border-radius: 9;"
    );


    Label icon =
            new Label("▣");

    icon.setStyle(
            "-fx-text-fill: #B47CFF;" +
            "-fx-font-size: 17px;" +
            "-fx-font-weight: bold;"
    );


    iconBox.getChildren().add(icon);


    VBox titleBox =
            new VBox(2);


    Label title =
            new Label(documentType);

    title.setWrapText(true);

    title.setStyle(
            "-fx-text-fill: #FFFFFF;" +
            "-fx-font-size: 12px;" +
            "-fx-font-weight: bold;"
    );


    Label allowed =
            new Label(
                    "PDF / PNG / JPG / JPEG / WEBP"
            );

    allowed.setStyle(
            "-fx-text-fill: #71677C;" +
            "-fx-font-size: 9px;"
    );


    titleBox.getChildren().addAll(
            title,
            allowed
    );


    top.getChildren().addAll(
            iconBox,
            titleBox
    );


    DealerDocument existing =
            documentController.getDocument(
                    dealerId,
                    documentKey
            );


    Label status =
            new Label();


    Label fileName =
            new Label();


    if (existing != null) {

        status.setText(
                existing.getStatus() != null
                        ? existing.getStatus()
                        : "Pending"
        );

        fileName.setText(
                existing.getDocumentName() != null
                        ? existing.getDocumentName()
                        : "Document uploaded"
        );

    } else {

        status.setText("Not Uploaded");

        fileName.setText(
                "No document uploaded"
        );
    }


    styleDocumentStatus(
            status
    );


    fileName.setWrapText(true);

    fileName.setStyle(
            "-fx-text-fill: #8E8A9F;" +
            "-fx-font-size: 10px;"
    );


    Button uploadButton =
            new Button(
                    existing == null
                            ? "Upload"
                            : "Replace"
            );

    uploadButton.setPrefHeight(32);

    uploadButton.setPrefWidth(90);

    uploadButton.setStyle(
            "-fx-background-color: #26133E;" +
            "-fx-text-fill: #D8B4FE;" +
            "-fx-border-color: #581C87;" +
            "-fx-border-radius: 7;" +
            "-fx-background-radius: 7;" +
            "-fx-font-size: 10px;" +
            "-fx-font-weight: bold;" +
            "-fx-cursor: hand;"
    );


    uploadButton.setOnMouseEntered(
            e -> uploadButton.setStyle(
                    "-fx-background-color: #3A1A58;" +
                    "-fx-text-fill: #FFFFFF;" +
                    "-fx-border-color: #A855F7;" +
                    "-fx-border-radius: 7;" +
                    "-fx-background-radius: 7;" +
                    "-fx-font-size: 10px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-cursor: hand;"
            )
    );


    uploadButton.setOnMouseExited(
            e -> uploadButton.setStyle(
                    "-fx-background-color: #26133E;" +
                    "-fx-text-fill: #D8B4FE;" +
                    "-fx-border-color: #581C87;" +
                    "-fx-border-radius: 7;" +
                    "-fx-background-radius: 7;" +
                    "-fx-font-size: 10px;" +
                    "-fx-font-weight: bold;" +
                    "-fx-cursor: hand;"
            )
    );


    uploadButton.setOnAction(
            e -> uploadDealerDocument(
                    documentType,
                    documentKey,
                    uploadButton,
                    status,
                    fileName
            )
    );


    Region spacer =
            new Region();

    HBox.setHgrow(
            spacer,
            Priority.ALWAYS
    );


    HBox bottom =
            new HBox(8);

    bottom.setAlignment(
            Pos.CENTER_LEFT
    );


    VBox fileInfo =
            new VBox(3);

    fileInfo.getChildren().addAll(
            status,
            fileName
    );


    bottom.getChildren().addAll(
            fileInfo,
            spacer,
            uploadButton
    );


    card.getChildren().addAll(
            top,
            bottom
    );


    return card;
}

private void uploadDealerDocument(
        String documentType,
        String documentKey,
        Button uploadButton,
        Label statusLabel,
        Label fileNameLabel) {

    FileChooser fileChooser =
            new FileChooser();

    fileChooser.setTitle(
            "Select " + documentType
    );


    fileChooser.getExtensionFilters()
            .add(
                    new FileChooser.ExtensionFilter(
                            "Verification Documents",
                            "*.pdf",
                            "*.png",
                            "*.jpg",
                            "*.jpeg",
                            "*.webp"
                    )
            );


    Window ownerWindow =
            content.getScene()
                    .getWindow();


    File file =
            fileChooser.showOpenDialog(
                    ownerWindow
            );


    if (file == null) {
        return;
    }


    String fileName =
            file.getName().toLowerCase();


    boolean valid =
            fileName.endsWith(".pdf") ||
            fileName.endsWith(".png") ||
            fileName.endsWith(".jpg") ||
            fileName.endsWith(".jpeg") ||
            fileName.endsWith(".webp");


    if (!valid) {

        showError(
                "Please select a PDF, PNG, JPG, JPEG or WEBP file."
        );

        return;
    }


    uploadButton.setDisable(true);

    uploadButton.setText(
            "Uploading..."
    );


   DealerDocument uploadedDocument =
        documentController.uploadDocument(
                dealerId,
                documentKey,
                file
        );


    if (uploadedDocument == null)  {

        uploadButton.setDisable(false);

        uploadButton.setText("Upload");

        showError(
                "Unable to upload document to Cloudinary."
        );

        return;
    }


    uploadButton.setDisable(false);

    uploadButton.setText("Replace");


    statusLabel.setText(
            "Pending"
    );

    styleDocumentStatus(
            statusLabel
    );


    fileNameLabel.setText(
            file.getName()
    );


    showInfo(
            documentType +
            " uploaded successfully."
    );
}

private void styleDocumentStatus(
        Label status) {

    String value =
            status.getText();


    if ("Approved".equalsIgnoreCase(value) ||
            "Verified".equalsIgnoreCase(value)) {

        status.setStyle(
                "-fx-background-color: #164A32;" +
                "-fx-text-fill: #66D596;" +
                "-fx-background-radius: 6;" +
                "-fx-padding: 4 9 4 9;" +
                "-fx-font-size: 9px;" +
                "-fx-font-weight: bold;"
        );

    } else if ("Rejected".equalsIgnoreCase(value)) {

        status.setStyle(
                "-fx-background-color: #5A1C28;" +
                "-fx-text-fill: #FF7380;" +
                "-fx-background-radius: 6;" +
                "-fx-padding: 4 9 4 9;" +
                "-fx-font-size: 9px;" +
                "-fx-font-weight: bold;"
        );

    } else if ("Pending".equalsIgnoreCase(value)) {

        status.setStyle(
                "-fx-background-color: #352A18;" +
                "-fx-text-fill: #F1B43B;" +
                "-fx-background-radius: 6;" +
                "-fx-padding: 4 9 4 9;" +
                "-fx-font-size: 9px;" +
                "-fx-font-weight: bold;"
        );

    } else {

        status.setStyle(
                "-fx-background-color: #302040;" +
                "-fx-text-fill: #B47CFF;" +
                "-fx-background-radius: 6;" +
                "-fx-padding: 4 9 4 9;" +
                "-fx-font-size: 9px;" +
                "-fx-font-weight: bold;"
        );
    }
}
   
    private VBox createInputBox(
            String labelText,
            TextField field) {

        Label label =
                new Label(
                        labelText
                );

        label.setStyle(
                "-fx-text-fill: #B3A8C6;" +
                "-fx-font-size: 12px;" +
                "-fx-font-weight: 600;"
        );


        VBox box =
                new VBox(
                        6,
                        label,
                        field
                );

        HBox.setHgrow(
                field,
                Priority.ALWAYS
        );


        return box;
    }


  
    private TextField createInputField(
            String labelText,
            String value) {

        TextField field =
                new TextField(
                        value == null
                                ? ""
                                : value
                );

        field.setPrefHeight(
                38
        );

        field.setMaxWidth(
                Double.MAX_VALUE
        );

        field.setStyle(
                "-fx-background-color: #0B0414;" +
                "-fx-text-fill: #E9ECEF;" +
                "-fx-border-color: #2E1B46;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 0 12 0 12;"
        );


        String normalFieldStyle =
                "-fx-background-color: #0B0414;" +
                "-fx-text-fill: #E9ECEF;" +
                "-fx-border-color: #2E1B46;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 0 12 0 12;";

        String hoverFieldStyle =
                "-fx-background-color: #10051B;" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-border-color: #6D28D9;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 0 12 0 12;";

        String focusFieldStyle =
                "-fx-background-color: #0B0414;" +
                "-fx-text-fill: #FFFFFF;" +
                "-fx-border-color: #A855F7;" +
                "-fx-border-width: 1.5;" +
                "-fx-border-radius: 8;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 0 12 0 12;";

        Color accent = getFieldAccent(labelText);
        String accentHex = toHex(accent);
        String accentHoverStyle = hoverFieldStyle.replace("#6D28D9", accentHex);
        String accentFocusStyle = focusFieldStyle.replace("#A855F7", accentHex);

        field.focusedProperty()
                .addListener(
                        (obs, oldVal, newVal) -> {

                            if (newVal) {
                                field.setStyle(accentFocusStyle);
                                field.setEffect(new DropShadow(14, accent.deriveColor(0, 1, 1, 0.42)));
                            } else {
                                field.setStyle(normalFieldStyle);
                                field.setEffect(null);
                            }
                        }
                );

        field.setOnMouseEntered(e -> {
            if (!field.isFocused()) {
                field.setStyle(accentHoverStyle);
                field.setEffect(new DropShadow(11, accent.deriveColor(0, 1, 1, 0.30)));
            }
        });

        field.setOnMouseExited(e -> {
            if (!field.isFocused()) {
                field.setStyle(normalFieldStyle);
                field.setEffect(null);
            }
        });


        return field;
    }


  
    private Color getFieldAccent(String labelText) {
        if (labelText == null) return Color.web("#A855F7");

        switch (labelText.toLowerCase()) {
            case "business name":
                return Color.web("#A855F7");       // Purple
            case "owner name":
                return Color.web("#EC4899");       // Pink
            case "business type":
                return Color.web("#3B82F6");       // Blue
            case "gst number":
                return Color.web("#F59E0B");       // Amber
            case "email address":
            case "email address (locked)":
                return Color.web("#22C55E");       // Green
            case "phone number":
                return Color.web("#06B6D4");       // Cyan
            case "street address":
                return Color.web("#8B5CF6");       // Violet
            case "city":
                return Color.web("#F472B6");       // Rose
            case "state":
                return Color.web("#EAB308");       // Yellow
            case "pincode":
                return Color.web("#38BDF8");       // Sky
            default:
                return Color.web("#A855F7");
        }
    }

    private String toHex(Color color) {
        return String.format("#%02X%02X%02X",
                (int) Math.round(color.getRed() * 255),
                (int) Math.round(color.getGreen() * 255),
                (int) Math.round(color.getBlue() * 255));
    }


   
    private void addCardHoverEffect(
            Region card,
            boolean strongerGlow) {

        DropShadow normalShadow =
                new DropShadow(
                        strongerGlow ? 18 : 14,
                        Color.rgb(0, 0, 0, 0.35)
                );

        DropShadow hoverShadow =
                new DropShadow(
                        strongerGlow ? 34 : 30,
                        strongerGlow
                                ? Color.rgb(168, 85, 247, 0.48)
                                : Color.rgb(59, 130, 246, 0.38)
                );

        card.setEffect(normalShadow);

        card.setOnMouseEntered(e -> {
            card.setTranslateY(-4);
            card.setEffect(hoverShadow);

            ScaleTransition scale =
                    new ScaleTransition(
                            Duration.millis(140),
                            card
                    );
            scale.setToX(1.012);
            scale.setToY(1.012);
            scale.play();
        });

        card.setOnMouseExited(e -> {
            card.setTranslateY(0);
            card.setEffect(normalShadow);

            ScaleTransition scale =
                    new ScaleTransition(
                            Duration.millis(140),
                            card
                    );
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
        });
    }


    private void addButtonHoverEffect(
            Button button,
            String hoverStyle) {

        String normalStyle =
                button.getStyle();

        button.setOnMouseEntered(e -> {
            button.setStyle(hoverStyle);
            button.setEffect(new DropShadow(18, Color.rgb(217, 70, 239, 0.55)));

            ScaleTransition scale =
                    new ScaleTransition(
                            Duration.millis(110),
                            button
                    );
            scale.setToX(1.035);
            scale.setToY(1.035);
            scale.play();
        });

        button.setOnMouseExited(e -> {
            button.setStyle(normalStyle);
            button.setEffect(null);

            ScaleTransition scale =
                    new ScaleTransition(
                            Duration.millis(110),
                            button
                    );
            scale.setToX(1.0);
            scale.setToY(1.0);
            scale.play();
        });
    }


   
    private void showInfo(
            String message) {

        showCustomDialog(
                "Success",
                message,
                "#10B981",
                "✔"
        );
    }


    private void showError(
            String message) {

        showCustomDialog(
                "Error",
                message,
                "#EF4444",
                "✖"
        );
    }


   
   private void showCustomDialog(
        String title,
        String message,
        String accentColor,
        String iconSymbol) {

  
    Dialog<Void> dialog =
            new Dialog<>();

    dialog.setTitle(
            title
    );

    dialog.setHeaderText(
            null
    );

    dialog.initModality(
            Modality.APPLICATION_MODAL
    );

    if (content.getScene() != null &&
            content.getScene().getWindow() != null) {

        dialog.initOwner(
                content.getScene().getWindow()
        );
    }

   
    VBox root =
            new VBox(18);

    root.setAlignment(
            Pos.CENTER
    );

    root.setPadding(
            new Insets(
                    24,
                    28,
                    24,
                    28
            )
    );

    root.setPrefWidth(
            360
    );

    root.setStyle(
            "-fx-background-color: #160A26;" +
            "-fx-background-radius: 16;" +
            "-fx-border-color: #2D1B4E;" +
            "-fx-border-width: 1.5;" +
            "-fx-border-radius: 16;"
    );

    DropShadow shadow =
            new DropShadow();

    shadow.setColor(
            Color.rgb(
                    0,
                    0,
                    0,
                    0.7
            )
    );

    shadow.setRadius(
            24
    );

    shadow.setOffsetY(
            8
    );

    root.setEffect(
            shadow
    );

  
    StackPane iconBadge =
            new StackPane();

    Circle circle =
            new Circle(
                    24
            );

    circle.setFill(
            Color.web(
                    accentColor,
                    0.15
            )
    );

    circle.setStroke(
            Color.web(
                    accentColor
            )
    );

    circle.setStrokeWidth(
            1.5
    );

    Label iconText =
            new Label(
                    iconSymbol
            );

    iconText.setStyle(
            "-fx-text-fill: " +
            accentColor +
            ";" +
            "-fx-font-size: 18px;" +
            "-fx-font-weight: bold;"
    );

    iconBadge.getChildren().addAll(
            circle,
            iconText
    );

   
    VBox textContainer =
            new VBox(6);

    textContainer.setAlignment(
            Pos.CENTER
    );

    Label titleLabel =
            new Label(
                    title
            );

    titleLabel.setStyle(
            "-fx-text-fill: #FFFFFF;" +
            "-fx-font-size: 16px;" +
            "-fx-font-weight: bold;"
    );

    Label msgLabel =
            new Label(
                    message
            );

    msgLabel.setWrapText(
            true
    );

    msgLabel.setAlignment(
            Pos.CENTER
    );

    msgLabel.setStyle(
            "-fx-text-fill: #A79BB7;" +
            "-fx-font-size: 13px;" +
            "-fx-text-alignment: center;"
    );

    textContainer.getChildren().addAll(
            titleLabel,
            msgLabel
    );


    Button actionBtn =
            new Button(
                    "Continue"
            );

    actionBtn.setPrefWidth(
            120
    );

    actionBtn.setPrefHeight(
            34
    );

    actionBtn.setStyle(
            "-fx-background-color: linear-gradient(to right, #7928CA, #9333EA);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 12px;"
    );

    addButtonHoverEffect(
            actionBtn,
            "-fx-background-color: linear-gradient(to right, #8B3DDB, #A855F7);" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-cursor: hand;" +
            "-fx-font-weight: bold;" +
            "-fx-font-size: 12px;"
    );

    actionBtn.setOnAction(
            e -> {
                Window window = dialog.getDialogPane()
                                .getScene()
                                .getWindow();
                            if(window != null) {        
                                window.hide();
                            }
            }
    );


    root.getChildren().addAll(
            iconBadge,
            textContainer,
            actionBtn
    );


    DialogPane dialogPane =
            new DialogPane();

    dialogPane.setContent(
            root
    );

    dialogPane.setPrefWidth(
            420
    );

    dialogPane.setPrefHeight(
            280
    );

    dialogPane.getButtonTypes()
            .clear();
dialogPane.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-padding: 0;"
    );

    dialog.setDialogPane(
            dialogPane
    );
    dialog.showAndWait();
}
}