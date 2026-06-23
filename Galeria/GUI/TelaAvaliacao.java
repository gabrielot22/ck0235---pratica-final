package Galeria.GUI;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JComboBox;
import Galeria.Obras.*;
import Galeria.Obras.Exceptions.NotaInvalidaException;
import Galeria.Obras.Exceptions.ObraInativaException;
import Galeria.Obras.Exceptions.ObraJaCadastradaException;
import Galeria.Obras.Exceptions.ObraNaoEncontradaException;

import javax.swing.JButton;

public class TelaAvaliacao extends JFrame {

	
	private JPanel contentPane;
	private JTextField txtUsuario;
	private JTextField txtNota;
	private JTextArea txtComentario;
	private JComboBox<String> cbObras;
	private IArtGallery sistema;
	
	public TelaAvaliacao(IArtGallery sistema) {
		this.sistema = sistema;
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 452);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblAvaliaoDeObra = new JLabel("Avaliação de Obra");
		lblAvaliaoDeObra.setBounds(23, 0, 144, 24);
		contentPane.add(lblAvaliaoDeObra);
		
		JLabel lblNomeUsuario = new JLabel("Nome Usuário");
		lblNomeUsuario.setBounds(60, 125, 119, 15);
		contentPane.add(lblNomeUsuario);
		
		txtUsuario = new JTextField();
		txtUsuario.setBounds(70, 147, 157, 24);
		contentPane.add(txtUsuario);
		txtUsuario.setColumns(10);
		
		JLabel lblNota = new JLabel("Nota de 0 a 10");
		lblNota.setBounds(247, 125, 107, 15);
		contentPane.add(lblNota);
		
		txtNota= new JTextField();
		txtNota.setBounds(258, 147, 157, 24);
		contentPane.add(txtNota);
		txtNota.setColumns(10);
		
		JLabel lblComentrio = new JLabel("Comentário");
		lblComentrio.setBounds(60, 185, 107, 15);
		contentPane.add(lblComentrio);
		
		txtComentario = new JTextArea();
		txtComentario.setBounds(70, 212, 345, 120);
		contentPane.add(txtComentario);
		
		JLabel lblTituloDaObra = new JLabel("Título da Obra");
		lblTituloDaObra.setBounds(60, 45, 119, 15);
		contentPane.add(lblTituloDaObra);
	

		cbObras = new JComboBox<String>();
		cbObras.addItem("Selecione uma obra...");
		for (Obra obra : sistema.listarObras()) {
		    cbObras.addItem(obra.getTitulo());
		}
		cbObras.setBounds(60, 72, 355, 24);
		contentPane.add(cbObras);
		
		JButton btnAvaliar = new JButton("Avaliar");
		btnAvaliar.setBounds(321, 378, 117, 25);
		btnAvaliar.addActionListener(e -> {
		    try {
		    	
		    	if(cbObras.getSelectedIndex() == 0) {
		            JOptionPane.showMessageDialog(this, "Selecione uma obra.");
		            return;
		        }
		        
		        if(txtUsuario.getText().isBlank()) {
		            JOptionPane.showMessageDialog(this, "Informe o nome do usuário.");
		            return;
		        }
		        
		        if(txtNota.getText().isBlank()) {
		            JOptionPane.showMessageDialog(this, "Informe a nota.");
		            return;
		        }
		        
		        String titulo = (String) cbObras.getSelectedItem();
		        String usuario = txtUsuario.getText();
		        String comentario = txtComentario.getText();
		        int nota = Integer.parseInt(txtNota.getText());
		        
		        Avaliacao avaliacao = new Avaliacao(usuario, nota,comentario);
		        sistema.avaliarObra(titulo,avaliacao);
		        JOptionPane.showMessageDialog(this,"Avaliação cadastrada com sucesso!");
		        
		        txtUsuario.setText("");
		        txtNota.setText("");
		        txtComentario.setText("");
		    }
		    catch(NumberFormatException nfe) {
		        JOptionPane.showMessageDialog(this, "A nota deve ser um número inteiro.");
		    } 
		    catch(NotaInvalidaException nie) {
		        JOptionPane.showMessageDialog(this,nie.getMessage());
		    } catch (ObraNaoEncontradaException onee) {
		    	JOptionPane.showMessageDialog(this,onee.getMessage());
			} catch (ObraInativaException oie) {
				JOptionPane.showMessageDialog(this,oie.getMessage());
			} 
		});
		contentPane.add(btnAvaliar);
		
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.setBounds(192, 378, 117, 25);
		btnCancelar.addActionListener(e -> {
			dispose();
		});
		contentPane.add(btnCancelar);

	}
}
