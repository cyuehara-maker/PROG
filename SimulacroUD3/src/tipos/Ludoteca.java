package tipos;

import java.util.ArrayList;
import java.util.List;

// 2
public class Ludoteca {

    private String nombre;
    private List<Videojuego> videojuegos;

    public Ludoteca(String nombre) {
        this.nombre = nombre;
        videojuegos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public List<Videojuego> getVideojuegos() {
        return new ArrayList<>(videojuegos);
    }

    public Videojuego buscarVideojuego(String codigo) {

        Videojuego res = null;

        for (Videojuego videojuego : videojuegos) {
            if (videojuego.getCodigo().equals(codigo)) {
                res = videojuego;
                break;
            }
        }

        return res;
    }

    public Boolean agregarVideojuego(Videojuego videojuego) {

        Boolean agregado = true;

        if (videojuego == null || buscarVideojuego(videojuego.getCodigo()) != null) {
            agregado = false;
        } else {
            videojuegos.add(videojuego);
        }

        return agregado;
    }

    public Integer contarVideojuegos() {
        return videojuegos.size();
    }

    // 3
    public List<Videojuego> obtenerPendientes() {

        List<Videojuego> pendientes = new ArrayList<>();
        
        for (Videojuego videojuego : videojuegos) {
            if (!videojuego.getCompletado()) {
                pendientes.add(videojuego);
            }
        }

        return pendientes;
    }

    public Videojuego masJugado() {

        Videojuego masJugado = null;

        for (Videojuego videojuego : videojuegos) {
            if (masJugado == null || videojuego.getMinutosJugados() > masJugado.getMinutosJugados()) {
                masJugado = videojuego;
            }
        }

        return masJugado;
    }

    // 4
    public Integer contarParejas(Integer objetivo) {

        Integer parejas = 0;

        // evitar contar 2 veces la misma pareja:
        // contando de forma triangular,
        // de la misma manera que se corta una matriz

        // impedir que un videojuego forme pareja consigo mismo:
        // el bucle j llega hasta como maximo hasta i - 1 
        
        for (int i = 0; i < videojuegos.size(); i++) {
            for (int j = 0; j < i - 1; j++) {
                Integer suma = videojuegos.get(0).getMinutosJugados() + videojuegos.get(j).getMinutosJugados();
                if (suma.equals(objetivo)) {
                    parejas++;
                }
            }
        }

        return parejas;
    }

    // 5
    public Integer mayorRachaCreciente() {

        int max = 0;
        int count = 0;

        for (int i = 0; i < videojuegos.size() - 1; i++) {
            int anterior = videojuegos.get(i).getMinutosJugados();
            int actual = videojuegos.get(i + 1).getMinutosJugados();

            if (anterior < actual) {
                count++;
                if (count >= max) {
                    max = count;
                }
            } else {
                count = 0;
            }
        }

        return ++max;
    }
}
