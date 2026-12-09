package eus.liburutegia.controller;

import javafx.fxml.FXML;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.Slider;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;

public class BilaketaController {

    @FXML
    private CheckBox eskuragarriCheck;

    @FXML
    private ToggleGroup formatuaGroup;

    @FXML
    private ComboBox<String> generoaCombo;

    @FXML
    private Label mezuaLabel;

    @FXML
    private TextField testuaField;

    @FXML
    private Label urteaLabel;

    @FXML
    private Slider urteaSlider;

    @FXML
    private void initialize() {
        generoaCombo.getItems().setAll("Guztiak", "Eleberria", "Poesia");
        urteaLabel.textProperty().bind(urteaSlider.valueProperty().asString("%.0f"));
        garbitu();
    }

    @FXML
    private void bilatu() {
        RadioButton hautatutakoFormatua = (RadioButton) formatuaGroup.getSelectedToggle();
        String eskuragarritasuna = eskuragarriCheck.isSelected()
                ? "Eskuragarri daudenak"
                : "Eskuragarritasun guztia";

        mezuaLabel.setText("Bilatzen: \"" + testuaField.getText() + "\" | "
                + generoaCombo.getValue() + " | " + urteaLabel.getText()
                + "-tik | " + hautatutakoFormatua.getText() + " | " + eskuragarritasuna);
    }

    @FXML
    private void garbitu() {
        testuaField.clear();
        generoaCombo.getSelectionModel().selectFirst();
        urteaSlider.setValue(2000);
        formatuaGroup.selectToggle(formatuaGroup.getToggles().get(0));
        eskuragarriCheck.setSelected(false);
        mezuaLabel.setText("");
    }
}
