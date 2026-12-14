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
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;

// pestaña para gestionar los socios del gimnasio
public class PanelSocios extends JPanel {

    // listas con los socios y las reservas, modelo y tabla
    private ArrayList<Socio> socios;
    private ArrayList<Reserva> reservas;
    private DefaultTableModel modelo;
    private JTable tabla;
    private JLabel lblNumeroSocios;

    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtTelefono;
    private JTextField txtEdad;
    private JComboBox<String> cmbCuota;

    public PanelSocios(ArrayList<Socio> socios, ArrayList<Reserva> reservas) {

        this.socios = socios;
        this.reservas = reservas;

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

        add(formulario, BorderLayout.NORTH);

        // creamos la tabla de socios, que no se puede editar directamente
        String[] columnas = {"Nombre", "Apellidos", "Teléfono", "Edad", "Cuota"};
        modelo = new DefaultTableModel(columnas, 0) {

            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setRowHeight(25);

        // permitimos seleccionar una sola fila
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);

        // creamos los botones y la etiqueta del número de socios
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton btnAgregar = new JButton("Agregar");
        JButton btnModificar = new JButton("Modificar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnLimpiar = new JButton("Limpiar");
        botones.add(btnAgregar);
        botones.add(btnModificar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        lblNumeroSocios = new JLabel();

        JPanel inferior = new JPanel(new BorderLayout());
        inferior.add(botones, BorderLayout.CENTER);
        inferior.add(lblNumeroSocios, BorderLayout.SOUTH);
        add(inferior, BorderLayout.SOUTH);

        // rellenamos la tabla con los socios que ya existen
        cargarTabla();

        // cuando se selecciona una fila cargamos sus datos en el formulario
        tabla.getSelectionModel().addListSelectionListener(new ListSelectionListener() {

            @Override
            public void valueChanged(ListSelectionEvent e) {
                // esperamos a que termine el ajuste de la selección
                if (!e.getValueIsAdjusting()) {
                    cargarSocioSeleccionado();
                }
            }
        });

        // cuando se pulsa el botón se da de alta el socio
        btnAgregar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                agregarSocio();
            }
        });

