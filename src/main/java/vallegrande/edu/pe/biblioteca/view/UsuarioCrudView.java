package vallegrande.edu.pe.biblioteca.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class UsuarioCrudView extends JFrame {

    public JTextField txtNombre;
    public JTextField txtDni;
    public JTextField txtCorreo;

    public JButton btnAgregar;
    public JButton btnEditar;
    public JButton btnEliminar;
    public JButton btnVolver;

    public JTable tablaUsuarios;
    public DefaultTableModel modeloTabla;

    public UsuarioCrudView() {
        setTitle("CRUD DE USUARIOS");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        Color fondo = new Color(245, 247, 250);

        JLabel lblTitulo = new JLabel("GESTIÓN DE USUARIOS", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelFormulario.setBackground(fondo);

        panelFormulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("DNI:"));
        txtDni = new JTextField();
        panelFormulario.add(txtDni);

        panelFormulario.add(new JLabel("Correo:"));
        txtCorreo = new JTextField();
        panelFormulario.add(txtCorreo);

        add(panelFormulario, BorderLayout.WEST);

        modeloTabla = new DefaultTableModel(new String[]{"Nombre", "DNI", "Correo"}, 0);
        tablaUsuarios = new JTable(modeloTabla);
        add(new JScrollPane(tablaUsuarios), BorderLayout.CENTER);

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