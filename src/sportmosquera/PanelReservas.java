package sportmosquera;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

// pestaña para gestionar las reservas
public class PanelReservas extends JPanel {

    // listas compartidas con el resto de la aplicación
    private ArrayList<Socio> socios;
    private ArrayList<Actividad> actividades;
    private ArrayList<Reserva> reservas;

    private JComboBox<String> cmbSocio;
    private JComboBox<String> cmbActividad;
    private JComboBox<String> cmbDia;
    private JSpinner spnPlazas;

    private DefaultTableModel modelo;
    private JTable tabla;
    private JLabel lblNumeroReservas;

    public PanelReservas(ArrayList<Socio> socios, ArrayList<Actividad> actividades,
            ArrayList<Reserva> reservas) {

        this.socios = socios;
        this.actividades = actividades;
        this.reservas = reservas;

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

        // creamos la tabla de reservas, que no se puede editar directamente
        String[] columnas = {"Socio", "Actividad", "Día", "Plazas"};
        modelo = new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);

        // creamos los botones y la etiqueta del número de reservas
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnReservar = new JButton("Reservar");
        JButton btnEliminarReserva = new JButton("Eliminar reserva");
        botones.add(btnReservar);
        botones.add(btnEliminarReserva);

        lblNumeroReservas = new JLabel();

        JPanel inferior = new JPanel(new BorderLayout());
        inferior.add(botones, BorderLayout.CENTER);
        inferior.add(lblNumeroReservas, BorderLayout.SOUTH);
        add(inferior, BorderLayout.SOUTH);

        // rellenamos la tabla con las reservas que ya existen
        cargarTabla();

        // cuando se pulsa el botón se crea la reserva
        btnReservar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                reservarPlazas();
            }
        });

        // cuando se pulsa el botón se elimina la reserva seleccionada
        btnEliminarReserva.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarReserva();
            }
        });
    }

    // volvemos a llenar el combo de socios con la lista actual
    public void actualizarSocios() {

        cmbSocio.removeAllItems();

        for (int i = 0; i < socios.size(); i++) {
            Socio socio = socios.get(i);
            cmbSocio.addItem(socio.getNombre() + " " + socio.getApellidos());
        }

        // recargamos la tabla por si se ha cambiado el nombre de algún socio
        cargarTabla();
    }

    // pasamos las reservas de la lista a la tabla
    private void cargarTabla() {

        modelo.setRowCount(0);

        for (int i = 0; i < reservas.size(); i++) {
            Reserva reserva = reservas.get(i);
            modelo.addRow(new Object[]{
                reserva.getSocio().getNombre() + " " + reserva.getSocio().getApellidos(),
                reserva.getActividad().getNombre(),
                reserva.getDia(),
                reserva.getPlazas()
            });
        }

        lblNumeroReservas.setText("Reservas registradas: " + reservas.size());
    }

    // sumamos las plazas reservadas de una actividad para un día
    private int plazasOcupadas(Actividad actividad, String dia) {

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

    // creamos la reserva si quedan plazas suficientes
    private void reservarPlazas() {

        if (socios.isEmpty()) {
            mostrarAviso("Primero debes registrar algún socio.");
            return;
        }

        int plazas = (Integer) spnPlazas.getValue();
        if (plazas <= 0) {
            mostrarAviso("Las plazas deben ser mayores que cero.");
            return;
        }

        Socio socio = socios.get(cmbSocio.getSelectedIndex());
        Actividad actividad = actividades.get(cmbActividad.getSelectedIndex());
        String dia = (String) cmbDia.getSelectedItem();

        // comprobamos el aforo de la actividad para ese día
        int ocupadas = plazasOcupadas(actividad, dia);
        if (ocupadas + plazas > actividad.getAforoMaximo()) {
            mostrarAviso("No hay plazas suficientes. Quedan "
                    + (actividad.getAforoMaximo() - ocupadas) + " plazas libres.");
            return;
        }

        Reserva reserva = new Reserva(socio, actividad, dia, plazas);
        reservas.add(reserva);

        cargarTabla();
    }

    // borramos la reserva que está seleccionada
    private void eliminarReserva() {

        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarAviso("Selecciona la reserva que quieres eliminar.");
            return;
        }

        Reserva reserva = reservas.get(fila);
        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Quieres eliminar la reserva de " + reserva.getSocio().getNombre() + "?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {
            reservas.remove(fila);
            cargarTabla();
        }
    }

    private void mostrarAviso(String mensaje) {

        JOptionPane.showMessageDialog(this, mensaje,
                "Revisa los datos", JOptionPane.WARNING_MESSAGE);
    }
}
