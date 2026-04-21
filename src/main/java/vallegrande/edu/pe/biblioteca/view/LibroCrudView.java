package vallegrande.edu.pe.biblioteca.view;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class LibroCrudView extends JFrame {

    public JTextField txtTitulo;
    public JTextField txtAutor;
    public JTextField txtAnio;

    public JButton btnAgregar;
    public JButton btnEditar;
    public JButton btnEliminar;
    public JButton btnVolver;

    public JTable tablaLibros;
    public DefaultTableModel modeloTabla;

    public LibroCrudView() {
        setTitle("CRUD DE LIBROS");
        setSize(800, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        Color fondo = new Color(245, 247, 250);

        JLabel lblTitulo = new JLabel("GESTIÓN DE LIBROS", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel panelFormulario = new JPanel(new GridLayout(3, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        panelFormulario.setBackground(fondo);

        panelFormulario.add(new JLabel("Título:"));
        txtTitulo = new JTextField();
        panelFormulario.add(txtTitulo);

        panelFormulario.add(new JLabel("Autor:"));
        txtAutor = new JTextField();
        panelFormulario.add(txtAutor);

        panelFormulario.add(new JLabel("Año:"));
        txtAnio = new JTextField();
        panelFormulario.add(txtAnio);

        add(panelFormulario, BorderLayout.WEST);

        modeloTabla = new DefaultTableModel(new String[]{"Título", "Autor", "Año"}, 0);
        tablaLibros = new JTable(modeloTabla);
        add(new JScrollPane(tablaLibros), BorderLayout.CENTER);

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