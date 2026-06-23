package Galeria.GUI;

import Galeria.Obras.*;
import Galeria.Obras.Exceptions.*;

import java.util.*;

public interface IArtGallery {
	
	public void publicarObra(Obra obra) throws ObraJaCadastradaException;
	
	public void removerObra(String titulo) throws ObraInativaException, ObraNaoEncontradaException;
	
	public void avaliarObra(String titulo, Avaliacao avaliacao) throws ObraNaoEncontradaException, ObraInativaException;
	
	public Obra buscarPorTitulo(String titulo);
	
	public Vector<Obra> listarObras();
	
	public Vector<Obra> buscarPorAutor(String autor);
	
	public Vector<Obra> topObras();
	
	public Vector<Obra> obrasExpostas(String nomeExposicao) throws ExposicaoNaoEncontradaException;
	
	public Vector<Exposicao> listarExposicoes();

	public void cadastrarExposicao(String nome) throws ExposicaoJaCadastradaException;

	public void removerExposicao(String nome) throws ExposicaoNaoEncontradaException;

	public void adicionarObraNaExposicao(String nomeExposicao, String titulo) throws ObraInativaException, ObraExisteExposicaoException, ObraNaoEncontradaException, ExposicaoNaoEncontradaException;

	public void removerObraNaExposicao(String nomeExposicao, String titulo) throws ObraNaoEncontradaException, ExposicaoNaoEncontradaException;

	public void atualizarObra(Obra obra) throws ObraNaoEncontradaException, ObraJaCadastradaException;

	
}
