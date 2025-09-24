package com.gaizkaFrost;

import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

/**
 * Controlador para manejar los sliders RGB y actualizar el color del rectángulo.
 */
public class ControladorRGB {

    @FXML
    private Slider sliderR;

    @FXML
    private Slider sliderG;

    @FXML
    private Slider sliderB;

    @FXML
    private Rectangle colorBox;

    /**
     * Metodo de inicialización que se ejecuta al cargar el FXML.
     * Configura listeners en los sliders para cambiar el color dinámicamente.
     */
    @FXML
    private void initialize() {
        sliderR.valueProperty().addListener((obs, oldVal, newVal) -> updateColor());
        sliderG.valueProperty().addListener((obs, oldVal, newVal) -> updateColor());
        sliderB.valueProperty().addListener((obs, oldVal, newVal) -> updateColor());

        updateColor(); // Inicializa el color al inicio
    }

    /**
     * Actualiza el color del rectángulo en función de los valores RGB de los sliders.
     */
    private void updateColor() {
        int r = (int) sliderR.getValue();
        int g = (int) sliderG.getValue();
        int b = (int) sliderB.getValue();

        colorBox.setFill(Color.rgb(r, g, b));
    }
}
