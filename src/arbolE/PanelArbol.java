package arbolE;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.Stroke;
import javax.swing.JPanel;

public class PanelArbol extends JPanel {
    private final Nodo raiz;
    private final int ANCHO_NODO = 50;
    private final int ALTO_NODO = 30;
    private final int ESPACIO_VERTICAL = 60;
    
    private float anchoLineas = 1.0f;
    private Color colorLineas = Color.BLACK;
    private float anchoNodos = 1.0f;
    private Color colorNodos = new Color(173, 216, 230);

    
    /**
 *
 * @author ASAHEL
 * =============================================
 * MÉTODO PARA DIBUJAR ÁRBOL GRÁFICO
 * INSTRUCCIONES:
 * a. Solicitar el ancho y color de las líneas
 * b. Solicitar el ancho y color de los nodos
 * c. Decorarlo con contenido del nodo
 * d. Agregar el método ON CLOSE con la opción de this.dispose() para EVITAR
 *    que cierre el proyecto.
 * 
 * NOMBRE:GERSON ASAHEL NAVARRO RAMIREZ
 * FECHA: 98/07/2026
 * ==============================================
 */
    
    public PanelArbol(Nodo raiz) {
        this.raiz = raiz;
        setBackground(Color.WHITE);
    }
    
    public PanelArbol(Nodo raiz, float anchoLineas, Color colorLineas, 
                      float anchoNodos, Color colorNodos) {
        this.raiz = raiz;
        this.anchoLineas = anchoLineas;
        this.colorLineas = colorLineas;
        this.anchoNodos = anchoNodos;
        this.colorNodos = colorNodos;
        setBackground(Color.WHITE);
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

        Stroke strokeOriginal = g.getStroke();

        // Dibujar líneas de conexión
        if (nodo.getDerecho() != null) {
            g.setColor(colorLineas);
            g.setStroke(new BasicStroke(anchoLineas));
            g.drawLine(x, y + ALTO_NODO / 2, x + espacioHorizontal, y + ESPACIO_VERTICAL - ALTO_NODO / 2);
            dibujarNodo(g, nodo.getDerecho(), x 
                    + espacioHorizontal, y + ESPACIO_VERTICAL, espacioHorizontal / 2);
        }
        if (nodo.getIzquierdo() != null) {
            g.setColor(colorLineas);
            g.setStroke(new BasicStroke(anchoLineas));
            g.drawLine(x, y + ALTO_NODO / 2, x - espacioHorizontal, y + ESPACIO_VERTICAL - ALTO_NODO / 2);
            dibujarNodo(g, nodo.getIzquierdo(), x - espacioHorizontal,
                    y + ESPACIO_VERTICAL, espacioHorizontal / 2);
        }

        // Fondo del nodo
        g.setColor(colorNodos);
        g.fillRect(x - ANCHO_NODO / 2, y - ALTO_NODO / 2, ANCHO_NODO, ALTO_NODO);

        // Borde del nodo
        g.setColor(colorLineas);
        g.setStroke(new BasicStroke(anchoNodos));
        g.drawRect(x - ANCHO_NODO / 2, y - ALTO_NODO / 2, ANCHO_NODO, ALTO_NODO);

        // Línea divisoria vertical (separa dato | lugar)
        g.drawLine(x, y - ALTO_NODO / 2, x, y + ALTO_NODO / 2);

        // Texto izquierdo: dato (operador/letra)
        g.setStroke(new BasicStroke(1.0f));
        FontMetrics fm = g.getFontMetrics();
        String dato = nodo.getDato() != null ? nodo.getDato() : "";
        int anchoDato = fm.stringWidth(dato);
        int altoTexto = fm.getAscent();
        g.drawString(dato, x - ANCHO_NODO / 4 - anchoDato / 2, y + altoTexto / 4);

        // Texto derecho: valor ingresado por el usuario
        String valor = nodo.getValor() != null ? nodo.getValor() : "";
        int anchoValor = fm.stringWidth(valor);
        g.drawString(valor, x + ANCHO_NODO / 4 - anchoValor / 2, y + altoTexto / 4);

        g.setStroke(strokeOriginal);
    }
}