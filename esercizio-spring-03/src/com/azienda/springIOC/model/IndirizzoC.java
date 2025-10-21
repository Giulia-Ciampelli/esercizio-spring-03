package com.azienda.springIOC.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class IndirizzoC implements Indirizzo {
	private String comune;
	private String stradaPiazza;
	private Integer numeroCivico;
	
	@Autowired
	public IndirizzoC(@Value("Roma") String comune, @Value("Via Colombo") String stradaPiazza, @Value("1") Integer numeroCivico) {
		this.comune = comune;
		this.stradaPiazza = stradaPiazza;
		this.numeroCivico = numeroCivico;
	}

	@Override
	public String getComune() {
		return comune;
	}

	@Override
	public String getStradaPiazza() {
		return stradaPiazza;
	}

	@Override
	public Integer getNumeroCivico() {
		return numeroCivico;
	}

	@Override
	public void setComune(String comune) {
		this.comune = comune;
	}

	@Override
	public void setStradaPiazza(String stradaPiazza) {
		this.stradaPiazza = stradaPiazza;
	}

	@Override
	public void setNumeroCivico(Integer numeroCivico) {
		this.numeroCivico = numeroCivico;
	}

	@Override
	public String toString() {
		return "IndirizzoC [comune=" + comune + ", stradaPiazza=" + stradaPiazza + ", numeroCivico=" + numeroCivico
				+ "]";
	}
}
