package Galeria.Obras;

import java.util.*;
import Galeria.Obras.Exceptions.*;

public class RepositorioObra implements IRepositorioObra{
	
	private Vector<Obra> obras;
	
	public RepositorioObra () {
		obras = new Vector<Obra>();
	}
/* Como todo o resto do sistema considera título como algo único funçao foi alterada 
 	*para  não cadastrar obras com titulo igual*/
	public void cadastrar(Obra obra) throws ObraJaCadastradaException {
		if(buscar(obra.getTitulo()) != null)
			throw new ObraJaCadastradaException();		
		obras.add(obra);
	}
	
	public Obra buscar(String titulo) {
		for (Obra i : obras) {
			if (i.getTitulo().equals(titulo))
				return i;
		}
		return null;
	}
	
	public void atualizar(Obra obra) throws ObraNaoEncontradaException, ObraJaCadastradaException{
		Obra aux = buscar(obra.getTitulo());
		if(aux == null)
			throw new ObraNaoEncontradaException();
		else {
			obras.remove(aux);
			for (Avaliacao i : aux.getAvaliacoes())
				obra.adicionarAvaliacao(i);
			cadastrar(obra);
		}
	}
	
	public void remover(String titulo) throws ObraNaoEncontradaException, ObraInativaException{
		Obra aux = buscar(titulo);
		if (aux == null)
			throw new ObraNaoEncontradaException();
		else if (!aux.isAtiva())
			throw new ObraInativaException();
		else{
			aux.setAtiva(false);
		}
	}
	
	public Vector<Obra> listar() {
		return new Vector<>(obras);
	}
}
