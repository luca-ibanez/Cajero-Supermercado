package org.cuatrovientos.dam.psp.version_2;

import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;

public class Mundo implements Runnable {
	Cola cola;
	Semaphore semaforo;
	Random rnd = new Random();
	ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

	Mundo(Cola colaDada, Semaphore semaforoAUsar) {
		cola = colaDada;
		semaforo = semaforoAUsar;
	}
	
	public void run() {
		scheduler.scheduleAtFixedRate(() -> {
			try {
				semaforo.acquire();
				for (int i = 0; i < Configuracion.cuantosClientesSeCreanPorVez; i++) {
					cola.ClienteVinoACola(new Cliente()); //No hace falta darle un numero ya que Cliente se ocupa de eso
				}
				semaforo.release();
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}, 0, Configuracion.cadaCuantoSeCreanClientes, TimeUnit.MINUTES);
	}
	
	//En el ejercicio no hay una condicion para parar a si que va infinitamente.
}
