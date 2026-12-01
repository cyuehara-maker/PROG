package tipos;

import java.util.ArrayList;
import java.util.List;

public class EntidadBiblioteca {

    private final String nombre;
    private final List<EntidadLibro> libros;

    public EntidadBiblioteca(String nombre) {
        this.nombre = nombre;
        libros = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public List<EntidadLibro> getLibros() {
        return new ArrayList<>(libros);
    }

    public Boolean agregar(EntidadLibro libro) {

        if (libro == null || libros.contains(libro)) {
            return false;
        }

        libros.add(libro);
        return true;
    }

    public EntidadLibro buscar(String isbn) {

        for (EntidadLibro libro : libros) {
            if (libro.getISBN().equals(isbn)) {
                return libro;
            }
        }

        return null;
    }

    public EntidadLibro eliminar(String isbn) {

        EntidadLibro libro = buscar(isbn);
        libros.remove(libro);
        return libro;
    }

    public Integer contar() {
        return libros.size();
    }
    
    public void mostrar() {
        for (int i = 0; i < libros.size(); i++) {
            System.out.println(i + 1 + ". " + libros.get(i));
        }
    }

    public List<EntidadLibro> filtrarPorPrestado() {
        // return libros.stream().filter(e -> e.getPrestado()).toList();

        ArrayList<EntidadLibro> prestados = new ArrayList<>();

        for (EntidadLibro libro : libros) {
            if (libro.getPrestado()) {
                prestados.add(libro);
            }
        }

        return prestados;
    }

    public EntidadLibro obtenerMayorAntiguedad() {
        
        EntidadLibro res = null;

        for (EntidadLibro libro : libros) {
            if (res == null || libro.getFechaPublicacion().isBefore(res.getFechaPublicacion())) {
                res = libro;
            }
        }

        return res;
    }

    public Double calcularMediaPrecio() {
        
        if (libros.size() == 0) {
            return null;
        }

        Double sum = 0.;

        for (EntidadLibro libro : libros) {
            sum += libro.getPrecio();
        }

        double res = sum / libros.size();
        return Math.round(res * 100) / 100.;
    }
    
    // cantidadLibrosDisponibles (disponibles para prestar)
    public Integer cantidadLibrosDisponibles() {

        // return (int) libros.stream().filter(e -> !e.getPrestado()).count();
        
        // Integer count = 0;
        
        // for (EntidadLibro libro : libros) {
        //     if (!libro.getPrestado()) {
        //         count++;
        //     }
        // } 
        
        // return count;

        return libros.size() - filtrarPorPrestado().size();
    }

    @Override
    public String toString() {
        return "Biblioteca(nombre=" + nombre + ", cantidad de libros=" + libros.size() + ")";
    }

}
