package org.cuatrovientos.dam.psp.version_2;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
    	List<Caja> listaDeCajas = new ArrayList<Caja>(Configuracion.cantidadCajasRegistradoras);
    
    	Cola colaADar = new Cola();
    	for (int i = 0; i < Configuracion.cantidadCajasRegistradoras; i++) {
    		Caja cajaADar = new Caja(colaADar);
    		listaDeCajas.add(cajaADar);
    	}
    	
    	Mundo mundo = new Mundo(colaADar);
    	Thread hiloDeMundo = new Thread(mundo);
    	hiloDeMundo.start();
    	
    	for (Caja caja: listaDeCajas) {
    		Thread hiloDeCaja = new Thread(caja);
    		hiloDeCaja.start();
    	}
    	
    	System.out.println("¡El Supermercado ha abierto!");
    }
}
