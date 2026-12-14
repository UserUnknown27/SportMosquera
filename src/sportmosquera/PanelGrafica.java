package sportmosquera;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.util.ArrayList;

import javax.swing.JPanel;

// pestaña con el gráfico de reservas por actividad
public class PanelGrafica extends JPanel {

    private ArrayList<Actividad> actividades;
    private ArrayList<Reserva> reservas;

    public PanelGrafica(ArrayList<Actividad> actividades, ArrayList<Reserva> reservas) {

        this.actividades = actividades;
        this.reservas = reservas;

        setPreferredSize(new Dimension(750, 500));
        setBackground(Color.WHITE);
    }

    // contamos cuántas reservas hay de una actividad
    private int reservasDeActividad(String nombreActividad) {

        int total = 0;

        for (int i = 0; i < reservas.size(); i++) {
            if (reservas.get(i).getActividad().getNombre().equals(nombreActividad)) {
                total++;
            }
        }

        return total;
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // dibujamos el título del gráfico
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 18));
        g2.drawString("Reservas por actividad", 30, 30);

        // calculamos el máximo de reservas para ajustar las barras
        int maximo = 0;
        int[] contadores = new int[actividades.size()];
        for (int i = 0; i < actividades.size(); i++) {
            contadores[i] = reservasDeActividad(actividades.get(i).getNombre());
            if (contadores[i] > maximo) {
                maximo = contadores[i];
            }
        }

        int inicioX = 260;
        int anchoMaximo = 400;
        int inicioY = 60;
        int altoBarra = 25;
        int separacion = 10;

        // dibujamos una línea vertical de referencia
        g2.drawLine(inicioX, inicioY - 5, inicioX,
                inicioY + actividades.size() * (altoBarra + separacion));

        g2.setFont(new Font("Arial", Font.PLAIN, 13));

        for (int i = 0; i < actividades.size(); i++) {
            int y = inicioY + i * (altoBarra + separacion);

            // nombre de la actividad
            g2.setColor(Color.BLACK);
            g2.drawString(actividades.get(i).getNombre(), 20, y + 18);

            // la longitud de la barra es proporcional al número de reservas
            int ancho = 0;
            if (maximo > 0) {
                ancho = contadores[i] * anchoMaximo / maximo;
            }

            g2.setColor(new Color(70, 130, 220));
            g2.fillRect(inicioX, y, ancho, altoBarra);

            // mostramos el total de reservas
            g2.setColor(Color.BLACK);
            g2.drawString(String.valueOf(contadores[i]), inicioX + ancho + 8, y + 18);
        }
    }
}
