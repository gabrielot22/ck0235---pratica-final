package Galeria.Obras.Exceptions;

public class ExposicaoJaCadastradaException extends Exception {

	public ExposicaoJaCadastradaException() {
		super("Exposicao Cadastrada com mesmo Nome");
	}
}
