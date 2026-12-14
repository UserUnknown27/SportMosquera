package sportmosquera;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

// ventana principal del gimnasio
public class VentanaPrincipal extends JFrame {

    // listas con los socios, las actividades y las reservas del gimnasio
    private ArrayList<Socio> socios;
    private ArrayList<Actividad> actividades;
    private ArrayList<Reserva> reservas;

    public VentanaPrincipal() {

        // configuramos la ventana principal
        setTitle("SportMosquera");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        // creamos la lista de socios con algunos de ejemplo
        socios = new ArrayList<Socio>();
        cargarSociosDePrueba();

        // creamos el catálogo de actividades
        actividades = new ArrayList<Actividad>();
        cargarActividades();

        // creamos la lista de reservas vacía
        reservas = new ArrayList<Reserva>();

        // colocamos las pestañas en el centro de la ventana
        setLayout(new BorderLayout());
        add(crearPestanas(), BorderLayout.CENTER);

        // creamos la barra de menú
        crearMenu();
    }

    // añadimos unos socios de ejemplo para poder probar
    private void cargarSociosDePrueba() {

        socios.add(new Socio("Sócrates", "de Atenas", "612345678", 45, "Básica"));
        socios.add(new Socio("Platón", "de Atenas", "623456789", 38, "Completa"));
        socios.add(new Socio("Aristóteles", "de Estagira", "634567890", 33, "Estudiante"));
        socios.add(new Socio("René", "Descartes", "645678901", 51, "Completa"));
        socios.add(new Socio("Hipatia", "de Alejandría", "656789012", 29, "Básica"));
        socios.add(new Socio("Simone", "de Beauvoir", "667890123", 41, "Estudiante"));
    }

    // cargamos el catálogo de actividades con su aforo máximo
    private void cargarActividades() {

        actividades.add(new Actividad("Salto BASE", 6));
        actividades.add(new Actividad("Escalada en hielo", 8));
        actividades.add(new Actividad("Buceo en cuevas", 6));
        actividades.add(new Actividad("Parkour extremo", 12));
        actividades.add(new Actividad("Ajedrez boxeo", 10));
        actividades.add(new Actividad("Slackline en altura", 8));
        actividades.add(new Actividad("Lucha medieval", 14));
        actividades.add(new Actividad("Carrera de obstáculos extremos", 20));
        actividades.add(new Actividad("Apnea deportiva", 8));
        actividades.add(new Actividad("Orientación nocturna", 15));
    }

    // creamos las cuatro pestañas de la aplicación
    private JTabbedPane crearPestanas() {

        JTabbedPane pestanas = new JTabbedPane();

        // en la primera pestaña va el formulario de socios
        pestanas.addTab("Gestión de socios", new PanelSocios(socios, reservas));

        // en la segunda pestaña van las reservas
        PanelReservas panelReservas = new PanelReservas(socios, actividades, reservas);
        pestanas.addTab("Actividades y reservas", panelReservas);

        // en la tercera pestaña va el gráfico de reservas
        PanelGrafica panelGrafica = new PanelGrafica(actividades, reservas);
        pestanas.addTab("Gráficas", panelGrafica);
        pestanas.addTab("Ocupación", crearPanel("Ocupación"));

        // al cambiar de pestaña actualizamos los datos que se muestran
        pestanas.addChangeListener(new ChangeListener() {

            @Override
            public void stateChanged(ChangeEvent e) {
                if (pestanas.getSelectedComponent() == panelReservas) {
                    panelReservas.actualizarSocios();
                }
                if (pestanas.getSelectedComponent() == panelGrafica) {
                    panelGrafica.repaint();
                }
            }
        });

        return pestanas;
    }

    // creamos un panel sencillo con un texto en el centro
    private JPanel crearPanel(String texto) {

        JPanel panel = new JPanel(new BorderLayout());
        JLabel etiqueta = new JLabel(texto, SwingConstants.CENTER);
        panel.add(etiqueta, BorderLayout.CENTER);
        return panel;
    }

    // montamos la barra de menú con sus opciones
    private void crearMenu() {

        JMenuBar barraMenu = new JMenuBar();

        // menú archivo
        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        menuArchivo.add(itemSalir);

        // menú ayuda
        JMenu menuAyuda = new JMenu("Ayuda");
        JMenuItem itemAcercaDe = new JMenuItem("Acerca de");
        itemAcercaDe.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(VentanaPrincipal.this,
                        "SportMosquera\nGimnasio de deportes extremos",
                        "Acerca de", JOptionPane.INFORMATION_MESSAGE);
            }
        });
        menuAyuda.add(itemAcercaDe);

        // añadimos los menús a la barra y la barra a la ventana
        barraMenu.add(menuArchivo);
        barraMenu.add(menuAyuda);
        setJMenuBar(barraMenu);
    }
}
