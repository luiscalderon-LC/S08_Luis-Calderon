package vallegrande.edu.pe.biblioteca.view;

import javax.swing.*;
import java.awt.*;

public class MiniPaginaView extends JFrame {

    public JButton btnLibros;
    public JButton btnPrestamos;
    public JButton btnUsuarios;

    public MiniPaginaView() {
        setTitle("Sistema de Gestión de Biblioteca");
        setSize(600, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        Color fondo = new Color(245, 247, 250);
        Color azul = new Color(41, 128, 185);

        JPanel panelTitulo = new JPanel(new BorderLayout());
        panelTitulo.setBackground(fondo);

        JLabel lblTitulo = new JLabel("SISTEMA DE GESTIÓN DE BIBLIOTECA", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        panelTitulo.add(lblTitulo, BorderLayout.NORTH);

        JLabel lblLogo = new JLabel("📚", SwingConstants.CENTER);
        lblLogo.setFont(new Font("Arial", Font.PLAIN, 60));
        panelTitulo.add(lblLogo, BorderLayout.CENTER);

        add(panelTitulo, BorderLayout.NORTH);

        JPanel panelBotones = new JPanel(new GridLayout(3, 1, 15, 15));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(30, 100, 30, 100));
        panelBotones.setBackground(fondo);

        btnLibros = new JButton("📘 CRUD LIBROS");
        btnPrestamos = new JButton("📝 CRUD PRÉSTAMOS");
        btnUsuarios = new JButton("👤 CRUD USUARIOS");

        btnLibros.setFont(new Font("Arial", Font.BOLD, 16));
        btnPrestamos.setFont(new Font("Arial", Font.BOLD, 16));
        btnUsuarios.setFont(new Font("Arial", Font.BOLD, 16));

        btnLibros.setBackground(azul);
        btnPrestamos.setBackground(azul);
        btnUsuarios.setBackground(azul);

        btnLibros.setForeground(Color.WHITE);
        btnPrestamos.setForeground(Color.WHITE);
        btnUsuarios.setForeground(Color.WHITE);

        panelBotones.add(btnLibros);
        panelBotones.add(btnPrestamos);
        panelBotones.add(btnUsuarios);

        add(panelBotones, BorderLayout.CENTER);

        getContentPane().setBackground(fondo);
        setVisible(true);
    }
}