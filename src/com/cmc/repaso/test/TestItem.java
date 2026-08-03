package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Item;

public class TestItem {

	public static void main(String[] args) {
		
		Item im = new Item("Laptop ASUS");
		
		im.imprimir();
		im.vender(5);
		im.devolver(5);

	}

}
