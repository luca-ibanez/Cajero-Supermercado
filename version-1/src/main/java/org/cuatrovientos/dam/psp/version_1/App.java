package org.cuatrovientos.dam.psp.version_1;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
    	List<Caja> listaDeCajas = new ArrayList<Caja>(Configuracion.cantidadCajasRegistradoras);
    	List<Cola> listaDeColas = new ArrayList<Cola>(Configuracion.cantidadCajasRegistradoras);
    	
    	for (int i = 0; i < Configuracion.cantidadCajasRegistradoras; i++) {
    		Cola colaADar = new Cola();
    		Caja cajaADar = new Caja(colaADar);
    		listaDeColas.add(colaADar);
    		listaDeCajas.add(cajaADar);
    	}
    	Mundo mundo = new Mundo(listaDeColas);
    	Thread hiloDeMundo = new Thread(mundo);
    	hiloDeMundo.start();
    	
    	for (Caja caja: listaDeCajas) {
    		Thread hiloDeCaja = new Thread(caja);
    		hiloDeCaja.start();
    	}
    	
    	System.out.println("¡El Supermercado ha abierto!");
    	
    }
}
