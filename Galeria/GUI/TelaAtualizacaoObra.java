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
import Galeria.Obras.Exceptions.ObraNaoEncontradaException;

public class TelaAtualizacaoObra extends JFrame {

	private JPanel contentPane;
	private JTextField txtAutor;
	private JTextField txtOpcao1;
	private JTextField txtOpcao2;
	private JComboBox<String> cbTipoObra;
	private IArtGallery sistema;

	public TelaAtualizacaoObra(IArtGallery sistema, String titulo) {
		this.sistema = sistema;
		
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		setBounds(100, 100, 440, 480);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblAtualizaoObras = new JLabel("Atualizacao da Obra:" + titulo);
		lblAtualizaoObras.setBounds(25, 0, 300, 30);
		contentPane.add(lblAtualizaoObras);
		
		JLabel lblAutor = new JLabel("Autor");
		lblAutor.setBounds(60, 50, 70, 15);
		contentPane.add(lblAutor);
		
		txtAutor = new JTextField();
		txtAutor.setBounds(70, 75, 220, 30);
		contentPane.add(txtAutor);
		txtAutor.setColumns(10);
		
		JLabel lblTipoDaObra = new JLabel("Tipo da Obra");
		lblTipoDaObra.setBounds(60, 125, 100, 15);
		contentPane.add(lblTipoDaObra);
		
		String[] tiposObra = {"Selecione...","Pintura Digital", "Modelagem 3D","Arte Generativa"};
		cbTipoObra = new JComboBox<>(tiposObra);
		cbTipoObra.setBounds(70, 150, 152, 30);
		contentPane.add(cbTipoObra);
		
		JLabel lblOpcao1 = new JLabel("");
		lblOpcao1.setBounds(60, 200, 200, 15);
		contentPane.add(lblOpcao1);
		
		txtOpcao1 = new JTextField();
		txtOpcao1.setBounds(70, 220, 220, 30);
		contentPane.add(txtOpcao1);
		txtOpcao1.setColumns(10);
		
		JLabel lblOpcao2 = new JLabel("");
		lblOpcao2.setBounds(60, 250, 200, 15);
		contentPane.add(lblOpcao2);
		
		txtOpcao2 = new JTextField();
		txtOpcao2.setBounds(70, 270, 220, 30);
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
		
		JButton btnCadastrar = new JButton("Atualizar");
		btnCadastrar.addActionListener(e -> {
		    try {

		        String autor = txtAutor.getText();
		        String tipo = (String) cbTipoObra.getSelectedItem();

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

		        sistema.atualizarObra(obra);

		        JOptionPane.showMessageDialog(this, "Obra atualizada com sucesso!");

		        txtAutor.setText("");
		        txtOpcao1.setText("");
		        txtOpcao2.setText("");
		        cbTipoObra.setSelectedIndex(0);

		    }
		    catch(NumberFormatException nfe) {
		    	JOptionPane.showMessageDialog(this,"Informe valores válidos para Número de Polígonos ou Seed.");
		    } catch (ObraNaoEncontradaException onee) {
		    	JOptionPane.showMessageDialog(this,onee.getMessage());
			} catch (ObraJaCadastradaException ojce) {
		    	JOptionPane.showMessageDialog(this,ojce.getMessage());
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
        

