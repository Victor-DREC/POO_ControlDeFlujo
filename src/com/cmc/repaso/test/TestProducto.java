package com.cmc.repaso.test;
import com.cmc.repaso.entidades.Producto;

public class TestProducto {

	public static void main(String[] args) {

		
		Producto p1 = new Producto("laptop", 100);
		
		System.out.println("--- PRUEBA 1: Producto Inicial ---");
        System.out.println("Producto: " + p1.getNombre());
        System.out.println("Precio actual: $" + p1.getPrecio());
		
        double descuento = 15.0;
        double precioConDescuento = p1.calcularPrecioPromo(descuento);
        System.out.println("\n--- PRUEBA 2: Descuento del " + descuento + "% ---");
        System.out.println("Precio final en promoción: $" + precioConDescuento);
        
        System.out.println("\n--- PRUEBA 3: Asignar precio negativo (-500.0) ---");
        p1.setPrecio(-100.0); 
        System.out.println("Precio corregido por setPrecio: $" + p1.getPrecio());
        
        System.out.println("Nuevo precio con 20% promo: $" + p1.calcularPrecioPromo(descuento));
		
	}

}
