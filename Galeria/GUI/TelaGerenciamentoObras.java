package Galeria.GUI;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;

import Galeria.Obras.Obra;
import Galeria.Obras.Exceptions.ObraInativaException;
import Galeria.Obras.Exceptions.ObraNaoEncontradaException;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JComboBox;
import javax.swing.JButton;

public class TelaGerenciamentoObras extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JComboBox<String> cbObras;
	private JTextArea txtDetalhes;
	private IArtGallery sistema;
	
	public TelaGerenciamentoObras(IArtGallery sistema) {
		this.sistema = sistema;
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 429, 421);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblGerenciamentoDeObras = new JLabel("Gerenciamento de Obras");
		lblGerenciamentoDeObras.setBounds(12, 0, 253, 15);
		contentPane.add(lblGerenciamentoDeObras);
		
		JLabel lblTituloDaObra = new JLabel("Titulo da Obra");
		lblTituloDaObra.setBounds(59, 32, 143, 15);
		contentPane.add(lblTituloDaObra);
		
		
		cbObras = new JComboBox<String>();
		cbObras.addItem("Selecione uma obra...");
		for (Obra obra : sistema.listarObras()) {
		    cbObras.addItem(obra.getTitulo());
		}
		cbObras.setBounds(59, 59, 319, 30);
		contentPane.add(cbObras);
		
		
		JLabel lblDetalhesDaObra = new JLabel("Detalhes da Obra");
		lblDetalhesDaObra.setBounds(59, 114, 143, 15);
		contentPane.add(lblDetalhesDaObra);
		cbObras.addActionListener(e -> {

		    if(cbObras.getSelectedIndex() == 0) {
		        txtDetalhes.setText("");
		        return;
		    }

		    String titulo = (String) cbObras.getSelectedItem();
		    Obra obra = sistema.buscarPorTitulo(titulo);
		    if(obra != null)
		        txtDetalhes.setText(
		            obra.exibirDetalhes()
		            + "\n\nMédia das avaliações: "
		            + String.format("%.2f", obra.mediaAvaliacoes())
		        );
		});
		
		txtDetalhes = new JTextArea();
		txtDetalhes.setEditable(false);
		JScrollPane scrollDetalhes = new JScrollPane(txtDetalhes);
		scrollDetalhes.setBounds(59, 141, 303, 181);
		contentPane.add(scrollDetalhes);
		txtDetalhes.setEditable(false);
		
		JButton btnEditar = new JButton("Editar");
		btnEditar.addActionListener(e -> {
			TelaAtualizacaoObra tela = new TelaAtualizacaoObra(sistema,(String) cbObras.getSelectedItem());
			tela.setVisible(true);
		});
		btnEditar.setBounds(330, 347, 87, 25);
		contentPane.add(btnEditar);
		
		JButton btnRemover = new JButton("Remover");
		btnRemover.addActionListener(e -> {

		    if(cbObras.getSelectedIndex() == 0) {JOptionPane.showMessageDialog(this,"Selecione uma obra.");
		        return;
		    }
		    
		    String titulo =(String) cbObras.getSelectedItem();
		    int opcao = JOptionPane.showConfirmDialog(this,"Deseja realmente remover a obra?","Confirmação",JOptionPane.YES_NO_OPTION);
		    if(opcao != JOptionPane.YES_OPTION)
		        return;
		    
		    
		        try {
					sistema.removerObra(titulo);
			        cbObras.removeItem(titulo);
			        txtDetalhes.setText("");
			        JOptionPane.showMessageDialog(this,"Obra removida com sucesso.");
				} catch (ObraInativaException oie) {
					JOptionPane.showConfirmDialog(this,oie.getMessage());
				}
		        catch ( ObraNaoEncontradaException onee) {
		        	JOptionPane.showConfirmDialog(this,onee.getMessage());	
		        }
		});
		btnRemover.setBounds(209, 347, 109, 25);
		contentPane.add(btnRemover);
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(e->{
			dispose();
		});
		btnCancelar.setBounds(88, 347, 109, 25);
		contentPane.add(btnCancelar);

	}
}
