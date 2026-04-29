package com.example;

public class App {

	public static void main(String[] args) {
	
		displaySeasonsForMejorado();

	}
	
	/**
	 * El enum tiene un metodo que se llama values(). que me permite iterar a través de las constantes
	 * y mostrar el ordinal asociado a dicha constante el nombre de tipo String de la constante.
	 */

	public static void displaySeasonsForMejorado() {
	    for (Season s : Season.values()) {
	        System.out.println("Nombre de la constantante: " + s.name() + " - Ordinal: " + s.ordinal());
	    }
	}

}
