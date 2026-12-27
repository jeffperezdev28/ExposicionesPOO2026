/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.MetodoPago;
import modelo.PagoMovil;
import modelo.TarjetaCredito;

/**
 *
 * @author ASUS
 */
public class main {
    public static void main(String[] args) {
        System.out.println("=== PRUEBA DE SISTEMA DE PAGOS ===\n");

        // 1. Caso válido: Tarjeta con 16 números
        MetodoPago pago1 = new TarjetaCredito("Carlos Pérez", 50.00, "1234567812345678");
        pago1.procesarPago();

        System.out.println("-----------------------------------");

        // 2. Caso inválido: Tarjeta con letras o pocos números
        MetodoPago pago2 = new TarjetaCredito("Ana Gómez", 120.00, "1234-ABCD");
        pago2.procesarPago();

        System.out.println("-----------------------------------");

        // 3. Caso válido: Celular empieza con 09 y tiene 10 dígitos
        MetodoPago pago3 = new PagoMovil("Luis Torres", 15.50, "0987654321");
        pago3.procesarPago();

        System.out.println("-----------------------------------");

        // 4. Caso inválido: Celular no empieza con 09
        MetodoPago pago4 = new PagoMovil("María Silva", 30.00, "022345678");
        pago4.procesarPago();
    }
}