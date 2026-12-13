package sportmosquera;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

// punto de entrada del proyecto
public class Main {

    public static void main(String[] args) {

        // creamos la ventana principal
        JFrame ventana = new JFrame("SportMosquera");
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setSize(500, 350);
        ventana.setLocationRelativeTo(null);

        // mostramos el nombre del gimnasio en el centro
        JLabel etiqueta = new JLabel("SportMosquera", SwingConstants.CENTER);
        ventana.add(etiqueta);

        ventana.setVisible(true);
    }
}
