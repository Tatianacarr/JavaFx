package com.example.encuesta;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;

public class HelloController {
    @FXML
    private RadioButton rbAmazonas;
    @FXML
    private RadioButton rbNilo;
    @FXML
    private RadioButton rbYangste;
    @FXML
    private RadioButton rbMiguelAngel;
    @FXML
    private RadioButton rbLeonardodaVinci;
    @FXML
    private RadioButton rbPabloPicasso;
    @FXML
    private RadioButton rbCanada;
    @FXML
    private RadioButton rbChina;
    @FXML
    private RadioButton rbRusia;
    @FXML
    private RadioButton rb206;
    @FXML
    private RadioButton rb186;
    @FXML
    private RadioButton rb226;
    @FXML
    private Label lblMensaje;

    @FXML
    public void btnCalificar(){
        int correctas = 0;
        if (rbAmazonas.isSelected()){
            correctas ++;
        }
        if (rbLeonardodaVinci.isSelected()){
            correctas ++;
        }
        if (rbRusia.isSelected()){
            correctas ++;
        }
        if (rb206.isSelected()){
            correctas ++;
        }

        int incorrectas = 4 - correctas;
        int puntaje = correctas * 5;

        lblMensaje.setText(
                "Correctas: " + correctas + "\nIncorrectas: " + incorrectas
                + "\nPuntaje obtenido: " + puntaje + "/20"
        );
    }
}
