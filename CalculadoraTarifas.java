package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Aeropuerto;
import uniandes.dpoo.aerolinea.modelo.Ruta;
import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;

public abstract class CalculadoraTarifas {
	public double IMPUESTO=0.28;
	public int calcularTarifa(Vuelo vuelo,Cliente cliente) {
		int x=calcularCostoBase(vuelo, cliente);
		int y=(int) calcularPorcentajeDescuento(cliente);
		int z=calcularValorImpuestos(x);
		return  x+(1*y)+z;
	}
	protected abstract int calcularCostoBase(Vuelo vuelo,Cliente cliente);
	protected abstract double calcularPorcentajeDescuento(Cliente cliente);
	protected int calcularDistanciaVuelo(Ruta ruta) {
		Aeropuerto x1=ruta.getOrigen();
		Aeropuerto x2=ruta.getDestino();
		int kilometraje=Aeropuerto.calcularDistancia(x1, x2);
		return kilometraje;
		}
	protected int calcularValorImpuestos(int costoBase) {
		return costoBase * (int)IMPUESTO;
	}
	}
