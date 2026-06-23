package Galeria.GUI;

import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import Galeria.Obras.*;
import Galeria.Obras.Exceptions.ObraJaCadastradaException;

public class TelaCadastro extends JFrame {

	private JPanel contentPane;
	private JTextField txtAutor;
	private JTextField txtTitulo;
	private JTextField txtOpcao1;
	private JTextField txtOpcao2;
	private JComboBox<String> cbTipoObra;
	private IArtGallery sistema;

	public TelaCadastro(IArtGallery sistema) {
		this.sistema = sistema;
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 440, 480);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblCadastroDeNovas = new JLabel("Cadastro de Novas Obras");
		lblCadastroDeNovas.setBounds(26, 0, 264, 30);
		contentPane.add(lblCadastroDeNovas);
		
		JLabel lblTitulo = new JLabel("Titulo");
		lblTitulo.setBounds(60, 50, 70, 15);
		contentPane.add(lblTitulo);
		
		txtTitulo = new JTextField();
		txtTitulo.setBounds(70, 66, 220, 30);
		contentPane.add(txtTitulo);
		txtTitulo.setColumns(10);
		
		JLabel lblAutor = new JLabel("Autor");
		lblAutor.setBounds(60, 115, 70, 15);
		contentPane.add(lblAutor);
		
		txtAutor = new JTextField();
		txtAutor.setBounds(70, 133, 220, 30);
		contentPane.add(txtAutor);
		txtAutor.setColumns(10);
		
		JLabel lblTipoDaObra = new JLabel("Tipo da Obra");
		lblTipoDaObra.setBounds(60, 175, 100, 15);
		contentPane.add(lblTipoDaObra);
		
		String[] tiposObra = {"Selecione...","Pintura Digital", "Modelagem 3D","Arte Generativa"};
		cbTipoObra = new JComboBox<>(tiposObra);
		cbTipoObra.setBounds(70, 200, 152, 30);
		contentPane.add(cbTipoObra);
		
		JLabel lblOpcao1 = new JLabel("");
		lblOpcao1.setBounds(60, 245, 200, 15);
		contentPane.add(lblOpcao1);
		
		txtOpcao1 = new JTextField();
		txtOpcao1.setBounds(70, 260, 220, 30);
		contentPane.add(txtOpcao1);
		txtOpcao1.setColumns(10);
		
		JLabel lblOpcao2 = new JLabel("");
		lblOpcao2.setBounds(60, 295, 200, 15);
		contentPane.add(lblOpcao2);
		
		txtOpcao2 = new JTextField();
		txtOpcao2.setBounds(70, 310, 220, 30);
		contentPane.add(txtOpcao2);
		txtOpcao2.setColumns(10);
		
		lblOpcao1.setVisible(false);
        txtOpcao1.setVisible(false);
        lblOpcao2.setVisible(false);
        txtOpcao2.setVisible(false);
        
		cbTipoObra.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String selecionado = (String) cbTipoObra.getSelectedItem();
                
		        txtOpcao1.setText("");
		        txtOpcao2.setText("");
                
                if ("Pintura Digital".equals(selecionado)) {
					lblOpcao1.setText("Resolução");
					lblOpcao2.setText("Software Utilizado");
				} 
                else if ("Modelagem 3D".equals(selecionado)) {
					lblOpcao1.setText("Número de Polígonos");
					lblOpcao2.setText("Software Utilizado");
				} 
                else if ("Arte Generativa".equals(selecionado)) {
					lblOpcao1.setText("Algoritmo Utilizado");
					lblOpcao2.setText("Seed Utilizada");
				}
				else {
					lblOpcao1.setVisible(false);
					txtOpcao1.setVisible(false);
					lblOpcao2.setVisible(false);
					txtOpcao2.setVisible(false);
					contentPane.revalidate();
	                contentPane.repaint();
	                return;
				}
                lblOpcao1.setVisible(true);
                txtOpcao1.setVisible(true);
                lblOpcao2.setVisible(true);
                txtOpcao2.setVisible(true);
                contentPane.revalidate();
                contentPane.repaint();
            }
        });
		
		JButton btnCadastrar = new JButton("Cadastrar");
		btnCadastrar.addActionListener(e -> {
		    try {

		        String titulo = txtTitulo.getText();
		        String autor = txtAutor.getText();
		        String tipo = (String) cbTipoObra.getSelectedItem();

		        if(titulo.isBlank()) {
		            JOptionPane.showMessageDialog(this, "Informe o título.");
		            return;
		        }

		        if(autor.isBlank()) {
		            JOptionPane.showMessageDialog(this, "Informe o autor.");
		            return;
		        }

		        if(cbTipoObra.getSelectedIndex() == 0) {
		            JOptionPane.showMessageDialog(null, "Selecione um tipo de obra.");
		            return;
		        }
		        
		        if(txtOpcao1.getText().isBlank() || txtOpcao2.getText().isBlank()) {
	                JOptionPane.showMessageDialog(this, "Preencha todos os campos.");
	                return;
	            }
		        
		        Obra obra;

		        if(tipo.equals("Pintura Digital")) {
		            String resolucao = txtOpcao1.getText();
		            String software = txtOpcao2.getText();
		            obra = new PinturaDigital(titulo, autor, resolucao, software);
		        }
		        else if(tipo.equals("Modelagem 3D")) {
		        	int poligonos = Integer.parseInt(txtOpcao1.getText());
		            String software = txtOpcao2.getText();
		            obra = new Modelagem3D(titulo, autor, poligonos, software);
		        }
		        else {
		        	String algoritmo = txtOpcao1.getText();
		            long seed = Long.parseLong(txtOpcao2.getText());
		            obra = new ArteGenerativa(titulo, autor, algoritmo, seed);
		        }

		        sistema.publicarObra(obra);

		        JOptionPane.showMessageDialog(this, "Obra cadastrada com sucesso!");

		        txtTitulo.setText("");
		        txtAutor.setText("");
		        txtOpcao1.setText("");
		        txtOpcao2.setText("");
		        cbTipoObra.setSelectedIndex(0);

		    }
		    catch(NumberFormatException nfe) {
		    	JOptionPane.showMessageDialog(this,"Informe valores válidos para Número de Polígonos ou Seed.");
		    }
		    catch(ObraJaCadastradaException ojce) {
		        JOptionPane.showMessageDialog(this, ojce.getMessage());
		    }	
		});
		btnCadastrar.setBounds(311, 406, 117, 25);
		contentPane.add(btnCadastrar);
		
		JButton Cancelar = new JButton("Cancelar");
		Cancelar.addActionListener(e ->{
			dispose();
		});
		Cancelar.setBounds(182, 406, 117, 25);
		contentPane.add(Cancelar);
		
	}
}
        

