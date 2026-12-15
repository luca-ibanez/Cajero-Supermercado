package org.cuatrovientos.dam.psp.version_2;

import java.util.concurrent.Semaphore;

public class Caja implements Runnable {
	
	Cola cola;
	Semaphore semaforo;
	Cliente clienteAtendiendo;
	
	Caja(Cola colaDelQueCojer, Semaphore semaforoAUsar) {
		cola = colaDelQueCojer;
		semaforo = semaforoAUsar;
	}
	
	public void run() {
		do {
			try {
				semaforo.acquire();
				if (cola.cuantosClientesHay() > 0) {
					clienteAtendiendo = cola.AtiendoAlPrimerCliente();
					semaforo.release();
					int cantidadDeProductosQueQuedan = clienteAtendiendo.cantidadProductos;
					int cantidadDeProductosYaEscaneados = 0;
					int cantidadDeTiempoEntreEscaneo;
					System.out.println(Thread.currentThread().getName() + " Recibi un cliente con: " + cantidadDeProductosQueQuedan + " productos.");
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
					System.out.println("Acabo de atender a un cliente.");
				} else {
					semaforo.release();
				}
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		} while (true); //En el ejercicio no hay una condicion para parar a si que va infinitamente.
	}
}
