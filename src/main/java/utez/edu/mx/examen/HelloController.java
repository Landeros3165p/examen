package utez.edu.mx.examen;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.Scene;

public class HelloController {
    @FXML
    private Label lblNumero1;
    @FXML
    private  Label lblNumero2;
    @FXML
    private TextField txtNumero1;
    @FXML
    private TextField txtNumero2;
    @FXML
    private TextField txtArea;
    @FXML
    private  Object Circulo;
    @FXML
    private  Object Rectangulo;
    @FXML
    private Object Cuadrado;




    @FXML
    protected void onMCirculoClick() {
       if (lblNumero1.equals("0")||lblNumero2.equals("0")){
           txtArea.setText("Error cero no es aceptado");
           return;
       }
        double resultado;

       double pi= 3.1416;


    }
    @FXML
    protected void onMRectanguloClick() {
        if (lblNumero1.equals("0")||lblNumero2.equals("0")){
            txtArea.setText("Error cero no es aceptado");
            return;
        }
        double resultado;
        txtArea.setText("Welcome to JavaFX Application!");
    }
    @FXML
    protected void onMCuadradoClick() {
        if (lblNumero1.equals("0")||lblNumero2.equals("0")){
            txtArea.setText("Error cero no es aceptado");
            return;
        }
        double resultado;
        txtArea.setText("Welcome to JavaFX Application!");
    }

}
