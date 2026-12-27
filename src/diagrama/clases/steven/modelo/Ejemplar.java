/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diagrama.clases.steven.modelo;

/**
 *
 * @author ASUS
 */
public class Ejemplar {

    private int numero;                // private: solo se usa dentro de esta clase
    private boolean libre = true;      // true = disponible; todo ejemplar nace libre

    // Sin "public" = visible solo dentro del paquete modelo (en la práctica, Libro)
    Ejemplar(int numero) {
        this.numero = numero;
    }

    public int getNumero() {
        return numero;
    }

    public boolean estaLibre() {
        return libre;
    }

    void setLibre(boolean libre) {     // paquete: solo Prestamo lo cambia
        this.libre = libre;
    }
}