/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.componentesfx;

import javafx.scene.control.Button;

/**
 * Botón que muestra en consola el texto del campo cuando se pulsa.
 * @author Jorge
 */
public class BotonText extends Button {
    
    /**
     * Crea un botón que al pulsarlo imprime el contenido del campo de texto.
     * @param texto Texto que muestra el botón
     * @param campoTexto Campo del que se obtiene el texto a imprimir
     */
    public BotonText(String texto, Texto1 campoTexto) {
        super(texto);
        
        setOnAction(e -> {
            System.out.println(campoTexto.getText());
        });
    }
}