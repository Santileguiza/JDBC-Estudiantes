import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class VentanaEstudiantes extends JFrame {
    private EstudianteDAO dao = new EstudianteDAO();

    private JTable tabla;
    private DefaultTableModel modeloTabla;

    private JTextField txtId, txtNombre, txtApellido, txtEdad, txtCarrera;

    public VentanaEstudiantes() {
        setTitle("Gestión de Estudiantes");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 🔹 Panel superior (título)
        JLabel lblTitulo = new JLabel("Gestión de Estudiantes", JLabel.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        add(lblTitulo, BorderLayout.NORTH);

        // 🔹 Panel central (tabla)
        modeloTabla = new DefaultTableModel(new Object[]{"ID", "Nombre", "Apellido", "Edad", "Carrera"}, 0);
        tabla = new JTable(modeloTabla);
        JScrollPane scroll = new JScrollPane(tabla);
        add(scroll, BorderLayout.CENTER);

        // 🔹 Panel lateral (formulario)
        JPanel panelForm = new JPanel(new GridLayout(6, 2, 5, 5));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos del estudiante"));

        panelForm.add(new JLabel("ID:"));
        txtId = new JTextField();
        panelForm.add(txtId);

        panelForm.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelForm.add(txtNombre);

        panelForm.add(new JLabel("Apellido:"));
        txtApellido = new JTextField();
        panelForm.add(txtApellido);

        panelForm.add(new JLabel("Edad:"));
        txtEdad = new JTextField();
        panelForm.add(txtEdad);

        panelForm.add(new JLabel("Carrera:"));
        txtCarrera = new JTextField();
        panelForm.add(txtCarrera);

        add(panelForm, BorderLayout.EAST);

        // 🔹 Panel inferior (botones)
        JPanel panelBotones = new JPanel(new FlowLayout());
        JButton btnAgregar = new JButton("Agregar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        JButton btnBuscar = new JButton("Buscar");
        JButton btnMostrar = new JButton("Mostrar todos");
        JButton btnLimpiar = new JButton("Limpiar");
        JButton btnEstadisticas = new JButton("Estadísticas");


        panelBotones.add(btnAgregar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnBuscar);
        panelBotones.add(btnMostrar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnEstadisticas);


        add(panelBotones, BorderLayout.SOUTH);

        // 🔹 Eventos
        btnAgregar.addActionListener(e -> agregarEstudiante());
        btnActualizar.addActionListener(e -> actualizarEstudiante());
        btnEliminar.addActionListener(e -> eliminarEstudiante());
        btnBuscar.addActionListener(e -> buscarEstudiante());
        btnMostrar.addActionListener(e -> cargarTabla());
        btnLimpiar.addActionListener(e -> limpiarCampos());
        btnEstadisticas.addActionListener(e -> mostrarEstadisticas());


        // Cargar tabla inicial
        cargarTabla();

        // 🔹 Click en fila de tabla
        tabla.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tabla.getSelectedRow();
                if (fila != -1) {
                    txtId.setText(modeloTabla.getValueAt(fila, 0).toString());
                    txtNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
                    txtApellido.setText(modeloTabla.getValueAt(fila, 2).toString());
                    txtEdad.setText(modeloTabla.getValueAt(fila, 3).toString());
                    txtCarrera.setText(modeloTabla.getValueAt(fila, 4).toString());
                }
            }
        });

        setVisible(true);
    }

    // 🔹 Métodos auxiliares
    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        List<Estudiante> lista = dao.obtenerTodos();
        for (Estudiante e : lista) {
            modeloTabla.addRow(new Object[]{e.getId(), e.getNombre(), e.getApellido(), e.getEdad(), e.getCarrera()});
        }
    }

    private void agregarEstudiante() {
        if (camposVacios()) return;

        try {
            int edad = Integer.parseInt(txtEdad.getText());
            Estudiante e = new Estudiante(txtNombre.getText(), txtApellido.getText(), edad, txtCarrera.getText());
            dao.crear(e);
            JOptionPane.showMessageDialog(this, "✅ Estudiante agregado con éxito.");
            cargarTabla();
            limpiarCampos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "⚠️ Edad debe ser numérica.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void actualizarEstudiante() {
        if (camposVacios() || txtId.getText().isEmpty()) return;

        try {
            int id = Integer.parseInt(txtId.getText());
            int edad = Integer.parseInt(txtEdad.getText());
            Estudiante e = new Estudiante(txtNombre.getText(), txtApellido.getText(), edad, txtCarrera.getText());
            e.setId(id);
            dao.actualizar(e);
            JOptionPane.showMessageDialog(this, "✅ Estudiante actualizado.");
            cargarTabla();
            limpiarCampos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "⚠️ ID y Edad deben ser numéricos.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void eliminarEstudiante() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Seleccioná un estudiante para eliminar.");
            return;
        }

        try {
            int id = Integer.parseInt(txtId.getText());
            dao.eliminar(id);
            JOptionPane.showMessageDialog(this, "🗑️ Estudiante eliminado.");
            cargarTabla();
            limpiarCampos();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "⚠️ ID inválido.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void buscarEstudiante() {
        if (txtId.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Ingresá un ID para buscar.");
            return;
        }

        try {
            int id = Integer.parseInt(txtId.getText());
            Estudiante e = dao.obtenerPorId(id);
            if (e != null) {
                txtNombre.setText(e.getNombre());
                txtApellido.setText(e.getApellido());
                txtEdad.setText(String.valueOf(e.getEdad()));
                txtCarrera.setText(e.getCarrera());
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ No se encontró el estudiante.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "⚠️ ID inválido.", "Error", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtId.setText("");
        txtNombre.setText("");
        txtApellido.setText("");
        txtEdad.setText("");
        txtCarrera.setText("");
    }

    private void mostrarEstadisticas() {
    int total = dao.contarEstudiantes();
    double promedio = dao.promedioEdad();

    String mensaje = String.format("""
        📊 Estadísticas de Estudiantes
        -----------------------------
        Total registrados: %d
        Promedio de edad: %.2f años
        """, total, promedio);

    JOptionPane.showMessageDialog(this, mensaje, "Estadísticas", JOptionPane.INFORMATION_MESSAGE);
}


    private boolean camposVacios() {
        if (txtNombre.getText().isEmpty() || txtApellido.getText().isEmpty() ||
            txtEdad.getText().isEmpty() || txtCarrera.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "⚠️ Todos los campos son obligatorios.");
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaEstudiantes());
    }
}
