/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arbolE;

import com.sun.source.tree.BreakTree;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.Map;
import javax.swing.JColorChooser;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

/**
 *
 * @author marie
 * =============================================
 * MÉTODO PARA DIBUJAR ÁRBOL GRÁFICO
 * INSTRUCCIONES:
 * a. Solicitar el ancho y color de las líneas
 * b. Solicitar el ancho y color de los nodos
 * c. Decorarlo con contenido del nodo
 * d. Agregar el método ON CLOSE con la opción de this.dispose() para EVITAR
 *    que cierre el proyecto.
 * 
 * NOMBRE: ISAIS NAVA GANDHI ANTONIO
 * FECHA: 08/07/2026
 * ==============================================
 */
public class PanelArbol extends JPanel {
    private final Nodo raiz;
    private final int ESPACIO_VERTICAL = 60;
    private final Map<String, String> tablaSimbolos;

    // Líneas
    private Color colorLineas = Color.BLACK;
    private float anchoLineas = 1.0f;

    // Nodos
    private Color colorRellenoNodo = new Color(173, 216, 230);
    private Color colorBordeNodo = Color.BLUE;
    private int radioNodo = 20;
   

    public PanelArbol(Nodo raiz, Map<String, String> tablaSimbolos) { 
        this.raiz = raiz;
        this.tablaSimbolos = tablaSimbolos;
        setBackground(Color.WHITE);
        pedirColorYAnchoLineas();
        pedirColorYAnchoNodos();
    }

    private void pedirColorYAnchoLineas() {
        Color colorElegido = JColorChooser.showDialog(
                this, "Selecciona el color de las líneas", colorLineas);
        if (colorElegido != null) {
            colorLineas = colorElegido;
        }
        anchoLineas = pedirAncho("Ingresa el ancho de las líneas (ej. 1, 2, 3...):", anchoLineas);
    }

    private void pedirColorYAnchoNodos() {
        Color relleno = JColorChooser.showDialog(
                this, "Selecciona el color de RELLENO de los nodos", colorRellenoNodo);
        if (relleno != null) {
            colorRellenoNodo = relleno;
        }

        Color borde = JColorChooser.showDialog(
                this, "Selecciona el color del BORDE de los nodos", colorBordeNodo);
        if (borde != null) {
            colorBordeNodo = borde;
        }

        float radio = pedirAncho("Ingresa el tamaño (radio) de los nodos (ej. 20, 30...):", radioNodo);
        radioNodo = (int) radio;
    }

    private float pedirAncho(String mensaje, float valorActual) {
        float resultado = valorActual;
        boolean valido = false;
        while (!valido) {
            String entrada = JOptionPane.showInputDialog(this, mensaje, resultado);
            if (entrada == null) { valido = true; break; }
            try {
                float valor = Float.parseFloat(entrada.trim());
                if (valor > 0) { resultado = valor; valido = true; }
                else JOptionPane.showMessageDialog(this, "Debe ser mayor que 0.");
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Ingresa un número válido.");
            }
        }
        return resultado;
    }

    private double calcularValor(Nodo nodo) {
        if (nodo == null) return 0;

        String dato = nodo.getDato();

        if (nodo.getIzquierdo() == null && nodo.getDerecho() == null) {
            if (tablaSimbolos != null && tablaSimbolos.containsKey(dato)) {
                try {
                    return Double.parseDouble(tablaSimbolos.get(dato));
                } catch (NumberFormatException e) {
                    return 0; 
                }
            }
            try {
                return Double.parseDouble(dato);
            } catch (NumberFormatException e) {
                return 0;
            }
        }

        double izq = calcularValor(nodo.getIzquierdo());
        double der = calcularValor(nodo.getDerecho());

        switch (dato) {
            case "+": return izq + der;
            case "-": return izq - der;
            case "*": return izq * der;
            case "/": return der != 0 ? izq / der : 0;
            default: return 0;
        }
    }
    
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (raiz != null) {
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            dibujarNodo(g2, raiz, getWidth() / 2, 40, getWidth() / 4);
        }
    }

    private void dibujarNodo(Graphics2D g, Nodo nodo, int x, int y, int espacioHorizontal) {
        if (nodo == null) return;

        if (nodo.getDerecho()!= null) {
            g.setColor(colorLineas);
            g.setStroke(new BasicStroke(anchoLineas));
            g.drawLine(x, y, x - espacioHorizontal, y + ESPACIO_VERTICAL);
            dibujarNodo(g, nodo.getDerecho(), x - espacioHorizontal,
                    y + ESPACIO_VERTICAL, espacioHorizontal / 2);
        }
        if (nodo.getIzquierdo()!= null) {
            g.setColor(colorLineas);
            g.setStroke(new BasicStroke(anchoLineas));
            g.drawLine(x, y, x + espacioHorizontal, y + ESPACIO_VERTICAL);
            dibujarNodo(g, nodo.getIzquierdo(), x
                    + espacioHorizontal, y + ESPACIO_VERTICAL, espacioHorizontal / 2);
        }

        // Esto es el Nodo
        g.setColor(colorRellenoNodo);
        g.fillRect(x - radioNodo, y - radioNodo, 2 * radioNodo, 2 * radioNodo);

        g.setColor(colorBordeNodo);
        g.drawRect(x - radioNodo, y - radioNodo, 2 * radioNodo, 2 * radioNodo);

        g.setColor(Color.BLACK);
        FontMetrics fm = g.getFontMetrics();
        int anchoTexto = fm.stringWidth(nodo.getDato());
        int altoTexto = fm.getAscent();
        g.drawString(nodo.getDato(), x - (anchoTexto / 2), y + (altoTexto / 4));

        // Cuadrito al lado derecho del NODO
        double valor = calcularValor(nodo);
        String textoValor = String.valueOf(valor);

        int anchoCuadrito = 34;
        int altoCuadrito = 24;
        int separacion = 6; 
        int cuadritoX = x + radioNodo + separacion;
        int cuadritoY = y - altoCuadrito / 2;

        g.setColor(Color.WHITE);
        g.fillRect(cuadritoX, cuadritoY, anchoCuadrito, altoCuadrito);
        g.setColor(Color.GRAY);
        g.drawRect(cuadritoX, cuadritoY, anchoCuadrito, altoCuadrito);

        g.setColor(Color.BLACK);
        int anchoTextoValor = fm.stringWidth(textoValor);
        g.drawString(textoValor,
                cuadritoX + (anchoCuadrito - anchoTextoValor) / 2,
                cuadritoY + (altoCuadrito / 2) + (altoTexto / 4));
    }//dibujarNodo

}//FIN CLASE
