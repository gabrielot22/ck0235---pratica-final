//classe abstrata responsável por representar qualquer obra artística 
package Galeria.Obras;

import java.util.*;
import Galeria.Obras.Exceptions.*;

public abstract class Obra {
	
	private String titulo; 
	private String autor; 
	private boolean ativa; 
	private Vector<Avaliacao> avaliacoes; 
	
	public Obra(String titulo, String autor) {
		this.titulo = titulo;
		this.autor = autor;
		ativa = true;
		avaliacoes = new Vector<Avaliacao>();
	}
	
	public String getTitulo() {
		return titulo;
	}
	
	public String getAutor() {
		return autor;
	}
	
	public boolean isAtiva() {
		return ativa;
	}
	
	public void setAtiva(boolean ativa) {
		this.ativa=ativa;
	}
	
	public void adicionarAvaliacao(Avaliacao avaliacao){
		avaliacoes.add(avaliacao);
	}
	
	public double mediaAvaliacoes() {
		double soma = 0;
		for(Avaliacao i:avaliacoes) {
			soma += i.getNota();
		}
		if (avaliacoes.size() != 0)
			return (soma/avaliacoes.size());
		return soma;
	}
	
	public Vector<Avaliacao> getAvaliacoes(){
		return new Vector<Avaliacao>(avaliacoes);
	}
	
	public abstract String exibirDetalhes();
	
}
