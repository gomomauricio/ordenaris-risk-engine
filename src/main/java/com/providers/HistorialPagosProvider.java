package com.providers;

public interface HistorialPagosProvider 
{
	int getAcreedores(String empresaId);
    boolean isPagoaEnOrden(String empresaId);
    int getDiasDeudaVencida(String empresaId);

}
