package com.models;

public enum Riesgo {
	
	BAJO, 
	MEDIO, 
	ALTO, 
	RECHAZADO;
	
	public Riesgo asc() {
        return switch (this) {
            case BAJO -> MEDIO;
            case MEDIO, ALTO -> ALTO;
            case RECHAZADO -> RECHAZADO;
        };
    }

    

}
