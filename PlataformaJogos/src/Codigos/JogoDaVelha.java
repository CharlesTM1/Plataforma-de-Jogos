package Codigos;

import java.awt.BorderLayout;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.Font;
import javax.swing.ImageIcon;
import java.awt.Color;

public class JogoDaVelha extends JFrame {


	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private boolean jogadorX = true;
	private boolean empate = true;
	private JLabel label_1;
	private JLabel label_2;
	private JLabel label_3;
	private JLabel label_4;
	private JLabel label_5;
	private JLabel label_6;
	private JLabel label_7;
	private JLabel label_8;
	private JLabel label_9;
	private JLabel label_visor;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					JogoDaVelha frame = new JogoDaVelha();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public void verificarVencedor() {
		if (label_1.getText().equals(label_2.getText()) && label_1.getText().equals(label_3.getText())
				|| label_4.getText().equals(label_5.getText()) && label_4.getText().equals(label_6.getText())
				|| label_7.getText().equals(label_8.getText()) && label_7.getText().equals(label_9.getText())) {
			if (label_1.getText().equals("  X") && label_2.getText().equals("  X") && label_3.getText().equals("  X")
					|| label_4.getText().equals("  X") && label_5.getText().equals("  X") && label_6.getText().equals("  X")
					|| label_7.getText().equals("  X") && label_8.getText().equals("  X")
							&& label_9.getText().equals("  X")) {
				JOptionPane.showMessageDialog(this, "Jogador X Venceu!");
				resetar();
				return;
			} else if (label_1.getText().equals("  O") && label_2.getText().equals("  O") && label_3.getText().equals("  O")
					|| label_4.getText().equals("  O") && label_5.getText().equals("  O") && label_6.getText().equals("  O")
					|| label_7.getText().equals("  O") && label_8.getText().equals("  O")
							&& label_9.getText().equals("  O")) {
				JOptionPane.showMessageDialog(this, "Jogador O Venceu!");
				resetar();
				return;
			}

		} else if (label_1.getText().equals(label_4.getText()) && label_1.getText().equals(label_7.getText())
				|| label_2.getText().equals(label_5.getText()) && label_2.getText().equals(label_8.getText())
				|| label_3.getText().equals(label_6.getText()) && label_3.getText().equals(label_9.getText())) {
			if (label_1.getText().equals("  X") && label_4.getText().equals("  X") && label_7.getText().equals("  X")
					|| label_2.getText().equals("  X") && label_5.getText().equals("  X") && label_8.getText().equals("  X")
					|| label_3.getText().equals("  X") && label_6.getText().equals("  X")
							&& label_9.getText().equals("  X")) {
				JOptionPane.showMessageDialog(this, "Jogador X Venceu!");
				resetar();
				return;
			} else if (label_1.getText().equals("  O") && label_4.getText().equals("  O") && label_7.getText().equals("  O")
					|| label_2.getText().equals("  O") && label_5.getText().equals("  O") && label_8.getText().equals("  O")
					|| label_3.getText().equals("  O") && label_6.getText().equals("  O")
							&& label_9.getText().equals("  O")) {
				JOptionPane.showMessageDialog(this, "Jogador O Venceu!");
				resetar();
				return;
			}

		} else if (label_1.getText().equals(label_5.getText()) && label_1.getText().equals(label_9.getText())
				|| label_3.getText().equals(label_5.getText()) && label_3.getText().equals(label_7.getText())) {
			if (label_1.getText().equals("  X") && label_5.getText().equals("  X") && label_9.getText().equals("  X")
					|| label_3.getText().equals("  X") && label_5.getText().equals("  X")
							&& label_7.getText().equals("  X")) {
				JOptionPane.showMessageDialog(this, "Jogador X Venceu!");
				resetar();
				return;
			} else if (label_1.getText().equals("  O") && label_5.getText().equals("  O") && label_9.getText().equals("  O")
					|| label_3.getText().equals("  O") && label_5.getText().equals("  O")
							&& label_7.getText().equals("  O")) {
				JOptionPane.showMessageDialog(this, "Jogador O Venceu!");
				resetar();
				return;
			}
		}

		if (!label_1.getText().equals("") && !label_2.getText().equals("") && !label_3.getText().equals("")
				&& !label_4.getText().equals("") && !label_5.getText().equals("") && !label_6.getText().equals("")
				&& !label_7.getText().equals("") && !label_8.getText().equals("") && !label_9.getText().equals("")) {

			JOptionPane.showMessageDialog(this, "Empate!");
			resetar();
		}

	}

	public void resetar() {
		label_1.setText("");
		label_2.setText("");
		label_3.setText("");
		label_4.setText("");
		label_5.setText("");
		label_6.setText("");
		label_7.setText("");
		label_8.setText("");
		label_9.setText("");

		jogadorX = true;
		atualizarVisor();

	}

	public void atualizarVisor() {
		if (jogadorX) {
			label_visor.setText("Turno Jogador X");
		} else {
			label_visor.setText("Turno Jogador O");
		}
	}

