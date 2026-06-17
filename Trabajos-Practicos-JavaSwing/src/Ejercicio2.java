import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * Ejercicio 2: Mini Editor de Texto con Barra de Menús
 * Componentes: JFrame, JMenuBar, JMenu, JMenuItem, JTextArea, JScrollPane, ActionListener
 */
public class Ejercicio2 extends JFrame implements ActionListener {

    private JTextArea areaTexto;
    private JMenuItem itemLimpiar;
    private JMenuItem itemSalir;

    public Ejercicio2() {
        setTitle("Ejercicio 2 - Mini Editor de Texto");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // === Barra de menús ===
        JMenuBar barraMenu = new JMenuBar();
        barraMenu.setBackground(new Color(50, 50, 60));

        JMenu menuArchivo = new JMenu("Archivo");
        menuArchivo.setForeground(Color.WHITE);
        menuArchivo.setFont(new Font("SansSerif", Font.PLAIN, 13));

        itemLimpiar = new JMenuItem("Limpiar texto");
        itemLimpiar.setFont(new Font("SansSerif", Font.PLAIN, 13));
        itemLimpiar.addActionListener(this);

        itemSalir = new JMenuItem("Salir");
        itemSalir.setFont(new Font("SansSerif", Font.PLAIN, 13));
        itemSalir.addActionListener(this);

        menuArchivo.add(itemLimpiar);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);
        barraMenu.add(menuArchivo);

        setJMenuBar(barraMenu);

        // === Área de texto con scroll ===
        areaTexto = new JTextArea();
        areaTexto.setFont(new Font("Monospaced", Font.PLAIN, 14));
        areaTexto.setLineWrap(true);
        areaTexto.setWrapStyleWord(true);
        areaTexto.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        areaTexto.setBackground(new Color(30, 30, 40));
        areaTexto.setForeground(new Color(220, 220, 220));
        areaTexto.setCaretColor(Color.WHITE);
        areaTexto.setText("Escribe tu texto aquí...\n");

        JScrollPane scrollPane = new JScrollPane(areaTexto);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(80, 80, 100)));

        // Barra de estado en la parte inferior
        JLabel barraEstado = new JLabel("  Mini Editor listo  |  Archivo > Limpiar para borrar");
        barraEstado.setFont(new Font("SansSerif", Font.PLAIN, 11));
        barraEstado.setForeground(new Color(120, 120, 140));
        barraEstado.setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));

        add(scrollPane, BorderLayout.CENTER);
        add(barraEstado, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == itemLimpiar) {
            areaTexto.setText("");
        } else if (e.getSource() == itemSalir) {
            System.exit(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(Ejercicio2::new);
    }
}
