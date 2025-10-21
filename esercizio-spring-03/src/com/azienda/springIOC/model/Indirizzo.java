package com.azienda.springIOC.model;

public interface Indirizzo {
	public String getComune();
	public String getStradaPiazza();
	public Integer getNumeroCivico();
	public void setComune(String comune);
	public void setStradaPiazza(String stradaPiazza);
	public void setNumeroCivico(Integer numeroCivico);
}
