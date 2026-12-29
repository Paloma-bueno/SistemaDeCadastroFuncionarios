package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import javax.swing.JOptionPane;

import dao.FuncionarioDAO;
import model.FuncionarioModelo;
import view.JanelaCadastroFuncionario;

public class FuncionarioControler implements ActionListener {
	private FuncionarioModelo model;
	private JanelaCadastroFuncionario jan;
	private FuncionarioDAO dao;

	public FuncionarioControler() {
		super();
		this.model = new FuncionarioModelo();
		this.jan = new JanelaCadastroFuncionario();
		this.dao = new FuncionarioDAO(model);
		cadastrarListener();
		limparListener();
		consultarListener();
	}

	public void criarJanela() {
		jan.setVisible(true);
	}

	public void cadastrarListener() {
		this.jan.getBtnCadastrar().addActionListener(this);
	}

	public void limparListener() {
		this.jan.getBtnLimpar().addActionListener(this);
	}

	public void consultarListener() {
		this.jan.getBtnConsultar().addActionListener(this);
	}

	
	
	private String somenteNumeros(String valor) {
		return valor.replaceAll("[^0-9]", ""); 
	}
	
	
	public void cadastrar() {

		if (!this.jan.consultarCampos()) {
			return;
		}

		try {
			model.setNome(this.jan.getFieldNome().getText());
			model.setCpf(somenteNumeros(this.jan.getFieldCPF().getText()));
			
			DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy"); 

			model.setDataNasc(LocalDate.parse(this.jan.getFieldNascimento().getText(), formato));
			model.setEstadoCivil(this.jan.getBoxEstadoCivil().getSelectedItem().toString());

			model.setEndereco(this.jan.getFieldEndereco().getText());
			model.setNumero(this.jan.getFieldNumero().getText()); 
			model.setCep(somenteNumeros(this.jan.getFieldCep().getText())); 
			model.setUf(this.jan.getFieldUF().getText());
			model.setTelefone(somenteNumeros(this.jan.getFieldTelefone().getText()));
			model.setEmail(this.jan.getFieldEmail().getText());

			model.setProfissao(this.jan.getBoxProfissao().getSelectedItem().toString());

			if (this.jan.getRdbtnFeminino().isSelected()) {
				model.setSexo("Feminino");
			} else {
				model.setSexo("Masculino");
			}
			if (!model.validarCpf()) {
				JOptionPane.showMessageDialog(jan, "CPF inválido!");
				return;
			}
			
			if (!model.validarTelefone()) {
				JOptionPane.showMessageDialog(jan, "Telefone inválido!");
				return;
			}if(!model.validarUF()) {
				JOptionPane.showMessageDialog(jan, "UF informada inválida!"); 
				return;
			}if(!model.validarEmail()) {
				JOptionPane.showMessageDialog(jan, "E-mail inválido!");
				return; 
			}
			if(!model.validarIdadeMinima()) {
				JOptionPane.showMessageDialog(jan, "Funcionário precisa ter pelo menos 18 anos!"); 
				return; 
			}
			if(!model.validarNumEndereco()) {
				JOptionPane.showMessageDialog(jan, "Número inválido!"); 
				return; 
			}
			if(!model.validarCep()) {
				JOptionPane.showMessageDialog(jan, "ERRO, Fomato de cep inválido!");
				return;
			}
			
			
			dao.cadastrar();
			
			JOptionPane.showMessageDialog(jan, "Funcionário cadastrado com sucesso!");
			limparTela();
			
		} catch (java.time.format.DateTimeParseException e) {
			JOptionPane.showMessageDialog(jan, "Data de nascimento inválida!");
		} catch (Exception e) {
			JOptionPane.showMessageDialog(jan, "Erro ao cadastrar funcionário: " + e.getMessage());
		}

	}

	public void limparTela() {
		this.jan.getFieldNome().setText("");
		this.jan.getFieldCPF().setText("");
		this.jan.getFieldNascimento().setText("");
	
		this.jan.getBoxEstadoCivil().setSelectedIndex(0);
		this.jan.getBoxProfissao().setSelectedIndex(0);
		
		this.jan.getFieldEndereco().setText("");
		this.jan.getFieldNumero().setText("");
		this.jan.getFieldCep().setText("");
		this.jan.getFieldUF().setText("");
		this.jan.getFieldEmail().setText("");
		this.jan.getFieldTelefone().setText("");
		
		this.jan.getRdbtnFeminino().setSelected(false);
		this.jan.getRdbtnMasculino().setSelected(false);
		
	}

	
	
	public void consultar() {
		try {
			List<FuncionarioModelo> lista = dao.consultar(); 
			
			if(lista.isEmpty()) {
				jan.getAreaDescricao().setText("Nenhum funcionário cadastrado!");
				return; 
			}
			
			StringBuilder descricao = new StringBuilder(); 
			
			for(FuncionarioModelo funcionario: lista) {
					descricao.append("Nome: ").append(funcionario.getNome()).append("\n");
					descricao.append("CPF: ").append(funcionario.getCpf()).append("\n"); 
					descricao.append("Data de Nascimento: ").append(funcionario.getDataNasc()).append("\n");
					descricao.append("Estado civil: ").append(funcionario.getEstadoCivil()).append("\n"); 
					descricao.append("Endereço: ").append(funcionario.getEndereco()).append("\n");
					descricao.append("Número: ").append(funcionario.getNumero()).append("\n");
					descricao.append("Cep: ").append(funcionario.getCep()).append("\n");
					descricao.append("UF: ").append(funcionario.getUf()).append("\n");
					descricao.append("Telefone: ").append(funcionario.getTelefone()).append("\n");
					descricao.append("E-mail: ").append(funcionario.getEmail()).append("\n");
					descricao.append("Sexo: ").append(funcionario.getSexo()).append("\n");
					descricao.append("Profissão: ").append(funcionario.getProfissao()).append("\n");
					descricao.append("------------------------------------------------------------\n\n");
					
			}
			
			this.jan.getAreaDescricao().setText(descricao.toString());
		} catch (Exception e) {
			JOptionPane.showMessageDialog(jan, "Erro ao consultar funcionários" + e.getMessage());
		}
	}
	
	
	
	
	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getActionCommand().equalsIgnoreCase("Limpar")) {
			limparTela();
		} else if (e.getActionCommand().equalsIgnoreCase("Cadastrar")) {
			cadastrar(); 
		}else if(e.getActionCommand().equalsIgnoreCase("Consultar")) {
			consultar(); 
		}
	}
}
