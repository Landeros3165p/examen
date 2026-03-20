package utez.edu.mx.examen;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.Scene;

public class HelloController {

    @FXML
    public Label lblNumero1;
    @FXML
    public Label lblNumero2;
    @FXML
    public TextField txtNumero1;
    @FXML
    public TextField txtNumero2;
    @FXML
    public TextField txtArea;

    @FXML
    protected void onMCirculoClick() {

            double radio = Double.parseDouble(txtNumero1.getText());

            if (radio == 0) {
                txtArea.setText("Error: cero no es aceptado");
                return;
            }

            double resultado = 3.1416 * radio * radio;

            txtArea.setText("Área del círculo: " + resultado);


    }

    @FXML
    protected void onMRectanguloClick() {

            double base = Double.parseDouble(txtNumero1.getText());
            double altura = Double.parseDouble(txtNumero2.getText());

            if (base == 0 || altura == 0) {
                txtArea.setText("Error: cero no es aceptado");
                return;
            }

            double resultado = base * altura;

            txtArea.setText("Área del rectángulo: " + resultado);


    }

    @FXML
    protected void onMCuadradoClick() {

            double lado = Double.parseDouble(txtNumero1.getText());

            if (lado == 0) {
                txtArea.setText("Error: cero no es aceptado");
                return;
            }

            double resultado = lado * lado;

            txtArea.setText("Área del cuadrado: " + resultado);



    }
}