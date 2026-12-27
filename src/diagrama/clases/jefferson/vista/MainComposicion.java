/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diagrama.clases.jefferson.vista;

import diagrama.clases.jefferson.modelo.composicion.Factura;

/**
 *
 * @author ASUS
 */
public class MainComposicion {
    public static void main(String[] args) {
        
        Factura factura = new Factura(1001, "Teclado", 25.50);
        
        factura.mostrarFactura();
        
        
        
    }
    
}
