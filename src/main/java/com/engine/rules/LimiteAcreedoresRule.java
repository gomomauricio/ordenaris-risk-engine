package com.engine.rules;

import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import com.models.ProductoFinanciero;
import com.models.ReglaResult;
import com.models.Riesgo;
import com.models.RiesgoContext;
import com.models.RiesgoRule;
import com.providers.HistorialPagosProvider;

@Component
@Order(1)
public class LimiteAcreedoresRule implements RiesgoRule
{

	private final HistorialPagosProvider historialPagosProvider;
	
	
	
	public LimiteAcreedoresRule(HistorialPagosProvider historialPagosProvider) {
		super();
		this.historialPagosProvider = historialPagosProvider;
	}



	@Override
	public void evaluate(RiesgoContext context) 
	{
		var producto = context.getSolicitud().producto();
		 
		 
		if( historialPagosProvider.getAcreedores( context.getSolicitud().empresaId() ) > 2 )
		{
			Riesgo nivelAnterior = context.getCurrentRisk();
			 context.setCurrentRisk( nivelAnterior.asc() );
	            
	            context.addResult(new ReglaResult(
	                "Limite Acreedores", 
	                true, 
	                "Se aumentó el riesgo de " + nivelAnterior + " a " + context.getCurrentRisk() +  " por tener un max. dew acreedores"
	            ));
		}
         
	}



	@Override
	public int getPrioridad() {
		// TODO Auto-generated method stub
		return 5;
	}

	 
	
	

}
