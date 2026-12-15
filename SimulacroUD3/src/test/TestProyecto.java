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
        ludoteca2.agregarVideojuego(new Videojuego("V03", "v03", 30, true));
        ludoteca2.agregarVideojuego(new Videojuego("V04", "v04", 50, true));
        ludoteca2.agregarVideojuego(new Videojuego("V05", "v05", 10, true));
        System.out.println(ludoteca2.contarParejas(60));

        Ludoteca ludoteca3 = new Ludoteca("ludoteca3");
        ludoteca3.agregarVideojuego(new Videojuego("V01", "v01", 10, true));
        ludoteca3.agregarVideojuego(new Videojuego("V02", "v02", 10, false));
        ludoteca3.agregarVideojuego(new Videojuego("V03", "v03", 50, false));
        System.out.println(ludoteca3.contarParejas(30));

        // 5
        Ludoteca ludoteca4 = new Ludoteca("ludoteca4");
        ludoteca4.agregarVideojuego(new Videojuego("V01", "v01", 20, false));
        ludoteca4.agregarVideojuego(new Videojuego("V02", "v02", 30, false));
        ludoteca4.agregarVideojuego(new Videojuego("V03", "v03", 10, true));
        ludoteca4.agregarVideojuego(new Videojuego("V04", "v04", 40, true));
        ludoteca4.agregarVideojuego(new Videojuego("V05", "v05", 50, true));
        ludoteca4.agregarVideojuego(new Videojuego("V06", "v06", 60, true));
        ludoteca4.agregarVideojuego(new Videojuego("V07", "v07", 15, false));
        System.out.println(ludoteca4.mayorRachaCreciente());

        Ludoteca ludoteca5 = new Ludoteca("ludoteca5");
        ludoteca5.agregarVideojuego(new Videojuego("V01", "v01", 10, true));
        ludoteca5.agregarVideojuego(new Videojuego("V02", "v02", 40, false));
        ludoteca5.agregarVideojuego(new Videojuego("V03", "v03", 50, true));
        ludoteca5.agregarVideojuego(new Videojuego("V04", "v04", 60, true));
        System.out.println(ludoteca5.mayorRachaCreciente());

        Ludoteca ludoteca6 = new Ludoteca("ludoteca6");
        ludoteca6.agregarVideojuego(new Videojuego("V01", "v01", 10, true));
        ludoteca6.agregarVideojuego(new Videojuego("V02", "v02", 20, true));
        ludoteca6.agregarVideojuego(new Videojuego("V03", "v03", 30, true));
        System.out.println(ludoteca6.mayorRachaCreciente());

        Ludoteca ludoteca7 = new Ludoteca("ludoteca7");
        ludoteca7.agregarVideojuego(new Videojuego("V01", "v03", 30, false));
        ludoteca7.agregarVideojuego(new Videojuego("V02", "v02", 20, false));
        ludoteca7.agregarVideojuego(new Videojuego("V03", "v01", 10, false));
        System.out.println(ludoteca7.mayorRachaCreciente());

        Ludoteca ludoteca8 = new Ludoteca("ludoteca8");
        System.out.println(ludoteca8.mayorRachaCreciente());

        Ludoteca ludoteca9 = new Ludoteca("ludoteca9");
        ludoteca9.agregarVideojuego(new Videojuego("V01", "v01", 10, false));
        ludoteca9.agregarVideojuego(new Videojuego("V02", "v02", 10, false));
        ludoteca9.agregarVideojuego(new Videojuego("V03", "v03", 20, false));
        System.out.println(ludoteca9.mayorRachaCreciente());

        // 6
        System.out.println(ludoteca2.contarCompletadosRecursivo());
        System.out.println(ludoteca3.contarCompletadosRecursivo());
        System.out.println(ludoteca4.contarCompletadosRecursivo());
        System.out.println(ludoteca5.contarCompletadosRecursivo());
        System.out.println(ludoteca6.contarCompletadosRecursivo());
        System.out.println(ludoteca7.contarCompletadosRecursivo());
        System.out.println(ludoteca8.contarCompletadosRecursivo());

        // 7
        System.out.println(ludoteca2.firstLocalMaximum());
        System.out.println(ludoteca3.firstLocalMaximum());
        System.out.println(ludoteca4.firstLocalMaximum());
        System.out.println(ludoteca5.firstLocalMaximum());
        System.out.println(ludoteca6.firstLocalMaximum());
        System.out.println(ludoteca7.firstLocalMaximum());
        System.out.println(ludoteca8.firstLocalMaximum());
        System.out.println(ludoteca9.firstLocalMaximum());

        ludoteca.agregarVideojuego(new Videojuego(null, "null"));
        System.out.println(ludoteca.buscarVideojuego(null));
    }
}
