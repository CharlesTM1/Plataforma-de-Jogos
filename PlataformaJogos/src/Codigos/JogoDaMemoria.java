package Codigos;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Font;
import java.awt.Label;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

public class JogoDaMemoria extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private String foto1;
	private String foto2;
	private String foto3;
	private String foto4;
	private String foto5;
	private String foto6;
	private String foto7;
	private String foto8;

	private String[] conteudos = { foto1 = "src/imagens/pato.png", foto2 = "src/imagens/pinguins.png",
			foto3 = "src/imagens/rato.png", foto4 = "src/imagens/veado.png", foto5 = "src/imagens/pato.png",
			foto6 = "src/imagens/pinguins.png", foto7 = "src/imagens/rato.png", foto8 = "src/imagens/veado.png" };

	private List<String> listaConteudos = Arrays.asList(conteudos);

	private JLabel label_img1;
	private JLabel label_img2;

	private boolean imagemRevelada1 = false;
	private boolean imagemRevelada2 = false;
	private String imagemCaminho1;
	private String imagemCaminho2;
	private JLabel label_img3;
	private JLabel label_img4;

	private JLabel label_img6;
	private JLabel label_img5;
	private JLabel label_img7;
	private JLabel label_img8;

	private JLabel label_fundo1;
	private JLabel label_fundo2;
	private JLabel label_fundo3;
	private JLabel label_fundo4;
	private int contador = 0;

	private ImageIcon cartaFundo;
	private int tempoDeEspera2;
	private JLabel label_fundo5;
	private JLabel label_fundo6;
	private JLabel label_fundo7;
	private JLabel label_fundo8;
	private JLabel label_voltarAba;

	private String imagem1;
	private String imagem2;
	private String fotos;

	JLabel labelDoCliqueUm = null;
	JLabel labelDoCliqueDois = null;
	JLabel fundoCliqueUm = null;
	JLabel fundoCliqueDois = null;

	Object cliqueUm = null;
	Object cliqueDois = null;

	private List<JLabel> imagensCertas = new ArrayList<JLabel>();

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					JogoDaMemoria frame = new JogoDaMemoria();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public void verificarPares() {
		if (cliqueUm != null && cliqueDois != null) {
			if (cliqueUm.toString().equals(cliqueDois.toString())) {
				System.out.println(cliqueUm + " e " + cliqueDois);
				labelDoCliqueUm.setVisible(false);
				labelDoCliqueDois.setVisible(false);
				imagensCertas.add(labelDoCliqueDois);
				imagensCertas.add(labelDoCliqueUm);

				retornarLabels();
				cliqueUm = null;
				cliqueDois = null;
			} else {
				fundoCliqueUm.setVisible(false);
				fundoCliqueDois.setVisible(false);
				labelDoCliqueUm.setVisible(true);
				labelDoCliqueDois.setVisible(true);

				fundoCliqueUm.setVisible(true);
				fundoCliqueDois.setVisible(true);
				labelDoCliqueUm.setVisible(false);
				labelDoCliqueDois.setVisible(false);

				System.out.println(cliqueUm + " e " + cliqueDois);
				cliqueUm = null;
				cliqueDois = null;
			}
		}

	}

	public void verificarVencedor() {
		if (label_fundo1.isVisible() == false && label_fundo2.isVisible() == false && label_fundo3.isVisible() == false
				&& label_fundo4.isVisible() == false && label_fundo5.isVisible() == false
				&& label_fundo6.isVisible() == false && label_fundo6.isVisible() == false
				&& label_fundo7.isVisible() == false && label_fundo8.isVisible() == false
				&& label_img1.isVisible() == false && label_img2.isVisible() == false
				&& label_img3.isVisible() == false && label_img4.isVisible() == false
				&& label_img5.isVisible() == false && label_img6.isVisible() == false
				&& label_img6.isVisible() == false && label_img7.isVisible() == false
				&& label_img8.isVisible() == false) {
			
			int opcao = JOptionPane.showConfirmDialog(null,
					"<html>Parabéns, você ganhou com " + contador + " tentativas. <p> Deseja reiniciar?</html>");
			System.out.println(opcao);

			if (opcao == 0) { // SIM
				reset();
			}	
			else {
				System.exit(0);
			}
		}

		
	}

	private void reset() {
		
		Collections.shuffle(listaConteudos);
		
		label_img1.setIcon(new ImageIcon(listaConteudos.get(0)));
		label_img2.setIcon(new ImageIcon(listaConteudos.get(1)));
		label_img3.setIcon(new ImageIcon(listaConteudos.get(2)));
		label_img4.setIcon(new ImageIcon(listaConteudos.get(3)));
		label_img5.setIcon(new ImageIcon(listaConteudos.get(4)));
		label_img6.setIcon(new ImageIcon(listaConteudos.get(5)));
		label_img7.setIcon(new ImageIcon(listaConteudos.get(6)));
		label_img8.setIcon(new ImageIcon(listaConteudos.get(7)));
		
		
		label_fundo1.setVisible(true);
		label_fundo2.setVisible(true);
		label_fundo3.setVisible(true);
		label_fundo4.setVisible(true);
		label_fundo5.setVisible(true);
		label_fundo6.setVisible(true);
		label_fundo7.setVisible(true);
		label_fundo8.setVisible(true);
		
		cliqueUm = null;
		cliqueDois = null;
		
		fundoCliqueUm = null;
		fundoCliqueDois = null;
		labelDoCliqueUm = null;
		labelDoCliqueDois = null;
		
	}
	
	

	public void delay() {
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public void retornarLabels() {

		if (labelDoCliqueUm != null) {
			labelDoCliqueUm.setVisible(false);

		}
		if (labelDoCliqueDois != null) {
			labelDoCliqueDois.setVisible(false);
		}

	}

	public void JogoDaMemoria() {

		AbaJogos voltar = new AbaJogos();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 967, 718);

		Collections.shuffle(listaConteudos);

		contentPane = new JPanel();
		contentPane.setBackground(new Color(192, 192, 192));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		cartaFundo = new ImageIcon("src/imagens/fundoCarta.png");
		cartaFundo.setImage(cartaFundo.getImage().getScaledInstance(200, 300, 4));

		ImageIcon icone1 = new ImageIcon(conteudos[0]);

		ImageIcon icone2 = new ImageIcon(conteudos[1]);

		ImageIcon icone3 = new ImageIcon(conteudos[2]);

		ImageIcon icone4 = new ImageIcon(conteudos[3]);

		ImageIcon icone5 = new ImageIcon(conteudos[4]);

		ImageIcon icone6 = new ImageIcon(conteudos[5]);

		ImageIcon icone7 = new ImageIcon(conteudos[6]);

		ImageIcon icone8 = new ImageIcon(conteudos[7]);

		label_img1 = new JLabel(icone1);
		label_img1.setHorizontalAlignment(JLabel.CENTER);

		label_img1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

			}
		});

		label_fundo1 = new JLabel(cartaFundo);
		label_fundo1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				label_fundo1.setVisible(false);
				label_img1.setVisible(true);
				if (cliqueUm == null) {
					labelDoCliqueUm = (JLabel) label_img1;
					fundoCliqueUm = (JLabel) label_fundo1;
					cliqueUm = label_img1.getIcon().toString();
				} else {

					labelDoCliqueDois = (JLabel) label_img1;
					fundoCliqueDois = (JLabel) label_fundo1;
					cliqueDois = label_img1.getIcon().toString();
					imagemRevelada2 = true;
					System.out.println(cliqueDois);				
					verificarPares();
					verificarVencedor();
				}

			}

		});

		label_fundo5 = new JLabel(cartaFundo);
		label_fundo5.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				label_fundo5.setVisible(false);
				label_img5.setVisible(true);
				if (cliqueUm == null) {
					cliqueUm = label_img5.getIcon().toString();
					labelDoCliqueUm = (JLabel) label_img5;
					fundoCliqueUm = (JLabel) label_fundo5;
					imagemRevelada1 = true;
					contador++;
				} else {
					cliqueDois = label_img5.getIcon().toString();
					labelDoCliqueDois = (JLabel) label_img5;
					fundoCliqueDois = (JLabel) label_fundo5;
					imagemRevelada2 = true;
					contador++;
				verificarPares();
				verificarVencedor();
				}
				
			}
		});
		label_fundo5.setHorizontalAlignment(SwingConstants.CENTER);
		label_fundo5.setBounds(10, 356, 200, 300);
		contentPane.add(label_fundo5);

		label_fundo6 = new JLabel(cartaFundo);
		label_fundo6.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				label_fundo6.setVisible(false);
				label_img6.setVisible(true);
				if (cliqueUm == null) {
					cliqueUm = label_img6.getIcon().toString();
					labelDoCliqueUm = (JLabel) label_img6;
					fundoCliqueUm = (JLabel) label_fundo6;
					imagemRevelada1 = true;
					
				} else {
					cliqueDois = label_img6.getIcon().toString();
					labelDoCliqueDois = (JLabel) label_img6;
					fundoCliqueDois = (JLabel) label_fundo6;
					imagemRevelada2 = true;
					contador++;
					verificarPares();
					verificarVencedor();
				}
				
			}
		});
		label_fundo6.setHorizontalAlignment(SwingConstants.CENTER);
		label_fundo6.setBounds(243, 356, 200, 300);
		contentPane.add(label_fundo6);

		label_fundo7 = new JLabel(cartaFundo);
		label_fundo7.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				label_fundo7.setVisible(false);
				label_img7.setVisible(true);
				if (cliqueUm == null) {
					cliqueUm = label_img7.getIcon().toString();
					labelDoCliqueUm = (JLabel) label_img7;
					fundoCliqueUm = (JLabel) label_fundo7;
					imagemRevelada1 = true;
					
				} else {
					cliqueDois = label_img7.getIcon().toString();
					labelDoCliqueDois = (JLabel) label_img7;
					fundoCliqueDois = (JLabel) label_fundo7;
					imagemRevelada2 = true;
					contador++;
					verificarPares();
					verificarVencedor();
				}
				
			}
		});
		label_fundo7.setHorizontalAlignment(SwingConstants.CENTER);
		label_fundo7.setBounds(471, 356, 200, 300);
		contentPane.add(label_fundo7);

		label_fundo8 = new JLabel(cartaFundo);
		label_fundo8.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				label_fundo8.setVisible(false);
				label_img8.setVisible(true);
				if (cliqueUm == null) {
					cliqueUm = label_img8.getIcon().toString();
					labelDoCliqueUm = (JLabel) label_img8;
					fundoCliqueUm = (JLabel) label_fundo8;
					imagemRevelada1 = true;
					
				} else {
					cliqueDois = label_img8.getIcon().toString();
					labelDoCliqueDois = (JLabel) label_img8;
					fundoCliqueDois = (JLabel) label_fundo8;
					imagemRevelada2 = true;
					contador++;
					verificarPares();
					verificarVencedor();
				}
				
			}
		});
		label_fundo8.setHorizontalAlignment(SwingConstants.CENTER);
		label_fundo8.setBounds(704, 356, 200, 300);
		contentPane.add(label_fundo8);
		label_fundo1.setHorizontalAlignment(SwingConstants.CENTER);
		label_fundo1.setBounds(10, 11, 200, 300);
		contentPane.add(label_fundo1);

		label_fundo2 = new JLabel(cartaFundo);
		label_fundo2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				label_fundo2.setVisible(false);
				label_img2.setVisible(true);
				if (cliqueUm == null) {
					cliqueUm = label_img2.getIcon().toString();
					fundoCliqueUm = (JLabel) label_fundo2;
					labelDoCliqueUm = (JLabel) label_img2;
					imagemRevelada1 = true;
					
				} else {
					cliqueDois = label_img2.getIcon().toString();
					labelDoCliqueDois = (JLabel) label_img2;
					fundoCliqueDois = (JLabel) label_fundo2;
					imagemRevelada2 = true;
					contador++;
					verificarPares();
					verificarVencedor();
				}
				
			}
		});
		label_fundo2.setHorizontalAlignment(SwingConstants.CENTER);
		label_fundo2.setBounds(243, 11, 200, 300);
		contentPane.add(label_fundo2);

		label_fundo3 = new JLabel(cartaFundo);
		label_fundo3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				label_fundo3.setVisible(false);
				label_img3.setVisible(true);
				if (cliqueUm == null) {
					cliqueUm = label_img3.getIcon().toString();
					labelDoCliqueUm = (JLabel) label_img3;
					fundoCliqueUm = (JLabel) label_fundo3;
					imagemRevelada1 = true;
					
				} else {
					cliqueDois = label_img3.getIcon().toString();
					labelDoCliqueDois = (JLabel) label_img3;
					fundoCliqueDois = (JLabel) label_fundo3;
					imagemRevelada2 = true;
					contador++;
					verificarPares();
					verificarVencedor();
				}
				
			}
		});
		label_fundo3.setHorizontalAlignment(SwingConstants.CENTER);
		label_fundo3.setBounds(471, 11, 200, 300);
		contentPane.add(label_fundo3);

		label_fundo4 = new JLabel(cartaFundo);
		label_fundo4.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				label_fundo4.setVisible(false);
				label_img4.setVisible(true);
				if (cliqueUm == null) {
					cliqueUm = label_img4.getIcon().toString();
					labelDoCliqueUm = (JLabel) label_img4;
					fundoCliqueUm = (JLabel) label_fundo4;
					imagemRevelada1 = true;
				} else {
					cliqueDois = label_img4.getIcon().toString();
					labelDoCliqueDois = (JLabel) label_img4;
					fundoCliqueDois = (JLabel) label_fundo4;
					imagemRevelada2 = true;
					contador++;
					verificarPares();
					verificarVencedor();
				}
				
			}
		});
		label_fundo4.setHorizontalAlignment(SwingConstants.CENTER);
		label_fundo4.setBounds(704, 11, 200, 300);
		contentPane.add(label_fundo4);

		Carta carta1 = new Carta("src/imagens/pato.png", "pato", 10, 11);
		contentPane.add(carta1.getLabel());

		Carta carta2 = new Carta("src/imagens/pato.png", "pato", 10, 11);
		contentPane.add(carta2.getLabel());

		label_img1.setBounds(10, 11, 200, 300);
		contentPane.add(label_img1);
		label_img1.setVisible(false);

		label_img2 = new JLabel(icone2);
		label_img2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

			}
		});
		label_img2.setHorizontalAlignment(SwingConstants.CENTER);
		label_img2.setBounds(243, 11, 200, 300);
		contentPane.add(label_img2);
		label_img2.setVisible(false);

		label_img3 = new JLabel(icone3);
		label_img3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

			}
		});
		label_img3.setHorizontalAlignment(SwingConstants.CENTER);
		label_img3.setBounds(471, 11, 200, 300);
		contentPane.add(label_img3);
		label_img3.setVisible(false);

		label_img4 = new JLabel(icone4);
		label_img4.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

			}
		});
		label_img4.setHorizontalAlignment(SwingConstants.CENTER);
		label_img4.setBounds(704, 11, 200, 300);
		contentPane.add(label_img4);
		label_img4.setVisible(false);

		label_img5 = new JLabel(icone5);
		label_img5.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

			}
		});
		label_img5.setHorizontalAlignment(SwingConstants.CENTER);
		label_img5.setBounds(10, 356, 200, 300);
		contentPane.add(label_img5);
		label_img5.setVisible(false);

		label_img6 = new JLabel(icone6);
		label_img6.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

			}
		});
		label_img6.setHorizontalAlignment(SwingConstants.CENTER);
		label_img6.setBounds(243, 356, 200, 300);
		contentPane.add(label_img6);
		label_img6.setVisible(false);

		label_img7 = new JLabel(icone7);
		label_img7.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

			}
		});
		label_img7.setHorizontalAlignment(SwingConstants.CENTER);
		label_img7.setBounds(471, 356, 200, 300);
		contentPane.add(label_img7);
		label_img7.setVisible(false);

		label_img8 = new JLabel(icone8);
		label_img8.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {

			}
		});
		label_img8.setHorizontalAlignment(SwingConstants.CENTER);
		label_img8.setBounds(704, 356, 200, 300);
		contentPane.add(label_img8);

		label_voltarAba = new JLabel("<-");
		label_voltarAba.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				voltar.AbaJogos();
				dispose();
			}
		});
		label_voltarAba.setFont(new Font("Tahoma", Font.PLAIN, 30));
		label_voltarAba.setBounds(914, 654, 37, 25);
		contentPane.add(label_voltarAba);
		label_img8.setVisible(false);

		this.setVisible(true);
	}
}