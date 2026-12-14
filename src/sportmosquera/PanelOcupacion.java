package sportmosquera;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.Timer;

// pestaña para consultar la ocupación de cada actividad
public class PanelOcupacion extends JPanel {

    private ArrayList<Actividad> actividades;
    private ArrayList<Reserva> reservas;

    private JComboBox<String> cmbActividad;
    private JComboBox<String> cmbDia;

    private JLabel lblNombre;
    private JLabel lblAforo;
    private JLabel lblReservadas;
    private JLabel lblDisponibles;
    private JLabel lblPorcentaje;

    private BarraOcupacion barra;

    // variables para animar la barra
    private Timer timer;
    private double valorActual;
    private double objetivo;

    public PanelOcupacion(ArrayList<Actividad> actividades, ArrayList<Reserva> reservas) {

        this.actividades = actividades;
        this.reservas = reservas;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // creamos los selectores de actividad y día
        JPanel selectores = new JPanel(new GridLayout(2, 2, 8, 8));

        cmbActividad = new JComboBox<String>();
        for (int i = 0; i < actividades.size(); i++) {
            cmbActividad.addItem(actividades.get(i).getNombre());
        }

        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        cmbDia = new JComboBox<String>(dias);

        selectores.add(new JLabel("Actividad:"));
        selectores.add(cmbActividad);
        selectores.add(new JLabel("Día:"));
        selectores.add(cmbDia);

        add(selectores, BorderLayout.NORTH);

        // creamos las etiquetas con los datos de ocupación
        JPanel datos = new JPanel(new GridLayout(5, 1, 5, 5));

        lblNombre = new JLabel();
        lblAforo = new JLabel();
        lblReservadas = new JLabel();
        lblDisponibles = new JLabel();
        lblPorcentaje = new JLabel();

        datos.add(lblNombre);
        datos.add(lblAforo);
        datos.add(lblReservadas);
        datos.add(lblDisponibles);
        datos.add(lblPorcentaje);

        add(datos, BorderLayout.CENTER);

        // creamos la barra vertical de ocupación
        barra = new BarraOcupacion();
        add(barra, BorderLayout.EAST);

        // creamos el temporizador que anima la barra
        timer = new Timer(20, new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                if (valorActual < objetivo) {
                    valorActual = valorActual + 1;
                    if (valorActual > objetivo) {
                        valorActual = objetivo;
                    }
                } else if (valorActual > objetivo) {
                    valorActual = valorActual - 1;
                    if (valorActual < objetivo) {
                        valorActual = objetivo;
                    }
                } else {
                    timer.stop();
                }

                barra.setPorcentaje(valorActual);
            }
        });

        // cuando cambian los selectores actualizamos los datos
        cmbActividad.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarDatos();
            }
        });

        cmbDia.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarDatos();
            }
        });

        actualizarDatos();
    }

    // sumamos las plazas reservadas de una actividad para un día
    private int plazasReservadas(Actividad actividad, String dia) {

        int total = 0;

        for (int i = 0; i < reservas.size(); i++) {
            Reserva reserva = reservas.get(i);
            if (reserva.getActividad().getNombre().equals(actividad.getNombre())
                    && reserva.getDia().equals(dia)) {
                total += reserva.getPlazas();
            }
        }

        return total;
    }

    // elegimos el color de la barra según el porcentaje
    private Color colorOcupacion(double porcentaje) {

        if (porcentaje >= 80) {
            return Color.RED;
        } else if (porcentaje >= 50) {
            return Color.ORANGE;
        } else {
            return new Color(40, 160, 90);
        }
    }

    // cambiamos los textos y la barra según la actividad y el día elegidos
    private void actualizarDatos() {

        int indice = cmbActividad.getSelectedIndex();
        if (indice == -1) {
            return;
        }

        Actividad actividad = actividades.get(indice);
        String dia = (String) cmbDia.getSelectedItem();

        int reservadas = plazasReservadas(actividad, dia);
        int aforo = actividad.getAforoMaximo();
        int disponibles = aforo - reservadas;

        // porcentaje = plazas reservadas * 100.0 / aforo máximo
        objetivo = reservadas * 100.0 / aforo;

        lblNombre.setText("Actividad: " + actividad.getNombre());
        lblAforo.setText("Aforo máximo: " + aforo);
        lblReservadas.setText("Plazas reservadas: " + reservadas);
        lblDisponibles.setText("Plazas disponibles: " + disponibles);
        lblPorcentaje.setText("Porcentaje de ocupación: "
                + String.format("%.1f", objetivo) + " %");

        barra.setColor(colorOcupacion(objetivo));

        // paramos la animación anterior y empezamos una nueva
        if (timer.isRunning()) {
            timer.stop();
        }

        valorActual = barra.getPorcentaje();
        timer.start();
    }

    // panel donde se dibuja la barra vertical de ocupación
    private class BarraOcupacion extends JPanel {

        private double porcentaje;
        private Color color = new Color(40, 160, 90);

        public BarraOcupacion() {
            setPreferredSize(new Dimension(120, 320));
            setBackground(Color.WHITE);
        }

        public void setPorcentaje(double porcentaje) {
            this.porcentaje = porcentaje;
            repaint();
        }

        public double getPorcentaje() {
            return porcentaje;
        }

        public void setColor(Color color) {
            this.color = color;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;

            int ancho = 70;
            int alto = 250;
            int x = (getWidth() - ancho) / 2;
            int y = 25;

            // parte llena de la barra, desde abajo hacia arriba
            int altoLleno = (int) (porcentaje * alto / 100.0);

            g2.setColor(color);
            g2.fillRect(x, y + alto - altoLleno, ancho, altoLleno);

            // marco de la barra
            g2.setColor(Color.GRAY);
            g2.drawRect(x, y, ancho, alto);

            // mostramos el porcentaje debajo de la barra
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Arial", Font.PLAIN, 14));
            g2.drawString((int) porcentaje + " %", x + 20, y + alto + 22);
        }
    }
}
