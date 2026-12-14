package Calculadora;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;

public class CalculadoraVista extends JFrame {

    private static final Color BG_FONDO        = new Color(15, 23, 20);
    private static final Color BG_TARJETA      = new Color(23, 35, 30);
    private static final Color BG_CAMPO        = new Color(31, 48, 41);
    private static final Color BG_CAMPO_FOCO   = new Color(39, 60, 51);
    private static final Color BORDE_NORMAL    = new Color(52, 78, 67);
    private static final Color BORDE_ACTIVO    = new Color(52, 211, 153);

    private static final Color TEXTO_PRINCIPAL = new Color(236, 253, 245);
    private static final Color TEXTO_SECUND    = new Color(167, 243, 208);
    private static final Color TEXTO_PLACEHOLD = new Color(110, 145, 130);

    private static final Color BTN_AZUL        = new Color(16, 128, 92);
    private static final Color BTN_AZUL_HOVER  = new Color(20, 158, 114);
    private static final Color BTN_MORADO      = new Color(13, 148, 136);
    private static final Color BTN_MORADO_HV   = new Color(20, 184, 166);
    private static final Color BTN_BORRAR      = new Color(190, 49, 68);
    private static final Color BTN_BORRAR_HV   = new Color(225, 65, 86);

    private static final Color FONDO_OK        = new Color(19, 58, 43);
    private static final Color BORDE_OK        = new Color(52, 211, 153);
    private static final Color TEXTO_OK        = new Color(110, 231, 183);

    private static final Color FONDO_ERROR     = new Color(64, 26, 32);
    private static final Color BORDE_ERROR     = new Color(244, 63, 94);
    private static final Color TEXTO_ERROR     = new Color(253, 164, 175);

    private final JTextField txtNum1 = crearCampo("Ej: 12");
    private final JTextField txtNum2 = crearCampo("Ej: 4");

    private final BotonVisual btnSumar       = new BotonVisual("+", "Sumar", BTN_AZUL, BTN_AZUL_HOVER);
    private final BotonVisual btnRestar      = new BotonVisual("−", "Restar", BTN_AZUL, BTN_AZUL_HOVER);
    private final BotonVisual btnMultiplicar = new BotonVisual("×", "Multiplicar", BTN_AZUL, BTN_AZUL_HOVER);
    private final BotonVisual btnDividir     = new BotonVisual("÷", "Dividir", BTN_AZUL, BTN_AZUL_HOVER);
    private final BotonVisual btnModulo      = new BotonVisual("%", "Resto", BTN_MORADO, BTN_MORADO_HV);
    private final BotonVisual btnLimpiar     = new BotonVisual("", "Limpiar", BTN_BORRAR, BTN_BORRAR_HV);

    private final JLabel lblNum1 = new JLabel("1. Primer número");
    private final JLabel lblNum2 = new JLabel("2. Segundo número");
    private final JLabel lblConector = new JLabel("•", SwingConstants.CENTER);
    private final JLabel lblResultado = new JLabel(" ", SwingConstants.RIGHT);
    private final PanelTarjeta panelResultado = new PanelTarjeta(BG_TARJETA, BORDE_NORMAL, 16);

    private boolean hayError = false;

    public CalculadoraVista() {
        this("Calculadora");
    }

