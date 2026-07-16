/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package arbolE;

import java.awt.Color;
import java.awt.Desktop;
import java.awt.FlowLayout;
import javax.swing.ImageIcon;
import javax.swing.SwingUtilities;
import java.awt.Image;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.util.ArrayList;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import static javax.swing.JOptionPane.showMessageDialog;
import javax.swing.JTextArea;

/**
 *
 * @author gandh
 */
public class Frameinterfaz extends javax.swing.JFrame {

    /**
     * Creates new form Frameinterfaz
     */
    
    String nPolaca;
    int temp;
    String izquierdo, derecho;
    
    String emuLocal = "";
    
    int Contador;
    
    FrameCuadruplos cuadruplos;
    
    public Frameinterfaz() {
        initComponents();
        
        setLocationRelativeTo(null);
        
        nPolaca = "";
        temp = 0;
        
        
        izquierdo ="";
        derecho="";
        
        SwingUtilities.invokeLater(() -> {
            
            ImageIcon icono = new ImageIcon(
                    getClass().getResource("/img/tec.png"));

            Image imagen = icono.getImage().getScaledInstance(
                    imgTec.getWidth(),
                    imgTec.getHeight(),
                    Image.SCALE_SMOOTH);
            
            imgTec.setIcon(new ImageIcon(imagen));
            
            ImageIcon icono2 = new ImageIcon(
                    getClass().getResource("/img/yo.jpeg"));
           
            Image imagen2 = icono2.getImage().getScaledInstance(
                    imgYo.getWidth(),
                    imgYo.getHeight(),
                    Image.SCALE_SMOOTH);

            imgYo.setIcon(new ImageIcon(imagen2));
            
            ImageIcon icono3 = new ImageIcon(
                    getClass().getResource("/img/logo.png"));
           
            Image imagen3 = icono3.getImage().getScaledInstance(
                    imgLogo.getWidth(),
                    imgLogo.getHeight(),
                    Image.SCALE_SMOOTH);

            imgLogo.setIcon(new ImageIcon(imagen3));
        });
    }
    
    public String generarEmutasm(String emu, int i){
        String nombreArchivo = "e" + i + ".asm";
        try{
            FileWriter escritor = new FileWriter(nombreArchivo);
            escritor.write(emu);
            escritor.close();
            System.out.println("Archivo creado exitosamente");
        }catch (Exception e){
            System.out.println("Ha ocurrido un error al crear el archivo");
            return null;
        }
        return nombreArchivo;
    }
    
    public void sonido(){
        try {
            File sonido = new File("C:\\Users\\gandh\\Documents\\NetBeansProjects\\LA2\\ArbolExpresiones\\src\\arbolE\\notificacion.wav");
            if (sonido.exists()) {
                AudioInputStream audioStream = AudioSystem.getAudioInputStream(sonido);
                Clip clip = AudioSystem.getClip();
                clip.open(audioStream);
                clip.start(); 
            } else {
                showMessageDialog(null, "No se encontró el archivo de sonido.");
            }
        } catch (Exception e) {
                    e.printStackTrace();
                    showMessageDialog(null, "Error al reproducir el sonido.");
        }
    }
    
    public void abrirArchivo(String nombreArchivo){
        try {
            File archivo = new File(nombreArchivo);
            if (archivo.exists()) {
                if (Desktop.isDesktopSupported()) {
                    Desktop.getDesktop().open(archivo);
                } else {
                    System.out.println("Desktop no es soportado en este sistema");
                }
            } else {
                System.out.println("El archivo no existe: " + nombreArchivo);
            }
        } catch (IOException e) {
            System.out.println("Ha ocurrido un error al abrir el archivo");
            e.printStackTrace();
        }
    }
    
