package Galeria.GUI;

import java.awt.EventQueue;
import java.util.Vector;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

import Galeria.Obras.Exposicao;
import Galeria.Obras.Obra;
import Galeria.Obras.Exceptions.ExposicaoNaoEncontradaException;
import Galeria.Obras.Exceptions.ObraExisteExposicaoException;
import Galeria.Obras.Exceptions.ObraInativaException;
import Galeria.Obras.Exceptions.ObraNaoEncontradaException;

import javax.swing.JLabel;
import javax.swing.JComboBox;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.DefaultListModel;
import javax.swing.JButton;

public class TelaEditarExposicao extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private IArtGallery sistema;
	private String nomeExposicao;
	private JComboBox<String> cbObras;
	private JList<String> listaObras;
	private DefaultListModel<String> modeloLista;
	
	public TelaEditarExposicao(IArtGallery sistema,String nomeExposicao) {
		this.sistema = sistema;
		this.nomeExposicao = nomeExposicao;
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 450, 420);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblEdicaoDeExposicao = new JLabel("Edição de Exposição: " + nomeExposicao);
		lblEdicaoDeExposicao.setBounds(12, 0, 300, 15);
		contentPane.add(lblEdicaoDeExposicao);
		
		JLabel lblAdicionarObra = new JLabel("Adicionar Obra");
		lblAdicionarObra.setBounds(60, 50, 158, 15);
		contentPane.add(lblAdicionarObra);
		
		cbObras = new JComboBox<String>();
		try {
			Vector<Obra> expostas = sistema.obrasExpostas(nomeExposicao);
			for(Obra obra : sistema.listarObras()) {
			    boolean exposta = false;
			    for(Obra i : expostas) {
			        if(i.getTitulo().equals(obra.getTitulo())) {
			            exposta = true;
			            break;
			        }
			    }
			    if(!exposta)
			        cbObras.addItem(obra.getTitulo());
			}
		} catch (ExposicaoNaoEncontradaException enee) {
			JOptionPane.showMessageDialog(this, enee.getMessage());
		}
		cbObras.setBounds(70, 75, 314, 30);
		contentPane.add(cbObras);
		
		JButton btnAdicionar = new JButton("Adicionar");
		btnAdicionar.addActionListener(e -> {
			String titulo = (String) cbObras.getSelectedItem();
		    if(titulo == null) {
		        JOptionPane.showMessageDialog(this, "Selecione uma obra.");
		        return;
		    }
		    try {
				sistema.adicionarObraNaExposicao(nomeExposicao, titulo);
			    modeloLista.addElement(titulo);
			    cbObras.removeItem(titulo);
			    JOptionPane.showMessageDialog(this, "Obra adicionada à exposição.");
			} catch (ObraInativaException oie) {
				JOptionPane.showMessageDialog(this, oie.getMessage());
			} catch (ObraExisteExposicaoException oeee) {
				JOptionPane.showMessageDialog(this, oeee.getMessage());
			} catch (ObraNaoEncontradaException onee) {
				JOptionPane.showMessageDialog(this, onee.getMessage());
			} catch (ExposicaoNaoEncontradaException enee) {
				JOptionPane.showMessageDialog(this, enee.getMessage());
			}
		});
		btnAdicionar.setBounds(321, 117, 117, 25);
		contentPane.add(btnAdicionar);
		
		JLabel lblObrasDaExposicao = new JLabel("Obras da Exposição");
		lblObrasDaExposicao.setBounds(60, 165, 158, 15);
		contentPane.add(lblObrasDaExposicao);
		
		
		modeloLista = new DefaultListModel<>();
		try {
			for(Obra obra : sistema.obrasExpostas(nomeExposicao)) {
			    modeloLista.addElement(obra.getTitulo());
			}
		} catch (ExposicaoNaoEncontradaException enee) {
			JOptionPane.showMessageDialog(this,enee.getMessage());
		}
		listaObras = new JList<>(modeloLista);
		JScrollPane scrollLista = new JScrollPane(listaObras);
		scrollLista.setBounds(70, 192, 314, 125);
		contentPane.add(scrollLista);
		
		JButton btnRemoverObra = new JButton("Remover Obra");
		btnRemoverObra.addActionListener(e -> {
			String titulo = listaObras.getSelectedValue();
		    if(titulo == null) {
		        JOptionPane.showMessageDialog(this, "Selecione uma obra.");
		        return;
		    }
		    try {
				sistema.removerObraNaExposicao(nomeExposicao, titulo);
			    modeloLista.removeElement(titulo);
			    cbObras.addItem(titulo);
			    JOptionPane.showMessageDialog(this, "Obra removida da exposição.");
			} catch (ObraNaoEncontradaException onee) {
				JOptionPane.showMessageDialog(this, onee.getMessage());
			} catch (ExposicaoNaoEncontradaException enee) {
				JOptionPane.showMessageDialog(this, enee.getMessage());
			}
		});
		btnRemoverObra.setBounds(304, 339, 134, 25);
		contentPane.add(btnRemoverObra);
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(e -> {
			dispose();
		});
		btnCancelar.setBounds(175, 339, 117, 25);
		contentPane.add(btnCancelar);

	}
}
