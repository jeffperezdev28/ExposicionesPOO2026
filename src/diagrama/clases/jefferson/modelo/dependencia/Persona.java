/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diagrama.clases.jefferson.modelo.dependencia;

/**
 *
 * @author ASUS
 */
public class Persona {
    private String nombre;

    public Persona() {
    }

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    
    public void firmarDocumento(Boligrafo b) {
        System.out.print(this.nombre + " firma el contrato -> ");
        b.escribir("Acepto las condiciones");
    }
}
