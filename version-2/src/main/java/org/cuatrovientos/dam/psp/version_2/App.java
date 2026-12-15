package org.cuatrovientos.dam.psp.version_2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Semaphore;

public class App {
    public static void main(String[] args) {
    	Semaphore semaforo = new Semaphore(1, true);
    	List<Caja> listaDeCajas = new ArrayList<Caja>(Configuracion.cantidadCajasRegistradoras);
    
    	Cola colaADar = new Cola();
    	
    	for (int i = 0; i < Configuracion.cantidadCajasRegistradoras; i++) {
    		Caja cajaADar = new Caja(colaADar, semaforo);
    		listaDeCajas.add(cajaADar);
    	}
    	
    	Mundo mundo = new Mundo(colaADar, semaforo);
    	Thread hiloDeMundo = new Thread(mundo);
    	hiloDeMundo.start();
    	
    	for (Caja caja: listaDeCajas) {
    		Thread hiloDeCaja = new Thread(caja);
    		hiloDeCaja.start();
    	}
    	
    	System.out.println("¡El Supermercado ha abierto!");
    }
}
