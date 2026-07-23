/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbolE;

/**
 *
 * @author gandh
 */
public class Tripleta {
    private int indice;
    private String operacion;
    private String arg1;
    private String arg2;

    public Tripleta(int indice, String operacion, String arg1, String arg2) {
        this.indice = indice;
        this.operacion = operacion;
        this.arg1 = arg1;
        this.arg2 = arg2;
    }

    public int getIndice() {
        return indice;
    }

    public String getOperacion() {
        return operacion;
    }

    public String getArg1() {
        return arg1;
    }

    public String getArg2() {
        return arg2;
    }

    public void setIndice(int indice) {
        this.indice = indice;
    }

    public void setOperacion(String operacion) {
        this.operacion = operacion;
    }

    public void setArg1(String arg1) {
        this.arg1 = arg1;
    }

    public void setArg2(String arg2) {
        this.arg2 = arg2;
    }
}
