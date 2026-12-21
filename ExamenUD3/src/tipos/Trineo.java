package tipos;

import java.util.ArrayList;
import java.util.List;

public class Trineo {

	private String nombre;
	private List<CajaRegalos> cajas;

	public Trineo(String nombre) {
		this.nombre = nombre;
		cajas = new ArrayList<>();
	}

	public String getNombre() {
		return nombre;
	}

	public List<CajaRegalos> getCajas() {
		return new ArrayList<>(cajas);
	}

	public CajaRegalos buscarCaja(String codigo, Integer minimo) {

		CajaRegalos res = null;

		for (CajaRegalos c : cajas) {
			if (c.getCodigo().equals(codigo) && c.getRegalos() >= minimo) {
				res = c;
				break;
			}
		}

		return res;
	}

	public Boolean agregarCaja(CajaRegalos caja) {

		Boolean esNull = caja == null;
		Boolean estaEnCajas = buscarCaja(caja.getCodigo(), 0) != null;
		Boolean haciaSevilla = caja.getDestino().equals("Sevilla");
		Boolean haciaMadrid = caja.getDestino().equals("Madrid");
		Boolean res = !esNull && !estaEnCajas && (haciaSevilla || haciaMadrid);
		
		if (res) {
			cajas.add(caja);
		}

		return res;
	}

	public Boolean necesitaRevision(String codigo) {

		CajaRegalos c = buscarCaja(codigo, 0);
		return c.getRegalos().equals(0) || c.getPorcentajeOcupacion() >= 90;
	}

	public List<CajaRegalos> obtenerCajasDisponibles(String codigo, Integer minimo) {

		List<CajaRegalos> disponibles = new ArrayList<>();

		CajaRegalos disponible = buscarCaja(codigo, 0);
		if (disponible != null) {
			for (CajaRegalos c : cajas) {
				
				Boolean mismoDestino = disponible.getDestino().equals(c.getDestino());
				Boolean almenosUnRegalo = c.getRegalos() >= 1;
				Boolean huecosMinimos = c.getCapacidad() - c.getRegalos() >= minimo;
				Boolean mismo = c.equals(disponible);
				if (mismoDestino && almenosUnRegalo && huecosMinimos && !mismo) {
					disponibles.add(c);
				}
			}
		}

		return disponibles;
	}
	
	public CajaRegalos menosHuecosLibres() {
		
		CajaRegalos res = null;
		
		for (CajaRegalos c : cajas) {
			Integer huecosC = c.getCapacidad() - c.getRegalos();
			if (res == null || huecosC < res.getCapacidad() - res.getRegalos()) {
				res = c;
			}
		}
		
		return res;
	}
	
	public Integer ContarDescensos(Integer diferencia) {
		
		Integer res = 0;
		
		// evitar contar una pareja dos veces:
		// i != j siempre ya que i != (i + 1)
		for(int i = 0; i < cajas.size() - 1; i++) {
			for (int j = i + 1; j < cajas.size(); j++) {
				
				Integer cajaI = cajas.get(i).getRegalos();
				Integer cajaJ = cajas.get(j).getRegalos();
				if (cajaI - cajaJ >= diferencia) {
					res++;
				}
			}
		}
		
		return res;
	}
	
	public Integer mayorGrupoHastaLimite(Integer limite) {
		
		Integer res = 0;
		
		for (int i = 0; i < cajas.size(); i++) {
			
			Integer sum = 0;
			Integer j = i;
			Integer cont = 0;
			
			while (j < cajas.size()) {
				Integer regalos = cajas.get(j).getRegalos();
				if (sum + regalos > limite) {
					break;
				}
				sum += regalos;
				cont++;
				j++;	
			}

			if (cont > res) {
				res = cont;
			}
		}
		
		return res;
	}
	
	public Integer sumarHuecosLibresRecursivo() {
		return sumarHuecosLibresRecursivo(cajas.size() - 1);
	}
	
	private Integer sumarHuecosLibresRecursivo(Integer index) {
	
		Integer huecos = 0;
		
		// las cajas vacias no suman
		if (!cajas.get(index).getRegalos().equals(0)) {
			huecos = cajas.get(index).getCapacidad() - cajas.get(index).getRegalos();
		}
		
		// cuando el index es 0 no se sigue bajando
		if (!index.equals(0)) {
			// en caso contrario, index < 0 ya que cajas.size() >= 0
			// se suman las demás cajas
			huecos += sumarHuecosLibresRecursivo(index - 1);
		}
		return huecos;
	}
	
	public CajaRegalos firstBalancedBox() {
				
		CajaRegalos res = null;
		
		for (int i = 1; i < cajas.size() - 1; i++) {

			Integer prev = cajas.get(i - 1).getRegalos();
			Double curr = (double) cajas.get(i).getRegalos();
			Integer next = cajas.get(i + 1).getRegalos();
			Double avg = (prev + next) / 2.;
			
			if (!prev.equals(next) && curr.equals(avg)) {
				res = cajas.get(i);
				break;
			}
		}
		
		return res;
	}
}
