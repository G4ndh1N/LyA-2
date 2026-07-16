/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbolE;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;
import java.util.StringTokenizer;
import javax.swing.JOptionPane;

/**
 *
 * @author gandh
 */
public class ArbolIA {
    //Atributos 
    Stack<Nodo> arbolNodo;
    Stack<String> caracter;
    
    //Identificar entre OPERADOR Y OPERANDOS    
    final String espacios = "\t";
    final String aritmeticos = "+-*()^=/";
    final String variables = "abcdefghijklmnopqrstuvwxyz";
    String r;
    
    private Nodo raiz;
    // 30 JUNIO 2026
    String[] temporales = {"T1", "T2", "T3", "T4", "T5"}; 
    
    String valor;
    public String emu86; 
    
    ArrayList<String[]> tripletas;
    
    HashMap <String, String> tablaSimbolos;
    HashMap <String, String> erroresSemanticos;
    HashMap <String, String> producciones;
    int paso;
    
    //1RO DE JULIO
    ArrayList <String> reglasEjecutadas;      
    
    //Constructor
    public ArbolIA(){
        emu86 = "; ISAIS NAVA GANDHI ANTONIO \n" +
                ".MODEL SMALL\n" + 
                ".STACK \n" + 
                ".DATA \n";
        
        reglasEjecutadas = new ArrayList<String>();
        tablaSimbolos = new HashMap();
        erroresSemanticos = new HashMap();
        producciones = new HashMap();
        
        arbolNodo = new Stack<Nodo>();
        caracter = new Stack<String>();
        
        r="";
        paso = 0;
        
        tripletas = new ArrayList<String[]>();
    } //CONSTRUCTOR
    
    public ArrayList<String[]> getTripletas(){
        return tripletas;
    }
    
    //**** REGLAS EJECUTADAS 
    public String getReglasEjecutadas(){
        String reglasE = "";
        
        System.out.println("Tabla de Simbolos \n" + tablaSimbolos);
        
        for(int i=0; i<reglasEjecutadas.size(); i++){
            System.out.println("Reglas ejecutadas " + reglasEjecutadas.get(i));
            reglasE += reglasEjecutadas.get(i) + "\n";
            
        }
        return reglasE;
    }//getReglasEjecutadas
    
    public void agregaValex(String lexema, String valor){
        
    }//agregaValex - Analisis semantico
    
    public String regresaValex(String lexema){
        return this.tablaSimbolos.get(lexema);
    }//regresaValex
    
    private int obtenerPrioridad(String operador){
        switch (operador) {
            case "^":
                return 3;
            case "*": case "/":
                return 2;
            case "+": case "-":
                return 1;
            case "=":
                return 0;
            default:
                return -1;
        }
    }
   
    public void guardar(){ //Permite construir el árbol
        if (arbolNodo.size() < 2 || caracter.empty()) return;
        
        paso++;
        
        r = "r" + paso;
        
        Nodo derecho = arbolNodo.pop();
        Nodo izquierdo = arbolNodo.pop();
        String operador = caracter.pop();
        
        //Reconstruccion del subarbol
        arbolNodo.push(new Nodo(derecho, operador, izquierdo));
        
        String reglaE = "E.nodo = new nodo (" + operador + ", E1.nodo,T.nodo)";
        reglasEjecutadas.add("p" + paso + " " + reglaE);
       
    }//guardar
    
    public HashMap<String, String> getTablaSimbolos() {
        return tablaSimbolos;
    }

    
    //METODOS DEL ARBOL
    public Nodo crear(String expresion){
        StringTokenizer tokenizer;
        String token;
        paso=0;
        r = "";
        tokenizer = new StringTokenizer(expresion, espacios + aritmeticos + "/", true);
        
        //3. Mientras existan tokens
        while(tokenizer.hasMoreTokens()){
            
            //4. Omitir espacios en blanco
            token = tokenizer.nextToken();
            System.out.println(" Token " + token);
            
            if(espacios.contains(token)) continue; //OPTIMIZAR
            
            if(aritmeticos.indexOf(token) < 0){ //OPTIMIZAR
                //6. Extraer de la pila los terminos que estaban 
                arbolNodo.push(new Nodo(token));
                paso++;
                String regla = "T.nodo = new Hoja(id<"+token+">, id.entrada_"+token+")";
                reglasEjecutadas.add("p"+paso+ " " + regla);
                
                valor = JOptionPane.showInputDialog("Introduce el valor del token " + token + ": ");
                tablaSimbolos.put(token, valor);
                
                emu86 += token + " dw " + valor + "\n";
                
                
                //insertaSimbolos(token);
            
            }else if(token.equals("(")) caracter.push(token);

            else if (token.equals(")")){
                while (!caracter.empty() && !caracter.peek().equals("(")) guardar();
                
                if(!caracter.empty()) caracter.pop();
            
            }else{
                while(!caracter.empty() && !caracter.peek().equals("(")) {
                    
                    if(obtenerPrioridad(caracter.peek()) >= obtenerPrioridad(token)) guardar();
                        else break;
                }
                
                caracter.push(token);
            }
            
        }
        
        while(!caracter.empty()){
            
            if(caracter.peek().equals("(")) //EL CARACTER TIENE SIMBOLO DE APERTURA
                caracter.pop();
            else{
                guardar(); //AQUI SE INSERTAN LOS OPERADORES
                raiz = (Nodo) arbolNodo.peek();
            }//IF y ELSE
            
        }// WHILE !CARACTER.EMPTY
        return raiz;
    }
    
    public Nodo convertirAGAD(Nodo raizAST) {
        HashMap<String, Nodo> tabla = new HashMap<>();
        return convertir(raizAST, tabla);
    }

    private Nodo convertir(Nodo n, HashMap<String, Nodo> tabla) {
        if (n == null) return null;

        if (n.getIzquierdo() == null && n.getDerecho() == null) {
            String clave = "HOJA#" + n.getDato();
            Nodo existente = tabla.get(clave);
            if (existente != null) return existente; // reutiliza
            tabla.put(clave, n);
            return n;
        }

        // Procesar hijos primero (post-orden): así al llegar al padre
        // ya sabemos si los hijos son nodos compartidos o no.
        Nodo izqNuevo = convertir(n.getIzquierdo(), tabla);
        Nodo derNuevo = convertir(n.getDerecho(), tabla);

        // Reasignar hijos (puede que ahora apunten a nodos ya existentes)
        n.setIzquierdo(izqNuevo);
        n.setDerecho(derNuevo);

        String clave = n.getDato() + "#" 
                     + System.identityHashCode(izqNuevo) + "#" 
                     + System.identityHashCode(derNuevo);

        Nodo existente = tabla.get(clave);
        if (existente != null) return existente; 

        tabla.put(clave, n);
        return n;
    }
}
