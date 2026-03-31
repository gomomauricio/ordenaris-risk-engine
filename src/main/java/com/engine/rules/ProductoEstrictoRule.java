package com.engine.rules;

import org.springframework.stereotype.Component;

import com.models.ProductoFinanciero;
import com.models.ReglaResult;
import com.models.Riesgo;
import com.models.RiesgoContext;
import com.models.RiesgoRule;

@Component
public class ProductoEstrictoRule implements RiesgoRule
{

	@Override
	public void evaluate(RiesgoContext context) 
	{
		var producto = context.getSolicitud().producto();
		 
		// Si el producto es ARRENDAMIENTO_FINANCIERO, se aumenta el nivel 
        if ( ProductoFinanciero.ARRENDAMIENTO_FINANCIERO.equals(producto) )
        {
            Riesgo nivelAnterior = context.getCurrentRisk();
            context.setCurrentRisk( nivelAnterior.asc() );
            
            context.addResult(new ReglaResult(
                "Producto Estricto", 
                true, 
                "Se aumentó el riesgo de " + nivelAnterior + " a " + context.getCurrentRisk() +  " por ser Arrendamiento Financiero"
            ));
        }
		
	}

	@Override
	public int getPrioridad() {
		// TODO Auto-generated method stub
		return 3;
	}

	 
	
	

}
