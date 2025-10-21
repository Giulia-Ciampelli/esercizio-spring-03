package com.azienda.springIOC.conf;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import com.azienda.springIOC.model.BancaC;
import com.azienda.springIOC.model.ContoCorrenteC;
import com.azienda.springIOC.model.IndirizzoC;

@Configuration
@ComponentScan(basePackages = {"com.azienda.springIOC.model"})
public class SpringConfig {
	
	@Bean
	public IndirizzoC indirizzo2() {
		return new IndirizzoC("Roma", "Via Appia", 1);
	}
	
	@Bean
	public BancaC banca2() {
		return new BancaC("Intesa", indirizzo2());
	}
	
	@Bean
	public ContoCorrenteC conto2() {
		return new ContoCorrenteC("87654321", banca2());
	}
}
