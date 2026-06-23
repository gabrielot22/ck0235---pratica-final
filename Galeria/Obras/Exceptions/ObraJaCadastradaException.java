package Galeria.Obras.Exceptions;

import Galeria.Obras.*;

public class ObraJaCadastradaException extends Exception{

	public ObraJaCadastradaException () {
		super("Obra já cadastrada");
	}
}
