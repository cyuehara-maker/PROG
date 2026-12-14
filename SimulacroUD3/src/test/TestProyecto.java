package test;

import tipos.Ludoteca;
import tipos.Videojuego;

public class TestProyecto {
    public static void main(String[] args) {

        // 3
        Ludoteca ludoteca = new Ludoteca("ludoteca");
        ludoteca.agregarVideojuego(new Videojuego("V01", "v01", 90, false));
        ludoteca.agregarVideojuego(new Videojuego("V02", "v02", 120, true));
        ludoteca.agregarVideojuego(new Videojuego("V03", "v03", 30, false));

        System.out.println("3C:");
        System.out.println(ludoteca.agregarVideojuego(new Videojuego("V01", "v01.1")));

        System.out.println(ludoteca.buscarVideojuego("V02"));
        System.out.println(ludoteca.buscarVideojuego("V04"));

        System.out.println(ludoteca.obtenerPendientes());

        System.out.println(ludoteca.masJugado());

        System.out.println(ludoteca.contarVideojuegos());

        ludoteca.buscarVideojuego("V01").jugar(30);
        System.out.println(ludoteca.buscarVideojuego("V01").getHorasJugadas());

        System.out.println(ludoteca.buscarVideojuego("V01").equals(new Videojuego("V01", "v10", 22, true)));
    
        // 4
        Ludoteca ludoteca2 = new Ludoteca("ludoteca2");
        ludoteca2.agregarVideojuego(new Videojuego("V01", "v01", 20, false));
        ludoteca2.agregarVideojuego(new Videojuego("V02", "v02", 40, false));
        ludoteca2.agregarVideojuego(new Videojuego("V03", "v03", 30, false));
        ludoteca2.agregarVideojuego(new Videojuego("V04", "v04", 50, false));
        ludoteca2.agregarVideojuego(new Videojuego("V05", "v05", 10, false));
        System.out.println(ludoteca2.contarParejas(60));
        
        Ludoteca ludoteca3 = new Ludoteca("ludoteca3");
        ludoteca3.agregarVideojuego(new Videojuego("V01", "v01", 10, false));
        ludoteca3.agregarVideojuego(new Videojuego("V02", "v02", 10, false));
        ludoteca3.agregarVideojuego(new Videojuego("V03", "v03", 50, false));
        System.out.println(ludoteca3.contarParejas(30));
        
        // 5
        Ludoteca ludoteca4 = new Ludoteca("ludoteca4");
        ludoteca4.agregarVideojuego(new Videojuego("V01", "v01", 20, false));
        ludoteca4.agregarVideojuego(new Videojuego("V02", "v02", 30, false));
        ludoteca4.agregarVideojuego(new Videojuego("V03", "v03", 10, false));
        ludoteca4.agregarVideojuego(new Videojuego("V04", "v04", 40, false));
        ludoteca4.agregarVideojuego(new Videojuego("V05", "v05", 50, false));
        ludoteca4.agregarVideojuego(new Videojuego("V06", "v06", 60, false));
        ludoteca4.agregarVideojuego(new Videojuego("V07", "v07", 15, false));
        System.out.println(ludoteca4.mayorRachaCreciente());
    }
}