    public CalculadoraVista(String titulo) {
        setTitle(titulo);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(540, 450);
        setMinimumSize(new Dimension(400, 350));
        setLocationRelativeTo(null);

        Image appIcon = cargarIcono("/Calculadora/recursos/icono.png").getImage();
        setIconImage(appIcon);
        if (Taskbar.isTaskbarSupported() && Taskbar.getTaskbar().isSupported(Taskbar.Feature.ICON_IMAGE)) {
            Taskbar.getTaskbar().setIconImage(appIcon);
        }

        ImageIcon iconoLimpiarOriginal = cargarIcono("/Calculadora/recursos/limpiar.png");
        Image imgLimpiarEscalada = iconoLimpiarOriginal.getImage().getScaledInstance(32, 32, Image.SCALE_SMOOTH);
        btnLimpiar.setIcon(new ImageIcon(imgLimpiarEscalada));
        btnLimpiar.setText("Limpiar");
        btnLimpiar.setToolTipText("Borrar los datos");

        btnSumar.addActionListener(e -> lblConector.setText("+"));
        btnRestar.addActionListener(e -> lblConector.setText("−"));
        btnMultiplicar.addActionListener(e -> lblConector.setText("×"));
        btnDividir.addActionListener(e -> lblConector.setText("÷"));
        btnModulo.addActionListener(e -> lblConector.setText("%"));

        JPanel raiz = new JPanel(new GridBagLayout());
        raiz.setBackground(BG_FONDO);
        raiz.setBorder(new EmptyBorder(18, 20, 18, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.weightx = 1.0;

        JPanel filaSuperior = new JPanel(new GridBagLayout());
        filaSuperior.setOpaque(false);
        GridBagConstraints gbcSup = new GridBagConstraints();
        gbcSup.gridy = 0;
        gbcSup.fill = GridBagConstraints.BOTH;
        gbcSup.weighty = 1.0;

        panelResultado.setLayout(new BorderLayout());
        panelResultado.setBorder(new EmptyBorder(12, 18, 12, 18));
        lblResultado.setForeground(TEXTO_PRINCIPAL);
        panelResultado.add(lblResultado, BorderLayout.CENTER);

        gbcSup.gridx = 0;
        gbcSup.weightx = 0.78;
        gbcSup.insets = new Insets(0, 0, 0, 12);
        filaSuperior.add(panelResultado, gbcSup);

        gbcSup.gridx = 1;
        gbcSup.weightx = 0.22;
        gbcSup.insets = new Insets(0, 0, 0, 0);
        filaSuperior.add(btnLimpiar, gbcSup);

        gbc.gridy = 0;
        gbc.weighty = 0.25;
        gbc.insets = new Insets(0, 0, 14, 0);
        raiz.add(filaSuperior, gbc);

        PanelTarjeta tarjetaInputs = new PanelTarjeta(BG_TARJETA, BORDE_NORMAL, 16);
        tarjetaInputs.setLayout(new GridBagLayout());
        tarjetaInputs.setBorder(new EmptyBorder(14, 16, 16, 16));
        GridBagConstraints gbcIn = new GridBagConstraints();
        gbcIn.gridy = 0;
        gbcIn.fill = GridBagConstraints.BOTH;
        gbcIn.weighty = 1.0;

        gbcIn.gridx = 0;
        gbcIn.weightx = 0.45;
        tarjetaInputs.add(crearGrupoCampo(lblNum1, txtNum1), gbcIn);

        lblConector.setForeground(BORDE_ACTIVO);
        gbcIn.gridx = 1;
        gbcIn.weightx = 0.10;
        tarjetaInputs.add(lblConector, gbcIn);

        gbcIn.gridx = 2;
        gbcIn.weightx = 0.45;
        tarjetaInputs.add(crearGrupoCampo(lblNum2, txtNum2), gbcIn);

        gbc.gridy = 1;
        gbc.weighty = 0.27;
        gbc.insets = new Insets(0, 0, 14, 0);
        raiz.add(tarjetaInputs, gbc);

        JPanel zonaOperaciones = new JPanel(new GridBagLayout());
        zonaOperaciones.setOpaque(false);
        GridBagConstraints gbcOp = new GridBagConstraints();
        gbcOp.gridy = 0;
        gbcOp.fill = GridBagConstraints.BOTH;
        gbcOp.weighty = 1.0;

        JPanel gridBasicas = new JPanel(new GridLayout(2, 2, 12, 12));
        gridBasicas.setOpaque(false);
        gridBasicas.add(btnSumar);
        gridBasicas.add(btnRestar);
        gridBasicas.add(btnMultiplicar);
        gridBasicas.add(btnDividir);

        gbcOp.gridx = 0;
        gbcOp.weightx = 0.72;
        gbcOp.insets = new Insets(0, 0, 0, 12);
        zonaOperaciones.add(gridBasicas, gbcOp);

        gbcOp.gridx = 1;
        gbcOp.weightx = 0.28;
        gbcOp.insets = new Insets(0, 0, 0, 0);
        zonaOperaciones.add(btnModulo, gbcOp);

        gbc.gridy = 2;
        gbc.weighty = 0.48;
        gbc.insets = new Insets(0, 0, 0, 0);
        raiz.add(zonaOperaciones, gbc);

        setContentPane(raiz);

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                ajustarTamanos();
            }
        });

