package view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.EventQueue;
import java.awt.FlowLayout;
import java.awt.Font;
import java.text.ParseException;
import java.time.LocalDate;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.border.BevelBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.text.MaskFormatter;

import net.miginfocom.swing.MigLayout;
import java.awt.SystemColor;
import javax.swing.border.SoftBevelBorder;
import javax.swing.JScrollPane;

public class JanelaCadastroFuncionario extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField fieldNome;
	private JTextField fieldCPF;
	private JTextField fieldNascimento;
	private JTextField fieldEndereco;
	private JTextField fieldUF;
	private JTextField fieldTelefone;
	private JTextField fieldEmail;
	private JButton btnCadastrar;
	private JButton btnConsultar;
	private JButton btnLimpar;
	private JRadioButton rdbtnFeminino;
	private JRadioButton rdbtnMasculino;
	private JTextArea areaDescricao;
	private JComboBox boxProfissao;
	private JComboBox boxEstadoCivil;
	private JLabel lblNumero;
	private JTextField fieldNumero;
	private JLabel lblCep;
	private JTextField fieldCep;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					JanelaCadastroFuncionario frame = new JanelaCadastroFuncionario();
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
	@SuppressWarnings("unchecked")
	public JanelaCadastroFuncionario() {
		setBackground(new Color(243, 246, 250));
		setForeground(new Color(0, 0, 0));
		setTitle("Sistema de Cadastro de Funcionários ");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 850, 650);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(new BorderLayout(0, 0));

		JPanel painelDados = new JPanel();
		painelDados.setBackground(new Color(243, 246, 250));
		painelDados.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		contentPane.add(painelDados, BorderLayout.NORTH);
		painelDados.setLayout(new MigLayout("", "[38px][grow][grow]", "[16px]"));

		JLabel lblNome = new JLabel("Nome:");
		lblNome.setFont(new Font("Tahoma", Font.PLAIN, 13));
		painelDados.add(lblNome, "cell 0 0,alignx trailing,aligny top");

		fieldNome = new JTextField();
		painelDados.add(fieldNome, "flowx,cell 1 0,growx");
		fieldNome.setColumns(10);

		JLabel lblCPF = new JLabel("CPF:");
		lblCPF.setFont(new Font("Tahoma", Font.PLAIN, 13));
		painelDados.add(lblCPF, "cell 1 0");

		fieldCPF = criarCampoFormatado("###.###.###-##"); 
		painelDados.add(fieldCPF, "cell 1 0");
		fieldCPF.setColumns(14);

		JLabel lblDataNasc = new JLabel("Data de Nascimento: ");
		lblDataNasc.setFont(new Font("Tahoma", Font.PLAIN, 13));
		painelDados.add(lblDataNasc, "cell 1 0");

		fieldNascimento = new JTextField();
		painelDados.add(fieldNascimento, "flowx,cell 2 0,growx");
		fieldNascimento.setColumns(10);

		JLabel lblEstadoCivil = new JLabel("Estado Civil");
		lblEstadoCivil.setFont(new Font("Tahoma", Font.PLAIN, 13));
		painelDados.add(lblEstadoCivil, "cell 2 0");

		boxEstadoCivil = new JComboBox();
		boxEstadoCivil.setBackground(SystemColor.inactiveCaptionBorder);
		boxEstadoCivil.setFont(new Font("Tahoma", Font.PLAIN, 13));
		boxEstadoCivil.setModel(new DefaultComboBoxModel(new String[] {"Selecione", "Solteiro", "Casado", "Divorciado", "Viúvo"}));
		painelDados.add(boxEstadoCivil, "cell 2 0");

		JPanel painelBotoes = new JPanel();
		painelBotoes.setBackground(new Color(243, 246, 250));
		painelBotoes.setBorder(new BevelBorder(BevelBorder.LOWERED, new Color(213, 222, 232), new Color(213, 222, 232), new Color(213, 222, 232), new Color(213, 222, 232)));
		FlowLayout flowLayout_1 = (FlowLayout) painelBotoes.getLayout();
		flowLayout_1.setAlignment(FlowLayout.RIGHT);
		contentPane.add(painelBotoes, BorderLayout.SOUTH);

		btnCadastrar = new JButton("Cadastrar");
		btnCadastrar.setBackground(new Color(82, 121, 157));
		btnCadastrar.setForeground(SystemColor.windowText);
		btnCadastrar.setFont(new Font("Tahoma", Font.BOLD, 13));
		painelBotoes.add(btnCadastrar);

		btnConsultar = new JButton("Consultar");
		btnConsultar.setBackground(new Color(220, 229, 238));
		btnConsultar.setForeground(SystemColor.windowText);
		btnConsultar.setFont(new Font("Tahoma", Font.BOLD, 13));
		painelBotoes.add(btnConsultar);

		btnLimpar = new JButton("Limpar");
		btnLimpar.setBackground(new Color(220, 229, 238));
		btnLimpar.setForeground(SystemColor.inactiveCaptionText);
		btnLimpar.setFont(new Font("Tahoma", Font.BOLD, 13));
		painelBotoes.add(btnLimpar);

		JPanel painelMisto = new JPanel();
		painelMisto.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		contentPane.add(painelMisto, BorderLayout.CENTER);
		painelMisto.setLayout(new MigLayout("", "[650px,grow]", "[34px][10px][grow]"));

		JPanel painelEndereco = new JPanel();
		painelEndereco.setBackground(new Color(243, 246, 250));
		painelEndereco.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		painelMisto.add(painelEndereco, "cell 0 0,growx,aligny top");
		painelEndereco.setLayout(new MigLayout("", "[46px][grow][grow][grow]", "[14px]"));

		JLabel lblEndereco = new JLabel("Endereço: ");
		lblEndereco.setFont(new Font("Tahoma", Font.PLAIN, 13));
		painelEndereco.add(lblEndereco, "cell 0 0,alignx trailing,aligny top");

		fieldEndereco = new JTextField();
		painelEndereco.add(fieldEndereco, "flowx,cell 1 0,growx");
		fieldEndereco.setColumns(16);
		
		lblNumero = new JLabel("Nº");
		lblNumero.setFont(new Font("Tahoma", Font.PLAIN, 13));
		painelEndereco.add(lblNumero, "cell 1 0");
		
		fieldNumero = new JTextField();
		painelEndereco.add(fieldNumero, "cell 1 0");
		fieldNumero.setColumns(5);
		
		lblCep = new JLabel("CEP:");
		lblCep.setFont(new Font("Tahoma", Font.PLAIN, 13));
		painelEndereco.add(lblCep, "cell 1 0");
		
		fieldCep = criarCampoFormatado("#####-###"); 
		painelEndereco.add(fieldCep, "cell 1 0");
		fieldCep.setColumns(9);

		JLabel lblUf = new JLabel("UF: ");
		lblUf.setFont(new Font("Tahoma", Font.PLAIN, 13));
		painelEndereco.add(lblUf, "cell 1 0");

		fieldUF = new JTextField();
		painelEndereco.add(fieldUF, "flowx,cell 2 0,growx");
		fieldUF.setColumns(12);

		JLabel lblTelefone = new JLabel("Telefone: ");
		lblTelefone.setFont(new Font("Tahoma", Font.PLAIN, 13));
		painelEndereco.add(lblTelefone, "cell 2 0");

		fieldTelefone = criarCampoFormatado("(##) #####-####");
		painelEndereco.add(fieldTelefone, "flowx,cell 3 0,growx");
		fieldTelefone.setColumns(16);

		JLabel lblEmail = new JLabel("E-mail: ");
		lblEmail.setFont(new Font("Tahoma", Font.PLAIN, 13));
		painelEndereco.add(lblEmail, "cell 3 0");

		fieldEmail = new JTextField();
		painelEndereco.add(fieldEmail, "cell 3 0");
		fieldEmail.setColumns(15);

		JPanel painelSexo = new JPanel();
		painelSexo.setBackground(new Color(243, 246, 250));
		painelSexo.setBorder(new BevelBorder(BevelBorder.LOWERED, null, null, null, null));
		FlowLayout fl_painelSexo = (FlowLayout) painelSexo.getLayout();
		fl_painelSexo.setAlignment(FlowLayout.LEFT);
		painelMisto.add(painelSexo, "cell 0 1,growx,aligny top");

		JLabel lblSexo = new JLabel("Sexo: ");
		lblSexo.setFont(new Font("Tahoma", Font.PLAIN, 13));
		painelSexo.add(lblSexo);

		rdbtnFeminino = new JRadioButton("Feminino");
		rdbtnFeminino.setBackground(new Color(243, 246, 250));
		rdbtnFeminino.setFont(new Font("Tahoma", Font.PLAIN, 13));
		painelSexo.add(rdbtnFeminino);

		rdbtnMasculino = new JRadioButton("Masculino");
		rdbtnMasculino.setBackground(new Color(243, 246, 250));
		rdbtnMasculino.setFont(new Font("Tahoma", Font.PLAIN, 13));
		painelSexo.add(rdbtnMasculino);

		JLabel lblProfissao = new JLabel("Profissão: ");
		lblProfissao.setFont(new Font("Tahoma", Font.PLAIN, 13));
		painelSexo.add(lblProfissao);

		boxProfissao = new JComboBox();
		boxProfissao.setFont(new Font("Tahoma", Font.PLAIN, 13));
		boxProfissao.setBackground(SystemColor.menu);
		boxProfissao.setModel(new DefaultComboBoxModel(new String[] {"Informe", "Assistente Administrativo", "Financeiro", "Recursos Humanos", "Marketing", "Estagiário", "Gerente Comercial ", "Vendedor"}));
		painelSexo.add(boxProfissao);

		areaDescricao = new JTextArea();

		areaDescricao.setEditable(false);
		areaDescricao.setLineWrap(true);
		areaDescricao.setWrapStyleWord(true);

		JScrollPane painelScroll = new JScrollPane(areaDescricao);

		painelMisto.add(painelScroll, "cell 0 2,grow");

	}

	
	public boolean consultarCampos() {
		
		if (this.getFieldNome().getText().trim().isEmpty() 
				|| this.getFieldCPF().getText().replaceAll("[^0-9]", "").isEmpty()
				|| this.getFieldNascimento().getText().trim().isEmpty()
				|| this.getFieldEndereco().getText().trim().isEmpty() 
				|| this.getFieldNumero().getText().trim().isEmpty()
				|| this.getFieldCep().getText().replaceAll("[^0-9]","").isEmpty()
				|| this.getFieldUF().getText().trim().isEmpty()
				|| this.getFieldEmail().getText().trim().isEmpty()
				|| this.getFieldTelefone().getText().replaceAll("[^0-9]","").isEmpty()){
			
			JOptionPane.showMessageDialog(btnCadastrar, "Erro, preencha todos os campos para cadastrar!");
			return false;
		}
	
		if (this.boxEstadoCivil.getSelectedItem() == null
				|| this.boxEstadoCivil.getSelectedItem().equals("Selecione")) {
			
			JOptionPane.showMessageDialog(boxEstadoCivil, "Selecione um item para prosseguir.");
			return false;
			
		}if(this.boxProfissao.getSelectedItem() == null 
				|| this.boxProfissao.getSelectedItem().equals("Informe")) {
			
			JOptionPane.showMessageDialog(boxProfissao, "Selecione uma profissão!");
			return false; 
			
		}if(!this.rdbtnFeminino.isSelected() && !rdbtnMasculino.isSelected()) {
			
			JOptionPane.showMessageDialog(null, "Selecione o sexo para prosseguir!");
			return false; 
		}
	
		return true; 
	}

	private JFormattedTextField criarCampoFormatado(String mascara) {
		try {
			MaskFormatter formato = new MaskFormatter(mascara); 
			formato.setPlaceholderCharacter(' ');
			JFormattedTextField campo = new JFormattedTextField(formato); 
			
			return campo; 
		}catch(ParseException e) {
			throw new IllegalArgumentException("Erro ao criar máscara do campo.", e); 
		}
	}
	
	
	
	
	public JTextField getFieldNome() {
		return fieldNome;
	}

	public void setFieldNome(JTextField fieldNome) {
		this.fieldNome = fieldNome;
	}

	public JTextField getFieldCPF() {
		return fieldCPF;
	}

	public void setFieldCPF(JTextField fieldCPF) {
		this.fieldCPF = fieldCPF;
	}

	public JTextField getFieldNascimento() {
		return fieldNascimento;
	}

	public void setFieldNascimento(JTextField fieldNascimento) {
		this.fieldNascimento = fieldNascimento;
	}

	public JTextField getFieldEndereco() {
		return fieldEndereco;
	}

	public void setFieldEndereco(JTextField fieldEndereco) {
		this.fieldEndereco = fieldEndereco;
	}

	public JTextField getFieldUF() {
		return fieldUF;
	}

	public void setFieldUF(JTextField fieldUF) {
		this.fieldUF = fieldUF;
	}

	public JTextField getFieldTelefone() {
		return fieldTelefone;
	}

	public void setFieldTelefone(JTextField fieldTelefone) {
		this.fieldTelefone = fieldTelefone;
	}

	public JTextField getFieldEmail() {
		return fieldEmail;
	}

	public void setFieldEmail(JTextField fieldEmail) {
		this.fieldEmail = fieldEmail;
	}

	public JButton getBtnCadastrar() {
		return btnCadastrar;
	}

	public void setBtnCadastrar(JButton btnCadastrar) {
		this.btnCadastrar = btnCadastrar;
	}

	public JButton getBtnConsultar() {
		return btnConsultar;
	}

	public void setBtnConsultar(JButton btnConsultar) {
		this.btnConsultar = btnConsultar;
	}

	public JButton getBtnLimpar() {
		return btnLimpar;
	}

	public void setBtnLimpar(JButton btnLimpar) {
		this.btnLimpar = btnLimpar;
	}

	public JRadioButton getRdbtnFeminino() {
		return rdbtnFeminino;
	}

	public void setRdbtnFeminino(JRadioButton rdbtnFeminino) {
		this.rdbtnFeminino = rdbtnFeminino;
	}

	public JRadioButton getRdbtnMasculino() {
		return rdbtnMasculino;
	}

	public void setRdbtnMasculino(JRadioButton rdbtnMasculino) {
		this.rdbtnMasculino = rdbtnMasculino;
	}

	public JTextArea getAreaDescricao() {
		return areaDescricao;
	}

	public void setAreaDescricao(JTextArea areaDescricao) {
		this.areaDescricao = areaDescricao;
	}

	public JComboBox getBoxProfissao() {
		return boxProfissao;
	}

	public void setBoxProfissao(JComboBox boxProfissao) {
		this.boxProfissao = boxProfissao;
	}

	public JComboBox getBoxEstadoCivil() {
		return boxEstadoCivil;
	}

	public void setBoxEstadoCivil(JComboBox boxEstadoCivil) {
		this.boxEstadoCivil = boxEstadoCivil;
	}

	public JLabel getLblNumero() {
		return lblNumero;
	}

	public void setLblNumero(JLabel lblNumero) {
		this.lblNumero = lblNumero;
	}

	public JTextField getFieldNumero() {
		return fieldNumero;
	}

	public void setFieldNumero(JTextField fieldNumero) {
		this.fieldNumero = fieldNumero;
	}

	public JLabel getLblCep() {
		return lblCep;
	}

	public void setLblCep(JLabel lblCep) {
		this.lblCep = lblCep;
	}

	public JTextField getFieldCep() {
		return fieldCep;
	}

	public void setFieldCep(JTextField fieldCep) {
		this.fieldCep = fieldCep;
	}
	

	

}
