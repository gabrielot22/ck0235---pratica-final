package Galeria.GUI;

import java.util.Vector;

import Galeria.Obras.*;
import Galeria.Obras.Exceptions.ExposicaoJaCadastradaException;
import Galeria.Obras.Exceptions.ExposicaoNaoEncontradaException;
import Galeria.Obras.Exceptions.ObraExisteExposicaoException;
import Galeria.Obras.Exceptions.ObraInativaException;
import Galeria.Obras.Exceptions.ObraJaCadastradaException;
import Galeria.Obras.Exceptions.ObraNaoEncontradaException;

public class ArtGallery implements IArtGallery{

	private IRepositorioObra repositorio;
	private IRepositorioExposicao exposicoes;
	
	public ArtGallery (IRepositorioObra repositorio, IRepositorioExposicao exposicoes) {
		this.repositorio = repositorio;
		this.exposicoes = exposicoes;
	}
	
	public void publicarObra(Obra obra) throws ObraJaCadastradaException {
		repositorio.cadastrar(obra);
	}

	public void removerObra(String titulo) throws ObraInativaException, ObraNaoEncontradaException {
		repositorio.remover(titulo);
	}
	
	public void atualizarObra( Obra obra) throws ObraNaoEncontradaException, ObraJaCadastradaException {
		repositorio.atualizar(obra);
	}

	public void avaliarObra(String titulo, Avaliacao avaliacao) throws ObraNaoEncontradaException, ObraInativaException {
		Obra aux = repositorio.buscar(titulo);
		if(aux == null)
		    throw new ObraNaoEncontradaException();
		if(!aux.isAtiva())
			throw new ObraInativaException();
		aux.adicionarAvaliacao(avaliacao);
	}

	public Vector<Obra> listarObras() {
		Vector<Obra> aux = new Vector<Obra>();
		for(Obra i : repositorio.listar()) {
			if(i.isAtiva())
				aux.add(i);
		}
		return aux;
	}

	public Obra buscarPorTitulo(String titulo) {
		return repositorio.buscar(titulo);
	}
	
	public Vector<Obra> buscarPorAutor(String autor) {
		Vector<Obra> buscaPorAutor = new Vector<Obra>();
		for(Obra i : repositorio.listar()) {
			if( i.getAutor().equals(autor) )
				buscaPorAutor.add(i);
		}
		return buscaPorAutor;
	}

	public Vector<Obra> topObras() {
		Vector<Obra> buscaTopObras = repositorio.listar();
		buscaTopObras.sort((Obra1,Obra2) -> Double.compare(Obra2.mediaAvaliacoes(), Obra1.mediaAvaliacoes()));
		return buscaTopObras;
	}

	public Vector<Obra> obrasExpostas(String nomeExposicao) throws ExposicaoNaoEncontradaException {
		Exposicao expo = exposicoes.buscar(nomeExposicao);
		if(expo == null)
		    throw new ExposicaoNaoEncontradaException();
		return expo.listarObras();
	}
	
	public void cadastrarExposicao(String nome) throws ExposicaoJaCadastradaException {
		Exposicao expo = new Exposicao(nome);
		exposicoes.cadastrar(expo);
	}
	
	public void removerExposicao(String nome) throws ExposicaoNaoEncontradaException {
		exposicoes.remover(nome);
	}
	
	public void adicionarObraNaExposicao(String nome,  String titulo) throws ObraInativaException, ObraExisteExposicaoException, ObraNaoEncontradaException, ExposicaoNaoEncontradaException {
		Obra aux = buscarPorTitulo(titulo);
		if(aux == null)
			throw new ObraNaoEncontradaException();
		Exposicao expo = exposicoes.buscar(nome);
		if( expo == null)
			throw new ExposicaoNaoEncontradaException();
		expo.adicionarObra(aux);
	}
	
	public void removerObraNaExposicao (String nome, String titulo) throws ObraNaoEncontradaException, ExposicaoNaoEncontradaException {
		Obra aux = buscarPorTitulo(titulo);
		if(aux == null)
			throw new ObraNaoEncontradaException();
		Exposicao expo = exposicoes.buscar(nome);
		if( expo == null)
			throw new ExposicaoNaoEncontradaException();
		expo.removerObra(aux);
	}
	
	public Vector<Exposicao> listarExposicoes() {
		return exposicoes.listar();
	}
		
}

