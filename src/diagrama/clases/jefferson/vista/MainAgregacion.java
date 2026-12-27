/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diagrama.clases.jefferson.vista;

import diagrama.clases.jefferson.modelo.agregacion.Computadora;
import diagrama.clases.jefferson.modelo.agregacion.Periferico;

/**
 *
 * @author ASUS
 */
public class MainAgregacion {
    public static void main(String[] args) {
        // crear los objetos 
        
        Periferico mouse = new Periferico("Mouse óptico");
        
        Computadora pc = new Computadora("HP", mouse);
        
        pc.setPeriferico(null);
        pc.setPeriferico(mouse);
        pc.mostrarEquipo();
    }
    
}
