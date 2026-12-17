/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package examengitM;

/**
 *
 * @author Adrián García Galán
 */
public class CocheRC {

    // atributos de la clase coche teledirigido
    int velocidad;
    String direccion;
    int bateria;

    // constructores
    CocheRC() {
        velocidad = 0;
        direccion = "Recto";
        bateria = 100;
    }

    CocheRC(int velocidad, String direccion, int bateria) {
        this.velocidad = velocidad;
        this.direccion = direccion;
        this.bateria = bateria;
    }
}