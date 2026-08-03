package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Estudiante;

public class TestEstudiante {

	public static void main(String[] args) {

		Estudiante e = new Estudiante("Alexander");
		
		System.out.println(e.getNombre());
		e.calificar(8);
		e.calificar(7);
		e.calificar(10);

	}

}
