package Galeria.Obras;

import java.util.Vector;

import Galeria.Obras.Exceptions.ExposicaoJaCadastradaException;
import Galeria.Obras.Exceptions.ExposicaoNaoEncontradaException;
import Galeria.Obras.Exceptions.ObraExisteExposicaoException;
import Galeria.Obras.Exceptions.ObraInativaException;
import Galeria.Obras.Exceptions.ObraJaCadastradaException;
import Galeria.Obras.Exceptions.ObraNaoEncontradaException;

public interface IRepositorioExposicao {
	public void cadastrar(Exposicao expo) throws ExposicaoJaCadastradaException;
	public Exposicao buscar(String nome);
	public void remover(String nome) throws ExposicaoNaoEncontradaException;
	public Vector<Exposicao> listar();
}
