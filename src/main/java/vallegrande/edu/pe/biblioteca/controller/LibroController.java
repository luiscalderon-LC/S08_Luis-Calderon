package vallegrande.edu.pe.biblioteca.controller;

import vallegrande.edu.pe.biblioteca.model.Libro;
import vallegrande.edu.pe.biblioteca.view.LibroCrudView;
import vallegrande.edu.pe.biblioteca.view.MiniPaginaView;
import vallegrande.edu.pe.biblioteca.view.PrestamoCrudView;
import vallegrande.edu.pe.biblioteca.view.UsuarioCrudView;

import javax.swing.*;
import java.util.ArrayList;

public class LibroController {

    private final LibroCrudView view;
    private final ArrayList<Libro> listaLibros;

    public LibroController(LibroCrudView view) {
        this.view = view;
        this.listaLibros = new ArrayList<>();

        this.view.btnAgregar.addActionListener(e -> agregarLibro());
        this.view.btnEditar.addActionListener(e -> editarLibro());
        this.view.btnEliminar.addActionListener(e -> eliminarLibro());
        this.view.btnVolver.addActionListener(e -> volverMenu());
        this.view.tablaLibros.getSelectionModel().addListSelectionListener(e -> cargarCampos());

        listarLibros();
    }

    private void agregarLibro() {
        String titulo = view.txtTitulo.getText().trim();
        String autor = view.txtAutor.getText().trim();
        String anio = view.txtAnio.getText().trim();

        if (titulo.isEmpty() || autor.isEmpty() || anio.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Complete todos los campos");
            return;
        }

        listaLibros.add(new Libro(titulo, autor, anio));
        listarLibros();
        limpiarCampos();
    }

    private void editarLibro() {
        int fila = view.tablaLibros.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(view, "Seleccione un registro");
            return;
        }

        String titulo = view.txtTitulo.getText().trim();
        String autor = view.txtAutor.getText().trim();
        String anio = view.txtAnio.getText().trim();

        if (titulo.isEmpty() || autor.isEmpty() || anio.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Complete todos los campos");
            return;
        }

        Libro libro = listaLibros.get(fila);
        libro.setTitulo(titulo);
        libro.setAutor(autor);
        libro.setAnio(anio);

        listarLibros();
        limpiarCampos();
    }

    private void eliminarLibro() {
        int fila = view.tablaLibros.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(view, "Seleccione un registro");
            return;
        }

        listaLibros.remove(fila);
        listarLibros();
        limpiarCampos();
    }

    private void listarLibros() {
        view.modeloTabla.setRowCount(0);

        for (Libro libro : listaLibros) {
            view.modeloTabla.addRow(new Object[]{
                    libro.getTitulo(),
                    libro.getAutor(),
                    libro.getAnio()
            });
        }
    }

    private void cargarCampos() {
        int fila = view.tablaLibros.getSelectedRow();

        if (fila != -1) {
            Libro libro = listaLibros.get(fila);
            view.txtTitulo.setText(libro.getTitulo());
            view.txtAutor.setText(libro.getAutor());
            view.txtAnio.setText(libro.getAnio());
        }
    }

    private void limpiarCampos() {
        view.txtTitulo.setText("");
        view.txtAutor.setText("");
        view.txtAnio.setText("");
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