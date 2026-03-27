package Codigos;

import javax.swing.ImageIcon;
import javax.swing.JLabel;

public class Carta {
	
	private String caminho;
	private String nome;
	private JLabel label;
	private int x;
	private int y;
	private ImageIcon imagem;
	
	public Carta(String caminho, String nome, int x, int y) {
		
		this.nome = nome;
		this.x = x;
		this.y = y;
		
		imagem = new ImageIcon(caminho);
		imagem.setImage(imagem.getImage().getScaledInstance(200, 300, 4));
		
		label = new JLabel();
		label.setBounds(x, y, 200, 300);
		label.setVisible(false);
		label.setIcon(imagem);
		
	}

	public String getCaminho() {
		return caminho;
	}

	public void setCaminho(String caminho) {
		this.caminho = caminho;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public JLabel getLabel() {
		return label;
	}

	public void setLabel(JLabel label) {
		this.label = label;
	}

	public ImageIcon getImagem() {
		return imagem;
	}

	public void setImagem(ImageIcon imagem) {
		this.imagem = imagem;
	}

}
