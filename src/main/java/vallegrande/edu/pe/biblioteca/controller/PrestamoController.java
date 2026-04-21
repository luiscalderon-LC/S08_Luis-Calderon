package vallegrande.edu.pe.biblioteca.controller;

import vallegrande.edu.pe.biblioteca.model.Prestamo;
import vallegrande.edu.pe.biblioteca.view.LibroCrudView;
import vallegrande.edu.pe.biblioteca.view.MiniPaginaView;
import vallegrande.edu.pe.biblioteca.view.PrestamoCrudView;
import vallegrande.edu.pe.biblioteca.view.UsuarioCrudView;

import javax.swing.*;
import java.util.ArrayList;

public class PrestamoController {

    private final PrestamoCrudView view;
    private final ArrayList<Prestamo> listaPrestamos;

    public PrestamoController(PrestamoCrudView view) {
        this.view = view;
        this.listaPrestamos = new ArrayList<>();

        this.view.btnAgregar.addActionListener(e -> agregarPrestamo());
        this.view.btnEditar.addActionListener(e -> editarPrestamo());
        this.view.btnEliminar.addActionListener(e -> eliminarPrestamo());
        this.view.btnVolver.addActionListener(e -> volverMenu());
        this.view.tablaPrestamos.getSelectionModel().addListSelectionListener(e -> cargarCampos());

        listarPrestamos();
    }

    private void agregarPrestamo() {
        String libro = view.txtLibro.getText().trim();
        String usuario = view.txtUsuario.getText().trim();
        String fecha = view.txtFecha.getText().trim();

        if (libro.isEmpty() || usuario.isEmpty() || fecha.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Complete todos los campos");
            return;
        }

        listaPrestamos.add(new Prestamo(libro, usuario, fecha));
        listarPrestamos();
        limpiarCampos();
    }

    private void editarPrestamo() {
        int fila = view.tablaPrestamos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(view, "Seleccione un registro");
            return;
        }

        String libro = JOptionPane.showInputDialog(view, "Modificar libro:", listaPrestamos.get(fila).getLibro());
        String usuario = JOptionPane.showInputDialog(view, "Modificar usuario:", listaPrestamos.get(fila).getUsuario());
        String fecha = JOptionPane.showInputDialog(view, "Modificar fecha:", listaPrestamos.get(fila).getFecha());

        if (libro == null || usuario == null || fecha == null) {
            return;
        }

        if (libro.trim().isEmpty() || usuario.trim().isEmpty() || fecha.trim().isEmpty()) {
            JOptionPane.showMessageDialog(view, "Complete todos los campos");
            return;
        }

        Prestamo prestamo = listaPrestamos.get(fila);
        prestamo.setLibro(libro);
        prestamo.setUsuario(usuario);
        prestamo.setFecha(fecha);

        listarPrestamos();
        limpiarCampos();
    }

    private void eliminarPrestamo() {
        int fila = view.tablaPrestamos.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(view, "Seleccione un registro");
            return;
        }

        listaPrestamos.remove(fila);
        listarPrestamos();
        limpiarCampos();
    }

    private void listarPrestamos() {
        view.modeloTabla.setRowCount(0);

        for (Prestamo prestamo : listaPrestamos) {
            view.modeloTabla.addRow(new Object[]{
                    prestamo.getLibro(),
                    prestamo.getUsuario(),
                    prestamo.getFecha()
            });
        }
    }

    private void cargarCampos() {
        int fila = view.tablaPrestamos.getSelectedRow();

        if (fila != -1) {
            Prestamo prestamo = listaPrestamos.get(fila);
            view.txtLibro.setText(prestamo.getLibro());
            view.txtUsuario.setText(prestamo.getUsuario());
            view.txtFecha.setText(prestamo.getFecha());
        }
    }

    private void limpiarCampos() {
        view.txtLibro.setText("");
        view.txtUsuario.setText("");
        view.txtFecha.setText("");
    }

    private void volverMenu() {
        view.dispose();

        MiniPaginaView menu = new MiniPaginaView();

        menu.btnLibros.addActionListener(e -> {
            menu.dispose();
            LibroCrudView vista = new LibroCrudView();
            new LibroController(vista);
        });

        menu.btnPrestamos.addActionListener(e -> {
            menu.dispose();
            PrestamoCrudView vista = new PrestamoCrudView();
            new PrestamoController(vista);
        });

        menu.btnUsuarios.addActionListener(e -> {
            menu.dispose();
            UsuarioCrudView vista = new UsuarioCrudView();
            new UsuarioController(vista);
        });
    }
}