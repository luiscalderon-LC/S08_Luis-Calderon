package vallegrande.edu.pe.biblioteca;

import vallegrande.edu.pe.biblioteca.controller.LibroController;
import vallegrande.edu.pe.biblioteca.controller.PrestamoController;
import vallegrande.edu.pe.biblioteca.controller.UsuarioController;
import vallegrande.edu.pe.biblioteca.view.LibroCrudView;
import vallegrande.edu.pe.biblioteca.view.MiniPaginaView;
import vallegrande.edu.pe.biblioteca.view.PrestamoCrudView;
import vallegrande.edu.pe.biblioteca.view.UsuarioCrudView;

public class App {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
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
        });
    }
}