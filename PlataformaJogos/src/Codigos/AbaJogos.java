package Codigos;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class AbaJogos extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel Label_secreto;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AbaJogos frame = new AbaJogos();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public void AbaJogos() {

		TelaInicial tela = new TelaInicial();
		JogoDaVelha jogo = new JogoDaVelha();
		JogoDaMemoria jogo2 = new JogoDaMemoria();
		JogoM1 jogo3 = new JogoM1();

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 817, 560);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);
		setLocationRelativeTo(null);

		JLabel Label_jogo1 = new JLabel("");
		Label_jogo1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				jogo.JogoDaVelha();
				dispose();
			}
		});

		Label_jogo1.setBounds(32, 123, 225, 200);
		Label_jogo1.setIcon(new ImageIcon(AbaJogos.class.getResource("/imagens/iconeJogoDaVelha.png")));
		contentPane.add(Label_jogo1);

		JLabel Label_jogo1_1 = new JLabel("");
		Label_jogo1_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				jogo2.JogoDaMemoria();
				dispose();

			}
		});
		Label_jogo1_1.setIcon(new ImageIcon(AbaJogos.class.getResource("/imagens/iconeJogoDaMemoria.png")));
		Label_jogo1_1.setBounds(451, 123, 225, 200);
		contentPane.add(Label_jogo1_1);

		JLabel label_nomeJogo1 = new JLabel("Jogo Da Velha");
		label_nomeJogo1.setBounds(54, 334, 215, 37);
		contentPane.add(label_nomeJogo1);
		label_nomeJogo1.setForeground(new Color(255, 255, 255));
		label_nomeJogo1.setFont(new Font("Tahoma", Font.BOLD, 30));

		JLabel label_nomeJogo2 = new JLabel("Jogo Da Memoria");
		label_nomeJogo2.setForeground(Color.WHITE);
		label_nomeJogo2.setFont(new Font("Tahoma", Font.BOLD, 30));
		label_nomeJogo2.setBounds(429, 334, 289, 37);
		contentPane.add(label_nomeJogo2);

		Label_secreto = new JLabel("");
		Label_secreto.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				jogo3.JogoM1();
				dispose();

			}
		});
		Label_secreto.setIcon(new ImageIcon(AbaJogos.class.getResource("/imagens/emoteTriste.png")));
		Label_secreto.setBounds(751, 0, 50, 50);
		contentPane.add(Label_secreto);

		JLabel label_fundo = new JLabel("");
		label_fundo.setBounds(0, 0, 801, 521);
		label_fundo.setIcon(new ImageIcon(AbaJogos.class.getResource("/imagens/arvoresFundo.png")));
		contentPane.add(label_fundo);

		this.setVisible(true);
	}

}
