package Galeria.Obras.Exceptions;

import Galeria.Obras.*;

public class ObraExisteExposicaoException extends Exception{
	
	public ObraExisteExposicaoException() {
		super ("Obra já Existente na Exposição");
	}
}
