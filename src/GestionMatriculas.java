
import javax.swing.*;
import javax.swing.border.TitledBorder;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.KeyEvent;
import java.util.ArrayList;

public class GestionMatriculas {

    public static void main(String[] args) {
        ArrayList<String> listaMatriculas = new ArrayList<>();

        JFrame ventana = new JFrame("Gestión de matrículas");
        ventana.setSize(780, 480);
        ventana.setMinimumSize(new Dimension(720, 440));
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);
        ventana.setLayout(new BorderLayout(12, 12));

        // Paleta accesible (WCAG AA)
        Color colorBarra = new Color(15, 23, 42);      // #0F172A
        Color colorFondo = new Color(241, 245, 249);   // #F1F5F9
        Color colorAcento = new Color(67, 56, 202);    // #4338CA
        Color colorTexto = new Color(0, 2, 9);         // #000209
        Color colorAmbar = new Color(251, 191, 36);    // #FBBF24
        Color colorBotones = new Color(200, 225, 237); // #C8E1ED
        Color colorExito = new Color(22, 101, 52);     // #166534
        Color colorError = new Color(153, 27, 27);     // #991B1B

        ventana.getContentPane().setBackground(colorFondo);

        // 1. BARRA LATERAL IZQUIERDA (WEST)
        JPanel panelLateral = new JPanel(new GridLayout(4, 1, 5, 5));
        panelLateral.setBackground(colorBarra);
        panelLateral.setBorder(BorderFactory.createEmptyBorder(20, 18, 20, 18));

        JLabel lblTitulo = new JLabel("MATRÍCULAS", SwingConstants.CENTER);
        lblTitulo.setForeground(Color.WHITE);

        JLabel lblCentro = new JLabel("Centro Educativo", SwingConstants.CENTER);
        lblCentro.setForeground(new Color(203, 213, 224));

        JLabel lblContador = new JLabel("Total: 0", SwingConstants.CENTER);
        lblContador.setForeground(colorAmbar);
        lblContador.getAccessibleContext().setAccessibleName("Contador de matrículas");
        lblContador.getAccessibleContext().setAccessibleDescription("Muestra el número total de matrículas registradas");

        panelLateral.add(lblTitulo);
        panelLateral.add(lblCentro);
        panelLateral.add(new JLabel(""));
        panelLateral.add(lblContador);

        ventana.add(panelLateral, BorderLayout.WEST);

        // 2. ZONA CENTRAL DIVIDIDA EN DOS COLUMNAS (CENTER)
        JPanel panelCentro = new JPanel(new GridLayout(1, 2, 15, 0));
        panelCentro.setBackground(colorFondo);
        panelCentro.setBorder(BorderFactory.createEmptyBorder(15, 5, 5, 15));

        // --- COLUMNA IZQUIERDA: Los dos formularios ---
        JPanel columnaIzquierda = new JPanel(new GridLayout(2, 1, 0, 12));
        columnaIzquierda.setBackground(colorFondo);

