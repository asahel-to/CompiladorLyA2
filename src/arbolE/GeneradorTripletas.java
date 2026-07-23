/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbolE;

import java.util.ArrayList;

/**
 *
 * @author gandh
 */
public class GeneradorTripletas {
    private ArrayList<Tripleta> lista;
    private int indice;

    public GeneradorTripletas() {
        lista = new ArrayList<>();
        indice = 0;
    }

    public ArrayList<Tripleta> generar(Nodo raiz) {

        recorrer(raiz);

        return lista;
    }

    private String recorrer(Nodo nodo) {

        if (nodo == null)
            return "";

        // Nodo hoja
        if (nodo.getIzquierdo() == null && nodo.getDerecho() == null) {
            return nodo.getDato();
        }

        String izq = recorrer(nodo.getIzquierdo());
        String der = recorrer(nodo.getDerecho());

        lista.add(new Tripleta(
                indice,
                nodo.getDato(),
                izq,
                der
        ));

        String referencia = "(" + indice + ")";
        indice++;

        return referencia;
    }

}
