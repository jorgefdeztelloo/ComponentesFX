package com.mycompany.componentesfx;

import javafx.fxml.FXML;
import javafx.scene.layout.VBox;

/**
 * Controlador de la ventana principal.
 * @author Jorge
 */
public class PrimaryController {

    @FXML private VBox idCaja;
    
    /**
     * Inicializa los componentes al abrir la ventana.
     */
    @FXML
    private void initialize() {
        /**
         * Botón de ejemplo
        */
        Boton1 boton1 = new Boton1("Botón de ejemplo");
        idCaja.getChildren().add(boton1);

        /**
         * Campo de texto
        */
        Texto1 texto1 = new Texto1("Texto de ejemplo");
        idCaja.getChildren().add(texto1);

        /**
         * Botón para imprimir
        */
        BotonText botonText = new BotonText("Imprimir texto", texto1);
        idCaja.getChildren().add(botonText);
    }
}