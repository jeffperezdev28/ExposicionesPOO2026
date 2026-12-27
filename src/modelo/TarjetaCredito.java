/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ASUS
 */
public class TarjetaCredito extends MetodoPago {
    private String numeroTarjeta;

    public TarjetaCredito(String titular, double monto, String numeroTarjeta) {
        super(titular, monto);
        this.numeroTarjeta = numeroTarjeta;
    }

    @Override
    public boolean validarDatos() {
        // Regex: exactamente 16 dígitos
        return numeroTarjeta.matches("\\d{16}");
    }

    @Override
    public void procesarPago() {
        if (validarDatos()) {
            System.out.println("Pago con Tarjeta APROBADO.");
            mostrarRecibo();
        } else {
            System.out.println("ERROR: La tarjeta de " + titular + " debe tener 16 números.");
        }
    }
}