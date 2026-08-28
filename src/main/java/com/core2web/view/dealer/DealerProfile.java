package com.core2web.view.dealer;

import com.core2web.controller.DealerController;
import com.core2web.model.DealerModel;
import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;

public class DealerProfile {

    private final String dealerId;

    private final DealerController dealerController =
            new DealerController();

   

    private DealerModel dealer;

    

    private VBox content;

    public DealerProfile(String dealerId) {

        this.dealerId = dealerId;
    }

    public BorderPane getProfileScene() {

        BorderPane root =
                new BorderPane();

        root.setStyle(
                "-fx-background-color: #18051F;"
        );

        content =
                new VBox(15);

        content.setPadding(
                new Insets(25)
        );

        root.setCenter(content);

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

       

        displayProfile();
    }

    private void displayProfile() {

        content.getChildren().clear();

        Label title =
                new Label(
                        "Dealer Profile"
                );

        title.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-size: 25px;" +
                "-fx-font-weight: bold;"
        );

        Label verification =
                new Label(
                        "Verification: " +
                        dealer.getVerificationStatus()
                );

        verification.setStyle(
                "-fx-text-fill: #20E77A;" +
                "-fx-font-size: 12px;"
        );

        GridPane grid =
                new GridPane();

        grid.setHgap(20);
        grid.setVgap(15);

        TextField businessName =
                createField(
                        dealer.getBusinessName()
                );

        TextField ownerName =
                createField(
                        dealer.getOwnerName()
                );

        TextField businessType =
                createField(
                        dealer.getBusinessType()
                );

        TextField gst =
                createField(
                        dealer.getGstNumber()
                );

        TextField email =
                createField(
                       dealer.getEmail()
                                
                );

        TextField phone =
                createField(
                       dealer.getPhone()
                                
                );

        TextField address =
                createField(
                        dealer.getAddress()
                );

        TextField city =
                createField(
                        dealer.getCity()
                );

        TextField state =
                createField(
                        dealer.getState()
                );

        TextField pincode =
                createField(
                        dealer.getPincode()
                );

        grid.add(
                createFieldBox(
                        "Business Name",
                        businessName
                ),
                0,
                0
        );

        grid.add(
                createFieldBox(
                        "Owner Name",
                        ownerName
                ),
                1,
                0
        );

        grid.add(
                createFieldBox(
                        "Business Type",
                        businessType
                ),
                0,
                1
        );

        grid.add(
                createFieldBox(
                        "GST Number",
                        gst
                ),
                1,
                1
        );

        grid.add(
                createFieldBox(
                        "Email",
                        email
                ),
                0,
                2
        );

        grid.add(
                createFieldBox(
                        "Phone",
                        phone
                ),
                1,
                2
        );

        grid.add(
                createFieldBox(
                        "Address",
                        address
                ),
                0,
                3
        );

        grid.add(
                createFieldBox(
                        "City",
                        city
                ),
                1,
                3
        );

        grid.add(
                createFieldBox(
                        "State",
                        state
                ),
                0,
                4
        );

        grid.add(
                createFieldBox(
                        "Pincode",
                        pincode
                ),
                1,
                4
        );

        Button save =
                new Button(
                        "Save Changes"
                );

         save.setPrefHeight(38);

        save.setPadding(
                new Insets(
                        0,
                        12,
                        0,
                        12
                )
        );

        save.setStyle(
                "-fx-background-color:#7020D5" +
                ";" +
                "-fx-text-fill:white;" +
                "-fx-background-radius:7;" +
                "-fx-cursor:hand;"+  
                "-fx-font-weight: bold;"
        );

        save.setOnAction(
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

                    dealer.setUpdatedAt(
                            String.valueOf(
                                    System.currentTimeMillis()
                            )
                    );

                    boolean success =
                            dealerController
                                    .updateDealer(
                                            dealer
                                    );

                    if (success) {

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

        content.getChildren().addAll(
                title,
                verification,
                grid,
                save
        );
    }

    private VBox createFieldBox(
            String labelText,
            TextField field) {

        Label label =
                new Label(labelText);

        label.setStyle(
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;"
        );

        return new VBox(
                5,
                label,
                field
        );
    }

    private TextField createField(
            String value) {

        TextField field =
                new TextField(
                        value == null
                                ? ""
                                : value
                );

        field.setPrefWidth(300);
        field.setPrefHeight(40);

        field.setStyle(
                "-fx-background-color: #080B14;" +
                "-fx-text-fill: white;" +
                "-fx-border-color: #30283D;" +
                "-fx-border-radius: 7;" +
                "-fx-background-radius: 7;"
        );

        return field;
    }

    private void showInfo(
            String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.INFORMATION
                );

        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showError(
            String message) {

        Alert alert =
                new Alert(
                        Alert.AlertType.ERROR
                );

        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}