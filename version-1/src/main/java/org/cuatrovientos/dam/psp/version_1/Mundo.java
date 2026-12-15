package org.cuatrovientos.dam.psp.version_1;

import java.util.List;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Mundo implements Runnable {
	List<Cola> listaDeColas;
	Random rnd = new Random();
	ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

	Mundo(List<Cola> listaDeColasDada) {
		listaDeColas = listaDeColasDada;
	}
	
	public void run() {
		scheduler.scheduleAtFixedRate(() -> {
			for (int i = 0; i < Configuracion.cuantosClientesSeCreanPorVez; i++) {
				System.out.println(i);
				listaDeColas.get(rnd.nextInt(0, listaDeColas.size())).ClienteVinoACola(new Cliente()); //No hace falta darle un numero ya que Cliente se ocupa de eso
			}
		}, 0, Configuracion.cadaCuantoSeCreanClientes, TimeUnit.MINUTES);
	}
	
	//En el ejercicio no hay una condicion para parar a si que va infinitamente.
}
