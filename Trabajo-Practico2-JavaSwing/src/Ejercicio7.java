import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.util.ArrayList;

public class Ejercicio7 extends JFrame {

    private EmpleadoDAO       dao = new EmpleadoDAO();
    private DefaultTableModel modeloTabla;
    private JTable            tabla;

    private JTextField    campoId, campoNombre;
    private JComboBox<Departamento> comboDepartamento;
    private JLabel        labelFoto;
    private String        rutaFoto = null;

    private JButton btnInsertar, btnModificar, btnEliminar, btnLimpiar, btnBuscarFoto;

    public Ejercicio7() {
        setTitle("Ejercicio 7 - CRUD Completo con Departamentos y Foto");
        setSize(1000, 560);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(8, 8));
        getContentPane().setBackground(new Color(238, 241, 250));

        JLabel header = new JLabel("  CRUD Completo de Empleados", SwingConstants.LEFT);
        header.setFont(new Font("SansSerif", Font.BOLD, 16));
        header.setForeground(Color.WHITE);
        header.setBackground(new Color(45, 60, 140));
        header.setOpaque(true);
        header.setBorder(BorderFactory.createEmptyBorder(13, 18, 13, 0));
        add(header, BorderLayout.NORTH);

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(195, 205, 230)),
            BorderFactory.createEmptyBorder(18, 18, 18, 18)));
        panelForm.setPreferredSize(new Dimension(290, 0));

        GridBagConstraints g = new GridBagConstraints();
        g.fill = GridBagConstraints.HORIZONTAL;
        g.insets = new Insets(5, 4, 5, 4);
        g.weightx = 1.0;

        agregarFila(panelForm, g, 0, "ID (auto):");
        campoId = campoTexto(true);
        agregarCampo(panelForm, g, 0, campoId);

        agregarFila(panelForm, g, 1, "Nombre:");
        campoNombre = campoTexto(false);
        agregarCampo(panelForm, g, 1, campoNombre);

        agregarFila(panelForm, g, 2, "Departamento:");
        comboDepartamento = new JComboBox<>();
        comboDepartamento.setFont(new Font("SansSerif", Font.PLAIN, 13));
        comboDepartamento.setBackground(Color.WHITE);
        g.gridx = 1; g.gridy = 2; g.gridwidth = 1;
        panelForm.add(comboDepartamento, g);

        agregarFila(panelForm, g, 3, "Fotografía:");
        btnBuscarFoto = boton("Buscar foto", new Color(100, 110, 170));
        g.gridx = 1; g.gridy = 3;
        panelForm.add(btnBuscarFoto, g);

        labelFoto = new JLabel("Sin imagen", SwingConstants.CENTER);
        labelFoto.setPreferredSize(new Dimension(200, 130));
        labelFoto.setFont(new Font("SansSerif", Font.ITALIC, 11));
        labelFoto.setForeground(new Color(150, 160, 180));
        labelFoto.setBorder(BorderFactory.createDashedBorder(new Color(180, 190, 210), 4, 2));
        g.gridx = 0; g.gridy = 4; g.gridwidth = 2; g.insets = new Insets(8, 4, 8, 4);
        panelForm.add(labelFoto, g);
        g.gridwidth = 1; g.insets = new Insets(5, 4, 5, 4);

        JSeparator sep = new JSeparator();
        sep.setForeground(new Color(210, 215, 235));
        g.gridx = 0; g.gridy = 5; g.gridwidth = 2; g.insets = new Insets(10, 0, 10, 0);
        panelForm.add(sep, g);
        g.insets = new Insets(4, 4, 4, 4);

        btnInsertar  = boton(" Insertar",  new Color(55, 150, 90));
        btnModificar = boton(" Modificar", new Color(55, 110, 200));
        btnEliminar  = boton(" Eliminar",  new Color(200, 65, 65));
        btnLimpiar   = boton(" Limpiar",   new Color(130, 135, 150));

        g.gridx = 0; 
        g.gridy = 6;
        g.gridwidth = 2;
        panelForm.add(btnInsertar,  g);
        g.gridy = 7; 
        panelForm.add(btnModificar, g);
        g.gridy = 8;
        panelForm.add(btnEliminar,  g);
        g.gridy = 9;
        panelForm.add(btnLimpiar,   g);

        g.gridy = 10; g.weighty = 1.0; panelForm.add(new JLabel(), g);

        String[] cols = {"ID", "Nombre", "Departamento", "Foto"};
        modeloTabla = new DefaultTableModel(cols, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tabla.setRowHeight(28);
        tabla.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        tabla.getTableHeader().setBackground(new Color(55, 75, 165));
        tabla.getTableHeader().setForeground(Color.WHITE);
        tabla.setSelectionBackground(new Color(185, 205, 255));
        tabla.setGridColor(new Color(218, 224, 242));

        tabla.getColumnModel().getColumn(0).setPreferredWidth(40);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(190, 200, 228)));

        add(panelForm, BorderLayout.WEST);
        add(scroll,    BorderLayout.CENTER);

        tabla.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int fila = tabla.getSelectedRow();
                if (fila < 0) return;
                campoId.setText(modeloTabla.getValueAt(fila, 0).toString());
                campoNombre.setText(modeloTabla.getValueAt(fila, 1).toString());
                String deptoNombre = modeloTabla.getValueAt(fila, 2).toString();
                for (int i = 0; i < comboDepartamento.getItemCount(); i++) {
                    if (comboDepartamento.getItemAt(i).getNombre().equals(deptoNombre)) {
                        comboDepartamento.setSelectedIndex(i);
                        break;
                    }
                }
                Object fotoObj = modeloTabla.getValueAt(fila, 3);
                rutaFoto = (fotoObj != null) ? fotoObj.toString() : null;
                mostrarFoto(rutaFoto);
            }
        });

        btnBuscarFoto.addActionListener(e -> buscarFoto());
        btnInsertar .addActionListener(e -> accionInsertar());
        btnModificar.addActionListener(e -> accionModificar());
        btnEliminar .addActionListener(e -> accionEliminar());
        btnLimpiar  .addActionListener(e -> limpiar());

        cargarDepartamentos();
        cargarTabla();
        setVisible(true);
    }

    private void accionInsertar() {
        String nombre = campoNombre.getText().trim();
        if (nombre.isEmpty()) { aviso("El nombre no puede estar vacío."); return; }
        Departamento d = (Departamento) comboDepartamento.getSelectedItem();
        if (d == null) { aviso("Seleccioná un departamento."); return; }

        dao.insertar(new Empleado(nombre, d.getId(), rutaFoto));
        cargarTabla();
        limpiar();
        JOptionPane.showMessageDialog(this, "Empleado insertado correctamente.");
    }

    private void accionModificar() {
        String idTxt = campoId.getText().trim();
        if (idTxt.isEmpty()) { aviso("Seleccioná un empleado de la tabla."); return; }
        String nombre = campoNombre.getText().trim();
        if (nombre.isEmpty()) { aviso("El nombre no puede estar vacío."); return; }
        Departamento d = (Departamento) comboDepartamento.getSelectedItem();
        if (d == null) { aviso("Seleccioná un departamento."); return; }

        Empleado emp = new Empleado(Integer.parseInt(idTxt), nombre, d.getId(), d.getNombre(), rutaFoto);
        dao.modificar(emp);
        cargarTabla();
        limpiar();
        JOptionPane.showMessageDialog(this, "Empleado modificado correctamente.");
    }

    private void accionEliminar() {
        String idTxt = campoId.getText().trim();
        if (idTxt.isEmpty()) { aviso("Seleccioná un empleado de la tabla."); return; }
        int confirm = JOptionPane.showConfirmDialog(this,
            "¿Confirmás la eliminación?", "Eliminar", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dao.eliminar(Integer.parseInt(idTxt));
            cargarTabla();
            limpiar();
        }
    }

    private void buscarFoto() {
        JFileChooser fc = new JFileChooser();
        fc.setDialogTitle("Seleccioná una imagen");
        fc.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
            "Imágenes (jpg, png, gif)", "jpg", "jpeg", "png", "gif"));
        if (fc.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File archivo = fc.getSelectedFile();
            rutaFoto = archivo.getAbsolutePath();
            mostrarFoto(rutaFoto);
        }
    }

    private void mostrarFoto(String ruta) {
        if (ruta == null || ruta.isEmpty()) {
            labelFoto.setIcon(null);
            labelFoto.setText("Sin imagen");
            return;
        }
        ImageIcon icono = new ImageIcon(ruta);
        Image img = icono.getImage().getScaledInstance(190, 120, Image.SCALE_SMOOTH);
        labelFoto.setIcon(new ImageIcon(img));
        labelFoto.setText("");
    }

    private void cargarTabla() {
        modeloTabla.setRowCount(0);
        for (Empleado emp : dao.consultarTodos()) {
            modeloTabla.addRow(new Object[]{
                emp.getId(),
                emp.getNombre(),
                emp.getNombreDepartamento(),
                emp.getFotografia() != null ? emp.getFotografia() : "—"
            });
        }
    }

    private void cargarDepartamentos() {
        comboDepartamento.removeAllItems();
        for (Departamento d : dao.consultarDepartamentos()) {
            comboDepartamento.addItem(d);
        }
    }

    private void limpiar() {
        campoId.setText("");
        campoNombre.setText("");
        if (comboDepartamento.getItemCount() > 0) comboDepartamento.setSelectedIndex(0);
        rutaFoto = null;
        labelFoto.setIcon(null);
        labelFoto.setText("Sin imagen");
        tabla.clearSelection();
    }

    private void aviso(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    private void agregarFila(JPanel p, GridBagConstraints g, int fila, String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(new Font("SansSerif", Font.PLAIN, 12));
        l.setForeground(new Color(80, 90, 120));
        g.gridx = 0; g.gridy = fila; g.gridwidth = 1; g.weightx = 0.35;
        p.add(l, g);
    }

    private void agregarCampo(JPanel p, GridBagConstraints g, int fila, JComponent c) {
        g.gridx = 1; g.gridy = fila; g.gridwidth = 1; g.weightx = 0.65;
        p.add(c, g);
    }

    private JTextField campoTexto(boolean soloLectura) {
        JTextField tf = new JTextField();
        tf.setFont(new Font("SansSerif", Font.PLAIN, 13));
        tf.setEditable(!soloLectura);
        if (soloLectura) tf.setBackground(new Color(235, 237, 246));
        tf.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(180, 192, 225)),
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
        b.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));
        return b;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Ejercicio7::new);
    }
}
