package uniandes.dpoo.aerolinea.modelo.tarifas;

import uniandes.dpoo.aerolinea.modelo.Aeropuerto;
import uniandes.dpoo.aerolinea.modelo.Vuelo;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.cliente.ClienteCorporativo;

public class CalculadoraTarifasTemporadaBaja extends CalculadoraTarifas {
	protected int COSTO_POR_KM_NATURAL=600;
	protected int COSTO_POR_KM_CORPORATIVO=900;
	protected double DESCUENTO_PEQ=0.2	;
	protected double DESCUENTO_MEDIANAS=0.1	;
	protected double DESCUENTO_GRANDES=0.2	;
	public int calcularCostoBase(Vuelo vuelo, Cliente cliente) {

		int costoBase=0;
		Aeropuerto origen=vuelo.getRuta().getOrigen();
		Aeropuerto destino=vuelo.getRuta().getDestino();
		int kilometraje=Aeropuerto.calcularDistancia(origen, destino);
		
		
		String x=cliente.getTipoCliente();
		if(x == "Natural") {
			costoBase= COSTO_POR_KM_NATURAL * kilometraje;
			return costoBase;
			
		}
		else {
			costoBase=COSTO_POR_KM_CORPORATIVO * kilometraje;
			return costoBase;
		
		}
	}
	public double calcularPorcentajeDescuento(Cliente cliente) {
		double porcentaje=0;
		if (cliente.getTipoCliente()=="Corporativo") {
			int tamaño = ((ClienteCorporativo) cliente).getTamanoEmpresa();
			if(tamaño == 1 ) {
				porcentaje= DESCUENTO_GRANDES;
			}
				
			if(tamaño == 2 ) {
				porcentaje= DESCUENTO_MEDIANAS;
			}
			if(tamaño == 3 ) {
				porcentaje= DESCUENTO_PEQ;
			}
			
			
			
		}
		return porcentaje;	
	}
}
