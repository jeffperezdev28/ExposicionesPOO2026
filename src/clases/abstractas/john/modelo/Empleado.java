/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases.abstractas.john.modelo;

/**
 *
 * @author ASUS
 */
public abstract class Empleado {
    protected final String nombre;

    protected Empleado(String nombre) {
        this.nombre = nombre;
    }

    public abstract double salario();

    public void mostrar() {
        System.out.printf("%s: $%.2f%n", nombre, salario());
    }
}