package com.cmc.repaso.entidades;

public class Validacion {
	
	public void validarMonto(double monto) {
		boolean validar = true;
		if(monto > 0) {
			System.out.println("El valor: "+monto+" es "+validar);
		}else {
			System.out.println("El valor: "+monto+" es "+(validar=false));
		}
	}

}
