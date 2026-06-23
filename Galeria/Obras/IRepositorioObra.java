package Galeria.Obras;

import java.util.Vector;
import Galeria.Obras.Exceptions.*;

public interface IRepositorioObra {
	public void cadastrar(Obra obra) throws ObraJaCadastradaException ;
	public Obra buscar(String titulo);
	public void atualizar(Obra obra) throws ObraNaoEncontradaException, ObraJaCadastradaException;
	public void remover(String titulo) throws ObraNaoEncontradaException, ObraInativaException ;
	public Vector<Obra> listar();
}
