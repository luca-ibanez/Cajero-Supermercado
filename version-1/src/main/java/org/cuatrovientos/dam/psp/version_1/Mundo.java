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
	
	//Preguntar a que se refiere con "el cliente decide de antemano a qué caja dirigirse"
	public void run() {
		scheduler.scheduleAtFixedRate(() -> {
			for (int i = 0; i < Configuracion.cuantosClientesSeCreanPorVez; i++) {
				System.out.println(i);
				listaDeColas.get(rnd.nextInt(0, listaDeColas.size())).ClienteVinoACola(new Cliente()); //No hace falta darle un numero ya que Cliente se ocupa de eso
			}
		}, 0, Configuracion.cadaCuantoSeCreanClientes, TimeUnit.MINUTES);
	}
}
