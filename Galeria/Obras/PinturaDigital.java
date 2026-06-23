package Galeria.Obras;

public class PinturaDigital  extends Obra{

	private String resolucao; 
	private String softwareUtilizado; 
	
	public PinturaDigital (String titulo, String autor, String resolucao, String softwareUtilizado) {
		super(titulo,autor);
		this.resolucao = resolucao;
		this.softwareUtilizado = softwareUtilizado;
	}

	public String exibirDetalhes(){
		return String.format("Título: %s\nAutor: %s \nTipo: Pintura Digital\nResolução: %s\nSoftware: %s", getTitulo(),getAutor(),resolucao,softwareUtilizado);
		
	}

	public String getResolucao() {
		return resolucao;
	}
	
	public String getSoftware() {
		return softwareUtilizado;
	}
	
}
