package uniandes.dpoo.aerolinea.modelo.cliente;

import java.util.ArrayList;
import java.util.List;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;

public abstract class Cliente {
	protected List<Tiquete> tiquetes;
	public Cliente() {
		this.tiquetes=new ArrayList<>();
		
	}
	public List<Tiquete> getTiquetes() {
		return tiquetes;
	}
	public abstract String getIdentificador();
	public abstract String getTipoCliente();
	public void agregarTiquete(Tiquete tiquete) {
		tiquetes.add(tiquete);
	}
	public int CalcularValorTotalTiquetes() {
		int r=0;
		for(Tiquete i:tiquetes) {
			r+=i.getTarifa();
			
		}
		return r;
	}
	public void usarTiquetes(Vuelo vuelo) {
		for(Tiquete t: tiquetes) {
			if (t.getVuelo().equals(vuelo)) {
				t.marcarComoUsado();
			}
		}
	}

}
