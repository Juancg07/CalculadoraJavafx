
package org.example;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class MenuController {

    @FXML
    private TextField pantalla;

    private double numero1 = 0;
    private String operacion = "";
    private boolean nuevoNumero = true;

    @FXML
    private void introducirNumero(javafx.event.ActionEvent evento) {
        Button boton = (Button) evento.getSource();
        String numero = boton.getText();

        if (nuevoNumero) {
            pantalla.setText("");
            nuevoNumero = false;
        }

        if (numero.equals(".") ) {
            numero = ".";
            if (pantalla.getText().contains(".")) {
                return;
            }
        }

        pantalla.appendText(numero);
    }

    @FXML
    private void seleccionarOperacion(javafx.event.ActionEvent evento) {
        Button boton = (Button) evento.getSource();

        try {
            numero1 = Double.parseDouble(pantalla.getText());
            operacion = boton.getText();
            nuevoNumero = true;
        } catch (NumberFormatException e) {
            pantalla.setText("Error");
            nuevoNumero = true;
        }
    }


    @FXML
    private void calcular() {
        try {
            double numero2 = Double.parseDouble(
                    pantalla.getText().replace(",", ".")
            );

            double resultado = 0;

            switch (operacion) {
                case "+":
                    resultado = numero1 + numero2;
                    break;

                case "-":
                case "−":
                    resultado = numero1 - numero2;
                    break;

                case "×":
                case "*":
                    resultado = numero1 * numero2;
                    break;

                case "÷":
                case "/":
                    if (numero2 == 0) {
                        pantalla.setText("Error");
                        nuevoNumero = true;
                        return;
                    }
                    resultado = numero1 / numero2;
                    break;

                default:
                    return;
            }

            if (resultado == (long) resultado) {
                pantalla.setText(String.valueOf((long) resultado));
            } else {
                pantalla.setText(
                        String.valueOf(resultado).replace(",", ".")
                );
            }

            nuevoNumero = true;
            operacion = "";

        } catch (NumberFormatException e) {
            pantalla.setText("Error");
            nuevoNumero = true;
        }
    }

    @FXML
    private void borrar() {
        pantalla.setText("0");
        numero1 = 0;
        operacion = "";
        nuevoNumero = true;
    }

    @FXML
    private void borrarUltimo() {
        String texto = pantalla.getText();

        if (texto != null && !texto.isEmpty()) {
            pantalla.setText(texto.substring(0, texto.length() - 1));

            if (pantalla.getText().isEmpty()) {
                pantalla.setText("0");
                nuevoNumero = true;
            }
        }
    }
}