    public void intermedio(Nodo n){
        if(n != null){
            intermedio(n.getDerecho());
            intermedio(n.getIzquierdo());
            if(n.getIzquierdo()==null && n.getDerecho()==null){
                n.setLugar(n.getDato() + " ");
                n.setCodigoIntermedio(" ");
            }else{
                if(n.getDato().equals("+") || n.getDato().equals("-") || n.getDato().equals("*") || n.getDato().equals("/")){
                    temp++;
                    n.setLugar("T"+temp);
                    Nodo izquierdo = n.getIzquierdo();
                    Nodo derecho = n.getDerecho();
                    String codigoI = "";
                    codigoI = izquierdo.getCodigoIntermedio()+" "+derecho.getCodigoIntermedio()+
                            " "+ n.getLugar() + " = " + izquierdo.getLugar() + " " + n.getDato() + 
                            " " + derecho.getLugar();
                    n.setCodigoIntermedio(codigoI+"\n");
                }else{
                    if(n.getDato().equals("=")){
                        String codigoI = "";
                        Nodo izquierdo = n.getIzquierdo();
                        Nodo derecho = n.getDerecho();
                        codigoI=derecho.getDato() + " " + izquierdo.getLugar() + " = T" + temp+ "\n";
                        n.setCodigoIntermedio(codigoI);
                    } //equals
                } //equals + * - /
            } //getDerecho getIzquierdo
        } //n!=null
    } //intermedio
    
    
    //===MÉTODOS inOrden, postOrden y preOrden 
    public void inOrden(Nodo n){
        if(n != null){
            inOrden(n.getIzquierdo());
            jTxtInOrden.append(n.getDato() + "\n");
            inOrden(n.getDerecho());
            
            switch (n.getDato()) {
                case "+": 
                    System.out.println("ADD - ISAIS NAVA");
                    izquierdo=n.getIzquierdo().getDato();
                    derecho = n.getDerecho().getDato();
                    
                    System.out.println("izq: " + izquierdo);
                    System.out.println("der: " + derecho);
                    emuLocal += "MOV AX, " + n.getIzquierdo().getDato()+"\n";
                    emuLocal += "MOV BX, " + n.getDerecho().getDato()+"\n";
                    emuLocal += "ADD AX,BX" + "\n\n";
                    
                    break;
                case "-": 
                    System.out.println("SUB");
                    izquierdo=n.getIzquierdo().getDato();
                    derecho = n.getDerecho().getDato();
                    break;
                case "/": 
                    System.out.println("DIV");
                    izquierdo=n.getIzquierdo().getDato();
                    derecho = n.getDerecho().getDato();
                    break;
                case "*": 
                    System.out.println("MUL");
                    izquierdo=n.getIzquierdo().getDato();
                    derecho = n.getDerecho().getDato();
                    break;
            }
            
                  
        }
 
    } //inOrden
    
    public void preOrden(Nodo n){
        if(n != null){
            jTxtPreOrden.append(n.getDato()+"\n");
            nPolaca += jNotacionPolaca.getText()+n.getDato()+" ";
            jNotacionPolaca.setText(jNotacionPolaca.getText() + n.getDato() + " ");
            
            preOrden(n.getIzquierdo());
            preOrden(n.getDerecho());
        }
    }

    public void postOrden(Nodo n){
       if(n != null){
           postOrden(n.getIzquierdo());
           postOrden(n.getDerecho());
           jTxtPostOrden.append(n.getDato() + "\n");   
       }
    }
    
