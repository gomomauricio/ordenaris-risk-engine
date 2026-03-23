package com.providers.impl;

import java.math.BigDecimal;

import org.springframework.stereotype.Component;

import com.providers.DatosContablesProvider;
import com.providers.HistorialPagosProvider;
import com.providers.VerificacionLegalProvider;

@Component
public class ProveedoresImpl implements DatosContablesProvider, HistorialPagosProvider, VerificacionLegalProvider 
{
	
	// DEUDA ACTIVA
	@Override
	public int getDiasDeudaVencida(String empresaId) 
	{
		// TODO Auto-generated method stub
		return empresaId.equals("123_ABC_1") ? 100 : 0;
	}
	
	
	// Alta solicitud - VENTAS
	@Override
	public BigDecimal getVentasPromedio(String empresaId) 
	{
		// TODO Auto-generated method stub
		return empresaId.equals("123_ABC_2") ? BigDecimal.valueOf(50000) : BigDecimal.valueOf(995500000);
	}
	
	//Empresa Nueva
	@Override
	public int mesesExisatencia(String empresaId) {
		// TODO Auto-generated method stub
		return empresaId.equals("123_ABC_3") ? 10 : 36;
	}
	
	// Demanda Legal
	@Override
	public boolean isProcesosJudiciales(String empresaId) {
		// TODO Auto-generated method stub
		return empresaId.equals("123_ABC_4") ? true : false;
	}
	
	//Historial Excelente
	@Override
	public boolean isPagoaEnOrden(String empresaId) {
		// TODO Auto-generated method stub
		return empresaId.equals("123_ABC_5") ? true : false;
	}
	
	
	
	
	

	

	@Override
	public int getAcreedores(String empresaId) {
		// TODO Auto-generated method stub
		return 3;
	}
 

	@Override
	public BigDecimal getPasivos(String empresaId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public BigDecimal getActivos(String empresaId) {
		// TODO Auto-generated method stub
		return null;
	}


	

}
