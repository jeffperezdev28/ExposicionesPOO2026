/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author ASUS
 */
public abstract class MetodoPago implements Validable {
    protected String titular;
    protected double monto;

    public MetodoPago(String titular, double monto) {
        this.titular = titular;
        this.monto = monto;
    }

    public void mostrarRecibo() {
        System.out.println("Recibo a nombre de: " + titular + " | Total: $" + monto);
    }

    public abstract void procesarPago();
}