/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diagrama.clases.steven.modelo;

/**
 *
 * @author ASUS
 */
public abstract class Persona {

    // private: solo esta clase lo ve; las hijas lo piden con getNombre()
    private String nombre;

    public Persona(String nombre) {
        this.nombre = nombre; // this = "este objeto"; guarda el dato recibido
    }

    public String getNombre() {
        return nombre;
    }
}