package Galeria.Obras;

public class ArteGenerativa extends Obra{

	private String algoritmo; 
	private long seed; 
	
	public ArteGenerativa (String titulo, String autor, String algoritmo, long seed) {
		super(titulo,autor);
		this.algoritmo = algoritmo;
		this.seed = seed;
	}
	
	public String exibirDetalhes() {
		return String.format("Título: %s\nAutor: %s\nTipo: Arte Generativa\nAlgoritmo: %s\nSeed: %d", getTitulo(),getAutor(),algoritmo,seed);
	}
}
