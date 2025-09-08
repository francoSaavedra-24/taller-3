package uniandes.dpoo.aerolinea.persistencia;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.json.JSONArray;
import org.json.JSONObject;

import uniandes.dpoo.aerolinea.exceptions.InformacionInconsistenteException;
import uniandes.dpoo.aerolinea.modelo.Aerolinea;

public class PersistenciaAerolineaJson implements IpersistenciaAerolinea{
	public void cargarAerolinea(Aerolinea aerolinea , JSONArray jsonArray) throws IOException,InformacionInconsistenteException {
		String jsonCompleto = new String( Files.readAllBytes( new File( aerolinea ).toPath( ) ) );
        JSONObject raiz = new JSONObject( jsonCompleto );
        cargarAerolinea( jsonArray, raiz.getJSONArray( "aerolineas") );
	}
	

}
