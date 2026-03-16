/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Controlador;

/**
 *
 * @author felip
 */
import Modelo.Nota;
import Vista.VistaNota;


public class controlador {

    public static void main(String[] args) throws Exception {

        Nota nota = new Nota();
        VistaNota vista = new VistaNota();

        System.out.print("Ingrese la nota (0 a 10): ");

        int valor = vista.pedirNota();
        nota.setNota(valor);

        String resultado = nota.clasificarNota();
        vista.mostrarResultado(resultado);
    }
}
