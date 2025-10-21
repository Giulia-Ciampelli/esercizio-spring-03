package com.azienda.springIOC.ui;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.azienda.springIOC.conf.SpringConfig;
import com.azienda.springIOC.model.ContoCorrenteC;

public class Main {

	public static void main(String[] args) {

		try (AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(SpringConfig.class)) {
			ContoCorrenteC conto = context.getBean("contoCorrenteC", ContoCorrenteC.class);
			System.out.println(conto);
			ContoCorrenteC conto2 = context.getBean("conto2", ContoCorrenteC.class);
			System.out.println(conto2);
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}

}
