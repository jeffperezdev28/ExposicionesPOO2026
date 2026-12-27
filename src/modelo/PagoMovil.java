/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ASUS
 */
public class PagoMovil extends MetodoPago {
    private String numeroCelular;

    public PagoMovil(String titular, double monto, String numeroCelular) {
        super(titular, monto);
        this.numeroCelular = numeroCelular;
    }

    @Override
    public boolean validarDatos() {
        // Regex: empieza con "09" seguido de 8 dígitos (10 números en total)
        return numeroCelular.matches("09\\d{8}");
    }

    @Override
    public void procesarPago() {
        if (validarDatos()) {
            System.out.println("Transferencia Móvil EXITOSA al número " + numeroCelular);
            mostrarRecibo();
        } else {
            System.out.println("ERROR: El celular de " + titular + " es inválido (debe empezar con 09 y tener 10 dígitos).");
        }
    }
}