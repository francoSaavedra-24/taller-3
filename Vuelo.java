package uniandes.dpoo.aerolinea.modelo;

import java.util.ArrayList;
import java.util.Map;

import uniandes.dpoo.aerolinea.exceptions.VueloSobrevendidoException;
import uniandes.dpoo.aerolinea.modelo.cliente.Cliente;
import uniandes.dpoo.aerolinea.modelo.tarifas.CalculadoraTarifas;
import uniandes.dpoo.aerolinea.tiquetes.Tiquete;

import java.util.HashMap;

public class Vuelo {
	private String fecha;
	private Ruta ruta;
	private Avion avion;
	private Map<String,Tiquete> tiquetes;
	
	public Vuelo(Ruta ruta, String fecha, Avion avion) {
		this.ruta=ruta;
		this.fecha=fecha;
		this.avion=avion;
		this.tiquetes= new HashMap<>();
	}

	public String getFecha() {
		return fecha;
	}

	public Ruta getRuta() {
		return ruta;
	}

	public Avion getAvion() {
		return avion;
	}

	public Map<String,Tiquete> getTiquetes() {
		return tiquetes;
	}
	@Override
	public boolean equals(Object obj) {
	    if (this == obj) return true; // si son el mismo objeto en memoria
	    if (!(obj instanceof Vuelo)) return false; // si no es un Vuelo, no son iguales

	    Vuelo other = (Vuelo) obj;
	    return this.fecha.equals(other.fecha) &&
	           this.ruta.equals(other.ruta) &&
	           this.avion.equals(other.avion);
	}
	public int venderTiquetes(Cliente cliente, CalculadoraTarifas calculadora, int cantidad)
            throws VueloSobrevendidoException {

        if (cliente == null) throw new IllegalArgumentException("cliente nulo");
        if (calculadora == null) throw new IllegalArgumentException("calculadora nula");
        if (cantidad <= 0) throw new IllegalArgumentException("La cantidad debe ser positiva");

        int vendidos = tiquetes.size();
        int capacidad = avion.getCapacidad();
        int disponibles = capacidad - vendidos;

        if (cantidad > disponibles) {
            // No hay cupos suficientes
            throw new VueloSobrevendidoException(this);
        }

        int total = 0;
        for (int i = 0; i < cantidad; i++) {
            int valor = calculadora.calcularTarifa(this, cliente);

            String codigo = generarCodigoTiquete(cliente);
            // TODO: ajusta el constructor de Tiquete si tu clase usa otra firma
            Tiquete t = new Tiquete(codigo, valor, this.fecha, this.ruta.getCodigoRuta(), cliente);

            // Registrar en vuelo y en el cliente
            tiquetes.add(t);
            cliente.agregarTiquete(t);

            total += valor;
        }
        return total;
    }
	private String generarCodigoTiquete(Cliente c) {
        int seq = tiquetes.size() + 1;
        return ruta.getCodigoRuta() + "-" + fecha + "-" + seq + "-" + c.getIdentificador();
    }
   
    


}
