import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class Ejercicio6 extends JFrame {

    private EmpleadoDAO dao = new EmpleadoDAO();
    private DefaultTableModel modeloTabla;
    private JTable tabla;
    private JTextField campoId, campoNombre, campoDepartamento;
    private JButton btnModificar, btnEliminar, btnNuevo;

    public Ejercicio6() {
        setTitle("Ejercicio 6 - Gestión de Empleados");
        setSize(850, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(240, 242, 248));

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(new Color(255, 255, 255));
        panelForm.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 205, 220)),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        panelForm.setPreferredSize(new Dimension(250, 0));

        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(6, 4, 6, 4);
        g.weightx = 1.0;

        JLabel titulo = new JLabel("Datos del Empleado");
        titulo.setFont(new Font("SansSerif", Font.BOLD, 14));
        titulo.setForeground(new Color(50, 60, 120));
        g.gridx = 0; g.gridy = 0; g.gridwidth = 2;
        panelForm.add(titulo, g);
        g.gridwidth = 1;

        panelForm.add(etiqueta("ID:"), gridy(g, 1, 0));
        campoId = campo(true);
        panelForm.add(campoId, gridy(g, 1, 1));
        
        panelForm.add(etiqueta("Nombre:"), gridy(g, 2, 0));
        campoNombre = campo(false);
        panelForm.add(campoNombre, gridy(g, 2, 1));

        panelForm.add(etiqueta("Departamento:"), gridy(g, 3, 0));
        campoDepartamento = campo(false);
        panelForm.add(campoDepartamento, gridy(g, 3, 1));

        btnModificar = boton(" Modificar", new Color(70, 130, 200));
        btnEliminar  = boton(" Eliminar",  new Color(200, 70, 70));
        btnNuevo     = boton(" Limpiar",   new Color(80, 160, 100));

        g.gridx = 0; 
        g.gridy = 4; 
        g.gridwidth = 2; 
        g.insets = new Insets(14, 4, 4, 4);
        panelForm.add(btnModificar, g);
        g.gridy = 5; 
        g.insets = new Insets(4, 4, 4, 4);
        panelForm.add(btnEliminar, g);
        g.gridy = 6;
        panelForm.add(btnNuevo, g);

        g.gridy = 7;
        g.weighty = 1.0;
        panelForm.add(new JLabel(), g);

        String[] columnas = {"ID", "Nombre", "Departamento"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabla.setRowHeight(28);
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        tabla.getTableHeader().setBackground(new Color(70, 90, 170));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.setSelectionBackground(new Color(180, 200, 255));
        tabla.setGridColor(new Color(220, 225, 240));

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(190, 200, 225)));

        add(panelForm, BorderLayout.WEST);
        add(scroll,    BorderLayout.CENTER);

        JLabel header = new JLabel("  Sistema de Gestión de Empleados", SwingConstants.LEFT);
        header.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.setForeground(Color.WHITE);
        header.setBackground(new Color(50, 65, 150));
        header.setOpaque(true);
        header.setBorder(BorderFactory.createEmptyBorder(12, 16, 12, 0));
        add(header, BorderLayout.NORTH);

        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = tabla.getSelectedRow();
                if (fila >= 0) {
                    campoId.setText(modeloTabla.getValueAt(fila, 0).toString());
                    campoNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
                    campoDepartamento.setText(modeloTabla.getValueAt(fila, 2).toString());
                }
            }
        });

        btnModificar.addActionListener(e -> accionModificar());
        btnEliminar.addActionListener(e -> accionEliminar());
        btnNuevo.addActionListener(e -> limpiarFormulario());

        cargarTabla();
        setVisible(true);
    }

    private void accionModificar() {
        String idTxt = campoId.getText().trim();
        if (idTxt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccioná un empleado de la tabla primero.");
            return;
        }
        int id = Integer.parseInt(idTxt);
        String nombre = campoNombre.getText().trim();
        String depto  = campoDepartamento.getText().trim();
        if (nombre.isEmpty() || depto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nombre y Departamento no pueden estar vacíos.");
            return;
        }
   
        Empleado emp = new Empleado(id, nombre, 0, depto, null);
        dao.modificar(emp);
        cargarTabla();
        limpiarFormulario();
        JOptionPane.showMessageDialog(this, "Empleado actualizado correctamente.");
    }

    private void accionEliminar() {
        String idTxt = campoId.getText().trim();
        if (idTxt.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Seleccioná un empleado de la tabla primero.");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Seguro que querés eliminar este empleado?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dao.eliminar(Integer.parseInt(idTxt));
            cargarTabla();
            limpiarFormulario();
        }
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        ArrayList<Empleado> lista = dao.consultarTodos();
        for (Empleado emp : lista) {
            modeloTabla.addRow(new Object[]{
                emp.getId(),
                emp.getNombre(),
                emp.getNombreDepartamento()
            });
        }
    }

    private void limpiarFormulario() {
        campoId.setText("");
        campoNombre.setText("");
        campoDepartamento.setText("");
        tabla.clearSelection();
    }

    private JLabel etiqueta(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        l.setForeground(new Color(80, 90, 120));
        return l;
    }

    private JTextField campo(boolean soloLectura) {
        JTextField tf = new JTextField();
        tf.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tf.setEditable(!soloLectura);
        if (soloLectura) tf.setBackground(new Color(235, 237, 245));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 190, 220)),
            BorderFactory.createEmptyBorder(4, 6, 4, 6)));
        return tf;
    }

    private JButton boton(String texto, Color color) {
        JButton b = new JButton(texto);
        b.setFont(new Font("SansSerif", Font.BOLD, 12));
        b.setBackground(color);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        return b;
    }

    private GridBagConstraints gridy(GridBagConstraints g, int y, int x) {
        g.gridy = y; 
        g.gridx = x; 
        g.gridwidth = 1;
        g.insets = new Insets(5, 4, 5, 4);
        g.weighty = 0;
        return g;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Ejercicio6::new);
    }
}
