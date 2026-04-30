package com.example;

/**
 * Los enum al igual que las clases pueden tener constructores(propiedades o atributos) y métodos.
 * A modo de ejemplo supongamosque un zoo quiere conocer la afluencia de visitantes segun 
 * la estación del año.
 * IMPORTANTE.- Cuando un enum va a contener algo más que las constantes, todo va despues de 
 * la declaración de las constantes separado por ";"
 */

public enum Season {
	SPRING ("Media") {
        @Override
        public String getHours() { 
        	return "9:00 - 17:00"; }

	}, 
	WINTER ("Baja") {
        @Override
        public String getHours() { 
        	return "10:00 - 15:00"; }

	},
	SUMMER ("Alta") {
        @Override
        public String getHours() { 
        	return "9:00 - 19:00"; }

	},
	FALL ("Media") {
        @Override
        public String getHours() { 
        	return "9:00 - 17:00"; }

	} ;
	
	private final String expectedVisitors;

	//................ Constructor siempre es private y es redundante ponerlo .................
	Season(String expectedVisitors) {
		this.expectedVisitors = expectedVisitors;
	}
	
	
	//.............. M E T H O D S ...................
	public void printExpectedVisitors() {
		System.out.println(expectedVisitors);
	}
	
    // EL MÉTODO "TODO EN UNO": Imprime y además devuelve el valor
    public String getAndPrintAfluencia() {
        System.out.println("Afluencia: " + this.expectedVisitors); // Imprime
        return this.expectedVisitors; // Devuelve
    }
	
    public String getExpectedVisitors() {
        return expectedVisitors;
    }
    
    //Establecer el horario de visitas al zoo segun la epoca del año
    public abstract String getHours();

}
