package org.cuatrovientos.dam.psp.version_2;

import java.util.ArrayList;
import java.util.List;

public class Cola {

	List<Cliente> listaDeClientes = new ArrayList<Cliente>();
	
	Cola() {
	}
	
	public synchronized void ClienteVinoACola(Cliente clienteQueVino) {
		listaDeClientes.add(clienteQueVino);
		System.out.println("¡Un cliente ha venido! Tengo " + listaDeClientes.size() + " clientes en total.");
	}
	
	public synchronized void ClienteCobrado() {
		listaDeClientes.remove(0);
	}
	
	public synchronized int cuantosClientesHay() {
		return listaDeClientes.size();
	}
	
	public synchronized Cliente AtiendoAlPrimerCliente() {
		Cliente clienteADarAAtender = listaDeClientes.get(0);
		listaDeClientes.remove(0);
		return clienteADarAAtender;
	}
}
