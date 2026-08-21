package com.core2web.view;

import java.util.List;
import com.core2web.controller.LoginController;
import com.core2web.controller.UserController;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;


public class Register {
        Runnable callBackAction;
        String role;
        String status;
        private Scene registerScene;
        public Scene getRegisterScene(Runnable callBackAction,String role) {
                this.callBackAction=callBackAction;
                this.role = role;
                
                StackPane root = new StackPane();
                root.setStyle("-fx-background-color:#03030B;");

                ImageView background = new ImageView("\\assets\\images\\backgroundImage.png");
                background.fitWidthProperty().bind(root.widthProperty());
                background.fitHeightProperty().bind(root.heightProperty());
                background.setPreserveRatio(false);
                root.getChildren().add(background);

                HBox mainLayout = new HBox();
                mainLayout.setAlignment( Pos.CENTER);
                mainLayout.setFillHeight(true);

                VBox branding = createBranding();
                branding.setPrefWidth(600);
                branding.setMinWidth(500);
                branding.setMaxWidth(650);

                VBox registerCard = createRegisterCard();
                registerCard.setAlignment(Pos.TOP_LEFT);
                registerCard.setPrefWidth(500);
                registerCard.setSpacing(10);
                registerCard.setMinWidth(450);
                registerCard.setMaxWidth(500);

                mainLayout.setSpacing(200);
                mainLayout.getChildren().addAll(branding,registerCard);

                root.getChildren().add(mainLayout);
                Scene scene = new Scene( root,1366,768);

                registerScene=scene;

                return registerScene;
        }

       

        private VBox createBranding() {

                VBox branding = new VBox();
                branding.setAlignment(Pos.CENTER);
                branding.setSpacing(0);

                ImageView logo = new ImageView("\\assets\\images\\logoImage.png");
                logo.setFitWidth(250);
                logo.setFitHeight(250);
                logo.setPreserveRatio(true);
                logo.setSmooth(true);


                Label auctiz = new Label("A U C T I Z");
                auctiz.setStyle( "-fx-text-fill: white;-fx-font-size: 48px;-fx-font-weight: bold;-fx-letter-spacing: 12px;");

                Label tagline = new Label("Bid Smart. ");
                Label winMore = new Label("Win More.");

                tagline.setStyle("-fx-text-fill: white;-fx-font-size: 20px;");
                winMore.setStyle("-fx-text-fill: #b44cff;-fx-font-size: 20px;");

                HBox taglineBox = new HBox(tagline, winMore);
                taglineBox.setAlignment(Pos.CENTER);
                branding.getChildren().addAll(logo, auctiz,taglineBox);

                return branding;
        }

