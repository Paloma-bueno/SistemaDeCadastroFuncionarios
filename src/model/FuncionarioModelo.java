package model;

import java.time.LocalDate;


public class FuncionarioModelo {
	private String nome; 
	private String cpf; 
	private LocalDate dataNasc; 
	private String estadoCivil; 
	private String endereco;
	private String numero; 
	private String cep; 
	private String uf; 
	private String telefone; 
	private String email;
	private String sexo; 
	private String profissao; 
	
	
	public FuncionarioModelo() {
		super();
		
	}

	@Override
	public String toString() {
		return nome + "#" + cpf + "#" + dataNasc + "#" +  estadoCivil + "#" + endereco  + "#" + numero + 
				"#" + cep + "#" +  uf + "#" + telefone + "#" + email + "#" + sexo + "#" + profissao;
	}
	

	
	public boolean validarCpf() {
		if(this.getCpf() == null || !this.getCpf().matches("[0-9]{11}")){
			return false; 
		}
		return true; 
	}
	
	public boolean validarTelefone() {
		if(this.getTelefone() == null || !this.getTelefone().matches("[0-9]{11}")) {
			return false; 
		}
		return true; 
	}
	
	
	public boolean validarUF() {
		if(this.getUf() == null) {
			return false; 
		}
		
		String uf = this.getUf().trim(); 
		
		if(!uf.matches("[A-Za-z]{2}")) {
			return false; 
		}
		
		String[] estados = {
				"AC", "AL", "AP", "AM", "BA", "SE", "CE", 
				"DF", "MA", "SP", "SC", "RJ", "ES", "RO", 
				"RN", "TO", "RS", "MT", "MG", "GO", "PR", 
				"RR", "PE", "MS", "PI", "PA"
		};
		
		for(String estado: estados) {
			if(uf.equalsIgnoreCase(estado)) {
				return true; 
			}
		}
		return false; 
		
	}
	
	
	public boolean validarIdadeMinima() {
		if(this.getDataNasc() == null) {
			return false;
		}
		if(this.getDataNasc().isAfter(LocalDate.now())) {
			return false; 
		}
		if(this.getDataNasc().plusYears(18).isAfter(LocalDate.now())) {
			return false; 
		}
		return true; 
	}

	public boolean validarEmail() {
	    return this.getEmail() != null
	            && this.getEmail().trim().matches(
	                    "^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
	}
	

	
	public boolean validarNumEndereco() {
		if(this.getNumero() == null || this.getNumero().trim().isEmpty()) {
			return false; 
		}
		String numero = this.getNumero().trim(); 
		
		if(numero.matches("(?i)S/N")) {
			return true; 
		}
		if(numero.matches("[0-9]+[A-Za-z]?(-[A-Za-z0-9]+)?")) {
			return true; 
		}
		if(numero.matches("[0-9]+\\s+[A-Za-zÀ-y0-9 ]+")) {
			return true; 
		}
		return false; 
	}
	
	
	public boolean validarCep() {
		if(this.getCep() == null || !this.getCep().matches("[0-9]{8}")) {
			return false; 
		}
		return true; 
	}
	
	
	

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCpf() {
		return cpf;
	}

	public void setCpf(String cpf) {
		this.cpf = cpf;
	}

	public LocalDate getDataNasc() {
		return dataNasc;
	}

	public void setDataNasc(LocalDate dataNasc) {
		this.dataNasc = dataNasc;
	}

	public String getEstadoCivil() {
		return estadoCivil;
	}

	public void setEstadoCivil(String estadoCivil) {
		this.estadoCivil = estadoCivil;
	}

	public String getEndereco() {
		return endereco;
	}

	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}

	public String getNumero() {
		return numero;
	}

	public void setNumero(String numero) {
		this.numero = numero;
	}

	public String getCep() {
		return cep;
	}

	public void setCep(String cep) {
		this.cep = cep;
	}

	public String getUf() {
		return uf;
	}

	public void setUf(String uf) {
		this.uf = uf;
	}

	public String getTelefone() {
		return telefone;
	}

	public void setTelefone(String telefone) {
		this.telefone = telefone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSexo() {
		return sexo;
	}

	public void setSexo(String sexo) {
		this.sexo = sexo;
	}

	public String getProfissao() {
		return profissao;
	}

	public void setProfissao(String profissao) {
		this.profissao = profissao;
	}
	
	
	

}
