/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases.abstractas.niber.vista;

import clases.abstractas.niber.modelo.Animal;
import clases.abstractas.niber.modelo.Gato;
import clases.abstractas.niber.modelo.Perro;

/**
 *
 * @author ASUS
 */
public class Main {

    public static void main(String[] args) {

        Animal[] animales = {
            new Perro("Firulais"),
            new Gato("Michi"),
        };

        for (Animal a : animales) {
            a.presentarse();
            a.hacerSonido();
            System.out.println("-----");
        }
    }
}