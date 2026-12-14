package org.cuatrovientos.dam.psp.version_1;

public class Caja implements Runnable {
	Cola cola;
	
	Caja(Cola colaDelQueCoje) {
		cola = colaDelQueCoje;
	}
	
	public void run() {
		System.out.println("HILO INICIADO: " + Thread.currentThread().getName());
		do {
			if (cola.cuantosClientesHay() != 0) {
				//La razon de estas dos variables es para que no se queden mirando a la cola todo el tiempo
				int cantidadDeProductosQueQuedan = cola.ObtenerCantidadDeProductosDePrimerCliente();
				int cantidadDeProductosYaEscaneados = 0;
				int cantidadDeTiempoEntreEscaneo;
				System.out.println(Thread.currentThread().getName() + "Recibi un cliente con: " + cantidadDeProductosQueQuedan);
				//Hacer que tarde 5 segundos por 5 productos, y que pare despues de 5 productos O que se quede sin productos.
					do {
						try {
							if (cantidadDeProductosYaEscaneados < 5) {
								cantidadDeTiempoEntreEscaneo = 5000;
							} else if (cantidadDeProductosYaEscaneados < 50) {
								cantidadDeTiempoEntreEscaneo = 10000;
							} else {
								cantidadDeTiempoEntreEscaneo = 15000;
							}
							Thread.sleep(cantidadDeTiempoEntreEscaneo);
							cantidadDeProductosYaEscaneados = cantidadDeProductosYaEscaneados + 1;
							cantidadDeProductosQueQuedan = cantidadDeProductosQueQuedan - 1;
							System.out.println("He leido el producto numero: " + cantidadDeProductosYaEscaneados);
						} catch (InterruptedException e) {
							e.printStackTrace();
						}
					} while (cantidadDeProductosQueQuedan > 0);
				cola.ClienteCobrado();
				System.out.println("Acabo de atender a un cliente.");
			}
		} while (1 == 1); //Cuando debe parar???
	}
}
