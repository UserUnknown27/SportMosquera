package sportmosquera;

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;
import javax.swing.SwingConstants;

// ventana principal del gimnasio
public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {

        // configuramos la ventana principal
        setTitle("SportMosquera");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        // colocamos las pestañas en el centro de la ventana
        setLayout(new BorderLayout());
        add(crearPestanas(), BorderLayout.CENTER);

        // creamos la barra de menú
        crearMenu();
    }

    // creamos las cuatro pestañas de la aplicación
    private JTabbedPane crearPestanas() {

        JTabbedPane pestanas = new JTabbedPane();

        // de momento cada pestaña solo muestra un texto
        pestanas.addTab("Gestión de socios", crearPanel("Gestión de socios"));
        pestanas.addTab("Actividades y reservas", crearPanel("Actividades y reservas"));
        pestanas.addTab("Gráficas", crearPanel("Gráficas"));
        pestanas.addTab("Ocupación", crearPanel("Ocupación"));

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
