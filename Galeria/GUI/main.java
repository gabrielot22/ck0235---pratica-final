package Galeria.GUI;

import Galeria.Obras.IRepositorioExposicao;
import Galeria.Obras.RepositorioExposicoes;
import Galeria.Obras.RepositorioObra;

public class main {

	public static void main(String[] args) {
		TelaPrincipal tela = new TelaPrincipal(new RepositorioObra(), new RepositorioExposicoes());
		tela.setVisible(true);
	}

}
