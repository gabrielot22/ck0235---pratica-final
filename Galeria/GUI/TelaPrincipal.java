package Galeria.GUI;

import java.awt.EventQueue;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JLabel;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import Galeria.Obras.*;
import Galeria.Obras.Exceptions.*;

public class TelaPrincipal extends JFrame {

	private JPanel contentPane;
	private ArtGallery sistema;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					TelaPrincipal frame = new TelaPrincipal(null, null);
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public TelaPrincipal(IRepositorioObra obras,IRepositorioExposicao exposicoes) {
		this.sistema = new ArtGallery(obras, exposicoes);
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 400, 350);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton cadastrarObra = new JButton("Cadastrar Obra");
		cadastrarObra.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaCadastro tela = new TelaCadastro(sistema);
				tela.setVisible(true);
			}
		});
		cadastrarObra.setBounds(96, 50, 200, 25);
		contentPane.add(cadastrarObra);
		
		JButton avaliarObra = new JButton("Avaliar Obra");
		avaliarObra.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaAvaliacao tela = new TelaAvaliacao(sistema);
				tela.setVisible(true);
			}
		});
		avaliarObra.setBounds(96, 100, 200, 25);
		contentPane.add(avaliarObra);
		
		JButton consultarObra = new JButton("Consultar Obras");
		consultarObra.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaConsultarObras tela = new TelaConsultarObras(sistema);
				tela.setVisible(true);
			}
		});
		consultarObra.setBounds(96, 198, 200, 25);
		contentPane.add(consultarObra);
		
		JButton gerenciarObra = new JButton("Gerenciar Exposições");
		gerenciarObra.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaGerenciarExposicoes tela = new TelaGerenciarExposicoes(sistema);
				tela.setVisible(true);
			}
		});
		gerenciarObra.setBounds(96, 248, 200, 25);
		contentPane.add(gerenciarObra);
		
		JLabel lblSistemaGaleriaDe = new JLabel("Sistema Galeria de Arte");
		lblSistemaGaleriaDe.setBounds(50, 0, 200, 25);
		contentPane.add(lblSistemaGaleriaDe);
		
		JButton btnGerenciarObras = new JButton("Gerenciar Obras");
		btnGerenciarObras.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				TelaGerenciamentoObras tela = new TelaGerenciamentoObras(sistema);
				tela.setVisible(true);
			}
		});
		btnGerenciarObras.setBounds(96, 149, 200, 25);
		contentPane.add(btnGerenciarObras);

	}
}