        // cuando se pulsa el botón se modifica el socio seleccionado
        btnModificar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                modificarSocio();
            }
        });

        // cuando se pulsa el botón se elimina el socio seleccionado
        btnEliminar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarSocio();
            }
        });

        // cuando se pulsa el botón se vacía el formulario
        btnLimpiar.addActionListener(new ActionListener() {

            @Override
            public void actionPerformed(ActionEvent e) {
                limpiarFormulario();
            }
        });
    }

    // pasamos los socios de la lista a la tabla
    private void cargarTabla() {

        modelo.setRowCount(0);

        for (int i = 0; i < socios.size(); i++) {
            Socio socio = socios.get(i);
            modelo.addRow(new Object[]{
                socio.getNombre(),
                socio.getApellidos(),
                socio.getTelefono(),
                socio.getEdad(),
                socio.getCuota()
            });
        }

        lblNumeroSocios.setText("Socios registrados: " + socios.size());
    }

    // pasamos los datos de la fila seleccionada al formulario
    private void cargarSocioSeleccionado() {

        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            return;
        }

        Socio socio = socios.get(fila);

        txtNombre.setText(socio.getNombre());
        txtApellidos.setText(socio.getApellidos());
        txtTelefono.setText(socio.getTelefono());
        txtEdad.setText(String.valueOf(socio.getEdad()));
        cmbCuota.setSelectedItem(socio.getCuota());
    }

    // comprobamos que los datos del formulario son correctos
    private boolean validarFormulario(int filaIgnorada) {

        String nombre = txtNombre.getText().trim();
        if (nombre.isEmpty()) {
            mostrarAviso("Escribe el nombre del socio.");
            txtNombre.requestFocusInWindow();
            return false;
        }

        String apellidos = txtApellidos.getText().trim();
        if (apellidos.isEmpty()) {
            mostrarAviso("Escribe los apellidos del socio.");
            txtApellidos.requestFocusInWindow();
            return false;
        }

        String telefono = txtTelefono.getText().trim();
        if (telefono.isEmpty()) {
            mostrarAviso("Escribe el teléfono del socio.");
            txtTelefono.requestFocusInWindow();
            return false;
        }
        if (!telefonoValido(telefono)) {
            mostrarAviso("El teléfono debe tener 9 números y empezar por 6, 7, 8 o 9.");
            txtTelefono.requestFocusInWindow();
            return false;
        }
        if (telefonoRepetido(telefono, filaIgnorada)) {
            mostrarAviso("Ya existe un socio con ese teléfono.");
            txtTelefono.requestFocusInWindow();
            return false;
        }
        if (nombreRepetido(nombre, apellidos, filaIgnorada)) {
            mostrarAviso("Ya existe un socio con ese nombre completo.");
            txtNombre.requestFocusInWindow();
            return false;
        }

        try {
            int edad = leerEdad();
            if (edad <= 0) {
                mostrarAviso("La edad debe ser mayor que cero.");
                txtEdad.requestFocusInWindow();
                return false;
            }
        } catch (NumberFormatException ex) {
            mostrarAviso("La edad debe ser un número.");
            txtEdad.requestFocusInWindow();
            return false;
        }

        return true;
    }

    // el teléfono tiene que ser de 9 números y empezar por 6, 7, 8 o 9
    private boolean telefonoValido(String telefono) {

        if (telefono.length() != 9) {
            return false;
        }

        char primero = telefono.charAt(0);
        if (primero != '6' && primero != '7' && primero != '8' && primero != '9') {
            return false;
        }

        for (int i = 0; i < telefono.length(); i++) {
            if (!Character.isDigit(telefono.charAt(i))) {
                return false;
            }
        }

        return true;
    }

    // miramos si otro socio ya tiene ese teléfono
    private boolean telefonoRepetido(String telefono, int filaIgnorada) {

        for (int i = 0; i < socios.size(); i++) {
            if (i != filaIgnorada && socios.get(i).getTelefono().equals(telefono)) {
                return true;
            }
        }

        return false;
    }

    // miramos si otro socio ya tiene el mismo nombre y apellidos
    private boolean nombreRepetido(String nombre, String apellidos, int filaIgnorada) {

        for (int i = 0; i < socios.size(); i++) {
            if (i == filaIgnorada) {
                continue;
            }

            Socio socio = socios.get(i);
            if (socio.getNombre().equalsIgnoreCase(nombre)
                    && socio.getApellidos().equalsIgnoreCase(apellidos)) {
                return true;
            }
        }

        return false;
    }

    private int leerEdad() {

        return Integer.parseInt(txtEdad.getText().trim());
    }

    // creamos un socio con los datos del formulario
    private void agregarSocio() {

        if (!validarFormulario(-1)) {
            return;
        }

        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String cuota = (String) cmbCuota.getSelectedItem();

        int edad;
        try {
            edad = leerEdad();
        } catch (NumberFormatException ex) {
            return;
        }

        Socio socio = new Socio(nombre, apellidos, telefono, edad, cuota);
        socios.add(socio);

        cargarTabla();
        limpiarFormulario();
    }

    // cambiamos los datos del socio que está seleccionado
    private void modificarSocio() {

        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarAviso("Selecciona el socio que quieres modificar.");
            return;
        }

        // al validar no contamos el propio socio como duplicado
        if (!validarFormulario(fila)) {
            return;
        }

        String nombre = txtNombre.getText().trim();
        String apellidos = txtApellidos.getText().trim();
        String telefono = txtTelefono.getText().trim();
        String cuota = (String) cmbCuota.getSelectedItem();

        int edad;
        try {
            edad = leerEdad();
        } catch (NumberFormatException ex) {
            return;
        }

        Socio socio = socios.get(fila);
        socio.setNombre(nombre);
        socio.setApellidos(apellidos);
        socio.setTelefono(telefono);
        socio.setEdad(edad);
        socio.setCuota(cuota);

        cargarTabla();
        limpiarFormulario();
    }

    // borramos el socio que está seleccionado
    private void eliminarSocio() {

        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            mostrarAviso("Selecciona el socio que quieres eliminar.");
            return;
        }

        Socio socio = socios.get(fila);

        // si el socio tiene reservas activas no se puede eliminar
        for (int i = 0; i < reservas.size(); i++) {
            Reserva reserva = reservas.get(i);
            if (reserva.getSocio().getNombre().equals(socio.getNombre())
                    && reserva.getSocio().getApellidos().equals(socio.getApellidos())) {
                mostrarAviso("No se puede eliminar el socio porque tiene reservas activas.");
                return;
            }
        }

        int respuesta = JOptionPane.showConfirmDialog(this,
                "¿Quieres eliminar a " + socio.getNombre() + " " + socio.getApellidos() + "?",
                "Confirmar eliminación", JOptionPane.YES_NO_OPTION);

        if (respuesta == JOptionPane.YES_OPTION) {
            socios.remove(fila);
            cargarTabla();
            limpiarFormulario();
        }
    }

    // vaciamos los campos del formulario
    private void limpiarFormulario() {

        tabla.clearSelection();

        txtNombre.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtEdad.setText("");
        cmbCuota.setSelectedIndex(0);
        txtNombre.requestFocusInWindow();
    }

    private void mostrarAviso(String mensaje) {

        JOptionPane.showMessageDialog(this, mensaje,
                "Revisa los datos", JOptionPane.WARNING_MESSAGE);
    }
}
