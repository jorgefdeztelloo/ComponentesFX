package com.mycompany.componentesfx;

import org.junit.jupiter.api.Test;
import org.netbeans.jemmy.operators.JFrameOperator;
import javax.swing.JFrame;

public class PruebaJemmy {
    
    @Test
    public void testJFrameSimple() throws Exception {
        JFrame frame = new JFrame("MiVentana");
        frame.setSize(300, 200);
        frame.setVisible(true);
        
        JFrameOperator ventana = new JFrameOperator("MiVentana");
        System.out.println("Ventana encontrada: " + ventana.getTitle());
        
        frame.dispose();
    }
}