        private VBox createRegisterCard() {

                UserController userController = new UserController();
                LoginController loginController = new LoginController();


                VBox card = new VBox();
                card.setPrefWidth(470);
                card.setMinWidth(450);
                card.setMaxWidth(500);
                card.setPrefHeight(720);
                card.setMinHeight(700);
                card.setMaxHeight(720);
                card.setPadding(new Insets(35));
                card.setSpacing(12);
                card.setAlignment(Pos.TOP_LEFT);
                card.setStyle("-fx-background-color: rgba(8, 5, 20, 0.88);-fx-background-radius: 25;-fx-border-color: #7c22c9;-fx-border-radius: 25;-fx-border-width: 1;");
                
                Label title = new Label("Create Account");
                title.setTextFill(Color.WHITE);
                title.setFont(Font.font("Montserrat",FontWeight.BOLD, 30));
                title.setAlignment(Pos.CENTER);
                title.setMaxWidth(Double.MAX_VALUE);

                Label userIdLabel = createLabel("User ID");
                TextField userId = createTextField();
                Label fullNameLabel = createLabel("Full Name");
                TextField fullName = createTextField();
                Label emailLabel = createLabel("Email");
                TextField email = createTextField();
                Label phoneLabel = createLabel("Phone No");
                TextField phone = createTextField();
                Label passwordLabel = createLabel( "Password");
                PasswordField password = createPasswordField();
                CheckBox terms = new CheckBox();
                terms.setPrefWidth(20);
                terms.setPrefHeight(20);

                Label termsText = new Label("I agree to the Terms & Conditions");
                termsText.setTextFill(Color.WHITE);
                termsText.setFont(Font.font("Montserrat",14));
                HBox termsBox = new HBox();
                termsBox.setAlignment(Pos.CENTER_LEFT);
                termsBox.setSpacing(8);
                termsBox.getChildren().addAll(terms,termsText);

                Button register = new Button("Register");
                register.setMaxWidth(Double.MAX_VALUE);
                register.setPrefHeight(55);
                register.setStyle(registerStyle());
                register.setFont(Font.font( "Montserrat",FontWeight.BOLD,17));
                register.setOnMouseEntered(e -> {
                        register.setStyle("-fx-background-color:#8D38FF;" +"-fx-background-radius:9;" +"-fx-text-fill:white;"  +"-fx-font-weight:bold;" +"-fx-cursor:hand;");
                });
                register.setOnMouseExited(e -> {

                        register.setStyle(registerStyle());
                });

                Label already = new Label("Already have an account?");
                already.setTextFill(Color.WHITE);
                already.setFont(Font.font("Montserrat",14));

                Label login = new Label("Login");
                login.setStyle("-fx-cursor: hand;");
                login.setTextFill(Color.web("#A855F7"));
                login.setFont(Font.font("Montserrat",FontWeight.BOLD,14));
                login.setOnMouseClicked(e->{
                        callBackAction.run();
                });
                HBox loginBox = new HBox();

                loginBox.setAlignment(  Pos.CENTER);
                loginBox.setSpacing(5);
                loginBox.getChildren().addAll( already, login);

                register.setOnAction(
                                e -> {

                                        String id = userId.getText();
                                        String name = fullName.getText();
                                        String mail = email.getText();
                                        String phoneNo = phone.getText();
                                        String pass = password.getText();
                                        boolean flag= true;
                                        boolean selected = terms.isSelected();
                                        if (id !=null&& name!=null&& mail!=null && phoneNo!=null && pass != null && selected){
                                                List<String> uids = userController.getUids();
                                                for(String uid: uids){
                                                        if(id.equals(uid)){
                                                                flag = false;
                                                                break;
                                                        }
                                                }
                                                if(flag) {
                                                     status="Active";
                                                     userController.addUser(id, name, mail, phoneNo,role,status);
                                                    loginController.signUp(mail, pass);
                                                }
                                        }
                                        userId.clear();
                                        fullName.clear();
                                        email.clear();
                                        phone.clear();
                                        password.clear();

                                      
                                });

                card.getChildren().addAll( title, userIdLabel, userId, fullNameLabel,fullName,emailLabel,email,phoneLabel,phone, passwordLabel,password,termsBox, register,loginBox);

                return card;
        }

        private Label createLabel(String text) {

                Label label = new Label(text);
                label.setTextFill(Color.WHITE);
                label.setFont(Font.font("Montserrat",FontWeight.BOLD,15));

                return label;
        }

        private TextField createTextField() {

                TextField field = new TextField();
               
                styleField(field);

                return field;
        }

        private PasswordField createPasswordField() {

                PasswordField field = new PasswordField();
                 field.setPrefHeight(52);
                field.setMaxWidth(Double.MAX_VALUE);
                styleField(field);

                return field;
        }

        private void styleField(TextField field) {

               field.setPrefHeight(52);
                field.setMaxWidth(Double.MAX_VALUE);
                field.setFont(Font.font("Montserrat", 14));
                field.setStyle("-fx-background-color: transparent;-fx-text-fill: white;-fx-border-color: #7c22c9;-fx-border-width: 1;-fx-border-radius: 8;-fx-background-radius: 8;-fx-padding: 0 15 0 15;");
        }

        private String registerStyle() {

                return

                "-fx-background-color: #7C2CF2;" +"-fx-background-radius: 8;" +"-fx-text-fill: white;";
        }

}