package org.cuatrovientos.dam.psp.version_2;

import java.util.List;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Mundo implements Runnable {
	Cola cola;
	Random rnd = new Random();
	ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

	Mundo(Cola colaDada) {
		cola = colaDada;
	}
	
	//Preguntar a que se refiere con "el cliente decide de antemano a qué caja dirigirse"
	public void run() {
		scheduler.scheduleAtFixedRate(() -> {
			for (int i = 0; i < Configuracion.cuantosClientesSeCreanPorVez; i++) {
				System.out.println(i);
				cola.ClienteVinoACola(new Cliente()); //No hace falta darle un numero ya que Cliente se ocupa de eso
			}
		}, 0, Configuracion.cadaCuantoSeCreanClientes, TimeUnit.MINUTES);
	}
}
