package Galeria.GUI;

import java.awt.EventQueue;
import java.util.Vector;
import javax.swing.ButtonGroup;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import Galeria.Obras.Obra;

public class TelaConsultarObras extends JFrame {
	
	private IArtGallery sistema;
	private JTextField txtBusca;
	private JTextArea txtDetalhes;
	private JList<String> listaResultados;
	
	
	public TelaConsultarObras(IArtGallery sistema) {
		this.sistema = sistema;
		
		getContentPane().setLayout(null);
		
		setSize(560,627);
		
		JLabel lblConsultaDeObras = new JLabel("Consulta de Obras");
		lblConsultaDeObras.setBounds(12, 0, 140, 15);
		getContentPane().add(lblConsultaDeObras);
		
		JLabel lblTipoDeConsulta = new JLabel("Tipo de Consulta");
		lblTipoDeConsulta.setBounds(50, 30, 140, 15);
		getContentPane().add(lblTipoDeConsulta);
		
		JRadioButton rdbtnAutor = new JRadioButton("Autor");
		rdbtnAutor.setBounds(156, 65, 72, 23);
		getContentPane().add(rdbtnAutor);
		
		JRadioButton rdbtnTitulo = new JRadioButton("Título");
		rdbtnTitulo.setBounds(80, 65, 72, 23);
		getContentPane().add(rdbtnTitulo);
		
		JRadioButton rdbtnMelhoresNotas = new JRadioButton("Melhores Notas");
		rdbtnMelhoresNotas.setBounds(232, 65, 149, 23);
		getContentPane().add(rdbtnMelhoresNotas);
		
		ButtonGroup grupo = new ButtonGroup();
		grupo.add(rdbtnTitulo);
		grupo.add(rdbtnAutor);
		grupo.add(rdbtnMelhoresNotas);
		
		txtBusca = new JTextField();
		txtBusca.setBounds(50, 104, 276, 30);
		getContentPane().add(txtBusca);
		txtBusca.setColumns(10);
		
		DefaultListModel<String> modelo = new DefaultListModel<>();
		
		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.addActionListener(e -> {
			modelo.clear();
			txtDetalhes.setText("");
			if(rdbtnTitulo.isSelected()) {
				String titulo = txtBusca.getText();
				if(titulo.isBlank()) {
					JOptionPane.showMessageDialog(this, "Informe o título.");
					return;
				}
				Obra obra = sistema.buscarPorTitulo(titulo);
				if(obra != null)
					modelo.addElement(obra.getTitulo());
			}
			else if(rdbtnAutor.isSelected()) {
				String autor = txtBusca.getText();
				if(autor.isBlank()) {
					JOptionPane.showMessageDialog(this, "Informe o nome do Autor.");
					return;
				}
				Vector<Obra> obras = sistema.buscarPorAutor(autor);
				for(Obra obra : obras)
					modelo.addElement(obra.getTitulo());
			}
			else if(rdbtnMelhoresNotas.isSelected()) {
				Vector<Obra> obras = sistema.topObras();
				for(Obra obra : obras)
					modelo.addElement(obra.getTitulo());
			}
			else 
			    JOptionPane.showMessageDialog(this,"Selecione um tipo de consulta.");
		});
		btnBuscar.setBounds(338, 106, 82, 25);
		getContentPane().add(btnBuscar);
		
		JLabel lblResultados = new JLabel("Resultados");
		lblResultados.setBounds(50, 175, 102, 15);
		getContentPane().add(lblResultados);
		
		listaResultados = new JList<>(modelo);
		JScrollPane scrollLista = new JScrollPane(listaResultados);
		scrollLista.setBounds(80, 202, 305, 107);
		getContentPane().add(scrollLista);
		
		JLabel lblDetalhesDaObra = new JLabel("Detalhes da Obra");
		lblDetalhesDaObra.setBounds(50, 332, 140, 15);
		getContentPane().add(lblDetalhesDaObra);
		
		txtDetalhes = new JTextArea();
		txtDetalhes.setEditable(false);
		listaResultados.addListSelectionListener(e -> {
			if(!e.getValueIsAdjusting()) {
				String obraSelecionada = listaResultados.getSelectedValue();
				if(obraSelecionada != null)
					txtDetalhes.setText(sistema.buscarPorTitulo(obraSelecionada).exibirDetalhes());
			}
		});
		JScrollPane scrollDetalhes = new JScrollPane(txtDetalhes);
		scrollDetalhes.setBounds(82, 359, 303, 181);
		getContentPane().add(scrollDetalhes);
		
		JButton btnCancelar = new JButton("Cancelar");
		btnCancelar.addActionListener(e->{
			dispose();
		});
		btnCancelar.setBounds(431, 553, 117, 25);
		getContentPane().add(btnCancelar);
	
	}
}
