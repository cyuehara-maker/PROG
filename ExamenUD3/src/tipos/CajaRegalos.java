package tipos;

import java.util.Objects;

public class CajaRegalos {

	private final String codigo;
	private String destino;
	private final Integer capacidad;
	private Integer regalos;
	
	public CajaRegalos(String codigo, String destino, Integer capacidad, Integer regalos) {
		this.codigo = codigo;
		this.destino = destino;
		this.capacidad = capacidad;
		this.regalos = regalos;
	}

	public CajaRegalos(String codigo, String destino, Integer capacidad) {
		this(codigo, destino, capacidad, 0);
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public String getCodigo() {
		return codigo;
	}

	public Integer getCapacidad() {
		return capacidad;
	}

	public Integer getRegalos() {
		return regalos;
	}
	
	public Boolean meterRegalos(Integer cantidad) {
		
		Boolean res = cantidad > 0 && capacidad - regalos >= cantidad;
		if (res) {
			regalos += cantidad;
		}
		
		return res;
	}
	
	public Boolean sacarRegalos(Integer cantidad) {
		
		Boolean res = cantidad > 0 && cantidad <= regalos;
		if (res) {
			regalos -= cantidad;
		}
		
		return res;
	}
	
	public Double getPorcentajeOcupacion() {
		return regalos * 100. / capacidad;
	}

	@Override
	public String toString() {
		return "CajaRegalos [codigo=" + codigo + ", destino=" + destino + ", capacidad=" + capacidad + ", regalos="
				+ regalos + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(codigo);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CajaRegalos other = (CajaRegalos) obj;
		return Objects.equals(codigo, other.codigo);
	}
}
