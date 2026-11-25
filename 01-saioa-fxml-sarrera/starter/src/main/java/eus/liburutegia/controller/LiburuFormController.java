package eus.liburutegia.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class LiburuFormController {

    @FXML private TextField izenburuaField;
    @FXML private TextField egileaField;
    @FXML private TextField urteaField;
    @FXML private Label mezuaLabel;

    @FXML
    private void gorde() {
        mezuaLabel.setText("Gordeta: " + izenburuaField.getText()
                + " (" + egileaField.getText() + ", " + urteaField.getText() + ")");
    }
}