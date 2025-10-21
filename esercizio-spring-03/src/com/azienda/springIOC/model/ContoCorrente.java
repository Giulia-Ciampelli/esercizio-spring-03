package com.azienda.springIOC.model;

public interface ContoCorrente {
	public String getNumeroConto();
	public Banca getBanca();
	public void setNumeroConto(String numeroConto);
	public void setBanca(Banca banca);
}
