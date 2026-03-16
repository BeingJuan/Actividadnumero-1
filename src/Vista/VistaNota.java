/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;

/**
 *
 * @author felip
 */

public class VistaNota {

    public int pedirNota() throws Exception {
        byte[] datos = new byte[10];
        System.in.read(datos);
        String texto = new String(datos).trim();
        return Integer.parseInt(texto);
    }

    public void mostrarResultado(String resultado) {
        System.out.println("Resultado: " + resultado);
    }
}
