/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases.abstractas.john.modelo;

/**
 *
 * @author ASUS
 */
public class Docente extends Empleado {
    private final double sueldoBase;

    public Docente(String nombre, double sueldoBase) {
        super(nombre);
        this.sueldoBase = sueldoBase;
    }

    @Override
    public double salario() {
        return sueldoBase;
    }
}
