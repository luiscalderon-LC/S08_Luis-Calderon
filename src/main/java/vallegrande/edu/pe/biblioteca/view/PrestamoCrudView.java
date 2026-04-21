package vallegrande.edu.pe.biblioteca.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class PrestamoCrudView extends JFrame {

    public JTextField txtLibro;
    public JTextField txtUsuario;
    public JTextField txtFecha;

    public JButton btnAgregar;
    public JButton btnEditar;
    public JButton btnEliminar;
    public JButton btnVolver;

    public JTable tablaPrestamos;
    public DefaultTableModel modeloTabla;

    public PrestamoCrudView() {
        setTitle("CRUD DE PRÉSTAMOS");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        Color fondo = new Color(245, 247, 250);

        JLabel lblTitulo = new JLabel("GESTIÓN DE PRÉSTAMOS", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelFormulario.setBackground(fondo);

        panelFormulario.add(new JLabel("Libro:"));
        txtLibro = new JTextField();
        panelFormulario.add(txtLibro);

        panelFormulario.add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        panelFormulario.add(txtUsuario);

        panelFormulario.add(new JLabel("Fecha:"));
        txtFecha = new JTextField();
        panelFormulario.add(txtFecha);

        add(panelFormulario, BorderLayout.WEST);

        modeloTabla = new DefaultTableModel(new String[]{"Libro", "Usuario", "Fecha"}, 0);
        tablaPrestamos = new JTable(modeloTabla);
        add(new JScrollPane(tablaPrestamos), BorderLayout.CENTER);

        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(fondo);

        btnAgregar = new JButton("➕ Agregar");
        btnEditar = new JButton("✏ Editar");
        btnEliminar = new JButton("🗑 Eliminar");
        btnVolver = new JButton("⬅ Volver");

        panelBotones.add(btnAgregar);
        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnVolver);

        add(panelBotones, BorderLayout.SOUTH);

        getContentPane().setBackground(fondo);
        setVisible(true);
    }
}