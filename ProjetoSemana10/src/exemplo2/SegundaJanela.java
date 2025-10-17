package exemplo2;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JComboBox;
import javax.swing.JCheckBox;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.DefaultComboBoxModel;
import java.awt.Font;
import javax.swing.ButtonGroup;

public class SegundaJanela extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField fieldNome;
	private final ButtonGroup buttonGroup = new ButtonGroup();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					SegundaJanela frame = new SegundaJanela();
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
	public SegundaJanela() {
		setTitle("Segunda janela");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 450, 300);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JButton buttonSair = new JButton("Sair");
		buttonSair.setBounds(174, 227, 89, 23);
		contentPane.add(buttonSair);
		
		JButton buttonCadastrar = new JButton("Cadastrar");
		buttonCadastrar.setBounds(30, 227, 138, 23);
		contentPane.add(buttonCadastrar);
		
		JLabel labelNome = new JLabel("Nome");
		labelNome.setFont(new Font("Tahoma", Font.BOLD, 11));
		labelNome.setBounds(30, 14, 51, 14);
		contentPane.add(labelNome);
		
		fieldNome = new JTextField();
		fieldNome.setBounds(79, 11, 169, 20);
		contentPane.add(fieldNome);
		fieldNome.setColumns(10);
		
		JComboBox comboBox = new JComboBox();
		comboBox.setModel(new DefaultComboBoxModel(new String[] {"", "Item 1", "Item 2", "Item 3"}));
		comboBox.setBounds(79, 39, 89, 22);
		contentPane.add(comboBox);
		
		JLabel labelOpcoes = new JLabel("Opções");
		labelOpcoes.setBounds(30, 39, 46, 14);
		contentPane.add(labelOpcoes);
		
		JCheckBox checkBoxDoador = new JCheckBox("Doador");
		checkBoxDoador.setBounds(197, 38, 97, 23);
		contentPane.add(checkBoxDoador);
		
		JRadioButton radioButtonMasc = new JRadioButton("Masculino");
		buttonGroup.add(radioButtonMasc);
		radioButtonMasc.setBounds(319, 14, 109, 23);
		contentPane.add(radioButtonMasc);
		
		JRadioButton radioButtonFem = new JRadioButton("Feminino");
		buttonGroup.add(radioButtonFem);
		radioButtonFem.setBounds(319, 39, 109, 23);
		contentPane.add(radioButtonFem);
		
		JTextArea txtrProgramaoOrientadaA = new JTextArea();
		txtrProgramaoOrientadaA.setText("Programação Orientada a Objetos I");
		txtrProgramaoOrientadaA.setBounds(30, 119, 330, 86);
		contentPane.add(txtrProgramaoOrientadaA);
		
		JLabel lblNewLabel_1 = new JLabel("Escreva Aqui:");
		lblNewLabel_1.setBounds(30, 96, 120, 14);
		contentPane.add(lblNewLabel_1);

	}
}
