package sportmosquera;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

// ventana principal del gimnasio
public class VentanaPrincipal extends JFrame {

    public VentanaPrincipal() {

        // configuramos la ventana principal
        setTitle("SportMosquera");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLocationRelativeTo(null);

        // mostramos el nombre del gimnasio de momento
        JLabel etiqueta = new JLabel("SportMosquera", SwingConstants.CENTER);
        add(etiqueta);

        // creamos la barra de menu
        crearMenu();
    }

    // montamos la barra de menu con sus opciones
    private void crearMenu() {

        JMenuBar barraMenu = new JMenuBar();

        // menu archivo
        JMenu menuArchivo = new JMenu("Archivo");
        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });
        menuArchivo.add(itemSalir);

        // menu ayuda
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

        // añadimos los menus a la barra y la barra a la ventana
        barraMenu.add(menuArchivo);
        barraMenu.add(menuAyuda);
        setJMenuBar(barraMenu);
    }
}
