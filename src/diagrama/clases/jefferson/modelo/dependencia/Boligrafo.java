/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package diagrama.clases.jefferson.modelo.dependencia;

/**
 *
 * @author ASUS
 */
public class Boligrafo {
    private String colorTinta;

    public Boligrafo() {
    }

    public Boligrafo(String colorTinta) {
        this.colorTinta = colorTinta;
    }

    public String getColorTinta() {
        return colorTinta;
    }

    public void setColorTinta(String colorTinta) {
        this.colorTinta = colorTinta;
    }
    
    public void escribir(String texto) {
        System.out.println("[Tinta " + colorTinta + "]: " + texto);
    }
    

}