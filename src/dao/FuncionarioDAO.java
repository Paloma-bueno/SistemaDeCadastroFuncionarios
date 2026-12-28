package dao;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.FuncionarioModelo;

public class FuncionarioDAO {
	
	private FuncionarioModelo model; 
	private File arquivo; 
	
	
	public FuncionarioDAO(FuncionarioModelo model) {
		super();
		this.model = model; 
		this.arquivo = new File("src/dados/cadastroFuncionarios.txt"); 
		if(!arquivo.getParentFile().exists()) {
			arquivo.getParentFile().mkdirs(); 
		}
	} 
	
	
	public void cadastrar()throws IOException{
		FileWriter fw = new FileWriter(arquivo, true); 
		BufferedWriter bw = new BufferedWriter(fw); 
		
		bw.write(model.toString());
		bw.newLine();
		bw.close();
		fw.close();
		
	}
	
	
	public List<FuncionarioModelo> consultar() throws IOException{
		
		List<FuncionarioModelo> listaFuncionarios = new ArrayList<>(); 
		
		if(!arquivo.exists()) {
			return listaFuncionarios; 
		}
		
		FileReader fw = new FileReader(arquivo);
	    BufferedReader bw = new BufferedReader(fw);

	    String linha;
	    
	    while((linha = bw.readLine())!= null) {
	    	String[] vet = linha.split("#", -1);
	    	
	    	if(vet.length !=12) {
	    		continue;
	    	}
	    	
	    	FuncionarioModelo funcionario = new FuncionarioModelo(); 
	    	funcionario.setNome(vet[0]);
	    	funcionario.setCpf(vet[1]);
	    	funcionario.setDataNasc(LocalDate.parse(vet[2]));
	    	funcionario.setEstadoCivil(vet[3]);
	    	funcionario.setEndereco(vet[4]);
	    	funcionario.setNumero(vet[5]); 
	    	funcionario.setCep(vet[6]);
	    	funcionario.setUf(vet[7]);
	    	funcionario.setTelefone(vet[8]);
	    	funcionario.setEmail(vet[9]);
	    	funcionario.setSexo(vet[10]); 
	    	funcionario.setProfissao(vet[11]);
	    	listaFuncionarios.add(funcionario); 
	    }
	    
	    bw.close();
	    fw.close();
	    
	    return listaFuncionarios; 

	}
	
	
}

