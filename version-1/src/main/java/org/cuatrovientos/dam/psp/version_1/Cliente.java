package org.cuatrovientos.dam.psp.version_1;

import java.util.Random;

public class Cliente {

	int cantidadProductos;
	Random rnd = new Random();
	
	Cliente() {
		cantidadProductos = rnd.nextInt(1, 101);
	}
}
