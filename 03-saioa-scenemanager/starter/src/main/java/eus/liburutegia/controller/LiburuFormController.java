package eus.liburutegia.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import eus.liburutegia.Pantaila;
import eus.liburutegia.SceneManager;

public class LiburuFormController {

    // Eremuen izenak FXMLko fx:id-ekin bat etorri behar dira.
    @FXML private TextField izenburuaField;
    @FXML private TextField egileaField;
    @FXML private TextField urteaField;
    @FXML private Label mezuaLabel;

    // FXMLLoaderrek deitzen du, eremu guztiak injektatu ondoren.
    @FXML
    private void initialize() {
        mezuaLabel.setText("Bete datuak eta sakatu Gorde.");
    }

    // FXMLan: onAction="#gorde"
    @FXML
    private void gorde() {
        String mezua = "Gordeta: " + izenburuaField.getText()
                + " (" + egileaField.getText() + ", " + urteaField.getText() + ")";

        BilaketaController bilaketaController = SceneManager.aldatu(Pantaila.BILAKETA);
        bilaketaController.erakutsiMezua(mezua);
        }



    @FXML
    private void atzera() {
        SceneManager.aldatu(Pantaila.BILAKETA);
    }
}
