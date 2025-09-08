package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Aeropuerto;
import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;

public class CalculadoraTarifasTemporadaAlta extends CalculadoraTarifas{
	protected int COSTO_POR_KM=1000;
	public int calcularCostoBase(Vuelo vuelo, Cliente cliente) {
		Aeropuerto x=vuelo.getRuta().getOrigen();
		Aeropuerto y=vuelo.getRuta().getDestino();
		int kilometros = Aeropuerto.calcularDistancia(x, y);
		return kilometros * COSTO_POR_KM;
	}
	public double calcularPorcentajeDescuento(Cliente cliente) {
		return 0.0;
	}
}