	/**
	 * Create the frame.
	 */
	public void JogoDaVelha() {

		AbaJogos a = new  AbaJogos();
		
		
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 514, 599);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(128, 128, 128));
		contentPane.setForeground(new Color(255, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		setLocationRelativeTo(null);

		label_1 = new JLabel("");
		label_1.setForeground(new Color(255, 255, 255));
		label_1.setBounds(34, 104, 112, 112);
		label_1.setToolTipText("    ");
		label_1.setFont(new Font("Tahoma", Font.BOLD, 80));
		label_1.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (label_1.getText().equals("")) {
					label_1.setText(jogadorX ? "  X" : "  O");
					jogadorX = !jogadorX;
					atualizarVisor();
					verificarVencedor();
				}
			}
		});
		contentPane.setLayout(null);
		contentPane.add(label_1);

		label_3 = new JLabel("");
		label_3.setForeground(new Color(255, 255, 255));
		label_3.setBounds(320, 104, 112, 112);
		label_3.setFont(new Font("Tahoma", Font.BOLD, 80));
		label_3.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (label_3.getText().equals("")) {
					label_3.setText(jogadorX ? "  X" : "  O");
					jogadorX = !jogadorX;
					atualizarVisor();
					verificarVencedor();
				}
			}
		});

		label_2 = new JLabel("");
		label_2.setForeground(new Color(255, 255, 255));
		label_2.setBounds(175, 104, 112, 112);
		label_2.setToolTipText("    ");
		label_2.setFont(new Font("Tahoma", Font.BOLD, 80));
		label_2.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (label_2.getText().equals("")) {
					label_2.setText(jogadorX ? "  X" : "  O");
					jogadorX = !jogadorX;
					atualizarVisor();
					verificarVencedor();
				}
			}
		});
		contentPane.add(label_2);
		contentPane.add(label_3);

		label_4 = new JLabel("");
		label_4.setForeground(new Color(255, 255, 255));
		label_4.setBounds(35, 253, 111, 111);
		label_4.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (label_4.getText().equals("")) {
					label_4.setText(jogadorX ? "  X" : "  O");
					jogadorX = !jogadorX;
					atualizarVisor();
					verificarVencedor();
				}
			}
		});
		label_4.setToolTipText("    ");
		label_4.setFont(new Font("Tahoma", Font.BOLD, 80));
		contentPane.add(label_4);

		label_5 = new JLabel("");
		label_5.setForeground(new Color(255, 255, 255));
		label_5.setBounds(175, 253, 112, 111);
		label_5.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (label_5.getText().equals("")) {
					label_5.setText(jogadorX ? "  X" : "  O");
					jogadorX = !jogadorX;
					atualizarVisor();
					verificarVencedor();
				}
			}
		});
		label_5.setToolTipText("    ");
		label_5.setFont(new Font("Tahoma", Font.BOLD, 80));
		contentPane.add(label_5);

		label_6 = new JLabel("");
		label_6.setForeground(new Color(255, 255, 255));
		label_6.setBounds(320, 253, 115, 111);
		label_6.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (label_6.getText().equals("")) {
					label_6.setText(jogadorX ? "  X" : "  O");
					jogadorX = !jogadorX;
					atualizarVisor();
					verificarVencedor();
				}
			}
		});
		label_6.setToolTipText("    ");
		label_6.setFont(new Font("Tahoma", Font.BOLD, 80));
		contentPane.add(label_6);

		label_7 = new JLabel("");
		label_7.setForeground(new Color(255, 255, 255));
		label_7.setBounds(34, 397, 109, 112);
		label_7.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (label_7.getText().equals("")) {
					label_7.setText(jogadorX ? "  X" : "  O");
					jogadorX = !jogadorX;
					atualizarVisor();
					verificarVencedor();
				}
			}
		});
		label_7.setToolTipText("    ");
		label_7.setFont(new Font("Tahoma", Font.BOLD, 80));
		contentPane.add(label_7);

		label_8 = new JLabel("");
		label_8.setForeground(new Color(255, 255, 255));
		label_8.setBounds(175, 397, 112, 112);
		label_8.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (label_8.getText().equals("")) {
					label_8.setText(jogadorX ? "  X" : "  O");
					jogadorX = !jogadorX;
					atualizarVisor();
					verificarVencedor();
				}
			}
		});
		label_8.setToolTipText("    ");
		label_8.setFont(new Font("Tahoma", Font.BOLD, 80));
		contentPane.add(label_8);

		label_9 = new JLabel("");
		label_9.setForeground(new Color(255, 255, 255));
		label_9.setBounds(320, 397, 112, 112);
		label_9.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (label_9.getText().equals("")) {
					label_9.setText(jogadorX ? "  X" : "  O");
					jogadorX = !jogadorX;
					atualizarVisor();
					verificarVencedor();
				}
			}
		});
		label_9.setToolTipText("    ");
		label_9.setFont(new Font("Tahoma", Font.BOLD, 80));
		contentPane.add(label_9);
		
		JPanel panel = new JPanel();
		panel.setBackground(new Color(128, 128, 128));
		panel.setBounds(0, 0, 500, 64);
		contentPane.add(panel);
				
						label_visor = new JLabel("Turno Jogador X");
						panel.add(label_visor);
						label_visor.setFont(new Font("Tahoma", Font.BOLD, 40));
						label_visor.setBackground(new Color(255, 255, 255));
								
								JLabel label_voltar = new JLabel("<-");
								label_voltar.setFont(new Font("Tahoma", Font.PLAIN, 30));
								label_voltar.addMouseListener(new MouseAdapter() {
									@Override
									public void mouseClicked(MouseEvent e) {
										a.AbaJogos();
										dispose();
										
									}
								});
								label_voltar.setBounds(458, 520, 42, 40);
								contentPane.add(label_voltar);
								
										JLabel label_fundo = new JLabel("");
										label_fundo.setIcon(new ImageIcon(JogoDaVelha.class.getResource("/imagens/fundoJogoVelha.png")));
										label_fundo.setBounds(0, 60, 500, 500);
										contentPane.add(label_fundo);

		this.setVisible(true);
	}
}
