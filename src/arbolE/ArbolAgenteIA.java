/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbolE;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;
import java.util.StringTokenizer;
import javax.swing.JColorChooser;
import javax.swing.JOptionPane;

/**
 *
 * @author asahe
 */
public class ArbolAgenteIA {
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
    
    // NUEVO: ArrayList para almacenar los valores de los tokens
    ArrayList<String> tokensEncontrados; // NUEVO

    // VARIABLES
    private float anchoLineas = 1.0f;
    private Color colorLineas = Color.BLACK;
    private float anchoNodos = 1.0f;
    private Color colorNodos = new Color(173, 216, 230);
    
    public ArbolAgenteIA(){
        reglasEjecutadas = new ArrayList<String>();
        tablaSimbolos = new HashMap();
        erroresSemanticos = new HashMap();
        producciones = new HashMap();
        tokensEncontrados = new ArrayList<String>(); // NUEVO

        ArbolNodo = new Stack<Nodo>();
        caracter = new Stack<String>();

        paso=0;
        
        // LLAMADA AL MÉTODO 
        solicitarConfiguracionGrafica();
        
        emu86 = "; NAVARRO RAMIREZ GERSON ASAHEL \n" +
                ".MODEL SMALL\n" + 
                ".STACK \n" + 
                ".DATA \n";
    }
    public String emu86;
    
