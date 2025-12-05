package com.vinogradov.view;

import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class StartPageView extends BaseView {

    private VBox mainLayout;
    private TextField nameField;
    private Button loginButton;

    @Override
    public Parent getView() {
        if (mainLayout == null) {
            createView();
        }
        return mainLayout;
    }

    public void createView() {
        mainLayout = new VBox(15);
        mainLayout.setAlignment(Pos.CENTER);

        Label label = new Label("Введите имя пользователя:");

        loginButton = new Button("Войти");
        loginButton.setOnAction(e -> processLogin());

        nameField = new TextField();
        nameField.setMaxWidth(200);
        nameField.setOnAction(e -> processLogin());

        mainLayout.getChildren().addAll(label, nameField, loginButton);
    }

    private void processLogin() {
        String inputName = nameField.getText().trim();

        if (!inputName.isEmpty()) {
            getChatApplication().setCurrentUsername(inputName);
            getChatApplication().setView(getChatApplication().getChatView());
        }
    }
}
