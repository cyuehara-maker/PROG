/*
 * Tematica: biblioteca de libros
 * Solo se guardan y prestan libros, los libros se venden a un precio.
 * la biblioteca lleva una lista de los libros que han pasado por esta.
 *
 * Libro:
 * El ISBN se establece en el constructor y no puede cambiarse después, solo ISBN-13.
 * Incluye getters y solo los setters razonables.
 * aplicarDescuento() cambia el estado del objeto con una regla de negocio.
 * getAntiguedad() es un método de propiedad calculada.
 * Sobreescribe toString()
 * 
 * Biblioteca:
 * Tiene 2 atributos: dato identificativo, lista de privada de Libro.
 * Implementa agregar, buscar, eliminar, contar,
 * mostrar, filtrar, máximo, media y operación propia.
 */
package test;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

import tipos.EntidadBiblioteca;
import tipos.EntidadLibro;

public class TestProyecto {
	public static void main(String[] args) {

		System.out.println("ENTIDAD LIBRO");
		EntidadLibro libro1 = new EntidadLibro(
				"123-45-67891-23-5",
				"mi libro",
				49,
				LocalDate.of(2008, 5, 1),
				100.5);

		EntidadLibro libro2 = new EntidadLibro(
				"987-76-54321-32-1",
				"libroton",
				999,
				LocalDate.of(2012, 8, 12),
				9.99);

		System.out.println(libro1);
		System.out.println(libro2);

		System.out.println("\nSETTERS: precio=55.55 prestado=true");
		System.out.println(libro2);
		libro2.setPrecio(55.55);
		libro2.setPrestado(true);
		System.out.println(libro2);

		System.out.println("\nPROPIEDAD CALCULADA: 14");
		System.out.println(libro2.getAntiguedad(ChronoUnit.YEARS));

		System.out.println("\nAPLICAR DESCUENTO: 100.5 90.45");
		System.out.println(libro1.getPrecio());
		libro1.aplicarDescuento(10.);
		System.out.println(libro1.getPrecio());

		// BIBLIOTECA
		System.out.println("\nENTIDAD BIBLIOTECA");
		EntidadBiblioteca biblioteca1 = new EntidadBiblioteca("mi biblioteca");
		System.out.println(biblioteca1);

		System.out.println(
				"\nAGREGAR: explota en: isbn invalido, fechaPublicacion debe ser una fecha anterior, precio negativo");
		biblioteca1.agregar(new EntidadLibro("123-45-67891-23-5", "libroso", 1, LocalDate.of(2008, 1, 1), 10.5));
		biblioteca1.agregar(new EntidadLibro("234-34-34342-33-2", "tresdoscinco", 3, LocalDate.of(1234, 2, 4), 3.3));
		biblioteca1.agregar(new EntidadLibro("676-67-67676-67-6", "xd", 234, LocalDate.of(2000, 1, 2), 334.));
		biblioteca1.agregar(new EntidadLibro("267-34-34742-77-2", "lmao", 33, LocalDate.of(1234, 3, 4), 23.));
		biblioteca1.agregar(new EntidadLibro("234-34-34469-38-2", "djshfhs", 3, LocalDate.of(2000, 12, 4), 1.3));
		biblioteca1.agregar(new EntidadLibro("111-11-11111-11-1", "repetido", 3, LocalDate.of(2021, 6, 3), 22.3));

		try {
			biblioteca1.agregar(new EntidadLibro("111-11-11111-11-1", "repetido", 3, LocalDate.of(2021, 6, 3), 22.3));
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		}

		try {
			biblioteca1.agregar(new EntidadLibro(null, "inexistente", 3, LocalDate.of(2021, 6, 3), 22.3));
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		}

		try {
			biblioteca1.agregar(
					new EntidadLibro("111-11-45747-11-1", "libro del futuro", 3, LocalDate.of(3333, 6, 3), 22.3));
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		}

		try {
			biblioteca1.agregar(new EntidadLibro("111-11-45746-12-0", "ingresos negativos", 999999,
					LocalDate.of(2021, 6, 3), -999.));
		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		}

		System.out.println("\n" + biblioteca1);

		String isbn1 = "676-67-67676-67-6";
		String isbn2 = "000-00-00000-00-0";
		System.out.println("\nBUSCAR: " + isbn1 + " null");
		System.out.println(isbn1 + ": " + biblioteca1.buscar(isbn1));
		System.out.println(isbn2 + ": " + biblioteca1.buscar(isbn2));

		System.out.println("\nELIMINAR: 6 5 5");
		System.out.println(biblioteca1.contar() + " libros restantes");
		System.out.println("eliminado: " + biblioteca1.eliminar("676-67-67676-67-6"));
		System.out.println(biblioteca1.contar() + " libros restantes");
		System.out.println("eliminado: " + biblioteca1.eliminar("676-67-67676-67-6"));
		System.out.println(biblioteca1.contar() + " libros restantes");

		System.out.println("\nFILTRAR POR PRESTADO: [] [2]");
		System.out.println(biblioteca1.filtrarPorPrestado(true));
		biblioteca1.buscar("123-45-67891-23-5").setPrestado(true);
		biblioteca1.buscar("234-34-34342-33-2").setPrestado(true);
		System.out.println(biblioteca1.filtrarPorPrestado(true));

		// biblioteca llena y biblioteca vacia
		EntidadBiblioteca biblioteca2 = new EntidadBiblioteca("tu biblioteca");

		System.out.println("\nOBTENER MAYOR ANTIGUEDAD: 234-34-34342-33-2 null");
		System.out.println(biblioteca1.obtenerMayorAntiguedad());
		System.out.println(biblioteca2.obtenerMayorAntiguedad());

		System.out.println("\nCALCULAR MEDIA PRECIO: 12.08 null");
		System.out.println(biblioteca1.calcularMediaPrecio());
		System.out.println(biblioteca2.calcularMediaPrecio());

		System.out.println("\nCANTIDAD LIBROS DISPONIBLES: 3 0");
		System.out.println(biblioteca1.cantidadLibrosDisponibles());
		System.out.println(biblioteca2.cantidadLibrosDisponibles());

		System.out.println("\nCANTIDAD PAGINAS TOTALES: 43 0");
		System.out.println(biblioteca1.paginasTotales());
		System.out.println(biblioteca2.paginasTotales());

		System.out.println("\nBUSCAR POR TITULO: libroso null");
		System.out.println(biblioteca1.buscarPorTitulo("libroso"));
		System.out.println(biblioteca2.buscarPorTitulo("no existe"));

		try {

			EntidadLibro libroTry = biblioteca1.obtenerMayorAntiguedad();
			libroTry.setPrecio(-999.);

		} catch (IllegalArgumentException e) {
			System.out.println("\nTRY_CATCH");
			e.printStackTrace();
		}

		System.out.println("\nBLOQUE A UD2 POO");
		biblioteca1.agregar(new EntidadLibro("999-99-99999-99-9", "t", 10, LocalDate.of(2024, 5, 5), 1.1));
		
		System.out.println("\nMANTENIMIENTO");
		System.out.println(biblioteca1.mantenimiento("999-99-99999-99-9"));
		System.out.println(biblioteca1.mantenimiento("234-34-34342-33-2"));
		
		System.out.println("\nGRAFICO");
		biblioteca1.grafico(2);
		
		System.out.println("\nPRIMERO POR MARGEN DE PAGINAS");
		System.out.println(biblioteca1.primeroPorMargenPaginas(15, 5));
		
		System.out.println("\nCOSTE RECURSIVO");
		System.out.println(biblioteca1.getCosteRecursivo());

		System.out.println("\nPRIMERA VENTANA OBJETIVO");
		System.out.println(biblioteca1.primeraVentanaObjetivo(2, 25.));
		
		System.out.println("\nALTERNATES PRICES");
		System.out.println(biblioteca1.alterntesPrices(4.));
		biblioteca1.agregar(new EntidadLibro("888-88-88888-88-8", "alg", 789, LocalDate.of(212, 7, 15), 1.));
		System.out.println(biblioteca1.alterntesPrices(4.));
		System.out.println(biblioteca2.alterntesPrices(null));
		biblioteca1.mostrar();

		System.out.println("\nQUEMAR LA BIBLIOTECA: cantidad de libros=0");
		biblioteca1.alejandria();
	}
}
