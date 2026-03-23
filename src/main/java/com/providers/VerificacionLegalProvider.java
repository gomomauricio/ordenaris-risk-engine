package com.providers;

public interface VerificacionLegalProvider 
{
	boolean isProcesosJudiciales(String empresaId);
	
	int mesesExisatencia(String empresaId);

}
