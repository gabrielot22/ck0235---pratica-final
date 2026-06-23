package Galeria.GUI;

import Galeria.Obras.Exposicao;
import Galeria.Obras.Exceptions.ExposicaoJaCadastradaException;
import Galeria.Obras.Exceptions.ExposicaoNaoEncontradaException;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JComboBox;

public class TelaGerenciarExposicoes extends JFrame {

	private IArtGallery sistema;
	private JPanel contentPane;
	private JTextField txtNomeExposicao;
	private JComboBox<String> cbExposicoes;
	
	

	public TelaGerenciarExposicoes(IArtGallery sistema) {
		this.sistema = sistema;
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 279);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		txtNomeExposicao = new JTextField();
		txtNomeExposicao.setBounds(55, 27, 258, 30);
		contentPane.add(txtNomeExposicao);
		txtNomeExposicao.setColumns(10);
		
		JButton btnCriar = new JButton("Criar");
		btnCriar.addActionListener(e -> {
			String nome = txtNomeExposicao.getText();

		    if(nome.isBlank()) {
		    	JOptionPane.showMessageDialog(this,"Informe o nome da exposição.");
		        return;
		    }

		    try {
				sistema.cadastrarExposicao(nome);
			    cbExposicoes.addItem(nome);
			    txtNomeExposicao.setText("");
			    JOptionPane.showMessageDialog(this,"Exposição criada com sucesso!");
			} 
		    catch (ExposicaoJaCadastradaException ojce) {
				JOptionPane.showMessageDialog(this,ojce.getMessage());
			}
		});
		btnCriar.setBounds(349, 26, 74, 30);
		contentPane.add(btnCriar);
		
		cbExposicoes = new JComboBox<String>();
		for (Exposicao expo : sistema.listarExposicoes()) {
			cbExposicoes.addItem(expo.getNome());
		}
		cbExposicoes.setBounds(55, 135, 253, 25);
		contentPane.add(cbExposicoes);
		
		JButton btnEditar = new JButton("Editar");
		btnEditar.addActionListener(e -> {
			String nomeExposicao = (String) cbExposicoes.getSelectedItem();
			if(nomeExposicao == null) {
			    JOptionPane.showMessageDialog(this,"Selecione uma exposição.");
			    return;
			}
			TelaEditarExposicao tela = new TelaEditarExposicao(sistema,nomeExposicao);
			tela.setVisible(true);
		});
		btnEditar.setBounds(332, 190, 91, 25);
		contentPane.add(btnEditar);
		
		JLabel lblCadastrarNovaExposicao = new JLabel("Cadastrar Nova Exposição");
		lblCadastrarNovaExposicao.setBounds(45, 0, 198, 15);
		contentPane.add(lblCadastrarNovaExposicao);
		
		JLabel lblExposicoesExistentes = new JLabel("Exposições Existentes");
		lblExposicoesExistentes.setBounds(45, 108, 198, 15);
		contentPane.add(lblExposicoesExistentes);
		
		JButton btnExcluir = new JButton("Excluir");
		btnExcluir.addActionListener(e ->{
			 String nome =(String) cbExposicoes.getSelectedItem();
			 
			 if(nome == null) {
				 JOptionPane.showMessageDialog(this,"Selecione uma exposição.");
				 return;
			 }
			 try {
				sistema.removerExposicao(nome);
				cbExposicoes.removeItem(nome);
				JOptionPane.showMessageDialog(null,"Exposição removida.");
			} 
			 catch (ExposicaoNaoEncontradaException enee) {
				JOptionPane.showMessageDialog(this,enee.getMessage());
			}
		});
		btnExcluir.setBounds(241, 190, 79, 25);
		contentPane.add(btnExcluir);
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(e -> {
			dispose();
		});
		btnCancelar.setBounds(133, 190, 96, 25);
		contentPane.add(btnCancelar);

	}
}