        // Bloque 1: Datos Personales
        JPanel panelPersonales = new JPanel(new GridBagLayout());
        panelPersonales.setBackground(Color.WHITE);
        TitledBorder bordePersonales = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225)), "1. Datos del alumno",
                0, 0, null, colorAcento);
        panelPersonales.setBorder(BorderFactory.createCompoundBorder(
                bordePersonales, BorderFactory.createEmptyBorder(6, 10, 6, 10)));

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setForeground(colorTexto);
        JTextField txtNombre = new JTextField();
        txtNombre.setForeground(colorTexto);
        lblNombre.setLabelFor(txtNombre);
        lblNombre.setDisplayedMnemonic(KeyEvent.VK_N);
        txtNombre.getAccessibleContext().setAccessibleName("Nombre del alumno");
        txtNombre.getAccessibleContext().setAccessibleDescription("Introduce el nombre del alumno. Campo obligatorio.");

        JLabel lblApellidos = new JLabel("Apellidos:");
        lblApellidos.setForeground(colorTexto);
        JTextField txtApellidos = new JTextField();
        txtApellidos.setForeground(colorTexto);
        lblApellidos.setLabelFor(txtApellidos);
        lblApellidos.setDisplayedMnemonic(KeyEvent.VK_A);
        txtApellidos.getAccessibleContext().setAccessibleName("Apellidos del alumno");
        txtApellidos.getAccessibleContext().setAccessibleDescription("Introduce los apellidos del alumno. Campo obligatorio.");

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setForeground(colorTexto);
        JTextField txtCorreo = new JTextField();
        txtCorreo.setForeground(colorTexto);
        lblCorreo.setLabelFor(txtCorreo);
        lblCorreo.setDisplayedMnemonic(KeyEvent.VK_C);
        txtCorreo.getAccessibleContext().setAccessibleName("Correo electrónico");
        txtCorreo.getAccessibleContext().setAccessibleDescription("Introduce un correo válido con formato usuario@dominio.ext");

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 4, 5, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        panelPersonales.add(lblNombre, gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelPersonales.add(txtNombre, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
        panelPersonales.add(lblApellidos, gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelPersonales.add(txtApellidos, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.3;
        panelPersonales.add(lblCorreo, gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelPersonales.add(txtCorreo, gbc);

        // Bloque 2: Datos Académicos
        JPanel panelAcademicos = new JPanel(new GridBagLayout());
        panelAcademicos.setBackground(Color.WHITE);
        TitledBorder bordeAcademicos = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225)), "2. Datos del curso",
                0, 0, null, colorAcento);
        panelAcademicos.setBorder(BorderFactory.createCompoundBorder(
                bordeAcademicos, BorderFactory.createEmptyBorder(6, 10, 6, 10)));

        JLabel lblCiclo = new JLabel("Ciclo:");
        lblCiclo.setForeground(colorTexto);
        String[] ciclos = {"DAM1", "DAM2", "DAW1", "DAW2", "ASIR1", "ASIR2"};
        JComboBox<String> cmbCiclo = new JComboBox<>(ciclos);
        cmbCiclo.setBackground(Color.WHITE);
        cmbCiclo.setForeground(colorTexto);
        lblCiclo.setLabelFor(cmbCiclo);
        cmbCiclo.getAccessibleContext().setAccessibleName("Ciclo formativo");
        cmbCiclo.getAccessibleContext().setAccessibleDescription("Selecciona el ciclo formativo en el que se matricula el alumno");

        JLabel lblTurno = new JLabel("Turno:");
        lblTurno.setForeground(colorTexto);
        JPanel panelTurno = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        panelTurno.setBackground(Color.WHITE);

        JRadioButton rdbManana = new JRadioButton("Mañana", true);
        JRadioButton rdbTarde = new JRadioButton("Tarde");
        rdbManana.setBackground(Color.WHITE);
        rdbManana.setForeground(colorTexto);
        rdbManana.getAccessibleContext().setAccessibleName("Turno de mañana");
        rdbManana.getAccessibleContext().setAccessibleDescription("Selecciona el horario de mañana");

        rdbTarde.setBackground(Color.WHITE);
        rdbTarde.setForeground(colorTexto);
        rdbTarde.getAccessibleContext().setAccessibleName("Turno de tarde");
        rdbTarde.getAccessibleContext().setAccessibleDescription("Selecciona el horario de tarde");

        ButtonGroup grupoTurno = new ButtonGroup();
        grupoTurno.add(rdbManana);
        grupoTurno.add(rdbTarde);
        panelTurno.add(rdbManana);
        panelTurno.add(rdbTarde);

        JLabel lblEstadoCurso = new JLabel("Estado:");
        lblEstadoCurso.setForeground(colorTexto);
        JCheckBox chkMatriculado = new JCheckBox("Matriculado", true);
        chkMatriculado.setBackground(Color.WHITE);
        chkMatriculado.setForeground(colorTexto);
        chkMatriculado.getAccessibleContext().setAccessibleName("Estado de matrícula");
        chkMatriculado.getAccessibleContext().setAccessibleDescription("Marca esta casilla si el alumno figura como matriculado");

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        panelAcademicos.add(lblCiclo, gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelAcademicos.add(cmbCiclo, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
        panelAcademicos.add(lblTurno, gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelAcademicos.add(panelTurno, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.weightx = 0.3;
        panelAcademicos.add(lblEstadoCurso, gbc);
        gbc.gridx = 1; gbc.weightx = 0.7;
        panelAcademicos.add(chkMatriculado, gbc);

        columnaIzquierda.add(panelPersonales);
        columnaIzquierda.add(panelAcademicos);

        // --- COLUMNA DERECHA: Área de texto grande para registros ---
        JPanel columnaDerecha = new JPanel(new BorderLayout(5, 5));
        columnaDerecha.setBackground(Color.WHITE);
        TitledBorder bordeListado = BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(203, 213, 225)), "3. Listado de matriculados",
                0, 0, null, colorAcento);
        columnaDerecha.setBorder(bordeListado);

        JTextArea txtArea = new JTextArea("No hay matrículas registradas.");
        txtArea.setEditable(false);
        txtArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        txtArea.setBackground(new Color(248, 250, 252));
        txtArea.setForeground(colorTexto);
        txtArea.getAccessibleContext().setAccessibleName("Listado de matrículas registradas");
        txtArea.getAccessibleContext().setAccessibleDescription("Muestra todas las matrículas guardadas en memoria");

        JScrollPane scrollPane = new JScrollPane(txtArea);
        columnaDerecha.add(scrollPane, BorderLayout.CENTER);

        panelCentro.add(columnaIzquierda);
        panelCentro.add(columnaDerecha);
        ventana.add(panelCentro, BorderLayout.CENTER);

        // 3. ZONA INFERIOR (SOUTH): Botones del mismo ancho y barra de estado
        JPanel panelInferior = new JPanel(new BorderLayout(10, 5));
        panelInferior.setBackground(colorFondo);
        panelInferior.setBorder(BorderFactory.createEmptyBorder(5, 15, 12, 15));

        JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.RIGHT, 0, 0));
        panelBotones.setBackground(colorFondo);

        // GridLayout(1, 4) fuerza a que los 4 botones tengan exactamente la misma anchura
        JPanel rejillaBotones = new JPanel(new GridLayout(1, 4, 8, 0));
        rejillaBotones.setBackground(colorFondo);

        JButton btnAyuda = new JButton("Ayuda");
        btnAyuda.setBackground(colorBotones);
        btnAyuda.setForeground(new Color(71, 85, 105));
        btnAyuda.setMnemonic(KeyEvent.VK_Y);
        btnAyuda.getAccessibleContext().setAccessibleName("Ayuda");
        btnAyuda.getAccessibleContext().setAccessibleDescription("Abre una ventana con las instrucciones y atajos de teclado");

        JButton btnLimpiar = new JButton("Limpiar campos");
        btnLimpiar.setBackground(colorBotones);
        btnLimpiar.setForeground(colorTexto);
        btnLimpiar.setMnemonic(KeyEvent.VK_L);
        btnLimpiar.getAccessibleContext().setAccessibleName("Limpiar campos");
        btnLimpiar.getAccessibleContext().setAccessibleDescription("Borra los datos del formulario sin eliminar las matrículas guardadas");

        JButton btnMostrar = new JButton("Mostrar matrículas");
        btnMostrar.setBackground(colorBotones);
        btnMostrar.setForeground(colorTexto);
        btnMostrar.setMnemonic(KeyEvent.VK_M);
        btnMostrar.getAccessibleContext().setAccessibleName("Mostrar matrículas");
        btnMostrar.getAccessibleContext().setAccessibleDescription("Actualiza y muestra todas las matrículas registradas en el listado");

        JButton btnGuardar = new JButton("Guardar matrícula");
        btnGuardar.setBackground(colorAcento);
        btnGuardar.setForeground(Color.WHITE);
        btnGuardar.setMnemonic(KeyEvent.VK_G);
        btnGuardar.getAccessibleContext().setAccessibleName("Guardar matrícula");
        btnGuardar.getAccessibleContext().setAccessibleDescription("Valida los datos introducidos y registra la matrícula en memoria");

        rejillaBotones.add(btnAyuda);
        rejillaBotones.add(btnLimpiar);
        rejillaBotones.add(btnMostrar);
        rejillaBotones.add(btnGuardar);
        panelBotones.add(rejillaBotones);

        JLabel lblEstado = new JLabel("Estado: aplicación preparada.");
        lblEstado.setForeground(colorBarra);
        lblEstado.getAccessibleContext().setAccessibleName("Barra de estado");
        lblEstado.getAccessibleContext().setAccessibleDescription("Muestra mensajes de confirmación o error de la aplicación");

        panelInferior.add(lblEstado, BorderLayout.WEST);
        panelInferior.add(panelBotones, BorderLayout.EAST);

        ventana.add(panelInferior, BorderLayout.SOUTH);

        // --- TOOLTIPS AL PASAR EL RATÓN ---
        JComponent[] componentes = {
                lblContador, lblNombre, txtNombre, lblApellidos, txtApellidos,
                lblCorreo, txtCorreo, lblCiclo, cmbCiclo, lblTurno, rdbManana,
                rdbTarde, lblEstadoCurso, chkMatriculado, txtArea, btnAyuda,
                btnLimpiar, btnMostrar, btnGuardar, lblEstado
        };
        for (JComponent c : componentes) {
            String desc = c.getAccessibleContext().getAccessibleDescription();
            if (desc == null && c instanceof JLabel lbl && lbl.getLabelFor() != null) {
                desc = lbl.getLabelFor().getAccessibleContext().getAccessibleDescription();
            }
            if (desc != null) c.setToolTipText(desc);
        }
        lblTurno.setToolTipText("Selecciona si el alumno asiste en turno de mañana o de tarde");
        lblEstadoCurso.setToolTipText(chkMatriculado.getAccessibleContext().getAccessibleDescription());

        // --- ESCALADO DINÁMICO EQUILIBRADO ---
        ventana.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int w = ventana.getWidth();
                int h = ventana.getHeight();

                float factorW = w / 780f;
                float factorH = h / 480f;
                float factor = Math.max(1.0f, Math.min(1.55f, Math.min(factorW, factorH)));

                int tamFuente = Math.round(12 * factor);
                int tamTitulo = Math.round(14 * factor);
                int altoCampo = Math.round(28 * factor);

                Font fuenteBase = new Font("SansSerif", Font.PLAIN, tamFuente);
                Font fuenteNegrita = new Font("SansSerif", Font.BOLD, tamFuente);
                Font fuenteBorde = new Font("SansSerif", Font.BOLD, Math.round(12.5f * factor));

                for (JComponent c : componentes) {
                    if (c == txtArea) {
                        c.setFont(new Font("Monospaced", Font.PLAIN, tamFuente));
                    } else if (c instanceof JLabel) {
                        c.setFont(fuenteNegrita);
                    } else {
                        c.setFont(fuenteBase);
                    }
                }
                lblTitulo.setFont(new Font("SansSerif", Font.BOLD, tamTitulo));
                lblCentro.setFont(fuenteBase);

                bordePersonales.setTitleFont(fuenteBorde);
                bordeAcademicos.setTitleFont(fuenteBorde);
                bordeListado.setTitleFont(fuenteBorde);

                Dimension dimCampo = new Dimension(180, altoCampo);
                txtNombre.setPreferredSize(dimCampo);
                txtApellidos.setPreferredSize(dimCampo);
                txtCorreo.setPreferredSize(dimCampo);
                cmbCiclo.setPreferredSize(dimCampo);

                int padLateral = Math.round(16 * factor);
                panelLateral.setBorder(BorderFactory.createEmptyBorder(20, padLateral, 20, padLateral));

                int sepVertical = Math.max(5, Math.round((h - 320) / 14f));
                sepVertical = Math.min(sepVertical, 22);
                GridBagLayout gbl1 = (GridBagLayout) panelPersonales.getLayout();
                GridBagLayout gbl2 = (GridBagLayout) panelAcademicos.getLayout();

                for (Component comp : panelPersonales.getComponents()) {
                    GridBagConstraints c = gbl1.getConstraints(comp);
                    c.insets = new Insets(sepVertical, 6, sepVertical, 6);
                    gbl1.setConstraints(comp, c);
                }
                for (Component comp : panelAcademicos.getComponents()) {
                    GridBagConstraints c = gbl2.getConstraints(comp);
                    c.insets = new Insets(sepVertical, 6, sepVertical, 6);
                    gbl2.setConstraints(comp, c);
                }

                ventana.revalidate();
                ventana.repaint();
            }
        });

        // --- FUNCIONALIDAD DE LOS BOTONES ---

        btnGuardar.addActionListener(e -> {
            String nombre = txtNombre.getText().trim();
            String apellidos = txtApellidos.getText().trim();
            String correo = txtCorreo.getText().trim();

            if (nombre.isEmpty()) {
                lblEstado.setText("✗ Error: el campo Nombre es obligatorio.");
                lblEstado.setForeground(colorError);
                JOptionPane.showMessageDialog(ventana, "Por favor, introduce el nombre del alumno.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                txtNombre.requestFocusInWindow();
                return;
            }

            if (apellidos.isEmpty()) {
                lblEstado.setText("✗ Error: el campo Apellidos es obligatorio.");
                lblEstado.setForeground(colorError);
                JOptionPane.showMessageDialog(ventana, "Por favor, introduce los apellidos del alumno.", "Error de validación", JOptionPane.ERROR_MESSAGE);
                txtApellidos.requestFocusInWindow();
                return;
            }

            if (!correo.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
                lblEstado.setText("✗ Error: correo incorrecto (formato usuario@dominio.ext).");
                lblEstado.setForeground(colorError);
                JOptionPane.showMessageDialog(ventana, "El correo electrónico no es válido.\nDebe tener el formato usuario@dominio.ext", "Error de validación", JOptionPane.ERROR_MESSAGE);
                txtCorreo.requestFocusInWindow();
                return;
            }

            String ciclo = (String) cmbCiclo.getSelectedItem();
            String turno = rdbManana.isSelected() ? "Mañana" : "Tarde";
            String estadoMatricula = chkMatriculado.isSelected() ? "Matriculado" : "Pendiente";

            String registro = String.format("%d. %s %s | %s | %s (%s) - [%s]",
                    listaMatriculas.size() + 1, nombre, apellidos, correo, ciclo, turno, estadoMatricula);
            listaMatriculas.add(registro);

            lblContador.setText("Total: " + listaMatriculas.size());
            lblEstado.setText("✓ Matrícula guardada correctamente.");
            lblEstado.setForeground(colorExito);

            JOptionPane.showMessageDialog(ventana, "Matrícula registrada con éxito para " + nombre + " " + apellidos + ".", "Confirmación", JOptionPane.INFORMATION_MESSAGE);
            txtNombre.requestFocusInWindow();
        });

        btnLimpiar.addActionListener(e -> {
            txtNombre.setText("");
            txtApellidos.setText("");
            txtCorreo.setText("");
            cmbCiclo.setSelectedIndex(0);
            rdbManana.setSelected(true);
            chkMatriculado.setSelected(true);

            lblEstado.setText("✓ Formulario limpiado.");
            lblEstado.setForeground(colorExito);
            txtNombre.requestFocusInWindow();
        });

        btnMostrar.addActionListener(e -> {
            if (listaMatriculas.isEmpty()) {
                txtArea.setText("No hay matrículas registradas.");
                lblEstado.setText("Estado: no hay registros para mostrar.");
                lblEstado.setForeground(colorBarra);
            } else {
                StringBuilder sb = new StringBuilder();
                for (String m : listaMatriculas) {
                    sb.append(m).append("\n");
                }
                txtArea.setText(sb.toString());
                txtArea.setCaretPosition(0);
                lblEstado.setText("✓ Mostrando " + listaMatriculas.size() + " matrícula(s).");
                lblEstado.setForeground(colorExito);
            }
        });

        btnAyuda.addActionListener(e -> {
            String textoAyuda = """
                    INSTRUCCIONES DE USO:
                    1. Rellena Nombre, Apellidos y Correo (usuario@dominio.ext).
                    2. Selecciona el Ciclo, el Turno y si está matriculado.
                    3. Pulsa 'Guardar matrícula' para registrarlo en memoria.
                    4. Usa 'Mostrar matrículas' para ver el listado completo.
                    5. Usa 'Limpiar campos' para vaciar el formulario sin perder registros.

                    ATAJOS DE TECLADO DISPONIBLES:
                    • Alt + N : Ir al campo Nombre
                    • Alt + A : Ir al campo Apellidos
                    • Alt + C : Ir al campo Correo
                    • Alt + G : Guardar matrícula
                    • Alt + L : Limpiar campos
                    • Alt + M : Mostrar matrículas
                    • Alt + Y : Abrir esta ayuda
                    • Tab / Shift + Tab : Moverse entre campos
                    """;
            JOptionPane.showMessageDialog(ventana, textoAyuda, "Ayuda - Gestión de Matrículas", JOptionPane.INFORMATION_MESSAGE);
        });

        System.out.println("Nombre accesible txtNombre: " + txtNombre.getAccessibleContext().getAccessibleName());
        System.out.println("Descripción accesible txtNombre: " + txtNombre.getAccessibleContext().getAccessibleDescription());

        ventana.setVisible(true);
        txtNombre.requestFocusInWindow();
    }
}