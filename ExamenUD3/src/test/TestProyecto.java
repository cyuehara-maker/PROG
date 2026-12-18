package test;

import tipos.CajaRegalos;
import tipos.Trineo;

public class TestProyecto {
	public static void main(String[] args) {
		
		CajaRegalos caja01 = new CajaRegalos("C01", "Sevilla", 10, 4);
		CajaRegalos caja02 = new CajaRegalos("C02", "Madrid", 8, 6);
		CajaRegalos caja03 = new CajaRegalos("C03", "Sevilla", 6, 3);
		CajaRegalos caja04 = new CajaRegalos("C04", "Sevilla", 6);
		Trineo trineo = new Trineo("trineo");
		trineo.agregarCaja(caja01);
		trineo.agregarCaja(caja02);
		trineo.agregarCaja(caja03);
		trineo.agregarCaja(caja04);
		
		System.out.println("false: " + trineo.agregarCaja(new CajaRegalos("C01", "Segovia", 99)));
		System.out.println("true: " + trineo.necesitaRevision("C04"));
		System.out.println("lista con C03: " + trineo.obtenerCajasDisponibles("C01", 2));
		System.out.println("C02: " + trineo.menosHuecosLibres());

		System.out.println("\n4: " + trineo.ContarDescensos(3));
		System.out.println("3: " + trineo.mayorGrupoHastaLimite(9));
		System.out.println("11: " + trineo.sumarHuecosLibresRecursivo());
		System.out.println("C03: " + trineo.firstBalancedBox());
	}
}
