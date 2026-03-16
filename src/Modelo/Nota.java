/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author felip
 */


public class Nota {

    private int nota;

    public int getNota() {
        return nota;
    }

    public void setNota(int nota) {
        this.nota = nota;
    }

    public String clasificarNota() {
        int n = getNota();

        if (n >= 0 && n <= 4) {
            return "Insuficiente";
        } else if (n <= 6) {
            return "Suficiente";
        } else if (n <= 8) {
            return "Bien";
        } else if (n <= 10) {
            return "Excelente";
        } else {
            return "Nota invalida";
        }
    }
}
    