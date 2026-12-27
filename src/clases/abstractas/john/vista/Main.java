/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases.abstractas.john.vista;

import clases.abstractas.john.modelo.Docente;
import clases.abstractas.john.modelo.Empleado;

/**
 *
 * @author ASUS
 */
public class Main {
    public static void main(String[] args) {
        Empleado docente = new Docente("Ana", 1200);
        docente.mostrar();
    }
}