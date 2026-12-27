package interfaces.marlon.vista;


import interfaces.marlon.modelo.Circulo;
import interfaces.marlon.modelo.Rombo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class Main {
    public static void main(String[] args) {
        Circulo cir = new Circulo(10);
        Rombo rom = new Rombo(9, 5, 4);
        
        System.out.println("RESULTADOS CIRCULO");
        System.out.println("El Diametro es: " + cir.getDiametro());
        System.out.println("El Perimetro es: " + cir.calculOPerimetro());
        System.out.println("El Area es: " + cir.calculoArea());
        
        System.out.println("");
        System.out.println("=================================================");
        System.out.println("RESULTADOS ROMBO");
        System.out.println("El Perimetro es: " + rom.calculOPerimetro());
        System.out.println("El Area es: " + rom.calculoArea());
    }
}