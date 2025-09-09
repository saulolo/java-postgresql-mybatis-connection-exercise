package org.education.view;

import org.education.services.ConnectionService;

import javax.swing.*;
import java.awt.*;

/**
 * Clase que representa la interfaz de usuario (vista) de la aplicación.
 */
public class ConnectionView extends JFrame {
    private JPanel mainPanel;
    private JButton btnConectarBD;
    private final ConnectionService connectionService = new ConnectionService();


    /**
     * Constructor de la vista de la conexión.
     * <p>
     * Inicializa los componentes de la interfaz de usuario y configura las propiedades
     * básicas de la ventana.
     * </p>
     */
    public ConnectionView() {
        initComponents();

        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLocationRelativeTo(null);
        this.setTitle("Conexión a la BD usand My Batis");
        this.add(mainPanel);
        this.pack();
        this.setVisible(true);
    }

    /**
     * Inicializa y organiza los componentes de la interfaz de usuario.
     * <p>
     * Se encarga de crear el panel principal y el botón, y de configurar su disposición
     * y estilo.
     * </p>
     */
    private void initComponents() {
        mainPanel = new JPanel();
        mainPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(50, 50, 50, 50));

        btnConectarBD = new JButton("Conectar a la DB");
        btnConectarBD.setPreferredSize(new Dimension(200, 30));

        mainPanel.add(btnConectarBD);

        addEventHandler();
    }



    /**
     * Agrega los manejadores de eventos (listeners) a los componentes.
     * <p>
     * Configura el ActionListener del botón para que al hacer clic,
     * se intente conectar a la base de datos y se muestre un cuadro de diálogo
     * con el resultado de la operación.
     * </p>
     */
    private void addEventHandler() {
        btnConectarBD.addActionListener(e -> {
            try {
                String version = connectionService.getVersionPostgresql();
                if (version != null) {
                    JOptionPane.showMessageDialog(this,
                            "Conexión exitosa, la versión de PostgreSQL es:\n" + version,
                            "Éxito", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "La conexión se estableció, pero no se pudo obtener la versión de PostgreSQL.",
                            "Advertencia", JOptionPane.WARNING_MESSAGE);
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error de conexión: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}