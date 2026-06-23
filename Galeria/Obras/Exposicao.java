package Galeria.Obras;

import java.util.*;

import Galeria.Obras.Exceptions.ObraExisteExposicaoException;
import Galeria.Obras.Exceptions.ObraInativaException;

public class Exposicao {
	
	private String nome;
	private Vector<Obra> obras;

	public Exposicao (String nome) {
		this.nome = nome;
		obras = new Vector<Obra>();
	}
	
	public void setNome(String nome) {
		this.nome = nome;
	}
	
	public String getNome() {
		return nome;
	}
	
	public void adicionarObra (Obra obra) throws ObraInativaException, ObraExisteExposicaoException {
		if(obra == null)
			return;
		else if(!obra.isAtiva())
			throw new ObraInativaException();
		else if(obras.contains(obra))
			throw new ObraExisteExposicaoException();
		else
			obras.add(obra);
	}
	
	public Vector<Obra> listarObras(){
		return new Vector<>(obras);
	}
	
	public void removerObra(Obra obra) {
		obras.remove(obra);
	}
}
