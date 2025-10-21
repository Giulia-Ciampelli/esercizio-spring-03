package com.azienda.springIOC.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BancaC implements Banca {
	
	@Autowired
	@Value("Unicredit")
	private String nome;
	private Indirizzo indirizzo;
	
	public BancaC(String nome, Indirizzo indirizzo) {
		this.nome = nome;
		this.indirizzo = indirizzo;
	}

	@Override
	public String getNome() {
		return nome;
	}

	@Override
	public Indirizzo getIndirizzo() {
		return indirizzo;
	}

	@Override
	public void setNome(String nome) {
		this.nome = nome;
	}

	@Override
	@Autowired
	public void setIndirizzo(Indirizzo indirizzo) {
		this.indirizzo = indirizzo;
	}

	@Override
	public String toString() {
		return "BancaC [nome=" + nome + ", indirizzo=" + indirizzo + hashCode() + "]";
	}
}