    private void guardarReglasSemanticas(JTextArea jTextArea4){
        String ruta = "C:/Users/gandh/Documents/NetBeansProjects/LA2/ArbolExpresiones/reglasSemanticas.txt";
    
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ruta))) {
            writer.write(jTextArea4.getText());
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, 
                "Error al exportar reglas semánticas: " + e.getMessage(),
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        imgTec = new javax.swing.JLabel();
        imgYo = new javax.swing.JLabel();
        imgLogo = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTxtPreOrden = new javax.swing.JTextArea();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTxtInOrden = new javax.swing.JTextArea();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTxtPostOrden = new javax.swing.JTextArea();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTextArea4 = new javax.swing.JTextArea();
        jScrollPane5 = new javax.swing.JScrollPane();
        jTxtTresDirecciones = new javax.swing.JTextArea();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jNotacionPolaca = new javax.swing.JTextField();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel2.setBackground(new java.awt.Color(0, 0, 0));

        jLabel8.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Arbol de expresiones - LyA 2");

        imgTec.setIcon(new javax.swing.ImageIcon("C:\\Users\\gandh\\Documents\\NetBeansProjects\\LA2\\ArbolExpresiones\\src\\img\\tec.png")); // NOI18N

        imgYo.setIcon(new javax.swing.ImageIcon("C:\\Users\\gandh\\Documents\\NetBeansProjects\\LA2\\ArbolExpresiones\\src\\img\\yo.jpeg")); // NOI18N

        imgLogo.setIcon(new javax.swing.ImageIcon("C:\\Users\\gandh\\Documents\\NetBeansProjects\\LA2\\ArbolExpresiones\\src\\img\\logo.png")); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(imgTec, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel8)
                .addGap(46, 46, 46)
                .addComponent(imgLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(imgYo, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(19, 19, 19))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(0, 15, Short.MAX_VALUE)
                        .addComponent(imgYo, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, jPanel2Layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(imgLogo, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(imgTec, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel8)
                .addGap(41, 41, 41))
        );

        jPanel3.setBackground(new java.awt.Color(204, 204, 204));

        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Expresiones");

        jTextField1.setBackground(new java.awt.Color(153, 153, 255));
        jTextField1.setForeground(new java.awt.Color(0, 0, 0));
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });

        jTxtPreOrden.setBackground(new java.awt.Color(255, 255, 255));
        jTxtPreOrden.setColumns(20);
        jTxtPreOrden.setRows(5);
        jScrollPane1.setViewportView(jTxtPreOrden);

        jTxtInOrden.setBackground(new java.awt.Color(255, 255, 255));
        jTxtInOrden.setColumns(20);
        jTxtInOrden.setRows(5);
        jScrollPane2.setViewportView(jTxtInOrden);

        jTxtPostOrden.setBackground(new java.awt.Color(255, 255, 255));
        jTxtPostOrden.setColumns(20);
        jTxtPostOrden.setRows(5);
        jScrollPane3.setViewportView(jTxtPostOrden);

        jTextArea4.setBackground(new java.awt.Color(255, 255, 255));
        jTextArea4.setColumns(20);
        jTextArea4.setRows(5);
        jScrollPane4.setViewportView(jTextArea4);

        jTxtTresDirecciones.setBackground(new java.awt.Color(255, 255, 255));
        jTxtTresDirecciones.setColumns(20);
        jTxtTresDirecciones.setRows(5);
        jScrollPane5.setViewportView(jTxtTresDirecciones);

        jButton5.setBackground(new java.awt.Color(255, 255, 255));
        jButton5.setForeground(new java.awt.Color(0, 0, 0));
        jButton5.setText("Agente IA");
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });

        jButton6.setBackground(new java.awt.Color(255, 255, 255));
        jButton6.setForeground(new java.awt.Color(0, 0, 0));
        jButton6.setText("Optimizar Inter");
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });

        jButton7.setBackground(new java.awt.Color(255, 255, 255));
        jButton7.setForeground(new java.awt.Color(0, 0, 0));
        jButton7.setText("Direcciones");
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 148, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 293, Short.MAX_VALUE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane5, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 560, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton7)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jButton6)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(8, 8, 8))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jButton5)
                        .addComponent(jButton6)
                        .addComponent(jButton7))
                    .addComponent(jLabel1))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 241, Short.MAX_VALUE)
                    .addComponent(jScrollPane2)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane4)
                    .addComponent(jScrollPane5))
                .addContainerGap(13, Short.MAX_VALUE))
        );

        jPanel4.setBackground(new java.awt.Color(255, 153, 51));

        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("Pre Orden");

        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("In Orden");

        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Post Orden");

        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Reglas Semanticas");

        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Codigo 3 direcciones");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(49, 49, 49)
                .addComponent(jLabel2)
                .addGap(117, 117, 117)
                .addComponent(jLabel3)
                .addGap(111, 111, 111)
                .addComponent(jLabel4)
                .addGap(148, 148, 148)
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addGap(45, 45, 45))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        jPanel5.setBackground(new java.awt.Color(0, 0, 0));

        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Notacion Polaca");

        jNotacionPolaca.setBackground(new java.awt.Color(255, 255, 255));
        jNotacionPolaca.setForeground(new java.awt.Color(0, 0, 0));

        jButton2.setBackground(new java.awt.Color(255, 255, 255));
        jButton2.setForeground(new java.awt.Color(0, 0, 0));
        jButton2.setText("Codigo 3 direcciones");

        jButton3.setBackground(new java.awt.Color(255, 255, 255));
        jButton3.setForeground(new java.awt.Color(0, 0, 0));
        jButton3.setText("Clean");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setBackground(new java.awt.Color(255, 255, 255));
        jButton4.setForeground(new java.awt.Color(0, 0, 0));
        jButton4.setText("Tabla de simbolos");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel7)
                .addGap(18, 18, 18)
                .addComponent(jNotacionPolaca, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jButton2)
                .addGap(33, 33, 33)
                .addComponent(jButton3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton4)
                .addGap(22, 22, 22))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(30, Short.MAX_VALUE)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jNotacionPolaca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton2)
                    .addComponent(jButton3)
                    .addComponent(jButton4))
                .addGap(21, 21, 21))
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jPanel3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        jTextField1.setText("");

        jTxtPreOrden.setText("");
        jTxtInOrden.setText("");
        jTxtPostOrden.setText("");

        jTextArea4.setText("");

        jTxtTresDirecciones.setText("");

        jNotacionPolaca.setText("");

        jTextField1.requestFocus();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        String datos = "";
        
        ArbolIA arbol = new ArbolIA();
        datos = jTextField1.getText();
        
        Nodo arbolExpresion = arbol.crear(datos);
        jTextArea4.append(arbol.getReglasEjecutadas());
        
        GeneradorTripletas gt = new GeneradorTripletas();

        ArrayList<Tripleta> tripletas = gt.generar(arbolExpresion);

        FrameTripletas ventanaTripletas = new FrameTripletas(tripletas);

        ventanaTripletas.setVisible(true);
        
        JFrame ventana = new JFrame ("Visualizador de Árboles - LyA2");
        PanelArbol panel = new PanelArbol(arbolExpresion, arbol.getTablaSimbolos());
        
        ventana.add(panel);
        ventana.setSize(600,400);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
        
        intermedio(arbolExpresion);
        jTxtTresDirecciones.append(arbolExpresion.getCodigoIntermedio());
        
        preOrden(arbolExpresion);
        postOrden(arbolExpresion);
        inOrden(arbolExpresion);
        
        guardarReglasSemanticas(jTextArea4);
        
        /*
        JFrame ventanaGrafo = new JFrame("Visualizador de Grafo - GAD");

        PanelGrafo panelG = new PanelGrafo(arbol.convertirAGAD(arbolExpresion), Color.PINK, 20, Color.CYAN, 2, arbol);

        ventanaGrafo.add(panelG);
        ventanaGrafo.setSize(600,400);
        ventanaGrafo.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        ventanaGrafo.setLocationRelativeTo(null);
        ventanaGrafo.setVisible(true);
        */
        
        cuadruplos = new FrameCuadruplos(arbolExpresion);
        cuadruplos.setVisible(true);
        
        arbol.emu86 += ".CODE \n" + 
                       "MOV AX,@data \n" +
                       "MOV DS, AX \n"; //15 Julio
        
        String finalEmu = arbol.emu86 + this.emuLocal;
        
        finalEmu += "\n MOV AX,4C00h \n" + "int 21h \n end";
        
        JOptionPane.showMessageDialog(null,"Emu8086/88 \n" + finalEmu); //15 de julio
        
        Contador++;
        String archivo = generarEmutasm(finalEmu, Contador);
        sonido();
        
        
        if (archivo != null) {
            abrirArchivo(archivo);
        }
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        try {
            String url = "https://drive.google.com/file/d/1hL-AmAJFmBh6Mk3EZFHEMxDm_x6hcbWq/view?usp=drive_link"; // o tu link de Drive
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(this, "No se pudo abrir el video: " + ex.getMessage());
        }
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        FrameDescripcion ventanaIntermedio = new FrameDescripcion();
        ventanaIntermedio.setVisible(true);
    }//GEN-LAST:event_jButton7ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Frameinterfaz.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Frameinterfaz.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Frameinterfaz.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Frameinterfaz.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                //new Frameinterfaz().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel imgLogo;
    private javax.swing.JLabel imgTec;
    private javax.swing.JLabel imgYo;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JTextField jNotacionPolaca;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JScrollPane jScrollPane5;
    private javax.swing.JTextArea jTextArea4;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextArea jTxtInOrden;
    private javax.swing.JTextArea jTxtPostOrden;
    private javax.swing.JTextArea jTxtPreOrden;
    private javax.swing.JTextArea jTxtTresDirecciones;
    // End of variables declaration//GEN-END:variables
}
