package Codigos;

import java.awt.EventQueue;
import java.awt.Font;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.Icon;

public class JogoM1 extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel label_1;
	private JLabel label_2;
	private JLabel label_3;
	private JLabel Label_fundo1;
	private JLabel Label_fundo2;
	private JLabel Label_fundo3;

	private boolean troca1 = false;
	private boolean troca2 = false;
	private boolean troca3 = false;
	private boolean troca4 = false;
	private boolean troca5 = false;
	private boolean troca6 = false;
	private boolean troca7 = false;
	private boolean troca8 = false;
	private boolean troca9 = false;
	private boolean troca10 = false;
	private String foto1;
	private String foto2;
	private String foto3;
	private String foto4;
	private String foto5;
	private String foto6;
	private String foto7;
	private String foto8;
	private String foto9;
	private String foto10;
	private String[] conteudos = { foto1 = "src/imagens/maçãMordida.png",
			foto2 = "src/imagens/maçãMordidaComMinhoca.png", foto3 = "src/imagens/maçãMordida.png",
			foto4 = "src/imagens/maçãMordida.png", foto5 = "src/imagens/maçãMordida.png",
			foto6 = "src/imagens/maçãMordida.png", foto7 = "src/imagens/maçãMordida.png",
			foto8 = "src/imagens/maçãMordida.png", foto9 = "src/imagens/maçãMordida.png",
			foto10 = "src/imagens/maçãMordida.png" };
	private List<String> listaConteudos = Arrays.asList(conteudos);
	private JLabel lblNewLabel;
	private JLabel label_6;
	private JLabel label_4;
	private JLabel label_5;
	private JLabel label_9;
	private JLabel label_7;
	private JLabel label_8;
	private JLabel Label_fundo8;
	private JLabel Label_fundo4;
	private JLabel Label_fundo5;
	private JLabel Label_fundo6;
	private JLabel Label_fundo9;
	private JLabel Label_fundo7;
	private JLabel label_10;
	private JLabel Label_fundo10;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					JogoM1 frame = new JogoM1();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public void verificarVerdadeiro() {
		if (troca1 == true && conteudos[0] != null && conteudos[0].equals(foto2)) {
			JOptionPane.showMessageDialog(this, "Você Achou A minhoca Parabêns!");
			resetarFundo();
			resetar();
		} else if (troca2 == true && conteudos[1] != null && conteudos[1].equals(foto2)) {
			JOptionPane.showMessageDialog(this, "Você Achou A minhoca Parabêns!");
			resetarFundo();
			resetar();
		} else if (troca3 == true && conteudos[2] != null && conteudos[2].equals(foto2)) {
			JOptionPane.showMessageDialog(this, "Você Achou A minhoca Parabêns!");
			resetarFundo();
			resetar();
		} else if (troca4 == true && conteudos[3] != null && conteudos[3].equals(foto2)) {
			JOptionPane.showMessageDialog(this, "Você Achou A minhoca Parabêns!");
			resetarFundo();
			resetar();
		} else if (troca5 == true && conteudos[4] != null && conteudos[4].equals(foto2)) {
			JOptionPane.showMessageDialog(this, "Você Achou A minhoca Parabêns!");
			resetarFundo();
			resetar();
		} else if (troca6 == true && conteudos[5] != null && conteudos[5].equals(foto2)) {
			JOptionPane.showMessageDialog(this, "Você Achou A minhoca Parabêns!");
			resetarFundo();
			resetar();
		} else if (troca7 == true && conteudos[6] != null && conteudos[6].equals(foto2)) {
			JOptionPane.showMessageDialog(this, "Você Achou A minhoca Parabêns!");
			resetarFundo();
			resetar();
		} else if (troca8 == true && conteudos[7] != null && conteudos[7].equals(foto2)) {
			JOptionPane.showMessageDialog(this, "Você Achou A minhoca Parabêns!");
			resetarFundo();
			resetar();
		} else if (troca9 == true && conteudos[8] != null && conteudos[8].equals(foto2)) {
			JOptionPane.showMessageDialog(this, "Você Achou A minhoca Parabêns!");
			resetarFundo();
			resetar();
		} else if (troca10 == true && conteudos[9] != null && conteudos[9].equals(foto2)) {
			JOptionPane.showMessageDialog(this, "Você Achou A minhoca Parabêns!");
			resetarFundo();
			resetar();
		}

	}

	public void resetar() {
		if (label_1.isVisible() && label_2.isVisible() && label_3.isVisible() && label_4.isVisible()
				&& label_5.isVisible() && label_6.isVisible() && label_7.isVisible() && label_8.isVisible()
				&& label_9.isVisible() && label_10.isVisible()) {
			label_1.setVisible(false);
			label_2.setVisible(false);
			label_3.setVisible(false);
			label_4.setVisible(false);
			label_5.setVisible(false);
			label_6.setVisible(false);
			label_7.setVisible(false);
			label_8.setVisible(false);
			label_9.setVisible(false);
			label_10.setVisible(false);

		}
	}

	public void resetarFundo() {

		Label_fundo1.setVisible(true);
		Label_fundo2.setVisible(true);
		Label_fundo3.setVisible(true);
		Label_fundo4.setVisible(true);
		Label_fundo5.setVisible(true);
		Label_fundo6.setVisible(true);
		Label_fundo7.setVisible(true);
		Label_fundo8.setVisible(true);
		Label_fundo9.setVisible(true);
		Label_fundo10.setVisible(true);

		Collections.shuffle(listaConteudos);

		label_1.setIcon(new ImageIcon(listaConteudos.get(0)));
		label_2.setIcon(new ImageIcon(listaConteudos.get(1)));
		label_3.setIcon(new ImageIcon(listaConteudos.get(2)));
		label_4.setIcon(new ImageIcon(listaConteudos.get(3)));
		label_5.setIcon(new ImageIcon(listaConteudos.get(4)));
		label_6.setIcon(new ImageIcon(listaConteudos.get(5)));
		label_7.setIcon(new ImageIcon(listaConteudos.get(6)));
		label_8.setIcon(new ImageIcon(listaConteudos.get(7)));
		label_9.setIcon(new ImageIcon(listaConteudos.get(8)));
		label_10.setIcon(new ImageIcon(listaConteudos.get(9)));

		troca1 = false;
		troca2 = false;
		troca3 = false;
		troca4 = false;
		troca5 = false;
		troca6 = false;
		troca7 = false;
		troca8 = false;
		troca9 = false;
		troca10 = false;

	}

	public void JogoM1() {

		AbaJogos voltar = new AbaJogos();

		ImageIcon fundo = new ImageIcon("src/imagens/maçãNormal.png");
		fundo.setImage(fundo.getImage().getScaledInstance(70, 70, 4));

		Collections.shuffle(listaConteudos);

		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 850, 870);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(null);

		ImageIcon icone1 = new ImageIcon(conteudos[0]);
		setVisible(false);

		ImageIcon icone2 = new ImageIcon(conteudos[1]);
		setVisible(false);

		ImageIcon icone3 = new ImageIcon(conteudos[2]);
		setVisible(false);

		ImageIcon icone4 = new ImageIcon(conteudos[3]);
		setVisible(false);

		ImageIcon icone5 = new ImageIcon(conteudos[4]);
		setVisible(false);

		ImageIcon icone6 = new ImageIcon(conteudos[5]);
		setVisible(false);

		ImageIcon icone7 = new ImageIcon(conteudos[6]);
		setVisible(false);

		ImageIcon icone8 = new ImageIcon(conteudos[7]);
		setVisible(false);

		ImageIcon icone9 = new ImageIcon(conteudos[8]);
		setVisible(false);

		ImageIcon icone10 = new ImageIcon(conteudos[9]);
		setVisible(false);

		Label_fundo1 = new JLabel(fundo);
		Label_fundo1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (Label_fundo1.isVisible()) {
					Label_fundo1.setVisible(false);
					label_1.setVisible(true);
					troca1 = true;
					verificarVerdadeiro();
				}
			}
		});

		Label_fundo10 = new JLabel(new ImageIcon("src/imagens/maçãNormal.png"));
		Label_fundo10.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (Label_fundo10.isVisible()) {
					Label_fundo10.setVisible(false);
					label_10.setVisible(true);
					troca10 = true;
					verificarVerdadeiro();
				}
			}
		});

		JLabel lblAcheAMinhoca = new JLabel("Ache a Minhoca");
		lblAcheAMinhoca.setFont(new Font("Bahnschrift", Font.BOLD, 30));
		lblAcheAMinhoca.setBounds(30, 25, 241, 60);
		contentPane.add(lblAcheAMinhoca);
		Label_fundo10.setBounds(426, 246, 70, 70);
		contentPane.add(Label_fundo10);

		Label_fundo7 = new JLabel(new ImageIcon("src/imagens/maçãNormal.png"));
		Label_fundo7.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (Label_fundo7.isVisible()) {
					Label_fundo7.setVisible(false);
					label_7.setVisible(true);
					troca7 = true;
					verificarVerdadeiro();
				}
			}
		});
		Label_fundo7.setBounds(480, 359, 70, 70);
		contentPane.add(Label_fundo7);

		Label_fundo9 = new JLabel(new ImageIcon("src/imagens/maçãNormal.png"));
		Label_fundo9.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (Label_fundo9.isVisible()) {
					Label_fundo9.setVisible(false);
					label_9.setVisible(true);
					troca9 = true;
					verificarVerdadeiro();
				}
			}
		});
		Label_fundo9.setBounds(605, 470, 70, 70);
		contentPane.add(Label_fundo9);

		Label_fundo6 = new JLabel(new ImageIcon("src/imagens/maçãNormal.png"));
		Label_fundo6.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (Label_fundo6.isVisible()) {
					Label_fundo6.setVisible(false);
					label_6.setVisible(true);
					troca6 = true;
					verificarVerdadeiro();
				}
			}
		});
		Label_fundo6.setBounds(665, 291, 70, 70);
		contentPane.add(Label_fundo6);

		Label_fundo5 = new JLabel(new ImageIcon("src/imagens/maçãNormal.png"));
		Label_fundo5.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (Label_fundo5.isVisible()) {
					Label_fundo5.setVisible(false);
					label_5.setVisible(true);
					troca5 = true;
					verificarVerdadeiro();
				}
			}
		});
		Label_fundo5.setBounds(537, 183, 70, 70);
		contentPane.add(Label_fundo5);

		Label_fundo4 = new JLabel(new ImageIcon("src/imagens/maçãNormal.png"));
		Label_fundo4.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (Label_fundo4.isVisible()) {
					Label_fundo4.setVisible(false);
					label_4.setVisible(true);
					troca4 = true;
					verificarVerdadeiro();
				}
			}
		});
		Label_fundo4.setBounds(394, 143, 70, 70);
		contentPane.add(Label_fundo4);

		Label_fundo8 = new JLabel(new ImageIcon("src/imagens/maçãNormal.png"));
		Label_fundo8.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (Label_fundo8.isVisible()) {
					Label_fundo8.setVisible(false);
					label_8.setVisible(true);
					troca8 = true;
					verificarVerdadeiro();
				}
			}
		});
		Label_fundo8.setBounds(314, 332, 70, 70);
		contentPane.add(Label_fundo8);
		Label_fundo1.setBounds(271, 458, 70, 70);
		contentPane.add(Label_fundo1);

		Label_fundo2 = new JLabel(fundo);
		Label_fundo2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (Label_fundo2.isVisible()) {
					Label_fundo2.setVisible(false);
					label_2.setVisible(true);
					troca2 = true;
					verificarVerdadeiro();
				}
			}
		});
		Label_fundo2.setBounds(161, 386, 70, 70);
		contentPane.add(Label_fundo2);

		Label_fundo3 = new JLabel(fundo);
		Label_fundo3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (Label_fundo3.isVisible()) {
					Label_fundo3.setVisible(false);
					label_3.setVisible(true);
					troca3 = true;
					verificarVerdadeiro();
				}
			}
		});
		Label_fundo3.setBounds(271, 214, 70, 70);
		contentPane.add(Label_fundo3);

		label_1 = new JLabel(icone1);
		label_1.setBounds(271, 458, 70, 70);
		contentPane.add(label_1);

		label_2 = new JLabel(icone2);
		label_2.setBounds(161, 386, 70, 70);
		contentPane.add(label_2);

		label_3 = new JLabel(icone3);
		label_3.setBounds(271, 214, 70, 70);
		contentPane.add(label_3);

		lblNewLabel = new JLabel("<-");
		lblNewLabel.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				voltar.AbaJogos();
				dispose();
			}
		});
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 30));
		lblNewLabel.setBounds(796, 792, 43, 38);
		contentPane.add(lblNewLabel);

		label_6 = new JLabel(icone6);
		label_6.setBounds(665, 291, 70, 70);
		contentPane.add(label_6);

		label_4 = new JLabel(icone4);
		label_4.setBounds(394, 143, 70, 70);
		contentPane.add(label_4);

		label_5 = new JLabel(icone5);
		label_5.setBounds(537, 183, 70, 70);
		contentPane.add(label_5);

		label_9 = new JLabel(icone9);
		label_9.setBounds(605, 470, 70, 70);
		contentPane.add(label_9);

		label_7 = new JLabel(icone7);
		label_7.setBounds(480, 359, 70, 70);
		contentPane.add(label_7);

		label_8 = new JLabel(icone8);
		label_8.setBounds(314, 332, 70, 70);
		contentPane.add(label_8);

		label_10 = new JLabel(icone10);
		label_10.setBounds(426, 246, 70, 70);
		contentPane.add(label_10);

		JLabel label_fundo = new JLabel(new ImageIcon(JogoM1.class.getResource("/imagens/ArvoreFundo.png")));
		label_fundo.setBounds(37, 11, 874, 861);
		contentPane.add(label_fundo);

		JLabel label_fundo_1 = new JLabel(new ImageIcon(JogoM1.class.getResource("/imagens/fundoPaisagem.png")));
		label_fundo_1.setBounds(-6, -30, 850, 861);
		contentPane.add(label_fundo_1);

		this.setVisible(true);
	}
}
