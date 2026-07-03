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
 * @author gandh
 */
public class ArbolGandhi {
    //Atributos 
    Stack<Nodo> arbolNodo;
    Stack<String> caracter;
    
    //Identificar entre OPERADOR Y OPERANDOS    
    final String espacios = "\t";
    final String aritmeticos = "+-*()^=^/";
    final String variables = "abcdefghijklmnopqrstuvwxyz";
    
    private Nodo raiz;
    // 30 JUNIO 2026
    String[] temporales = {"T1", "T2", "T3", "T4", "T5"}; 
    
    HashMap <String, String> tablaSimbolos;
    HashMap <String, String> erroresSemanticos;
    HashMap <String, String> producciones;
    int paso;
    
    //1RO DE JULIO
    ArrayList <String> reglasEjecutadas;      
    
    //Constructor
    public ArbolGandhi(){
        reglasEjecutadas = new ArrayList<String>();
        tablaSimbolos = new HashMap();
        erroresSemanticos = new HashMap();
        producciones = new HashMap();
        
        arbolNodo = new Stack<Nodo>();
        caracter = new Stack<String>();
        
        paso = 0;
    } //CONSTRUCTOR
    
    //**** REGLAS EJECUTADAS 
    public String getReglasEjecutadas(){
        String reglasE = "";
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

    public void guardar(){ //Permite construir el árbol
        paso++;
        
        Nodo izquierdo = arbolNodo.pop();
        Nodo derecho = arbolNodo.pop();
        
        String operador = caracter.peek();
        //INVESTIGAR que hace peek: 
                //Obtiene el elemento 
                //que está en la cima de la pila (el último que entró) 
                //sin sacarlo de la misma. 
        
        arbolNodo.push(new Nodo(derecho, caracter.pop(), izquierdo));
        
        if(operador.equals("+")){
            reglasEjecutadas.add("p" + paso + " " + "E.nodo = new Nodo(+, E1.nodo,T.nodo)");
        }//El operador es +
        
        if(operador.equals("*")){
            reglasEjecutadas.add("p"+paso+" "+"E.nodo = new Nodo(*, E1.nodo, T.nodo)");
        }// Es el operador *
        
        if(operador.equals("-")){
            reglasEjecutadas.add("p" + paso + " " + "E.nodo = new Nodo(-, E1.nodo,T.nodo)");
        }//El operador es -
    }//guardar

    
    //METODOS DEL ARBOL
    public Nodo crear(String expresion){
        //1. Considerar la expresion como un conjunto de tokens 
        StringTokenizer tokenizer;
        //StringTokenizer: divide una cadena de texto en partes más pequeñas llamadas tokens.
        String token;
        
        //0. Inicializar valores para varias ejecuciones
        paso=0;
        
        //2. Separacion de tokens de la expresion 
        tokenizer = new StringTokenizer(expresion, espacios+aritmeticos, true);
        
        //3. Mientras existan tokens
        while(tokenizer.hasMoreTokens()){
            
            //4. Omitir espacios en blanco
            token = tokenizer.nextToken();
            System.out.println(" Token " + token);
            
            if(espacios.contains(token)){ //OPTIMIZAR
                //5. Trata de un identificador 
                System.out.println("Omitiendo espacios...");
            }else if(!aritmeticos.contains(token)){ //OPTIMIZAR
                //6. Extraer de la pila los terminos que estaban 
                arbolNodo.push(new Nodo(token));
                paso++;
                reglasEjecutadas.add("p"+paso+""+"T.nodo = new Hoja(id<"+token+">, id.entrada_"+token+")");
                
                }else if(token.equals(")")){

                    //7.  Trata tokens que no son parentesis
                    while(!caracter.empty() && !caracter.peek().equals("("))
                        guardar();
                        caracter.pop();
                }else{

                    if(!token.equals("(") && !caracter.empty()){
                        String exa = caracter.peek();

                        while(!exa.equals("(") && !caracter.empty() && aritmeticos.indexOf(exa) >= aritmeticos.indexOf(token)){
                            guardar();

                                if(!caracter.empty())
                                  exa = caracter.peek(); 

                            }//WHILE !EXA

                        }//IF TOKEN
                        //8. Guardar el token
                        caracter.push(token);
                    }//ELSE
            
        }//WHILE
        while(!caracter.empty()){
            
            if(caracter.peek().equals("(")) //EL CARACTER TIENE SIMBOLO DE APERTURA
                caracter.pop();
            else{
                guardar(); //AQUI SE INSERTAN LOS OPERADORES
                raiz = arbolNodo.peek();
            }//IF y ELSE
            
        }// WHILE !CARACTER.EMPTY
        return raiz;
    }//CREAR
}