    // MÉTODO
    private void solicitarConfiguracionGrafica() {
        try {
            // Punto a: Solicitar ancho y color de líneas
            String strAnchoL = JOptionPane.showInputDialog(null, 
                "Ingrese el ancho de las líneas:", 
                "Configuración de Líneas", 
                JOptionPane.QUESTION_MESSAGE);
            if (strAnchoL != null && !strAnchoL.isEmpty()) {
                this.anchoLineas = Float.parseFloat(strAnchoL);
            }
            
            Color cl = JColorChooser.showDialog(null, 
                "Seleccione el color de las líneas", 
                this.colorLineas);
            if (cl != null) {
                this.colorLineas = cl;
            }

            // Punto b: Solicitar ancho y color de nodos
            String strAnchoN = JOptionPane.showInputDialog(null, 
                "Ingrese el grosor del borde de los nodos:", 
                "Configuración de Nodos", 
                JOptionPane.QUESTION_MESSAGE);
            if (strAnchoN != null && !strAnchoN.isEmpty()) {
                this.anchoNodos = Float.parseFloat(strAnchoN);
            }
            
            Color cn = JColorChooser.showDialog(null, 
                "Seleccione el color de relleno de los nodos", 
                this.colorNodos);
            if (cn != null) {
                this.colorNodos = cn;
            }
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, 
                "Error en el formato numérico ingresado. Se usarán valores por defecto.", 
                "Aviso", 
                JOptionPane.WARNING_MESSAGE);
        }
    }
    
    // =========================================================================
    // GETTERS PARA ACCEDER A LA CONFIGURACIÓN DESDE OTRAS CLASES
    // =========================================================================
    public float getAnchoLineas() {
        return anchoLineas;
    }

    public Color getColorLineas() {
        return colorLineas;
    }

    public float getAnchoNodos() {
        return anchoNodos;
    }

    public Color getColorNodos() {
        return colorNodos;
    }
    
    // SETTERS PARA MODIFICAR LA CONFIGURACIÓN DESPUÉS DE LA CREACIÓN
    public void setAnchoLineas(float anchoLineas) {
        this.anchoLineas = anchoLineas;
    }

    public void setColorLineas(Color colorLineas) {
        this.colorLineas = colorLineas;
    }

    public void setAnchoNodos(float anchoNodos) {
        this.anchoNodos = anchoNodos;
    }

    public void setColorNodos(Color colorNodos) {
        this.colorNodos = colorNodos;
    }
    
    // =========================================================================
    // MÉTODOS NUEVOS PARA SOLICITAR VALORES DE TOKENS
    // =========================================================================
    
    /**
     * 1. Solicita el valor para un token que sea letra o cadena
     */
    private String solicitarValorToken(String token) {
        String valor = JOptionPane.showInputDialog(null, 
            "Ingrese el valor para la variable '" + token + "':", 
            "Valor de Variable", 
            JOptionPane.QUESTION_MESSAGE);
        
        if (valor == null || valor.isEmpty()) {
            valor = "0"; // Valor por defecto si no ingresa nada
        }
        return valor;
    }
    
    /**
     * 2. Inserta el token y su valor en la tabla de símbolos
     */
    public void insertarEnTablaSimbolos(String token, String valor) {
        if (!tablaSimbolos.containsKey(token)) {
            tablaSimbolos.put(token, valor);
            System.out.println("Insertado en tabla: " + token + " = " + valor);
        } else {
            System.out.println("El token '" + token + "' ya existe en la tabla con valor: " + tablaSimbolos.get(token));
        }
    }
    
    /**
     * Obtiene la tabla de símbolos como String para mostrarla
     */
    public String getTablaSimbolos() {
        if (tablaSimbolos.isEmpty()) {
            return "Tabla de símbolos vacía.\n";
        }
       
        String resultado = "TABLA DE SiMBOLOS \n";
        resultado += "-------------------------\n";
        resultado += "| TOKEN    | VALOR     |\n";
        resultado += "-------------------------\n";
        
        for (String key : tablaSimbolos.keySet()) {
            resultado += "| " + String.format("%-8s", key) + " | " + 
                         String.format("%-9s", tablaSimbolos.get(key)) + " |\n";
        }
        resultado += "-------------------------\n";
        return resultado;
    }
    
    // =========================================================================
    // MÉTODOS EXISTENTES MODIFICADOS
    // =========================================================================
    
    public void agregarValex(String lexema, String valor){
        // Este método ahora usa la nueva funcionalidad
        insertarEnTablaSimbolos(lexema, valor);
    }
    
    public String getReglasEjecutadas(){
        String reglasE = "";
        
        // Mostrar tabla de símbolos primero
        reglasE += "=== REGLAS EJECUTADAS ===\n";
        reglasE += getTablaSimbolos();
        reglasE += "\n--- REGLAS SEMÁNTICAS ---\n";
        
        for(int i = 0; i< reglasEjecutadas.size();i++){
            System.out.println("Reglas ejecutadas "+ reglasEjecutadas.get(i));
            reglasE += reglasEjecutadas.get(i)+"\n";
        }
        
        // Mostrar la tabla de símbolos en consola
        System.out.println(getTablaSimbolos());
        
        return reglasE;
    }
    
    public String regresarValex(String lexema){
        return this.tablaSimbolos.get(lexema);
    }
    
    public void guardar(){// permite contruir el arbol
        if(ArbolNodo.size() < 2 || caracter.empty()) return;
        paso++;
        String r = "r" + paso;
        
        
        Nodo derecho = (Nodo) ArbolNodo.pop();
        Nodo izquierdo = (Nodo) ArbolNodo.pop();
        String operador = caracter.pop();

        ArbolNodo.push(new Nodo(derecho, operador, izquierdo));
        
        if (operador.equals("*")) {
            String reglaE = "E.nodo = new Nodo(" + operador + ",E1.nodo,T.nodo)";
            reglasEjecutadas.add("p"+paso+" "+reglaE);
        }
        if (operador.equals("/")) {
            String reglaE= "E.Nodo = new Nodo(/,E1.nodo,T.nodo)";
            reglasEjecutadas.add("p"+paso+" "+reglaE);
        }
        if (operador.equals("+")) {
            String reglaE= "E.Nodo = new Nodo(+,E1.nodo,T.nodo)";
            reglasEjecutadas.add("p"+paso+" "+reglaE);
        }
        if (operador.equals("-")) {
            String reglaE= "E.Nodo = new Nodo(-,E1.nodo,T.nodo)";
            reglasEjecutadas.add("p"+paso+" "+reglaE);
        }
    }
    
    public Nodo crear(String expresion){
        //1. considerar la expresion con un conjunto de tokens
        StringTokenizer tokenizar;
        String token;
        
        paso=0;
        tokensEncontrados.clear(); // Limpiar tokens anteriores
        
        //2. separacion de tokens de la expresion
        tokenizar = new StringTokenizer(expresion, espacios + aritmeticos, true);
        
        //3. mientras existen tokens
        while(tokenizar.hasMoreTokens()) {
            token = tokenizar.nextToken();
            if (espacios.contains(token)) continue; // Es un espacio
            
            if (aritmeticos.indexOf(token) < 0) {
                // Si no es un operador (es un ID o Número) - NUEVA FUNCIONALIDAD
                Nodo nuevoNodo = new Nodo(token);
                ArbolNodo.push(nuevoNodo);
                paso++;
                String regla = "T.nodo = new Hoja(id<" + token + ">,id.entrada_" + token + ")";
                reglasEjecutadas.add("p" + paso + " " + regla);
                
          
                // NUEVO: Verificar si es una variable (letra) y solicitar valor
                if (esVariable(token)) {
                    // 1. Solicitar valor para el token
                    String valor = solicitarValorToken(token);
                    
                    // 2. Insertar en la tabla de símbolos
                    insertarEnTablaSimbolos(token, valor);
                    
                    // 3. Asignar el valor al nodo
                    nuevoNodo.setValor(valor);
                    
                    // Agregar a la lista de tokens encontrados
                    tokensEncontrados.add(token);
                } else {
                    // Es un número, insertarlo también en la tabla
                    insertarEnTablaSimbolos(token, token);
                    // Asignar el valor al nodo
                    nuevoNodo.setValor(token);
                }
                String valorParaEmu86 = regresarValex(token);
                emu86 += token + " dw " + valorParaEmu86 + "\n";
            } else if (token.equals("(")) {
                caracter.push(token);
            } else if (token.equals(")")) {
                while (!caracter.empty() && !caracter.peek().equals("(")) {
                    guardar();
                }
                if (!caracter.empty()) caracter.pop(); // Quita el "("
            } else { // Es un operador (+, -, *, /, ^, =)
                while (!caracter.empty() && !caracter.peek().equals("(")) {
                    if (obtenerPrioridad(caracter.peek()) >= obtenerPrioridad(token)) {
                        guardar();
                    } else {
                        break;
                    }
                }
                caracter.push(token);
            }
        }
        
        // Procesar operadores restantes
        while(!caracter.empty()){
            if (caracter.peek().equals("(")) {
                caracter.pop();
            } else {
                guardar();
                raiz = (Nodo) ArbolNodo.peek();
            }
        }
        
        // Mostrar tabla de símbolos al finalizar
        System.out.println("=== FIN DE ANÁLISIS ===");
        System.out.println(getTablaSimbolos());
        System.out.println("Tokens encontrados: " + tokensEncontrados);
        
        // Sintetizar valores en nodos internos
        sintetizar(raiz);
        
        return raiz;
    }
    
    /**
     * Verifica si un token es una variable (letra o cadena)
     */
    private boolean esVariable(String token) {
        if (token == null || token.isEmpty()) return false;
        
        // Verifica si el primer carácter es una letra
        char primerCaracter = token.charAt(0);
        return Character.isLetter(primerCaracter);
    }
    
    private int obtenerPrioridad(String operador){
        switch(operador){
            case "^": return 3;
            case "*": case "/": return 2;
            case "+": case "-": return 1;
            case "=": return 0;
            default: return -1;
        }
    }
    
    private void sintetizar(Nodo nodo) {
        if (nodo == null) return;
        
        // Si es nodo hoja, ya tiene valor asignado
        if (nodo.getIzquierdo() == null && nodo.getDerecho() == null) return;
        
        // Sintetizar hijos primero
        sintetizar(nodo.getIzquierdo());
        sintetizar(nodo.getDerecho());
        
        // Obtener valores de los hijos
        String valIzq = nodo.getIzquierdo().getValor();
        String valDer = nodo.getDerecho().getValor();
        
        try {
            double izq = Double.parseDouble(valIzq);
            double der = Double.parseDouble(valDer);
            double resultado = 0;
            
            switch (nodo.getDato()) {
                case "+": resultado = izq + der; break;
                case "-": resultado = izq - der; break;
                case "*": resultado = izq * der; break;
                case "/": resultado = der != 0 ? izq / der : 0; break;
                case "^": resultado = Math.pow(izq, der); break;
            }
            
            // Si es entero, mostrar sin decimales
            if (resultado == (long) resultado) {
                nodo.setValor(String.valueOf((long) resultado));
            } else {
                nodo.setValor(String.valueOf(resultado));
            }
        } catch (NumberFormatException e) {
            // Si no se puede parsear, dejar vacío
            nodo.setValor("");
        }
    }
}