        ajustarTamanos();
        setVisible(true);
    }

    private ImageIcon cargarIcono(String... rutas) {
        for (String ruta : rutas) {
            URL recurso = getClass().getResource(ruta);
            if (recurso != null) {
                return new ImageIcon(recurso);
            }
        }
        throw new IllegalStateException("No se encuentra el recurso: " + rutas[0]);
    }

    private void ajustarTamanos() {
        int base = Math.min(getWidth(), getHeight());

        int tamLabel    = Math.max(12, base / 33);
        int tamCampo    = Math.max(18, base / 19);
        int tamConector = Math.max(20, base / 16);
        int tamSimbolo  = Math.max(20, base / 16);
        int tamTextoBt  = Math.max(11, base / 35);
        int tamRes      = hayError ? Math.max(13, base / 28) : Math.max(24, base / 13);

        Font fLabel = new Font("SansSerif", Font.BOLD, tamLabel);
        lblNum1.setFont(fLabel);
        lblNum2.setFont(fLabel);

        Font fCampo = new Font("SansSerif", Font.BOLD, tamCampo);
        txtNum1.setFont(fCampo);
        txtNum2.setFont(fCampo);

        lblConector.setFont(new Font("SansSerif", Font.BOLD, tamConector));

        BotonVisual[] botones = {btnSumar, btnRestar, btnMultiplicar, btnDividir, btnModulo, btnLimpiar};
        for (BotonVisual b : botones) {
            b.actualizarFuentes(tamSimbolo, tamTextoBt);
        }

        lblResultado.setFont(new Font("SansSerif", Font.BOLD, tamRes));
    }

    private JPanel crearGrupoCampo(JLabel etiqueta, JTextField campo) {
        JPanel grupo = new JPanel(new BorderLayout(0, 6));
        grupo.setOpaque(false);
        etiqueta.setForeground(TEXTO_SECUND);
        grupo.add(etiqueta, BorderLayout.NORTH);
        grupo.add(campo, BorderLayout.CENTER);
        return grupo;
    }

    private static JTextField crearCampo(String placeholder) {
        JTextField campo = new JTextField() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                if (getText().isEmpty() && !isFocusOwner()) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
                    g2.setColor(TEXTO_PLACEHOLD);
                    g2.setFont(getFont().deriveFont(Font.PLAIN));
                    FontMetrics fm = g2.getFontMetrics();
                    int x = getWidth() - fm.stringWidth(placeholder) - 12;
                    int y = (getHeight() - fm.getHeight()) / 2 + fm.getAscent();
                    g2.drawString(placeholder, Math.max(10, x), y);
                    g2.dispose();
                }
            }
        };

        campo.setHorizontalAlignment(JTextField.RIGHT);
        campo.setForeground(TEXTO_PRINCIPAL);
        campo.setCaretColor(TEXTO_PRINCIPAL);
        campo.setBackground(BG_CAMPO);
        campo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDE_NORMAL, 2, true),
                new EmptyBorder(6, 10, 6, 10)
        ));

        campo.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                campo.setBackground(BG_CAMPO_FOCO);
                campo.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDE_ACTIVO, 2, true),
                        new EmptyBorder(6, 10, 6, 10)
                ));
                campo.repaint();
            }

            @Override
            public void focusLost(FocusEvent e) {
                campo.setBackground(BG_CAMPO);
                campo.setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(BORDE_NORMAL, 2, true),
                        new EmptyBorder(6, 10, 6, 10)
                ));
                campo.repaint();
            }
        });
        return campo;
    }

    private static class BotonVisual extends JButton {
        private final JLabel lblSimbolo;
        private final JLabel lblNombre;
        private Color colorActual;

        public BotonVisual(String simbolo, String nombre, Color base, Color hover) {
            this.colorActual = base;
            setLayout(new GridLayout(2, 1, 0, 0));
            setBorder(new EmptyBorder(6, 6, 6, 6));
            setContentAreaFilled(false);
            setFocusPainted(false);
            setBorderPainted(false);
            setOpaque(false);
            setCursor(new Cursor(Cursor.HAND_CURSOR));

            lblSimbolo = new JLabel(simbolo, SwingConstants.CENTER);
            lblSimbolo.setForeground(Color.WHITE);

            lblNombre = new JLabel(nombre, SwingConstants.CENTER);
            lblNombre.setForeground(new Color(226, 232, 240));

            add(lblSimbolo);
            add(lblNombre);

            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) { colorActual = hover; repaint(); }
                @Override
                public void mouseExited(MouseEvent e)  { colorActual = base; repaint(); }
            });
        }

        @Override
        public void setIcon(Icon defaultIcon) {
            lblSimbolo.setIcon(defaultIcon);
        }

        @Override
        public void setText(String text) {
            if (lblNombre != null) {
                lblNombre.setText(text);
            }
        }

        public void actualizarFuentes(int tamSimbolo, int tamNombre) {
            lblSimbolo.setFont(new Font("SansSerif", Font.BOLD, tamSimbolo));
            lblNombre.setFont(new Font("SansSerif", Font.BOLD, tamNombre));
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(colorActual);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    private static class PanelTarjeta extends JPanel {
        private Color fondo;
        private Color borde;
        private final int radio;

        public PanelTarjeta(Color fondo, Color borde, int radio) {
            this.fondo = fondo;
            this.borde = borde;
            this.radio = radio;
            setOpaque(false);
        }

        public void setEstilo(Color nuevoFondo, Color nuevoBorde) {
            this.fondo = nuevoFondo;
            this.borde = nuevoBorde;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(fondo);
            g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radio, radio);
            g2.setColor(borde);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radio, radio);
            g2.dispose();
            super.paintComponent(g);
        }
    }

    public String getPrimerNumero() {
        return txtNum1.getText();
    }

    public String getSegundoNumero() {
        return txtNum2.getText();
    }

    public void setResultado(String texto) {
        hayError = false;
        panelResultado.setEstilo(FONDO_OK, BORDE_OK);
        lblResultado.setForeground(TEXTO_OK);
        lblResultado.setText(texto.replace("Resultado: ", ""));
        ajustarTamanos();
    }

    public void setError(String mensaje) {
        hayError = true;
        panelResultado.setEstilo(FONDO_ERROR, BORDE_ERROR);
        lblResultado.setForeground(TEXTO_ERROR);
        lblResultado.setText("<html><div style='text-align:right;'>⚠ " + mensaje + "</div></html>");
        ajustarTamanos();
    }

    public void limpiar() {
        hayError = false;
        txtNum1.setText("");
        txtNum2.setText("");
        lblConector.setText("•");
        panelResultado.setEstilo(BG_TARJETA, BORDE_NORMAL);
        lblResultado.setForeground(TEXTO_PRINCIPAL);
        lblResultado.setText(" ");
        ajustarTamanos();
        txtNum1.requestFocusInWindow();
    }

    public void addSumarListener(ActionListener l) { btnSumar.addActionListener(l); }
    public void addRestarListener(ActionListener l) { btnRestar.addActionListener(l); }
    public void addMultiplicarListener(ActionListener l) { btnMultiplicar.addActionListener(l); }
    public void addDividirListener(ActionListener l) { btnDividir.addActionListener(l); }
    public void addModuloListener(ActionListener l) { btnModulo.addActionListener(l); }
    public void addLimpiarListener(ActionListener l) { btnLimpiar.addActionListener(l); }
}