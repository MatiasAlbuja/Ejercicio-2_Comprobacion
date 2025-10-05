package com.example.demo;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;

public class HelloController {
    public Button btnComprobar;
    public TextArea txtCodigo;
    public Label lblResultados;
    public Label lblCantidad;
    @FXML
    Pila pila = new Pila();
    public void initialize(){
        btnComprobar.setOnAction( event ->  onHelloButtonClick());
    }

    @FXML
    protected void onHelloButtonClick(){
        try {
            String codigo = txtCodigo.getText();
            if (pila.balanceo(codigo)) {
                lblResultados.setText("Balanceado");
                lblCantidad.setText("() = " + pila.contadorPa + "[] = " + pila.contadorCor + "{} = "+ pila.contadorLla);
            } else  {
                lblResultados.setText("No esta balanceado");
            }
        } catch (Exception ex) {
            lblResultados.setText(ex.getMessage());
        }

    }
}
