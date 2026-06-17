import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Arrays;

/**
 * Ejercicio 4: Pantalla de Autenticación (Login)
 * Componentes: JFrame, JPanel, JLabel, JTextField, JPasswordField, JButton,
 *              ActionListener, JOptionPane
 */
public class Ejercicio4 extends JFrame implements ActionListener {

    // Credenciales predefinidas (en la práctica nunca en texto plano)
    private static final String USUARIO_VALIDO    = "admin";
    private static final char[] PASSWORD_VALIDA   = "java123".toCharArray();

    private JTextField   campoUsuario;
    private JPasswordField campoPassword;
    private JButton      botonAcceder;
    private JLabel       labelError;

    public Ejercicio4() {
        setTitle("Ejercicio 4 - Login");
        setSize(420, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // Fondo general
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(new Color(30, 34, 45));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 45, 25, 45));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets  = new Insets(8, 6, 8, 6);
        gbc.fill    = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1.0;

        // Título
        JLabel titulo = new JLabel("🔐  Acceso al Sistema", SwingConstants.CENTER);
        titulo.setFont(new Font("SansSerif", Font.BOLD, 17));
        titulo.setForeground(new Color(200, 210, 255));
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 18, 0);
        panel.add(titulo, gbc);
        gbc.insets = new Insets(8, 6, 8, 6); // resetear insets

        // Label + campo usuario
        JLabel labelUsuario = new JLabel("Usuario:");
        labelUsuario.setFont(new Font("SansSerif", Font.PLAIN, 13));
        labelUsuario.setForeground(new Color(170, 180, 210));
        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1; gbc.weightx = 0.35;
        panel.add(labelUsuario, gbc);

        campoUsuario = new JTextField(20);
        campoUsuario.setFont(new Font("SansSerif", Font.PLAIN, 13));
        campoUsuario.setBackground(new Color(50, 55, 70));
        campoUsuario.setForeground(Color.WHITE);
        campoUsuario.setCaretColor(Color.WHITE);
        campoUsuario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(90, 100, 140)),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.65;
        panel.add(campoUsuario, gbc);

        // Label + campo contraseña
        JLabel labelPass = new JLabel("Contraseña:");
        labelPass.setFont(new Font("SansSerif", Font.PLAIN, 13));
        labelPass.setForeground(new Color(170, 180, 210));
        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.35;
        panel.add(labelPass, gbc);

        campoPassword = new JPasswordField("", 20);
        campoPassword.setEchoChar('*');   // mostrar asteriscos
        campoPassword.setFont(new Font("SansSerif", Font.PLAIN, 13));
        campoPassword.setBackground(new Color(50, 55, 70));
        campoPassword.setForeground(Color.WHITE);
        campoPassword.setCaretColor(Color.WHITE);
        campoPassword.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(90, 100, 140)),
            BorderFactory.createEmptyBorder(5, 8, 5, 8)));
        // Permitir acceder con Enter desde el campo contraseña
        campoPassword.addActionListener(this);
        gbc.gridx = 1; gbc.gridy = 2; gbc.weightx = 0.65;
        panel.add(campoPassword, gbc);

        // Etiqueta de error (oculta por defecto)
        labelError = new JLabel(" ");
        labelError.setFont(new Font("SansSerif", Font.ITALIC, 12));
        labelError.setForeground(new Color(255, 90, 90));
        labelError.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        panel.add(labelError, gbc);

        // Botón Acceder
        botonAcceder = new JButton("Acceder");
        botonAcceder.setFont(new Font("SansSerif", Font.BOLD, 13));
        botonAcceder.setBackground(new Color(70, 120, 220));
        botonAcceder.setForeground(Color.WHITE);
        botonAcceder.setFocusPainted(false);
        botonAcceder.setCursor(new Cursor(Cursor.HAND_CURSOR));
        botonAcceder.setBorder(BorderFactory.createEmptyBorder(9, 0, 9, 0));
        botonAcceder.addActionListener(this);
        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 2;
        gbc.insets = new Insets(4, 6, 4, 6);
        panel.add(botonAcceder, gbc);

        add(panel);
        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String usuario = campoUsuario.getText().trim();
        char[] password = campoPassword.getPassword(); // devuelve char[] por seguridad

        boolean usuarioCorrecto  = USUARIO_VALIDO.equals(usuario);
        boolean passwordCorrecta = Arrays.equals(PASSWORD_VALIDA, password);

        // Limpiar el array de contraseña de la memoria lo antes posible
        Arrays.fill(password, '\0');

        if (usuarioCorrecto && passwordCorrecta) {
            labelError.setText(" ");
            JOptionPane.showMessageDialog(
                this,
                "✅  ¡Acceso correcto! Bienvenido, " + usuario + ".",
                "Autenticación exitosa",
                JOptionPane.INFORMATION_MESSAGE
            );
            campoUsuario.setText("");
            campoPassword.setText("");
        } else {
            labelError.setText("Usuario o contraseña incorrectos.");
            campoPassword.setText("");
            campoPassword.requestFocus();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Ejercicio4::new);
    }
}
