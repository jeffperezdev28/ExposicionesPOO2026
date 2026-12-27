/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diagrama.clases.steven.modelo;

/**
 *
 * @author ASUS
 */
public class Prestamo implements Renovable { // implements = promete tener renovar()

    private LocalDate fecha; // LocalDate = fecha sin hora (año-mes-día)
    private Socio socio;
    private Ejemplar ejemplar;

    // Sin "public": lo crea el Socio (mismo paquete), nadie más
    Prestamo(Socio socio, Ejemplar ejemplar) {
        this.socio = socio;
        this.ejemplar = ejemplar;
        this.fecha = LocalDate.now().plusDays(7); // hoy + 7 días = fecha de devolución
        ejemplar.setLibre(false);                 // el ejemplar queda prestado
    }

    @Override // avisa que este método cumple lo que pide la interfaz
    public void renovar() {
        fecha = fecha.plusDays(7); // alarga la devolución otros 7 días
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public Socio getSocio() {
        return socio;
    }

    public Ejemplar getEjemplar() {
        return ejemplar;
    }
}