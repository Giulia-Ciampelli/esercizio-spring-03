package com.azienda.springIOC.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class ContoCorrenteC implements ContoCorrente {
	private String numeroConto;
	private Banca banca;
	
	@Autowired
	public ContoCorrenteC(@Value("12345678") String numeroConto, @Qualifier("bancaC") Banca banca) {
		super();
		this.numeroConto = numeroConto;
		this.banca = banca;
	}

	@Override
	public String getNumeroConto() {
		return numeroConto;
	}

	@Override
	public Banca getBanca() {
		return banca;
	}

	@Override
	public void setNumeroConto(String numeroConto) {
		this.numeroConto = numeroConto;
	}

	@Override
	public void setBanca(Banca banca) {
		this.banca = banca;
	}

	@Override
	public String toString() {
		return "ContoCorrenteC [numeroConto=" + numeroConto + ", banca=" + banca + "]";
	}
}
