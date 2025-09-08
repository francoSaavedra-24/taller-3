package uniandes.dpoo.aerolinea.tiquetes;

import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;

public class Tiquete {
	private String codigo;
	private int tarifa;
	private boolean usado;
	private Vuelo vuelo;
	private Cliente clienteComprador;
	public Tiquete(String codigo, Vuelo vuelo, Cliente clienteComprador,int tarifa) {
		this.clienteComprador=clienteComprador;
		this.codigo=codigo;
		this.tarifa=tarifa;
		this.usado=usado;
		this.vuelo=vuelo;
	}
	public String getCodigo() {
		return codigo;
	}
	public int getTarifa() {
		return tarifa;
	}
	public Vuelo getVuelo() {
		return vuelo;
	}
	public Cliente getClienteComprador() {
		return clienteComprador;
	}
	public boolean esUsado() {
		return usado;
	}
	public void marcarComoUsado() {
		usado = true;
	}
}
