package Galeria.Obras;

import java.util.Vector;

import Galeria.Obras.Exceptions.ExposicaoJaCadastradaException;
import Galeria.Obras.Exceptions.ExposicaoNaoEncontradaException;

public class RepositorioExposicoes implements IRepositorioExposicao{

	private Vector<Exposicao> exposicoes;
	
	public RepositorioExposicoes() {
		exposicoes = new Vector<Exposicao>();
	}
	
	public void cadastrar(Exposicao expo) throws ExposicaoJaCadastradaException {
		for(Exposicao e : exposicoes){
		    if(e.getNome().equals(expo.getNome()))
		        throw new ExposicaoJaCadastradaException();
		}
		exposicoes.add(expo);
	}

	public Exposicao buscar(String nome) {
		for(Exposicao i: exposicoes) {
			if(i.getNome().equals(nome))
				return i;
		}
		return null;
	}

	public void remover(String nome) throws ExposicaoNaoEncontradaException {
		Exposicao aux = buscar(nome);
		if(aux == null)
		    throw new ExposicaoNaoEncontradaException();
		exposicoes.remove(aux);
	}

	public Vector<Exposicao> listar() {
		return new Vector<>(exposicoes);
	}
}
