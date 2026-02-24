package vista;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class Estilos {

    public static final Color FONDO = new Color(244, 246, 248);
    public static final Color PANEL = Color.WHITE;
    public static final Color AZUL = new Color(30, 136, 229);
    public static final Color AZUL_OSCURO = new Color(21, 101, 192);
    public static final Color TEXTO = new Color(38, 50, 56);
    public static final Color BORDE = new Color(207, 216, 220);

    public static final Font FUENTE_TITULO =
            new Font("Segoe UI", Font.BOLD, 18);

    public static final Font FUENTE_NORMAL =
            new Font("Segoe UI", Font.PLAIN, 14);

    public static void estilizarBoton(JButton b) {
        b.setBackground(AZUL);
        b.setForeground(Color.WHITE);
        b.setFocusPainted(false);
        b.setFont(FUENTE_NORMAL);
        b.setBorder(new EmptyBorder(8, 16, 8, 16));
    }

    public static void estilizarCampo(JComponent c) {
        c.setFont(FUENTE_NORMAL);
        c.setBorder(new CompoundBorder(
                new LineBorder(BORDE),
                new EmptyBorder(6, 8, 6, 8)
        ));
    }

    public static JPanel panelBase() {
        JPanel p = new JPanel();
        p.setBackground(PANEL);
        p.setBorder(new EmptyBorder(15, 15, 15, 15));
        return p;
    }
}
