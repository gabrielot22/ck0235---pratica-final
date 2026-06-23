package Galeria.Obras;

public class Modelagem3D extends Obra{

	private int numeroPoligonos; 
	private String engine;
	
	public Modelagem3D(String titulo, String autor, int numeroPoligonos , String engine) {
		super(titulo, autor);
		this.numeroPoligonos = numeroPoligonos;
		this.engine = engine;
	}
	
	public String exibirDetalhes() {
		return String.format("Título: %s\nAutor: %s \nTipo: Modelagem 3D\nPolígonos: %d\nEngine: %s", getTitulo(),getAutor(),numeroPoligonos,engine);
	}
	
}
