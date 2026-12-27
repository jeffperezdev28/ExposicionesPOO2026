/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diagrama.clases.jefferson.vista;

import diagrama.clases.jefferson.modelo.dependencia.Boligrafo;
import diagrama.clases.jefferson.modelo.dependencia.Persona;

/**
 *
 * @author ASUS
 */
public class MainDependencia {
    public static void main(String[] args) {
        Persona p1 = new Persona("Carlos");
        Boligrafo bic = new Boligrafo("Azul");

        // Uso momentáneo: se pasa solo en este método
        p1.firmarDocumento(bic);
    }
}