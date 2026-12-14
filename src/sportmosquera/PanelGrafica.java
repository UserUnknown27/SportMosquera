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

    // devolvemos las actividades ordenadas de mayor a menor número de reservas
    private ArrayList<Actividad> actividadesOrdenadas() {

        ArrayList<Actividad> ordenadas = new ArrayList<Actividad>();

        for (int i = 0; i < actividades.size(); i++) {
            ordenadas.add(actividades.get(i));
        }

        // ordenación por burbuja
        for (int i = 0; i < ordenadas.size() - 1; i++) {
            for (int j = 0; j < ordenadas.size() - 1 - i; j++) {
                int actual = reservasDeActividad(ordenadas.get(j).getNombre());
                int siguiente = reservasDeActividad(ordenadas.get(j + 1).getNombre());

                if (actual < siguiente) {
                    Actividad aux = ordenadas.get(j);
                    ordenadas.set(j, ordenadas.get(j + 1));
                    ordenadas.set(j + 1, aux);
                }
            }
        }

        return ordenadas;
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;

        // ordenamos las actividades de mayor a menor
        ArrayList<Actividad> ordenadas = actividadesOrdenadas();

        // calculamos el máximo y el total de reservas
        int maximo = 0;
        int totalReservas = 0;
        for (int i = 0; i < ordenadas.size(); i++) {
            int contador = reservasDeActividad(ordenadas.get(i).getNombre());
            totalReservas += contador;
            if (contador > maximo) {
                maximo = contador;
            }
        }

        // dibujamos el título y el total
        g2.setColor(Color.BLACK);
        g2.setFont(new Font("Arial", Font.BOLD, 18));
        g2.drawString("Reservas por actividad", 30, 30);

        g2.setFont(new Font("Arial", Font.PLAIN, 14));
        g2.drawString("Total de reservas: " + totalReservas, 30, 52);

        int inicioX = 260;
        int anchoMaximo = 400;
        int inicioY = 80;
        int altoBarra = 25;
        int separacion = 10;

        // dibujamos una línea vertical de referencia
        g2.drawLine(inicioX, inicioY - 5, inicioX,
                inicioY + ordenadas.size() * (altoBarra + separacion));

        g2.setFont(new Font("Arial", Font.PLAIN, 13));

        for (int i = 0; i < ordenadas.size(); i++) {
            int y = inicioY + i * (altoBarra + separacion);
            int contador = reservasDeActividad(ordenadas.get(i).getNombre());

            // nombre de la actividad
            g2.setColor(Color.BLACK);
            g2.drawString(ordenadas.get(i).getNombre(), 20, y + 18);

            // la longitud de la barra es proporcional al número de reservas
            int ancho = 0;
            if (maximo > 0) {
                ancho = contador * anchoMaximo / maximo;
            }

            g2.setColor(new Color(70, 130, 220));
            g2.fillRect(inicioX, y, ancho, altoBarra);

            // mostramos el total de reservas
            g2.setColor(Color.BLACK);
            g2.drawString(String.valueOf(contador), inicioX + ancho + 8, y + 18);
        }
    }
}
