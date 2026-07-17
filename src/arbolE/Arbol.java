/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbolE;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;
import java.util.StringTokenizer;

/**
 *
 * @author asahe
 */
public class Arbol {
    Stack<Nodo> ArbolNodo;
    Stack<String> caracter;
      //identificar entre operador y operando
  final String espacios="\t";
  final String aritmeticos = "+-*()^=/";
  final String variables = "asdfghjklñqwertyuiopzxcvbnm";
  final String opMultiplica = "*";
  private Nodo raiz;  
  //30 de junio 2026
  String[] temporales={"T1","T2","T3","T4","T5"};
  
  HashMap<String,String> tablaSimbolos;
  HashMap<String,String> erroresSemanticos;
  HashMap<String,String> producciones;
  
  int paso;
   // 01/jun/2026
    ArrayList <String> reglasEjecutadas;
  
  public Arbol(){
    reglasEjecutadas = new ArrayList<String>();
    tablaSimbolos = new HashMap();
    erroresSemanticos = new HashMap();
    producciones = new HashMap();

    ArbolNodo = new Stack<Nodo>();
    caracter = new Stack<String>();

    paso=0;
  
  }
  
  //metodos 
  public void agregarValex(String lexema, String valor){
    
  }
  
  public String getReglasEjecutadas(){
   String reglasE = "";
    for(int i = 0; i< reglasEjecutadas.size();i++){
      System.out.println("Reglas ejecutadas "+ reglasEjecutadas.get(i));
      reglasE+=reglasEjecutadas.get(i)+"\n";
    }// For
    return reglasE;
  }
  
  public String regresarValex(String lexema){
      return this.tablaSimbolos.get(lexema);
  }
  
  public void guardar(){// permite contruir el arbol
      paso++;
      
      Nodo izquierdo = (Nodo) ArbolNodo.pop();
      Nodo derecho = (Nodo) ArbolNodo.pop();
      
      String operador = caracter.peek();
      //investigar que hace en peek
      /*
       permite observar el valor de un elemento en una estructura de 
      datos (como una Pila o Cola) o en un flujo de datos (Stream) 
      sin extraerlo ni eliminarlo.
      */
      ArbolNodo.push(new Nodo(derecho, caracter.pop(),izquierdo));
      
      if (operador.equals("*")) {// es el *
          String reglaE= "E.Nodo = new Nodo(*,E1.nodo,T.nodo)";
          reglasEjecutadas.add("p"+paso+" "+reglaE);
      }
      if (operador.equals("/")) {// es el /
          String reglaE= "E.Nodo = new Nodo(/,E1.nodo,T.nodo)";
          reglasEjecutadas.add("p"+paso+" "+reglaE);
      }
      if (operador.equals("+")) {// es el + 
          String reglaE= "E.Nodo = new Nodo(+,E1.nodo,T.nodo)";
          reglasEjecutadas.add("p"+paso+" "+reglaE);
      }
      if (operador.equals("-")) {// es el + 
          String reglaE= "E.Nodo = new Nodo(-,E1.nodo,T.nodo)";
          reglasEjecutadas.add("p"+paso+" "+reglaE);
      }
      
  
  }
  
  public Nodo crear(String expresion){
      //1. considerar la expresion xon un conjunto de tokens
      StringTokenizer  tokenizar;
      String token;
      
      paso=0;
      //2. separacion de tokens de la expresion
     tokenizar = new StringTokenizer(expresion,espacios+aritmeticos,true);
      //3. mientras existen tokens
      while(tokenizar.hasMoreTokens()){
          //4. omitir espacios en blaanco
          token = tokenizar.nextToken();
          System.out.println(" token "+token);
          
          if (espacios.indexOf(token)>0) {
              //5. se trata de un identificador
              System.out.println("se trata de un identificador");
              
          }else if(aritmeticos.indexOf(token)<0){
                     ArbolNodo.push(new Nodo(token));
                     paso++;
                     String regla="T.nodo=new Hoja(id<" +token+">,id.entrada_"+token+")";
                     reglasEjecutadas.add("p"+paso+""+regla);
                }else if(token.equals(")")){
                    while(!caracter.empty()&& !caracter.peek().equals("(")){
                    guardar();
                        
                    }
                    caracter.pop();
                
                }else{
                    if (!token.equals("(")&&!caracter.empty()) {
                        String exa=(String) caracter.peek();
                        while(!exa.equals("(")&&caracter.empty()&&aritmeticos.indexOf(exa)>=aritmeticos.indexOf(token)){
                            guardar();
                            if (!caracter.empty()) {
                                exa= (String) caracter.peek();
                            }//if caracter
                        }//while
                    }//if tpoken
                    caracter.push(token);//guardar el token
                }//if else
          }//while tokenizer -hasMoreTokens
          while(!caracter.empty()){
              if (caracter.peek().equals("(")) {
                  caracter.pop();
              }else{
                  guardar();// se insertan los operadores
                  raiz= (Nodo) ArbolNodo.peek();
              }//if
          }//while caracter.empty
          return raiz;
      }
  }
  

