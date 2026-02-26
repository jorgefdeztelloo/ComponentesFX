/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.componentesfx;

import javafx.scene.control.Button;

/**
 * Botón que cambia de texto y color al ser pulsado.
 * @author Jorge
 */
public class Boton1 extends Button {
    
    /**
     * Crea un botón que al pulsarlo cambia su texto a "Botón pulsado"
     * y su color de fondo a azul con texto blanco.
     * @param texto Texto inicial del botón
     */
    public Boton1(String texto) {
        super(texto);

        setOnAction(e -> {
            setText("Botón pulsado");
            setStyle("-fx-background-color: blue; -fx-text-fill: white;");
        });
    }
}