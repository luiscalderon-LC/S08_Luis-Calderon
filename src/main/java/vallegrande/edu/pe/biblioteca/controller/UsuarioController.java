package vallegrande.edu.pe.biblioteca.controller;

import vallegrande.edu.pe.biblioteca.model.Usuario;
import vallegrande.edu.pe.biblioteca.view.LibroCrudView;
import vallegrande.edu.pe.biblioteca.view.MiniPaginaView;
import vallegrande.edu.pe.biblioteca.view.PrestamoCrudView;
import vallegrande.edu.pe.biblioteca.view.UsuarioCrudView;

import javax.swing.*;
import java.util.ArrayList;

public class UsuarioController {

    private final UsuarioCrudView view;
    private final ArrayList<Usuario> listaUsuarios;

    public UsuarioController(UsuarioCrudView view) {
        this.view = view;
        this.listaUsuarios = new ArrayList<>();

        this.view.btnAgregar.addActionListener(e -> agregarUsuario());
        this.view.btnEditar.addActionListener(e -> editarUsuario());
        this.view.btnEliminar.addActionListener(e -> eliminarUsuario());
        this.view.btnVolver.addActionListener(e -> volverMenu());
        this.view.tablaUsuarios.getSelectionModel().addListSelectionListener(e -> cargarCampos());

        listarUsuarios();
    }

    private void agregarUsuario() {
        String nombre = view.txtNombre.getText().trim();
        String dni = view.txtDni.getText().trim();
        String correo = view.txtCorreo.getText().trim();

        if (nombre.isEmpty() || dni.isEmpty() || correo.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Complete todos los campos");
            return;
        }

        listaUsuarios.add(new Usuario(nombre, dni, correo));
        listarUsuarios();
        limpiarCampos();
    }

    private void editarUsuario() {
        int fila = view.tablaUsuarios.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(view, "Seleccione un registro");
            return;
        }

        String nombre = view.txtNombre.getText().trim();
        String dni = view.txtDni.getText().trim();
        String correo = view.txtCorreo.getText().trim();

        if (nombre.isEmpty() || dni.isEmpty() || correo.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Complete todos los campos");
            return;
        }

        Usuario usuario = listaUsuarios.get(fila);
        usuario.setNombre(nombre);
        usuario.setDni(dni);
        usuario.setCorreo(correo);

        listarUsuarios();
        limpiarCampos();
    }

    private void eliminarUsuario() {
        int fila = view.tablaUsuarios.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(view, "Seleccione un registro");
            return;
        }

        listaUsuarios.remove(fila);
        listarUsuarios();
        limpiarCampos();
    }

    private void listarUsuarios() {
        view.modeloTabla.setRowCount(0);

        for (Usuario usuario : listaUsuarios) {
            view.modeloTabla.addRow(new Object[]{
                    usuario.getNombre(),
                    usuario.getDni(),
                    usuario.getCorreo()
            });
        }
    }

    private void cargarCampos() {
        int fila = view.tablaUsuarios.getSelectedRow();

        if (fila != -1) {
            Usuario usuario = listaUsuarios.get(fila);
            view.txtNombre.setText(usuario.getNombre());
            view.txtDni.setText(usuario.getDni());
            view.txtCorreo.setText(usuario.getCorreo());
        }
    }

    private void limpiarCampos() {
        view.txtNombre.setText("");
        view.txtDni.setText("");
        view.txtCorreo.setText("");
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