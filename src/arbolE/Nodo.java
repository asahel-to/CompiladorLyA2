/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbolE;

/**
 *
 * @author asahe
 */
public class Nodo {
    
   // Atributos
  private String dato;
  private Nodo padre;
  private Nodo izquierdo;
  private Nodo derecho;
   private String codigoIntermedio;
   private String lugar; //Para los temporales
   private String valor; //Valor ingresado por el usuario
  
  
  public Nodo(String dato){
    this.dato = dato;
    this.valor = "";
  }// Constructor
  
  public Nodo(Nodo derecho, String dato, Nodo izquierdo){
    this.dato = dato;
    this.padre = null;
    this.izquierdo = izquierdo;
    this.derecho = derecho;
    this.codigoIntermedio = "";
    this.lugar = "";
    this.valor = "";
  }
  
  public String getDato() {
    return dato;
  }

  public void setDato(String dato) {
    this.dato = dato;
  }

  public Nodo getPadre() {
    return padre;
  }

  public void setPadre(Nodo padre) {
    this.padre = padre;
  }

  public Nodo getIzquierdo() {
    return izquierdo;
  }

  public void setIzquierdo(Nodo izquierdo) {
    this.izquierdo = izquierdo;
  }

  public Nodo getDerecho() {
    return derecho;
  }

  public void setDerecho(Nodo derecho) {
    this.derecho = derecho;
  }

  public String getCodigoIntermedio() {
    return codigoIntermedio;
  }

  public void setCodigoIntermedio(String codigoIntermedio) {
    this.codigoIntermedio = codigoIntermedio;
  }

  public String getLugar() {
    return lugar;
  }

  public void setLugar(String lugar) {
    this.lugar = lugar;
  }

  public String getValor() {
    return valor;
  }

  public void setValor(String valor) {
    this.valor = valor;
  }
  

          
}
    
    

