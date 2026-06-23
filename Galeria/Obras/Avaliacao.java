package Galeria.Obras;

import Galeria.Obras.Exceptions.*;

public class Avaliacao {
	
	private String usuario; 
	private int nota; 
	private String comentario; 

	public Avaliacao( String usuario, int nota, String comentario) throws NotaInvalidaException{
		if((nota >= 0) && (nota <=10)) {
			this.usuario = usuario;
			this.nota = nota;
			this.comentario = comentario;
		}
		else
			throw new NotaInvalidaException();
	}
	
	public String getUsuario() {
		return usuario;
	}
	
	public int getNota() {
		return nota;
	}
	
	public String getComentario(){
		return comentario;
	}
}
