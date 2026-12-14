package sportmosquera;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.SpinnerNumberModel;

// pestaña para gestionar las reservas
public class PanelReservas extends JPanel {

    private JComboBox<String> cmbSocio;
    private JComboBox<String> cmbActividad;
    private JComboBox<String> cmbDia;
    private JSpinner spnPlazas;

    public PanelReservas(ArrayList<Socio> socios, ArrayList<Actividad> actividades) {

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // creamos el formulario de la reserva
        JPanel formulario = new JPanel(new GridLayout(4, 2, 8, 8));

        // el socio se elige entre los que ya existen
        cmbSocio = new JComboBox<String>();
        for (int i = 0; i < socios.size(); i++) {
            Socio socio = socios.get(i);
            cmbSocio.addItem(socio.getNombre() + " " + socio.getApellidos());
        }

        // la actividad se elige del catálogo
        cmbActividad = new JComboBox<String>();
        for (int i = 0; i < actividades.size(); i++) {
            cmbActividad.addItem(actividades.get(i).getNombre());
        }

        // los días van de lunes a domingo
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};
        cmbDia = new JComboBox<String>(dias);

        // las plazas se eligen con un spinner
        spnPlazas = new JSpinner(new SpinnerNumberModel(1, 1, 20, 1));

        formulario.add(new JLabel("Socio:"));
        formulario.add(cmbSocio);

        formulario.add(new JLabel("Actividad:"));
        formulario.add(cmbActividad);

        formulario.add(new JLabel("Día:"));
        formulario.add(cmbDia);

        formulario.add(new JLabel("Plazas:"));
        formulario.add(spnPlazas);

        add(formulario, BorderLayout.NORTH);
    }
}
