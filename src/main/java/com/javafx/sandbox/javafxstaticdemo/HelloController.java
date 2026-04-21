package com.javafx.sandbox.javafxstaticdemo;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class HelloController {
    @FXML private Label welcomeText;
    @FXML private TextField inputTextField;

    @FXML protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML protected void onSubmitButtonClick() {
        welcomeText.setText(inputTextField.getText());
        inputTextField.clear();
    }

    @FXML protected void onExitButtonClick() { welcomeText.setText("Exit button clicked!!"); }

    @FXML protected void onClickButtonClick() { welcomeText.setText("Clicked button clicked!!"); }
}
