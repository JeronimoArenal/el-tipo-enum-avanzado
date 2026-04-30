package com.example;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class App {
	
	//................... main Method ..........................
	
	public static void main(String[] args) {
		displaySeasonsForMejorado();
		displaySeasonsOperacionesAgregado();
		
		// 1. Llamada al método de instancia del Enum
		Season.SUMMER.printExpectedVisitors(); 

		// 2. Llamada al método de búsqueda por nombre (estático en App)
		getAfluenciaPorNombre("SUMMER");

		// 3. Llamada al método abstracto (Polimorfismo)
		String horarioPrimavera = Season.SPRING.getHours();
		System.out.println("Horario de Primavera: " + horarioPrimavera);
	}
	
	/**
	 * El enum tiene un metodo que se llama values(). que me permite iterar a través de las constantes
	 * y mostrar el ordinal asociado a dicha constante el nombre de tipo String de la constante.
	 */
	
	//..................... M E T H O D S .................................

	public static void displaySeasonsForMejorado() {
	    System.out.println("--- For Mejorado ---");
	    for (Season s : Season.values()) {
	        System.out.println("Nombre de la constante: " + s.name() + " - Ordinal: " + s.ordinal());
	    }
	}
	
	public static void displaySeasonsOperacionesAgregado() {
		// Llenamos la lista con los valores del enum para que no esté vacía
		List<Season> seasonsList = Arrays.asList(Season.values());
		
		System.out.println("--- Stream desde Lista ---");
		seasonsList.stream()
		   .forEach(season -> 
		       System.out.println(season.name() + " - " + season.ordinal()));
	    
		// Con Operaciones de agregado directas
		System.out.println("--- Stream directo desde Array ---");
		Arrays.stream(Season.values())
		    .forEach(season -> 
		        System.out.println(season.name() + " - " + season.ordinal()));
	}
	
	
	//...................... Metodo Afluencia ........................
	public static String getAfluenciaPorNombre(String nombreEstacion) {
	    try {
	        String resultado = Season.valueOf(nombreEstacion.toUpperCase()).getExpectedVisitors();
	        System.out.println("Resultado de la búsqueda para '" + nombreEstacion + "': " + resultado);
	        return resultado;
	    } catch (IllegalArgumentException e) {
	        System.out.println("Error: La estación '" + nombreEstacion + "' no existe.");
	        return "Estación no válida";
	    }
	} 
	
}
