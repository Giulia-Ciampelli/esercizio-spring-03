package com.azienda.springIOC.model;

public interface Banca {
	public String getNome();
	public Indirizzo getIndirizzo();
	public void setNome(String nome);
	public void setIndirizzo(Indirizzo indirizzo);
}
