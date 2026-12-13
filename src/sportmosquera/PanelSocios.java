package sportmosquera;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

// pestaña para gestionar los socios del gimnasio
public class PanelSocios extends JPanel {

    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtTelefono;
    private JTextField txtEdad;
    private JComboBox<String> cmbCuota;

    public PanelSocios(ArrayList<Socio> socios) {

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // creamos el formulario con los datos del socio
        JPanel formulario = new JPanel(new GridLayout(5, 2, 8, 8));

        txtNombre = new JTextField();
        txtApellidos = new JTextField();
        txtTelefono = new JTextField();
        txtEdad = new JTextField();

        // el tipo de cuota se elige en una lista
        String[] cuotas = {"Básica", "Completa", "Estudiante"};
        cmbCuota = new JComboBox<String>(cuotas);

        formulario.add(new JLabel("Nombre:"));
        formulario.add(txtNombre);

        formulario.add(new JLabel("Apellidos:"));
        formulario.add(txtApellidos);

        formulario.add(new JLabel("Teléfono:"));
        formulario.add(txtTelefono);

        formulario.add(new JLabel("Edad:"));
        formulario.add(txtEdad);

        formulario.add(new JLabel("Tipo de cuota:"));
        formulario.add(cmbCuota);

        // colocamos el formulario en la parte de arriba
        add(formulario, BorderLayout.NORTH);

        // de momento solo mostramos cuantos socios hay
        JLabel lblNumeroSocios = new JLabel("Socios registrados: " + socios.size());
        add(lblNumeroSocios, BorderLayout.SOUTH);
    }
}
