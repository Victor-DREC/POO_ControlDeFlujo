package com.cmc.repaso.test;

import com.cmc.repaso.entidades.*;

public class TestValidacion {

	public static void main(String[] args) {

		//EJERCICIO #1
		Validacion eje1 = new Validacion();
		
		eje1.validarMonto(1);
		eje1.validarMonto(0);
		eje1.validarMonto(-1);

	}

}
