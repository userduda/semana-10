package exemplo1;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;

public class PrimeiraJanela {
	
	public static void main(String[] args) {
		JFrame janela = new JFrame("Primeira janela");
		// janela.setTitle("título");
		janela.setBounds(0, 0, 500, 350);
		janela.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		janela.setResizable(false);
		janela.setLayout(null);
		JButton botao = new JButton("Aperte-me");
		JLabel labelNome = new JLabel("Nome");
		labelNome.setBounds(50, 10, 150, 70);
		botao.setBounds(50, 50, 150, 70);
		janela.getContentPane().add(botao);
		janela.getContentPane().add(labelNome);
		janela.setVisible(true);
	}
}
