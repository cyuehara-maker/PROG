package tipos;

import java.time.temporal.ChronoUnit;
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

    public List<EntidadLibro> filtrarPorPrestado(Boolean prestado) {
        ArrayList<EntidadLibro> prestados = new ArrayList<>();

        for (EntidadLibro libro : libros) {
            if (libro.getPrestado() == prestado) {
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

        Double sum = 0.;

        for (EntidadLibro libro : libros) {
            sum += libro.getPrecio();
        }

        double res = sum / libros.size();
        return redondear(res);
    }

    public Integer cantidadLibrosDisponibles() {
        return filtrarPorPrestado(false).size();
    }

    public Integer paginasTotales() {

        Integer numPaginas = 0;

        for (EntidadLibro libro : libros) {
            numPaginas += libro.getNumPaginas();
        }

        return numPaginas;
    }

    public EntidadLibro buscarPorTitulo(String titulo) {

        for (EntidadLibro libro : libros) {
            if (libro.getTitulo().equals(titulo)) {
                return libro;
            }
        }

        return null;
    }

    public void alejandria() {
        for (EntidadLibro libro : getLibros()) {
            eliminar(libro.getISBN());
        }
    }

    // 12
    // 1
    public Mantenimiento mantenimiento(String isbn) {

        EntidadLibro libro = buscar(isbn);

        if (libro == null) {
            return Mantenimiento.NO_ENCONTRADO;
        }

        if (libro.getAntiguedad(ChronoUnit.YEARS) < 3) {
            return Mantenimiento.NO;
        }
        if (libro.getAntiguedad(ChronoUnit.YEARS) < 6) {
            return Mantenimiento.NORMAL;
        }
        return Mantenimiento.URGENTE;
    }

    // 2
    public void grafico(Integer divisor) {
        
        for (EntidadLibro libro : libros) {
            String grafico = "";
            for (int i = 0; i < libro.getPrecio() / divisor; i++) {
                grafico += '*';
            }
            System.out.println(String.format("%80s %-1s", libro, grafico));
        }
    }

    // 3
    public EntidadLibro primeroPorMargenPaginas(Integer intervalo, Integer margen) {

        for (EntidadLibro libro : libros) {

            Double paginas = (double) libro.getNumPaginas();
            Double nextInterval = Math.ceil(paginas / intervalo) * intervalo;
            
            if ((nextInterval - margen) <= paginas && paginas <= nextInterval) {
                return libro;
            }
        }

        return null;
    }

    // 4
    public Double getCosteRecursivo() {
        return redondear(getCosteRecursivo(0));
    }

    private Double getCosteRecursivo(Integer i) {
        
        if (i == libros.size()) {
            return 0.;
        }
        
        return libros.get(i).getPrecio() + getCosteRecursivo(i + 1);
    }

    // 5
    public Integer primeraVentanaObjetivo(Integer longitud, Double objetivo) {

        for (int i = 0; i < libros.size() - longitud; i++) {
            Double ventana = 0.;
            for (int j = 0; j < longitud; j++) {
                ventana += libros.get(i + j).getPrecio();
                if (ventana >= objetivo) {
                    return i;
                }
            }
        }

        return -1;
    }

    // 6
    public Boolean alterntesPrices(Double threshold) {

        if (libros.size() <= 1) {
            return true;
        }

        Boolean prev = libros.get(0).getPrecio() < threshold;

        for (int i = 1; i < libros.size(); i++) {
            if (prev == libros.get(i).getPrecio() < threshold) {
                return false;
            }
            prev = !prev;
        }

        return true;
    }

    private Double redondear(Double precio) {
        return Math.round(precio * 100) / 100.;
    }

    @Override
    public String toString() {
        return "Biblioteca(nombre=" + nombre + ", cantidad de libros=" + libros.size() + ")";
    }

}
