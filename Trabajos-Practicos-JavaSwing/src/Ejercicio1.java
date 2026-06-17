import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Ejercicio 1: Formulario interactivo básico
 * Componentes: JFrame, JPanel, JLabel, JTextField, JButton, ActionListener
 */
public class Ejercicio1 extends JFrame implements ActionListener {

    private JTextField campoNombre;
    private JLabel labelResultado;

    public Ejercicio1() {
        setTitle("Ejercicio 1 - Saludo");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // centrar en pantalla

        // Panel principal con margen interno
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        panel.setBackground(new Color(245, 248, 255));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Etiqueta de instrucción
        JLabel labelNombre = new JLabel("Introduce tu nombre:");
        labelNombre.setFont(new Font("SansSerif", Font.PLAIN, 14));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 1;
        panel.add(labelNombre, gbc);

        // Campo de texto
        campoNombre = new JTextField(20);
        campoNombre.setFont(new Font("SansSerif", Font.PLAIN, 14));
        gbc.gridx = 1; gbc.gridy = 0;
        panel.add(campoNombre, gbc);

        // Botón saludar
        JButton botonSaludar = new JButton("Saludar");
        botonSaludar.setFont(new Font("SansSerif", Font.BOLD, 13));
        botonSaludar.setBackground(new Color(70, 130, 180));
        botonSaludar.setForeground(Color.WHITE);
        botonSaludar.setFocusPainted(false);
        botonSaludar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botonSaludar.addActionListener(this);
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 2;
        panel.add(botonSaludar, gbc);

        // Etiqueta de resultado (vacía al inicio)
        labelResultado = new JLabel(" ");
        labelResultado.setFont(new Font("SansSerif", Font.BOLD, 15));
        labelResultado.setForeground(new Color(34, 139, 34));
        labelResultado.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 2;
        panel.add(labelResultado, gbc);

        add(panel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String nombre = campoNombre.getText().trim();
        if (nombre.isEmpty()) {
            labelResultado.setForeground(new Color(200, 50, 50));
            labelResultado.setText("Por favor, escribe tu nombre.");
        } else {
            labelResultado.setForeground(new Color(34, 139, 34));
            labelResultado.setText("¡Hola, " + nombre + "!");
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Ejercicio1::new);
    }
}
